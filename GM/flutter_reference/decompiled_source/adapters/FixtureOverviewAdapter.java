package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import java.util.HashMap;
import java.util.List;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.helpers.ColorHelper;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class FixtureOverviewAdapter extends ArrayAdapter {
    Context context;

    public FixtureOverviewAdapter(Context context, int CustomFontTextViewResourceId, List objects) {
        super(context, CustomFontTextViewResourceId, objects);
        this.context = context;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_fixture_overview, (ViewGroup) null);
        }
        CustomFontTextView customFontTextView = (CustomFontTextView) convertView.findViewById(R.id.date);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) convertView.findViewById(R.id.competition);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) convertView.findViewById(R.id.result);
        ImageView imageView = (ImageView) convertView.findViewById(R.id.homeFlag);
        ImageView imageView2 = (ImageView) convertView.findViewById(R.id.awayFlag);
        customFontTextView3.setBackgroundColor(Color.argb(0, 0, 0, 0));
        imageView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        imageView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
        HashMap hashMap = (HashMap) getItem(position);
        imageView.setImageURI(Uri.parse(hashMap.get("homeFlag").toString()));
        imageView2.setImageURI(Uri.parse(hashMap.get("awayFlag").toString()));
        customFontTextView3.setText(hashMap.get("result").toString());
        customFontTextView.setText(hashMap.get("date").toString());
        customFontTextView2.setText(hashMap.get("competition").toString());
        if (hashMap.get("color").equals("green")) {
            customFontTextView3.setTextColor(-16711936);
        } else if (hashMap.get("color").equals("red")) {
            customFontTextView3.setTextColor(ColorHelper.getRedColor());
        } else {
            customFontTextView3.setTextColor(-1);
        }
        return convertView;
    }
}
