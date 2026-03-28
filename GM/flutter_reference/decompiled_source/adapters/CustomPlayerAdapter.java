package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;
import java.util.List;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.helpers.ColorHelper;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class CustomPlayerAdapter extends ArrayAdapter {
    private int selectedPos;

    public CustomPlayerAdapter(Context context, int CustomFontTextViewResourceId, List objects) {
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
            convertView = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_custom_player, (ViewGroup) null);
        }
        CustomFontTextView customFontTextView = (CustomFontTextView) convertView.findViewById(R.id.position);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) convertView.findViewById(R.id.name);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) convertView.findViewById(R.id.skill);
        ImageView imageView = (ImageView) convertView.findViewById(R.id.nation);
        CustomFontTextView customFontTextView4 = (CustomFontTextView) convertView.findViewById(R.id.age);
        HashMap hashMap = (HashMap) getItem(position);
        customFontTextView.setText(hashMap.get("position").toString());
        customFontTextView2.setText(hashMap.get(AppMeasurementSdk.ConditionalUserProperty.NAME).toString());
        customFontTextView3.setText(hashMap.get("skill").toString());
        if (!hashMap.get("nation").toString().equals("")) {
            convertView.setBackgroundColor(ColorHelper.getBackgroundColor(hashMap.get("position").toString()));
            imageView.setImageURI(Uri.parse(hashMap.get("nation").toString()));
            customFontTextView4.setText(getContext().getString(R.string.age) + ": " + hashMap.get("age").toString() + ", " + hashMap.get("team").toString());
            customFontTextView3.setTextColor(ColorHelper.getColor(Byte.parseByte(hashMap.get("skill").toString())));
            customFontTextView.setTextColor(ColorHelper.getPositionColor(hashMap.get("position").toString()));
        } else {
            imageView.setImageDrawable(null);
            customFontTextView4.setText("");
        }
        if (this.selectedPos == position) {
            convertView.setBackgroundColor(Color.rgb(255, 127, 0));
        } else if (hashMap.get("nation").toString().equals("")) {
            convertView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        }
        return convertView;
    }
}
