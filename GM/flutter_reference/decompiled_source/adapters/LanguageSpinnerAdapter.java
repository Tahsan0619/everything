package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import pl.mkrstudio.truefootballnm.R;

/* loaded from: classes2.dex */
public class LanguageSpinnerAdapter extends ArrayAdapter<String> {
    String[] flags;

    public LanguageSpinnerAdapter(Context context, int CustomFontTextViewResourceId, String[] objects, String[] flags) {
        super(context, CustomFontTextViewResourceId, objects);
        this.flags = flags;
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
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.spinner_language_row, parent, false);
        ((ImageView) inflate.findViewById(R.id.flag)).setImageURI(Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + getContext().getResources().getIdentifier(this.flags[position], "drawable", getContext().getPackageName())));
        return inflate;
    }
}
