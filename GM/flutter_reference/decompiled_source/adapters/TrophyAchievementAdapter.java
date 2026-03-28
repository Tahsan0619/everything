package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.shaded.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.HashMap;
import java.util.List;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class TrophyAchievementAdapter extends ArrayAdapter {
    public TrophyAchievementAdapter(Context context, int CustomFontTextViewResourceId, List objects) {
        super(context, CustomFontTextViewResourceId, objects);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_trophy_achievement, (ViewGroup) null);
        }
        CustomFontTextView customFontTextView = (CustomFontTextView) convertView.findViewById(R.id.date);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) convertView.findViewById(R.id.id);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) convertView.findViewById(R.id.name);
        CustomFontTextView customFontTextView4 = (CustomFontTextView) convertView.findViewById(R.id.points);
        customFontTextView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView3.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView4.setBackgroundColor(Color.argb(0, 0, 0, 0));
        HashMap hashMap = (HashMap) getItem(position);
        customFontTextView.setText(hashMap.get("date").toString());
        customFontTextView2.setText(hashMap.get("id").toString());
        customFontTextView3.setText(hashMap.get(AppMeasurementSdk.ConditionalUserProperty.NAME).toString());
        customFontTextView4.setText("(" + hashMap.get("points").toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getContext().getString(R.string.points) + ")");
        return convertView;
    }
}
