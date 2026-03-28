"""
Time Series Forecasting - Electricity Demand
Runs full pipeline: ARIMA, SARIMA, Holt-Winters, Prophet, XGBoost, LSTM
Saves all figures and results to ./output/
"""
import os
import warnings
import numpy as np
import pandas as pd
import matplotlib
matplotlib.use('Agg')  # Non-interactive backend for saving figures
import matplotlib.pyplot as plt
import seaborn as sns

warnings.filterwarnings('ignore')
plt.style.use('seaborn-v0_8-whitegrid')
plt.rcParams['figure.dpi'] = 100

OUT = os.path.join(os.path.dirname(__file__), 'output')
os.makedirs(OUT, exist_ok=True)
print(f'Output folder: {OUT}')

# ── 1. Load Dataset ──────────────────────────────────────────────────────────
filename = os.path.join(os.path.dirname(__file__),
    'python machine learning model xgboost - electricity demand dataset.csv')
df = pd.read_csv(filename)
print(f'Dataset Shape: {df.shape}')
print(f'Columns: {list(df.columns)}')

# ── 2. Preprocessing ─────────────────────────────────────────────────────────
df['Datetime'] = pd.to_datetime(df['Timestamp'], format='%d-%b-%y') + pd.to_timedelta(df['hour'], unit='h')
df = df.sort_values('Datetime')
df.set_index('Datetime', inplace=True)
df = df.drop(columns=['Timestamp'])
df = df[~df.index.duplicated(keep='first')]
df = df.asfreq('h')
df = df.ffill()
print(f'Date Range: {df.index.min()} to {df.index.max()}')
print(f'Total Hours: {len(df)}')

# ── 3. EDA Plots ─────────────────────────────────────────────────────────────
# Demand over time
plt.figure(figsize=(16, 5))
plt.plot(df.index, df['Demand'], linewidth=0.4, color='steelblue')
plt.title('Electricity Demand Over Time', fontsize=14, fontweight='bold')
plt.xlabel('Date'); plt.ylabel('Demand (MW)')
plt.tight_layout(); plt.savefig(os.path.join(OUT, '01_demand_timeseries.png'), dpi=200); plt.close()

# Histogram + KDE
fig, axes = plt.subplots(1, 2, figsize=(14, 4))
axes[0].hist(df['Demand'], bins=50, edgecolor='black', alpha=0.7, color='steelblue')
axes[0].set_title('Demand Distribution (Histogram)'); axes[0].set_xlabel('Demand'); axes[0].set_ylabel('Frequency')
sns.kdeplot(df['Demand'], ax=axes[1], fill=True, color='steelblue')
axes[1].set_title('Demand Density Plot (KDE)'); axes[1].set_xlabel('Demand')
plt.tight_layout(); plt.savefig(os.path.join(OUT, '02_demand_distribution.png'), dpi=200); plt.close()

# Avg demand by hour / day / month
fig, axes = plt.subplots(1, 3, figsize=(18, 5))
hourly_avg = df.groupby('hour')['Demand'].mean()
axes[0].bar(hourly_avg.index, hourly_avg.values, color='steelblue')
axes[0].set_title('Average Demand by Hour of Day'); axes[0].set_xlabel('Hour'); axes[0].set_ylabel('Avg Demand')
daily_avg = df.groupby('dayofweek')['Demand'].mean()
day_labels = ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun']
axes[1].bar(day_labels, daily_avg.values, color='coral')
axes[1].set_title('Average Demand by Day of Week'); axes[1].set_xlabel('Day'); axes[1].set_ylabel('Avg Demand')
monthly_avg = df.groupby('month')['Demand'].mean()
axes[2].bar(monthly_avg.index, monthly_avg.values, color='seagreen')
axes[2].set_title('Average Demand by Month'); axes[2].set_xlabel('Month'); axes[2].set_ylabel('Avg Demand')
plt.tight_layout(); plt.savefig(os.path.join(OUT, '03_demand_by_period.png'), dpi=200); plt.close()

# Correlation heatmap
plt.figure(figsize=(10, 7))
corr_matrix = df[['Demand', 'Temperature', 'Humidity', 'hour', 'dayofweek', 'month', 'dayofyear']].corr()
sns.heatmap(corr_matrix, annot=True, cmap='coolwarm', fmt='.2f', linewidths=0.5, square=True)
plt.title('Feature Correlation Heatmap', fontsize=14, fontweight='bold')
plt.tight_layout(); plt.savefig(os.path.join(OUT, '04_correlation_heatmap.png'), dpi=200); plt.close()

# ── 4. Outlier Treatment ─────────────────────────────────────────────────────
fig, axes = plt.subplots(1, 2, figsize=(14, 4))
axes[0].boxplot(df['Demand'].dropna(), vert=False)
axes[0].set_title('Before Outlier Treatment'); axes[0].set_xlabel('Demand')
Q1 = df['Demand'].quantile(0.25); Q3 = df['Demand'].quantile(0.75)
IQR = Q3 - Q1; lower_bound = Q1 - 1.5 * IQR; upper_bound = Q3 + 1.5 * IQR
outlier_mask = (df['Demand'] < lower_bound) | (df['Demand'] > upper_bound)
print(f'IQR: {IQR:.2f}, Lower: {lower_bound:.2f}, Upper: {upper_bound:.2f}')
print(f'Outliers: {outlier_mask.sum()} ({outlier_mask.mean()*100:.2f}%)')
df.loc[outlier_mask, 'Demand'] = np.nan
df['Demand'] = df['Demand'].interpolate(method='linear')
axes[1].boxplot(df['Demand'].dropna(), vert=False)
axes[1].set_title('After Outlier Treatment'); axes[1].set_xlabel('Demand')
plt.tight_layout(); plt.savefig(os.path.join(OUT, '05_outlier_treatment.png'), dpi=200); plt.close()

# ── 5. Stationarity ──────────────────────────────────────────────────────────
rolling_mean = df['Demand'].rolling(window=168).mean()
rolling_std = df['Demand'].rolling(window=168).std()
plt.figure(figsize=(16, 5))
plt.plot(df['Demand'], label='Original', alpha=0.4, linewidth=0.4)
plt.plot(rolling_mean, label='Rolling Mean (7-day)', color='red', linewidth=2)
plt.plot(rolling_std, label='Rolling Std (7-day)', color='green', linewidth=2)
plt.title('Rolling Mean & Standard Deviation', fontsize=14, fontweight='bold')
plt.legend(fontsize=11)
plt.tight_layout(); plt.savefig(os.path.join(OUT, '06_rolling_stats.png'), dpi=200); plt.close()

from statsmodels.tsa.stattools import adfuller
result = adfuller(df['Demand'].dropna())
print('=' * 45)
print('Augmented Dickey-Fuller Test')
print('=' * 45)
print(f'ADF Statistic: {result[0]:.6f}')
print(f'p-value:       {result[1]:.6f}')
for key, value in result[4].items():
    print(f'  {key}: {value:.4f}')
print('STATIONARY' if result[1] < 0.05 else 'NOT stationary')

# ACF / PACF
from statsmodels.graphics.tsaplots import plot_acf, plot_pacf
fig, axes = plt.subplots(1, 2, figsize=(16, 4))
plot_acf(df['Demand'].dropna(), lags=48, ax=axes[0]); axes[0].set_title('ACF')
plot_pacf(df['Demand'].dropna(), lags=48, ax=axes[1]); axes[1].set_title('PACF')
plt.tight_layout(); plt.savefig(os.path.join(OUT, '07_acf_pacf.png'), dpi=200); plt.close()

# ── 6. Seasonal Decomposition ────────────────────────────────────────────────
from statsmodels.tsa.seasonal import seasonal_decompose
decomposition = seasonal_decompose(df['Demand'], model='additive', period=24)
fig = decomposition.plot(); fig.set_size_inches(16, 10)
fig.suptitle('Seasonal Decomposition (Period = 24 hours)', fontsize=14, fontweight='bold', y=1.01)
plt.tight_layout(); plt.savefig(os.path.join(OUT, '08_seasonal_decomposition.png'), dpi=200); plt.close()

# ── 7. Train-Test Split ──────────────────────────────────────────────────────
train_size = int(len(df) * 0.8)
train = df[:train_size]; test = df[train_size:]
train_series = train['Demand']; test_series = test['Demand']
print(f'\nTraining: {len(train)} samples ({train.index.min()} to {train.index.max()})')
print(f'Test:     {len(test)} samples ({test.index.min()} to {test.index.max()})')

plt.figure(figsize=(16, 4))
plt.plot(train.index, train['Demand'], label='Train', linewidth=0.5)
plt.plot(test.index, test['Demand'], label='Test', linewidth=0.5, color='orange')
plt.axvline(x=test.index[0], color='red', linestyle='--', linewidth=2, label='Split Point')
plt.title('Train-Test Split', fontsize=14, fontweight='bold'); plt.legend(fontsize=11)
plt.tight_layout(); plt.savefig(os.path.join(OUT, '09_train_test_split.png'), dpi=200); plt.close()

# Evaluation function
from sklearn.metrics import mean_absolute_error, mean_squared_error
def evaluate(y_true, y_pred):
    y_true = np.array(y_true).flatten()
    y_pred = np.array(y_pred).flatten()
    mae = mean_absolute_error(y_true, y_pred)
    rmse = np.sqrt(mean_squared_error(y_true, y_pred))
    mape = np.mean(np.abs((y_true - y_pred) / np.maximum(np.abs(y_true), 1e-8))) * 100
    return mae, rmse, mape

# ═══════════════════════════════════════════════════════════════════════════════
# MODEL TRAINING
# ═══════════════════════════════════════════════════════════════════════════════

# ── 8. ARIMA ──────────────────────────────────────────────────────────────────
from statsmodels.tsa.arima.model import ARIMA
print('\nFitting ARIMA(2,1,2)...')
arima_model = ARIMA(train_series, order=(2, 1, 2))
arima_fit = arima_model.fit()
arima_pred = arima_fit.forecast(steps=len(test_series))
arima_mae, arima_rmse, arima_mape = evaluate(test_series, arima_pred)
print(f'ARIMA  ->  MAE: {arima_mae:.2f}  |  RMSE: {arima_rmse:.2f}  |  MAPE: {arima_mape:.2f}%')

# ── 9. SARIMA ─────────────────────────────────────────────────────────────────
from statsmodels.tsa.statespace.sarimax import SARIMAX
sarima_train = train_series[-5000:].astype('float32')
print('\nFitting SARIMA(1,1,1)(1,1,1,24)... (this may take a few minutes)')
sarima_model = SARIMAX(sarima_train, order=(1, 1, 1), seasonal_order=(1, 1, 1, 24),
                       enforce_stationarity=False, enforce_invertibility=False)
sarima_fit = sarima_model.fit(disp=False)
sarima_pred = sarima_fit.forecast(steps=len(test_series))
sarima_mae, sarima_rmse, sarima_mape = evaluate(test_series, sarima_pred)
print(f'SARIMA ->  MAE: {sarima_mae:.2f}  |  RMSE: {sarima_rmse:.2f}  |  MAPE: {sarima_mape:.2f}%')

# ── 10. Holt-Winters ─────────────────────────────────────────────────────────
from statsmodels.tsa.holtwinters import ExponentialSmoothing
hw_train = train_series[-5000:]
print('\nFitting Holt-Winters (additive trend + seasonal, period=24)...')
hw_model = ExponentialSmoothing(hw_train, trend='add', seasonal='add', seasonal_periods=24)
hw_fit = hw_model.fit()
hw_pred = hw_fit.forecast(steps=len(test_series))
hw_mae, hw_rmse, hw_mape = evaluate(test_series, hw_pred)
print(f'HW     ->  MAE: {hw_mae:.2f}  |  RMSE: {hw_rmse:.2f}  |  MAPE: {hw_mape:.2f}%')

# ── 11. Prophet ───────────────────────────────────────────────────────────────
from prophet import Prophet
prophet_df = train_series.reset_index()
prophet_df.columns = ['ds', 'y']
print('\nFitting Prophet model...')
prophet_model = Prophet(daily_seasonality=True, weekly_seasonality=True, yearly_seasonality=True)
prophet_model.fit(prophet_df)
future = prophet_model.make_future_dataframe(periods=len(test_series), freq='h')
forecast = prophet_model.predict(future)
prophet_pred = forecast['yhat'][-len(test_series):].values
prophet_mae, prophet_rmse, prophet_mape = evaluate(test_series.values, prophet_pred)
print(f'Prophet -> MAE: {prophet_mae:.2f}  |  RMSE: {prophet_rmse:.2f}  |  MAPE: {prophet_mape:.2f}%')

# ── 12. XGBoost ───────────────────────────────────────────────────────────────
import xgboost as xgb
print('\nPreparing XGBoost features...')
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

print(f'Features: {len(features)}, Train: {len(X_train)}, Test: {len(X_test)}')
xgb_model = xgb.XGBRegressor(n_estimators=500, max_depth=6, learning_rate=0.05,
                              subsample=0.8, colsample_bytree=0.8, random_state=42)
print('Fitting XGBoost...')
xgb_model.fit(X_train, y_train, eval_set=[(X_test, y_test_split)], verbose=False)
xgb_pred = xgb_model.predict(X_test)

xgb_mae, xgb_rmse, xgb_mape = evaluate(y_test_split, xgb_pred)
print(f'XGBoost -> MAE: {xgb_mae:.2f}  |  RMSE: {xgb_rmse:.2f}  |  MAPE: {xgb_mape:.2f}%')

# ── XGBoost: IEEE Plot (user-requested, 4x4) ─────────────────────────────────
import matplotlib.dates as mdates
from matplotlib.gridspec import GridSpec

week = min(168, len(y_test_split))          # one week of hourly data
idx   = y_test_split.index[:week]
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
ax1.set_xticklabels([])                     # hide x-labels on top panel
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
print('Saved: XGBoost_Electricity_Forecast_IEEE.png')

# ── XGBoost: Feature Importance ───────────────────────────────────────────────
importance = xgb_model.feature_importances_
feat_imp = pd.DataFrame({'Feature': features, 'Importance': importance})
feat_imp = feat_imp.sort_values('Importance', ascending=True).tail(15)
plt.figure(figsize=(10, 6))
plt.barh(feat_imp['Feature'], feat_imp['Importance'], color='steelblue')
plt.title('XGBoost - Top 15 Feature Importances', fontsize=14, fontweight='bold')
plt.xlabel('Importance Score')
plt.tight_layout(); plt.savefig(os.path.join(OUT, '10_xgboost_feature_importance.png'), dpi=200); plt.close()

# ── 13. LSTM ──────────────────────────────────────────────────────────────────
from sklearn.preprocessing import MinMaxScaler
from tensorflow.keras.models import Sequential
from tensorflow.keras.layers import LSTM, Dense, Dropout
from tensorflow.keras.callbacks import EarlyStopping

scaler = MinMaxScaler()
scaled = scaler.fit_transform(df['Demand'].values.reshape(-1, 1))

def create_sequences(data, seq_len=24):
    X, y = [], []
    for i in range(len(data) - seq_len):
        X.append(data[i:i+seq_len])
        y.append(data[i+seq_len])
    return np.array(X), np.array(y)

SEQ_LEN = 24
X_lstm, y_lstm = create_sequences(scaled, SEQ_LEN)
split_lstm = int(len(X_lstm) * 0.8)
X_train_lstm = X_lstm[:split_lstm]; X_test_lstm = X_lstm[split_lstm:]
y_train_lstm = y_lstm[:split_lstm]; y_test_lstm = y_lstm[split_lstm:]
print(f'\nLSTM X_train: {X_train_lstm.shape}, X_test: {X_test_lstm.shape}')

model_lstm = Sequential([
    LSTM(64, return_sequences=True, input_shape=(SEQ_LEN, 1)),
    Dropout(0.2),
    LSTM(32),
    Dropout(0.2),
    Dense(1)
])
model_lstm.compile(optimizer='adam', loss='mse')
model_lstm.summary()

early_stop = EarlyStopping(monitor='val_loss', patience=5, restore_best_weights=True)
print('\nTraining LSTM...')
history = model_lstm.fit(X_train_lstm, y_train_lstm, epochs=30, batch_size=64,
                         validation_split=0.1, callbacks=[early_stop], verbose=1)

# LSTM training history
plt.figure(figsize=(10, 4))
plt.plot(history.history['loss'], label='Train Loss', linewidth=2)
plt.plot(history.history['val_loss'], label='Validation Loss', linewidth=2)
plt.title('LSTM Training History', fontsize=14, fontweight='bold')
plt.xlabel('Epoch'); plt.ylabel('Loss (MSE)'); plt.legend(fontsize=11)
plt.tight_layout(); plt.savefig(os.path.join(OUT, '11_lstm_training_history.png'), dpi=200); plt.close()

lstm_pred_scaled = model_lstm.predict(X_test_lstm)
lstm_pred = scaler.inverse_transform(lstm_pred_scaled)
y_test_actual = scaler.inverse_transform(y_test_lstm)
lstm_mae, lstm_rmse, lstm_mape = evaluate(y_test_actual, lstm_pred)
print(f'LSTM   ->  MAE: {lstm_mae:.2f}  |  RMSE: {lstm_rmse:.2f}  |  MAPE: {lstm_mape:.2f}%')

# ═══════════════════════════════════════════════════════════════════════════════
# MODEL COMPARISON
# ═══════════════════════════════════════════════════════════════════════════════
results = pd.DataFrame({
    'Model': ['ARIMA', 'SARIMA', 'Holt-Winters', 'Prophet', 'XGBoost', 'LSTM'],
    'MAE': [arima_mae, sarima_mae, hw_mae, prophet_mae, xgb_mae, lstm_mae],
    'RMSE': [arima_rmse, sarima_rmse, hw_rmse, prophet_rmse, xgb_rmse, lstm_rmse],
    'MAPE (%)': [arima_mape, sarima_mape, hw_mape, prophet_mape, xgb_mape, lstm_mape]
})
results = results.sort_values('RMSE').reset_index(drop=True)
print('\n' + '=' * 60)
print('       MODEL PERFORMANCE COMPARISON')
print('=' * 60)
print(results.to_string(index=False))
results.to_csv(os.path.join(OUT, 'model_results.csv'), index=False)

# Bar charts comparison
fig, axes = plt.subplots(1, 3, figsize=(18, 6))
colors = ['#4C72B0', '#55A868', '#C44E52', '#8172B2', '#CCB974', '#64B5CD']
models = results['Model']
for ax, metric in zip(axes, ['MAE', 'RMSE', 'MAPE (%)']):
    ax.barh(models, results[metric], color=colors)
    ax.set_title(f'{metric} (Lower is Better)', fontsize=12, fontweight='bold')
    ax.set_xlabel(metric)
    for i, v in enumerate(results[metric]):
        ax.text(v + 0.5, i, f'{v:.1f}', va='center', fontsize=9)
plt.suptitle('Model Performance Comparison', fontsize=15, fontweight='bold', y=1.02)
plt.tight_layout(); plt.savefig(os.path.join(OUT, '12_model_comparison.png'), dpi=200, bbox_inches='tight'); plt.close()

# Actual vs Predicted - Statistical Models (1 week)
plot_len = min(168, len(test_series))
test_idx = test_series.index[:plot_len]
plt.figure(figsize=(16, 6))
plt.plot(test_idx, test_series.values[:plot_len], label='Actual', linewidth=2.5, color='black')
plt.plot(test_idx, arima_pred.values[:plot_len], label='ARIMA', alpha=0.8, linewidth=1.5)
plt.plot(test_idx, sarima_pred.values[:plot_len], label='SARIMA', alpha=0.8, linewidth=1.5)
plt.plot(test_idx, hw_pred.values[:plot_len], label='Holt-Winters', alpha=0.8, linewidth=1.5)
plt.plot(test_idx, prophet_pred[:plot_len], label='Prophet', alpha=0.8, linewidth=1.5)
plt.title('Actual vs Predicted - Statistical Models (First Week)', fontsize=14, fontweight='bold')
plt.xlabel('Date'); plt.ylabel('Demand'); plt.legend(fontsize=11)
plt.tight_layout(); plt.savefig(os.path.join(OUT, '13_statistical_models_comparison.png'), dpi=200); plt.close()

# Actual vs Predicted - ML Models (1 week)
plot_len_ml = min(168, len(y_test_split))
fig, axes = plt.subplots(2, 1, figsize=(16, 10))
axes[0].plot(y_test_split.index[:plot_len_ml], y_test_split.values[:plot_len_ml], label='Actual', linewidth=2.5, color='black')
axes[0].plot(y_test_split.index[:plot_len_ml], xgb_pred[:plot_len_ml], label='XGBoost', linewidth=1.5, color='red', alpha=0.8)
axes[0].set_title('XGBoost: Actual vs Predicted', fontsize=13, fontweight='bold')
axes[0].set_ylabel('Demand'); axes[0].legend(fontsize=11)
lstm_plot_len = min(168, len(y_test_actual))
axes[1].plot(range(lstm_plot_len), y_test_actual[:lstm_plot_len], label='Actual', linewidth=2.5, color='black')
axes[1].plot(range(lstm_plot_len), lstm_pred[:lstm_plot_len], label='LSTM', linewidth=1.5, color='purple', alpha=0.8)
axes[1].set_title('LSTM: Actual vs Predicted', fontsize=13, fontweight='bold')
axes[1].set_xlabel('Hours'); axes[1].set_ylabel('Demand'); axes[1].legend(fontsize=11)
plt.tight_layout(); plt.savefig(os.path.join(OUT, '14_ml_models_comparison.png'), dpi=200); plt.close()

# Best model summary
best = results.iloc[0]
print('\n' + '=' * 50)
print(f'  BEST MODEL: {best["Model"]}')
print('=' * 50)
print(f'  MAE:  {best["MAE"]:.2f}')
print(f'  RMSE: {best["RMSE"]:.2f}')
print(f'  MAPE: {best["MAPE (%)"]:.2f}%')
print('=' * 50)

print(f'\nAll outputs saved to: {OUT}')
print('Done!')
