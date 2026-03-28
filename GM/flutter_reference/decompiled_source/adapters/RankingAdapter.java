package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import androidx.core.internal.view.SupportMenu;
import java.util.HashMap;
import java.util.List;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class RankingAdapter extends ArrayAdapter {
    private int selectedPos;

    public RankingAdapter(Context context, int CustomFontTextViewResourceId, List objects) {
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
            convertView = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_ranking, (ViewGroup) null);
        }
        CustomFontTextView customFontTextView = (CustomFontTextView) convertView.findViewById(R.id.place);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) convertView.findViewById(R.id.team);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) convertView.findViewById(R.id.score);
        CustomFontTextView customFontTextView4 = (CustomFontTextView) convertView.findViewById(R.id.scoreChange);
        CustomFontTextView customFontTextView5 = (CustomFontTextView) convertView.findViewById(R.id.placeChange);
        ImageView imageView = (ImageView) convertView.findViewById(R.id.flag);
        customFontTextView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView5.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView4.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView3.setBackgroundColor(Color.argb(0, 0, 0, 0));
        imageView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        HashMap hashMap = (HashMap) getItem(position);
        if (!hashMap.get("flag").toString().equals("")) {
            imageView.setImageURI(Uri.parse(hashMap.get("flag").toString()));
        } else {
            imageView.setImageDrawable(null);
        }
        customFontTextView.setText(hashMap.get("place").toString());
        customFontTextView2.setText(hashMap.get("team").toString());
        customFontTextView3.setText(hashMap.get("score").toString());
        if (hashMap.get("scoreChange") != null) {
            if (Integer.parseInt(hashMap.get("scoreChange").toString()) > 0) {
                customFontTextView4.setTextColor(-16711936);
                customFontTextView4.setText("+" + hashMap.get("scoreChange").toString());
            } else {
                customFontTextView4.setTextColor(SupportMenu.CATEGORY_MASK);
                customFontTextView4.setText(hashMap.get("scoreChange").toString());
            }
        } else {
            customFontTextView4.setText("");
        }
        if (hashMap.get("placeChange") != null) {
            if (Integer.parseInt(hashMap.get("placeChange").toString()) > 0) {
                customFontTextView5.setTextColor(-16711936);
                customFontTextView5.setText("+" + hashMap.get("placeChange").toString());
            } else {
                customFontTextView5.setTextColor(SupportMenu.CATEGORY_MASK);
                customFontTextView5.setText(hashMap.get("placeChange").toString());
            }
        } else {
            customFontTextView5.setText("");
        }
        if (hashMap.get("player").equals("true")) {
            customFontTextView.setTextColor(-16711936);
            customFontTextView2.setTextColor(-16711936);
            customFontTextView3.setTextColor(-16711936);
        } else {
            customFontTextView.setTextColor(-1);
            customFontTextView2.setTextColor(-1);
            customFontTextView3.setTextColor(-1);
        }
        return convertView;
    }
}
