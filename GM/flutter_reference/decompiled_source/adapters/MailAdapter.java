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
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class MailAdapter extends ArrayAdapter {
    private int selectedPos;

    public MailAdapter(Context context, int CustomFontTextViewResourceId, List objects) {
        super(context, CustomFontTextViewResourceId, objects);
        this.selectedPos = -1;
    }

    public void setRead(int pos) {
        ((HashMap) getItem(pos)).put("read", "true");
        notifyDataSetChanged();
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
            convertView = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_mail, (ViewGroup) null);
        }
        CustomFontTextView customFontTextView = (CustomFontTextView) convertView.findViewById(R.id.title);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) convertView.findViewById(R.id.date);
        ImageView imageView = (ImageView) convertView.findViewById(R.id.icon);
        customFontTextView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
        HashMap hashMap = (HashMap) getItem(position);
        if (this.selectedPos == position) {
            convertView.setBackgroundColor(Color.rgb(255, 127, 0));
            customFontTextView.setTextColor(-1);
            customFontTextView2.setTextColor(-1);
        } else {
            convertView.setBackgroundColor(Color.argb(0, 52, 79, 12));
            customFontTextView.setTextColor(-1);
            customFontTextView2.setTextColor(-1);
        }
        customFontTextView.setText(hashMap.get("title").toString());
        customFontTextView2.setText(hashMap.get("date").toString());
        if (hashMap.get("read").toString().equals("false")) {
            customFontTextView.setTypeface(customFontTextView.getTypeface(), 1);
            customFontTextView2.setTypeface(customFontTextView2.getTypeface(), 1);
            customFontTextView.setTextColor(-1);
            customFontTextView2.setTextColor(-1);
            if (hashMap.get("press").toString().equals("false")) {
                imageView.setBackgroundResource(R.drawable.message_closed);
            }
        } else {
            customFontTextView.setTypeface(customFontTextView.getTypeface(), 1);
            customFontTextView2.setTypeface(customFontTextView2.getTypeface(), 1);
            customFontTextView.setTextColor(Color.rgb(125, 125, 125));
            customFontTextView2.setTextColor(Color.rgb(125, 125, 125));
            if (hashMap.get("press").toString().equals("false")) {
                imageView.setBackgroundResource(R.drawable.message_open);
            }
        }
        if (hashMap.get("press").toString().equals("true")) {
            imageView.setBackgroundResource(R.drawable.press_article);
        }
        return convertView;
    }
}
