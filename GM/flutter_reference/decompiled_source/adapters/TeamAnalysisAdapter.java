package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import com.shaded.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class TeamAnalysisAdapter extends ArrayAdapter {
    Context context;
    private int selectedPos;

    public TeamAnalysisAdapter(Context context, int CustomFontTextViewResourceId, List objects) {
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
        View inflate = convertView == null ? ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_analysis, (ViewGroup) null) : convertView;
        CustomFontTextView customFontTextView = (CustomFontTextView) inflate.findViewById(R.id.teamName);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) inflate.findViewById(R.id.daysLeftToResults);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) inflate.findViewById(R.id.resultsAvailable);
        CustomFontTextView customFontTextView4 = (CustomFontTextView) inflate.findViewById(R.id.daysLeftToExpire);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.flag);
        customFontTextView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView3.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView4.setBackgroundColor(Color.argb(0, 0, 0, 0));
        imageView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        HashMap hashMap = (HashMap) getItem(position);
        String obj = hashMap.get("countryCode").toString();
        Context context = this.context;
        customFontTextView.setText(context.getString(context.getResources().getIdentifier(obj.toUpperCase(new Locale("en")), "string", this.context.getPackageName())));
        if (Integer.parseInt(hashMap.get("daysLeftToResults").toString()) > 0) {
            customFontTextView2.setVisibility(0);
            customFontTextView3.setVisibility(8);
            customFontTextView4.setVisibility(8);
            customFontTextView2.setText(this.context.getString(R.string.days_left_to_results) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + hashMap.get("daysLeftToResults").toString());
        } else {
            customFontTextView2.setVisibility(8);
            customFontTextView3.setVisibility(0);
            customFontTextView4.setVisibility(0);
            customFontTextView4.setText("(" + this.context.getString(R.string.days_to_expire) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + hashMap.get("daysLeftToExpire").toString() + ")");
        }
        imageView.setImageResource(this.context.getResources().getIdentifier("pl.mkrstudio.truefootballnm:drawable/" + obj.toLowerCase(new Locale("en")), null, null));
        if (this.selectedPos == position) {
            customFontTextView.setBackgroundColor(Color.rgb(255, 127, 0));
            customFontTextView2.setBackgroundColor(Color.rgb(255, 127, 0));
            customFontTextView4.setBackgroundColor(Color.rgb(255, 127, 0));
            customFontTextView3.setBackgroundColor(Color.rgb(255, 127, 0));
            inflate.setBackgroundColor(Color.rgb(255, 127, 0));
        } else {
            customFontTextView.setBackgroundColor(Color.argb(0, 0, 0, 0));
            customFontTextView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
            customFontTextView4.setBackgroundColor(Color.argb(0, 0, 0, 0));
            customFontTextView3.setBackgroundColor(Color.argb(0, 0, 0, 0));
            inflate.setBackgroundColor(Color.argb(0, 0, 0, 0));
        }
        return inflate;
    }
}
