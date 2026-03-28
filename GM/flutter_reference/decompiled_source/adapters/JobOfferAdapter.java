package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.content.res.Resources;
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
public class JobOfferAdapter extends ArrayAdapter {
    Context context;
    private int selectedPos;

    public JobOfferAdapter(Context context, int CustomFontTextViewResourceId, List objects) {
        super(context, CustomFontTextViewResourceId, objects);
        this.selectedPos = -1;
        this.context = context;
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
            convertView = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_job_offer, (ViewGroup) null);
        }
        CustomFontTextView customFontTextView = (CustomFontTextView) convertView.findViewById(R.id.teamName);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) convertView.findViewById(R.id.teamInfo);
        ImageView imageView = (ImageView) convertView.findViewById(R.id.emblem);
        customFontTextView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
        imageView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        HashMap hashMap = (HashMap) getItem(position);
        String obj = hashMap.get("countryCode").toString();
        Context context = this.context;
        customFontTextView.setText(context.getString(context.getResources().getIdentifier(obj.toUpperCase(new Locale("en")), "string", this.context.getPackageName())));
        customFontTextView2.setText(this.context.getString(R.string.worldRanking) + ": " + hashMap.get("countryRank").toString() + ".");
        Resources resources = this.context.getResources();
        StringBuilder sb = new StringBuilder();
        sb.append("pl.mkrstudio.truefootballnm:drawable/");
        sb.append(obj.toLowerCase(new Locale("en")));
        imageView.setImageResource(resources.getIdentifier(sb.toString(), null, null));
        if (this.selectedPos == position) {
            customFontTextView.setBackgroundColor(Color.rgb(255, 127, 0));
            customFontTextView2.setBackgroundColor(Color.rgb(255, 127, 0));
            convertView.setBackgroundColor(Color.rgb(255, 127, 0));
        } else {
            customFontTextView.setBackgroundColor(Color.argb(0, 0, 0, 0));
            customFontTextView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
            convertView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        }
        return convertView;
    }
}
