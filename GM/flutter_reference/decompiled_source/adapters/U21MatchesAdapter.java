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
public class U21MatchesAdapter extends ArrayAdapter {
    private int selectedPos;

    public U21MatchesAdapter(Context context, int CustomFontTextViewResourceId, List objects) {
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
            convertView = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_u21_match, (ViewGroup) null);
        }
        CustomFontTextView customFontTextView = (CustomFontTextView) convertView.findViewById(R.id.homeName);
        ImageView imageView = (ImageView) convertView.findViewById(R.id.homeFlag);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) convertView.findViewById(R.id.awayName);
        ImageView imageView2 = (ImageView) convertView.findViewById(R.id.awayFlag);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) convertView.findViewById(R.id.result);
        CustomFontTextView customFontTextView4 = (CustomFontTextView) convertView.findViewById(R.id.date);
        CustomFontTextView customFontTextView5 = (CustomFontTextView) convertView.findViewById(R.id.scorers_text_view);
        CustomFontTextView customFontTextView6 = (CustomFontTextView) convertView.findViewById(R.id.starting_lineup_text_view);
        customFontTextView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        imageView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
        imageView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView3.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView4.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView5.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView6.setBackgroundColor(Color.argb(0, 0, 0, 0));
        HashMap hashMap = (HashMap) getItem((getCount() - 1) - position);
        if (!hashMap.get("homeFlag").toString().equals("")) {
            imageView.setImageURI(Uri.parse(hashMap.get("homeFlag").toString()));
        } else {
            imageView.setImageDrawable(null);
        }
        if (!hashMap.get("awayFlag").toString().equals("")) {
            imageView2.setImageURI(Uri.parse(hashMap.get("awayFlag").toString()));
        } else {
            imageView2.setImageDrawable(null);
        }
        customFontTextView.setText(hashMap.get("homeName").toString());
        customFontTextView2.setText(hashMap.get("awayName").toString());
        customFontTextView4.setText(hashMap.get("date").toString());
        customFontTextView3.setText(hashMap.get("result").toString());
        customFontTextView5.setText(hashMap.get("scorers").toString());
        customFontTextView6.setText(hashMap.get("startingLineup").toString());
        if (hashMap.get("win").toString().equals("yes")) {
            customFontTextView3.setTextColor(-16711936);
        } else if (hashMap.get("loss").toString().equals("yes")) {
            customFontTextView3.setTextColor(ColorHelper.getRedColor());
        } else {
            customFontTextView3.setTextColor(-1);
        }
        if (hashMap.get("scorers").toString().equals("")) {
            convertView.findViewById(R.id.scorers_layout).setVisibility(8);
        } else {
            convertView.findViewById(R.id.scorers_layout).setVisibility(0);
        }
        return convertView;
    }
}
