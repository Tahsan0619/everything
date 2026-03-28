"""Regenerate only the XGBoost IEEE plot using saved model data."""
import os, warnings, numpy as np, pandas as pd
import matplotlib
matplotlib.use('Agg')
import matplotlib.pyplot as plt
import matplotlib.dates as mdates
from matplotlib.gridspec import GridSpec
from sklearn.metrics import mean_absolute_error, mean_squared_error

warnings.filterwarnings('ignore')

OUT = os.path.join(os.path.dirname(__file__), 'output')
filename = os.path.join(os.path.dirname(__file__),
    'python machine learning model xgboost - electricity demand dataset.csv')

# ── Reload & preprocess (same as main script) ────────────────────────────────
df = pd.read_csv(filename)
df['Datetime'] = pd.to_datetime(df['Timestamp'], format='%d-%b-%y') + pd.to_timedelta(df['hour'], unit='h')
df = df.sort_values('Datetime')
df.set_index('Datetime', inplace=True)
df = df.drop(columns=['Timestamp'])
df = df[~df.index.duplicated(keep='first')]
df = df.asfreq('h'); df = df.ffill()

Q1 = df['Demand'].quantile(0.25); Q3 = df['Demand'].quantile(0.75)
IQR = Q3 - Q1
outlier_mask = (df['Demand'] < Q1 - 1.5*IQR) | (df['Demand'] > Q3 + 1.5*IQR)
df.loc[outlier_mask, 'Demand'] = np.nan
df['Demand'] = df['Demand'].interpolate(method='linear')

# ── XGBoost features & train ─────────────────────────────────────────────────
import xgboost as xgb
df_xgb = df.copy()
for lag in range(1, 25):
    df_xgb[f'lag_{lag}'] = df_xgb['Demand'].shift(lag)
df_xgb['rolling_mean_24'] = df_xgb['Demand'].shift(1).rolling(window=24).mean()
df_xgb['rolling_std_24'] = df_xgb['Demand'].shift(1).rolling(window=24).std()
df_xgb['rolling_mean_168'] = df_xgb['Demand'].shift(1).rolling(window=168).mean()
df_xgb = df_xgb.dropna()

features = [c for c in df_xgb.columns if c != 'Demand']
X = df_xgb[features]; y = df_xgb['Demand']
split = int(len(X) * 0.8)
X_train, X_test = X[:split], X[split:]
y_train, y_test_split = y[:split], y[split:]

xgb_model = xgb.XGBRegressor(n_estimators=500, max_depth=6, learning_rate=0.05,
                              subsample=0.8, colsample_bytree=0.8, random_state=42)
print('Training XGBoost...')
xgb_model.fit(X_train, y_train, eval_set=[(X_test, y_test_split)], verbose=False)
xgb_pred = xgb_model.predict(X_test)

def evaluate(y_true, y_pred):
    y_true = np.array(y_true).flatten(); y_pred = np.array(y_pred).flatten()
    mae = mean_absolute_error(y_true, y_pred)
    rmse = np.sqrt(mean_squared_error(y_true, y_pred))
    mape = np.mean(np.abs((y_true - y_pred) / np.maximum(np.abs(y_true), 1e-8))) * 100
    return mae, rmse, mape

xgb_mae, xgb_rmse, xgb_mape = evaluate(y_test_split, xgb_pred)
print(f'XGBoost -> MAE: {xgb_mae:.2f}  |  RMSE: {xgb_rmse:.2f}  |  MAPE: {xgb_mape:.2f}%')

# ══════════════════════════════════════════════════════════════════════════════
#  IEEE Figure — 4×4  (two-panel: forecast + residual)
# ══════════════════════════════════════════════════════════════════════════════
week   = min(168, len(y_test_split))
idx    = y_test_split.index[:week]
actual = y_test_split.values[:week]
pred   = xgb_pred[:week]
error  = actual - pred

fig = plt.figure(figsize=(4, 4), dpi=300, facecolor='white')
gs  = GridSpec(2, 1, height_ratios=[3, 1], hspace=0.08, figure=fig)

# ── Top: Actual vs Predicted ──
ax1 = fig.add_subplot(gs[0])
ax1.fill_between(idx, actual, pred, color='#E8D5F5', alpha=0.55, label='Error band')
ax1.plot(idx, actual,  color='#2C3E50', linewidth=1.1, label='Actual', zorder=3)
ax1.plot(idx, pred,    color='#E74C3C', linewidth=1.0, linestyle='--', label='XGBoost', zorder=3)
ax1.set_ylabel('Demand (MW)', fontsize=7, fontweight='bold', labelpad=4)
ax1.set_title('XGBoost: Actual vs Predicted Electricity Demand',
              fontsize=7.5, fontweight='bold', pad=6)
ax1.legend(fontsize=5.5, loc='upper right', frameon=True, fancybox=True,
           framealpha=0.85, edgecolor='#CCCCCC', ncol=3)
ax1.tick_params(axis='both', labelsize=5.5)
ax1.set_xticklabels([])
ax1.grid(True, linestyle=':', linewidth=0.4, alpha=0.6)
for spine in ax1.spines.values():
    spine.set_linewidth(0.4)

# ── Bottom: Residual error ──
ax2 = fig.add_subplot(gs[1], sharex=ax1)
ax2.bar(idx, error, width=0.035, color=np.where(error >= 0, '#27AE60', '#E74C3C'),
        alpha=0.75, linewidth=0)
ax2.axhline(0, color='#2C3E50', linewidth=0.5, zorder=2)
ax2.set_ylabel('Residual', fontsize=6, fontweight='bold', labelpad=4)
ax2.set_xlabel('Date', fontsize=7, fontweight='bold', labelpad=4)
ax2.tick_params(axis='both', labelsize=5)
ax2.xaxis.set_major_locator(mdates.DayLocator(interval=1))
ax2.xaxis.set_major_formatter(mdates.DateFormatter('%b %d'))
plt.setp(ax2.get_xticklabels(), rotation=35, ha='right')
ax2.grid(True, linestyle=':', linewidth=0.3, alpha=0.5)
for spine in ax2.spines.values():
    spine.set_linewidth(0.4)

# ── Metrics annotation ──
metrics_str = f'MAE={xgb_mae:.1f}   RMSE={xgb_rmse:.1f}   MAPE={xgb_mape:.1f}%'
ax1.annotate(metrics_str, xy=(0.5, 0.02), xycoords='axes fraction',
             fontsize=5, ha='center', color='#555555',
             bbox=dict(boxstyle='round,pad=0.3', fc='white', ec='#CCCCCC', lw=0.4))

fig.savefig(os.path.join(OUT, 'XGBoost_Electricity_Forecast_IEEE.png'),
            dpi=300, bbox_inches='tight', pad_inches=0.06)
plt.close()
print(f'\nSaved: {os.path.join(OUT, "XGBoost_Electricity_Forecast_IEEE.png")}')
print('Done!')
