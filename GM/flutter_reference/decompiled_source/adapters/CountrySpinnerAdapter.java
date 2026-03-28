package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import java.util.Locale;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class CountrySpinnerAdapter extends ArrayAdapter<String> {
    boolean shortName;

    public CountrySpinnerAdapter(Context context, int CustomFontTextViewResourceId, String[] objects, boolean shortName) {
        super(context, CustomFontTextViewResourceId, objects);
        this.shortName = false;
        this.shortName = shortName;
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
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.spinner_country_row, parent, false);
        String item = getItem(position);
        CustomFontTextView customFontTextView = (CustomFontTextView) inflate.findViewById(R.id.nation);
        if (!this.shortName) {
            customFontTextView.setText(getContext().getString(getContext().getResources().getIdentifier(item.toUpperCase(new Locale("en")), "string", getContext().getPackageName())));
        } else {
            customFontTextView.setText(item.toString());
        }
        if (dropdown) {
            customFontTextView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        }
        if (customFontTextView.getText().length() > 30) {
            customFontTextView.setTextScaleX(0.6f);
        } else if (customFontTextView.getText().length() > 25) {
            customFontTextView.setTextScaleX(0.7f);
        } else if (customFontTextView.getText().length() > 18) {
            customFontTextView.setTextScaleX(0.8f);
        }
        ((ImageView) inflate.findViewById(R.id.flag)).setImageURI(Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + getContext().getResources().getIdentifier(item.toLowerCase(new Locale("en")), "drawable", getContext().getPackageName())));
        return inflate;
    }
}
