package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import java.util.Locale;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class CountrySpinnerNewGameAdapter extends ArrayAdapter<String> {
    boolean shortName;
    boolean showFlag;

    public CountrySpinnerNewGameAdapter(Context context, int CustomFontTextViewResourceId, String[] objects, boolean shortName, boolean showFlag) {
        super(context, CustomFontTextViewResourceId, objects);
        this.shortName = false;
        this.showFlag = false;
        this.shortName = shortName;
        this.showFlag = showFlag;
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return getCustomView(position, convertView, parent, true);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        return getCustomView(position, convertView, parent, false);
    }

    public View getCustomView(int position, View convertView, ViewGroup parent, boolean dropdown) {
        View inflate;
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        if (dropdown) {
            inflate = layoutInflater.inflate(R.layout.spinner_country_new_game_dropdown, parent, false);
        } else {
            inflate = layoutInflater.inflate(R.layout.spinner_country_new_game, parent, false);
        }
        String item = getItem(position);
        CustomFontTextView customFontTextView = (CustomFontTextView) inflate.findViewById(R.id.nation);
        if (!this.shortName) {
            customFontTextView.setText(getContext().getString(getContext().getResources().getIdentifier(item.toUpperCase(new Locale("en")), "string", getContext().getPackageName())));
        } else {
            customFontTextView.setText(item.toString());
        }
        if (customFontTextView.getText().length() > 30) {
            customFontTextView.setTextScaleX(0.7f);
        } else if (customFontTextView.getText().length() > 25) {
            customFontTextView.setTextScaleX(0.8f);
        } else if (customFontTextView.getText().length() > 18) {
            customFontTextView.setTextScaleX(0.9f);
        }
        ImageView imageView = (ImageView) inflate.findViewById(R.id.flag);
        if (dropdown || this.showFlag) {
            imageView.setVisibility(0);
            imageView.setImageURI(Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + getContext().getResources().getIdentifier(item.toLowerCase(new Locale("en")), "drawable", getContext().getPackageName())));
        } else {
            imageView.setVisibility(8);
        }
        return inflate;
    }
}
