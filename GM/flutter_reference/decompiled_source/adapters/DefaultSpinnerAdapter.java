package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class DefaultSpinnerAdapter extends ArrayAdapter<String> {
    public DefaultSpinnerAdapter(Context context, int textViewResourceId, String[] objects) {
        super(context, textViewResourceId, objects);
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
        String item = getItem(position);
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        if (dropdown) {
            inflate = layoutInflater.inflate(R.layout.spinner_item_dropdown, parent, false);
        } else {
            inflate = layoutInflater.inflate(R.layout.spinner_item, parent, false);
        }
        CustomFontTextView customFontTextView = (CustomFontTextView) inflate.findViewById(R.id.label_text_view);
        customFontTextView.setText(item.toString());
        customFontTextView.setBackgroundColor(0);
        if (dropdown) {
            customFontTextView.setTextColor(-1);
        }
        return inflate;
    }
}
