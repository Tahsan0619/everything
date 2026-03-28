package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import androidx.core.view.InputDeviceCompat;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;
import java.util.List;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class LeaderboardAdapter extends ArrayAdapter {
    Context context;
    int userPlace;

    public LeaderboardAdapter(Context context, int CustomFontTextViewResourceId, List objects, int userPlace) {
        super(context, CustomFontTextViewResourceId, objects);
        this.userPlace = -1;
        this.context = context;
        this.userPlace = userPlace;
    }

    public void setUserPlace(int userPlace) {
        this.userPlace = userPlace;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_leaderboard, (ViewGroup) null);
        }
        CustomFontTextView customFontTextView = (CustomFontTextView) convertView.findViewById(R.id.place);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) convertView.findViewById(R.id.name);
        ImageView imageView = (ImageView) convertView.findViewById(R.id.nation);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) convertView.findViewById(R.id.points);
        customFontTextView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        imageView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView3.setBackgroundColor(Color.argb(0, 0, 0, 0));
        customFontTextView2.setBackgroundColor(Color.argb(0, 0, 0, 0));
        HashMap hashMap = (HashMap) getItem(position);
        if (hashMap.get("user").toString().equals("true")) {
            customFontTextView.setTextColor(InputDeviceCompat.SOURCE_ANY);
            customFontTextView3.setTextColor(InputDeviceCompat.SOURCE_ANY);
            customFontTextView2.setTextColor(InputDeviceCompat.SOURCE_ANY);
        } else {
            customFontTextView.setTextColor(-1);
            customFontTextView3.setTextColor(-1);
            customFontTextView2.setTextColor(-1);
        }
        customFontTextView.setText(hashMap.get("place").toString() + ".");
        customFontTextView2.setText(hashMap.get(AppMeasurementSdk.ConditionalUserProperty.NAME).toString());
        customFontTextView3.setText(hashMap.get("points").toString());
        imageView.setImageURI(Uri.parse(hashMap.get("imageUri").toString()));
        return convertView;
    }
}
