package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.core.view.InputDeviceCompat;
import java.util.HashMap;
import java.util.List;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.helpers.ColorHelper;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class MatchReportAdapter extends ArrayAdapter {
    private int selectedPos;

    public MatchReportAdapter(Context context, int CustomFontTextViewResourceId, List objects) {
        super(context, CustomFontTextViewResourceId, objects);
        this.selectedPos = -1;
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
            convertView = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_raport, (ViewGroup) null);
        }
        CustomFontTextView customFontTextView = (CustomFontTextView) convertView.findViewById(R.id.left);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) convertView.findViewById(R.id.center);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) convertView.findViewById(R.id.right);
        customFontTextView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView3.setBackgroundColor(Color.argb(0, 0, 0, 0));
        HashMap hashMap = (HashMap) getItem(position);
        customFontTextView.setText(hashMap.get("left").toString());
        customFontTextView3.setText(hashMap.get("right").toString());
        customFontTextView2.setText(hashMap.get("center").toString());
        if (hashMap.get("center").equals("yellow")) {
            customFontTextView.setTextColor(InputDeviceCompat.SOURCE_ANY);
            customFontTextView3.setTextColor(InputDeviceCompat.SOURCE_ANY);
            customFontTextView2.setText("");
        } else if (hashMap.get("center").equals("red")) {
            customFontTextView.setTextColor(ColorHelper.getRedColor());
            customFontTextView3.setTextColor(ColorHelper.getRedColor());
            customFontTextView2.setText("");
        } else {
            customFontTextView.setTextColor(-1);
            customFontTextView3.setTextColor(-1);
        }
        return convertView;
    }
}
