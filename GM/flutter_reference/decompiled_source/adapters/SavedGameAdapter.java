package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class SavedGameAdapter extends ArrayAdapter {
    private int selectedPos;

    public SavedGameAdapter(Context context, int CustomFontTextViewResourceId, List objects) {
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
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_saved_game, (ViewGroup) null);
        CustomFontTextView customFontTextView = (CustomFontTextView) inflate.findViewById(R.id.team);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) inflate.findViewById(R.id.date);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.emblem);
        inflate.setBackgroundColor(Color.argb(0, 0, 0, 0));
        HashMap hashMap = (HashMap) getItem(position);
        if (hashMap.get("team") != null) {
            if (hashMap.get("team").equals(getContext().getString(R.string.newSave))) {
                customFontTextView.setText(getContext().getString(R.string.newSave));
            } else {
                customFontTextView.setText(getContext().getString(getContext().getResources().getIdentifier(hashMap.get("team").toString(), "string", getContext().getPackageName())));
                imageView.setImageResource(getContext().getResources().getIdentifier(hashMap.get("team").toString().toLowerCase(new Locale("en")) + "_big", "drawable", getContext().getPackageName()));
            }
        }
        if (hashMap.get("date") != null) {
            customFontTextView2.setText(hashMap.get("date").toString());
            if (hashMap.get("date").toString().equals("")) {
                customFontTextView2.setTextColor(Color.rgb(200, 200, 200));
                customFontTextView.setTextColor(Color.rgb(200, 200, 200));
            }
        }
        if (this.selectedPos == position) {
            inflate.setBackgroundColor(Color.rgb(255, 127, 0));
        } else {
            inflate.setBackgroundColor(0);
        }
        return inflate;
    }
}
