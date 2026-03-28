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
import org.shaded.apache.http.HttpStatus;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class TableAdapter extends ArrayAdapter {
    private int selectedPos;

    public TableAdapter(Context context, int CustomFontTextViewResourceId, List objects) {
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
        View inflate = convertView == null ? ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_table, (ViewGroup) null) : convertView;
        CustomFontTextView customFontTextView = (CustomFontTextView) inflate.findViewById(R.id.place);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) inflate.findViewById(R.id.team);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) inflate.findViewById(R.id.matches);
        CustomFontTextView customFontTextView4 = (CustomFontTextView) inflate.findViewById(R.id.wins);
        CustomFontTextView customFontTextView5 = (CustomFontTextView) inflate.findViewById(R.id.draws);
        CustomFontTextView customFontTextView6 = (CustomFontTextView) inflate.findViewById(R.id.losses);
        CustomFontTextView customFontTextView7 = (CustomFontTextView) inflate.findViewById(R.id.goals);
        CustomFontTextView customFontTextView8 = (CustomFontTextView) inflate.findViewById(R.id.points);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.flag);
        customFontTextView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView3.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView4.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView5.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView6.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView7.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView8.setBackgroundColor(Color.argb(0, 0, 0, 0));
        imageView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        HashMap hashMap = (HashMap) getItem(position);
        if (!hashMap.get("flag").toString().equals("")) {
            imageView.setImageURI(Uri.parse(hashMap.get("flag").toString()));
        } else {
            imageView.setImageDrawable(null);
        }
        customFontTextView.setText(hashMap.get("place").toString());
        customFontTextView2.setText(hashMap.get("team").toString());
        if (customFontTextView2.getText().length() > 26) {
            customFontTextView2.setTextScaleX(0.6f);
        } else if (customFontTextView2.getText().length() > 22) {
            customFontTextView2.setTextScaleX(0.7f);
        } else if (customFontTextView2.getText().length() > 18) {
            customFontTextView2.setTextScaleX(0.8f);
        }
        customFontTextView3.setText(hashMap.get("matches").toString());
        customFontTextView4.setText(hashMap.get("wins").toString());
        customFontTextView5.setText(hashMap.get("draws").toString());
        customFontTextView6.setText(hashMap.get("losses").toString());
        customFontTextView7.setText(hashMap.get("goals").toString());
        customFontTextView8.setText(hashMap.get("points").toString());
        if (hashMap.get("player").equals("true")) {
            customFontTextView.setTextColor(-16711936);
            customFontTextView2.setTextColor(-16711936);
            customFontTextView3.setTextColor(-16711936);
            customFontTextView4.setTextColor(-16711936);
            customFontTextView5.setTextColor(-16711936);
            customFontTextView6.setTextColor(-16711936);
            customFontTextView7.setTextColor(-16711936);
            customFontTextView8.setTextColor(-16711936);
        } else {
            customFontTextView.setTextColor(-1);
            customFontTextView2.setTextColor(-1);
            customFontTextView3.setTextColor(-1);
            customFontTextView4.setTextColor(-1);
            customFontTextView5.setTextColor(-1);
            customFontTextView6.setTextColor(-1);
            customFontTextView7.setTextColor(-1);
            customFontTextView8.setTextColor(-1);
        }
        if (hashMap.get("color").equals("green")) {
            inflate.setBackgroundColor(Color.rgb(0, 139, 0));
        } else if (hashMap.get("color").equals("blue")) {
            inflate.setBackgroundColor(Color.rgb(16, 78, 139));
        } else if (hashMap.get("color").equals("red")) {
            inflate.setBackgroundColor(Color.rgb(HttpStatus.SC_RESET_CONTENT, 51, 51));
        } else if (hashMap.get("color").equals("orange")) {
            inflate.setBackgroundColor(Color.rgb(255, 165, 0));
        } else {
            inflate.setBackgroundColor(Color.argb(0, 52, 79, 12));
        }
        return inflate;
    }
}
