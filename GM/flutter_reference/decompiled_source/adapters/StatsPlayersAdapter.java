package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.core.view.InputDeviceCompat;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.helpers.ColorHelper;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class StatsPlayersAdapter extends ArrayAdapter {
    private int selectedPos;
    private int sortParameter;

    public StatsPlayersAdapter(Context context, int CustomFontTextViewResourceId, List objects) {
        super(context, CustomFontTextViewResourceId, objects);
        this.selectedPos = -1;
        this.sortParameter = 0;
    }

    public void setSelectedPosition(int pos) {
        this.selectedPos = pos;
        notifyDataSetChanged();
    }

    public int getSelectedPosition() {
        return this.selectedPos;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_stats_player, (ViewGroup) null);
        }
        CustomFontTextView customFontTextView = (CustomFontTextView) convertView.findViewById(R.id.position);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) convertView.findViewById(R.id.name);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) convertView.findViewById(R.id.apps);
        CustomFontTextView customFontTextView4 = (CustomFontTextView) convertView.findViewById(R.id.assists);
        CustomFontTextView customFontTextView5 = (CustomFontTextView) convertView.findViewById(R.id.goals);
        CustomFontTextView customFontTextView6 = (CustomFontTextView) convertView.findViewById(R.id.yellowCards);
        CustomFontTextView customFontTextView7 = (CustomFontTextView) convertView.findViewById(R.id.redCards);
        customFontTextView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView3.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView4.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView5.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView6.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView7.setBackgroundColor(Color.argb(0, 0, 0, 0));
        HashMap hashMap = (HashMap) getItem(position);
        customFontTextView.setBackgroundColor(Color.argb(200, 5, 41, 5));
        customFontTextView.setTextColor(ColorHelper.getPositionColor(hashMap.get("position").toString()));
        customFontTextView.setText(hashMap.get("position").toString());
        customFontTextView2.setText(hashMap.get(AppMeasurementSdk.ConditionalUserProperty.NAME).toString());
        customFontTextView3.setText(hashMap.get("apps").toString());
        customFontTextView4.setText(hashMap.get("assists").toString());
        customFontTextView5.setText(hashMap.get("goals").toString());
        customFontTextView6.setText(hashMap.get("yellowCards").toString());
        customFontTextView7.setText(hashMap.get("redCards").toString());
        customFontTextView6.setTextColor(InputDeviceCompat.SOURCE_ANY);
        customFontTextView7.setTextColor(ColorHelper.getRedColor());
        customFontTextView4.setTextColor(-16711936);
        int i = this.sortParameter;
        if (i == 0) {
            customFontTextView3.setBackgroundColor(Color.argb(200, 5, 41, 5));
        } else if (i == 1) {
            customFontTextView5.setBackgroundColor(Color.argb(200, 5, 41, 5));
        } else if (i == 2) {
            customFontTextView4.setBackgroundColor(Color.argb(200, 5, 41, 5));
        } else if (i == 3) {
            customFontTextView6.setBackgroundColor(Color.argb(200, 5, 41, 5));
        } else if (i == 4) {
            customFontTextView7.setBackgroundColor(Color.argb(200, 5, 41, 5));
        }
        return convertView;
    }

    public void setSortParameter(int sortParameter) {
        this.sortParameter = sortParameter;
    }

    public void sortStats() {
        sort(new Comparator() { // from class: pl.mkrstudio.truefootballnm.adapters.StatsPlayersAdapter.1
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                HashMap hashMap = (HashMap) o1;
                HashMap hashMap2 = (HashMap) o2;
                Position valueOf = Position.valueOf(hashMap.get("position").toString());
                Position valueOf2 = Position.valueOf(hashMap2.get("position").toString());
                if (StatsPlayersAdapter.this.sortParameter != 0) {
                    if (StatsPlayersAdapter.this.sortParameter != 1) {
                        if (StatsPlayersAdapter.this.sortParameter != 2) {
                            if (StatsPlayersAdapter.this.sortParameter != 3) {
                                if (StatsPlayersAdapter.this.sortParameter == 4) {
                                    int parseInt = Integer.parseInt(hashMap.get("redCards").toString());
                                    int parseInt2 = Integer.parseInt(hashMap2.get("redCards").toString());
                                    if (parseInt < parseInt2) {
                                        return 1;
                                    }
                                    if (parseInt > parseInt2 || valueOf.ordinal() < valueOf2.ordinal()) {
                                        return -1;
                                    }
                                    if (valueOf.ordinal() > valueOf2.ordinal()) {
                                        return 1;
                                    }
                                }
                                return 0;
                            }
                            int parseInt3 = Integer.parseInt(hashMap.get("yellowCards").toString());
                            int parseInt4 = Integer.parseInt(hashMap2.get("yellowCards").toString());
                            if (parseInt3 < parseInt4) {
                                return 1;
                            }
                            if (parseInt3 <= parseInt4 && valueOf.ordinal() >= valueOf2.ordinal()) {
                                return valueOf.ordinal() > valueOf2.ordinal() ? 1 : 0;
                            }
                            return -1;
                        }
                        int parseInt5 = Integer.parseInt(hashMap.get("assists").toString());
                        int parseInt6 = Integer.parseInt(hashMap2.get("assists").toString());
                        if (parseInt5 < parseInt6) {
                            return 1;
                        }
                        if (parseInt5 <= parseInt6 && valueOf.ordinal() >= valueOf2.ordinal()) {
                            return valueOf.ordinal() > valueOf2.ordinal() ? 1 : 0;
                        }
                        return -1;
                    }
                    int parseInt7 = Integer.parseInt(hashMap.get("goals").toString());
                    int parseInt8 = Integer.parseInt(hashMap2.get("goals").toString());
                    if (parseInt7 < parseInt8) {
                        return 1;
                    }
                    if (parseInt7 <= parseInt8 && valueOf.ordinal() >= valueOf2.ordinal()) {
                        return valueOf.ordinal() > valueOf2.ordinal() ? 1 : 0;
                    }
                    return -1;
                }
                int parseInt9 = Integer.parseInt(hashMap.get("apps").toString());
                int parseInt10 = Integer.parseInt(hashMap2.get("apps").toString());
                if (parseInt9 < parseInt10) {
                    return 1;
                }
                if (parseInt9 <= parseInt10 && valueOf.ordinal() >= valueOf2.ordinal()) {
                    return valueOf.ordinal() > valueOf2.ordinal() ? 1 : 0;
                }
                return -1;
            }
        });
        notifyDataSetChanged();
    }

    public void change() {
        int i = this.sortParameter + 1;
        this.sortParameter = i;
        if (i == 5) {
            this.sortParameter = 0;
        }
        sortStats();
    }
}
