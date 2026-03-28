package pl.mkrstudio.truefootballnm.adapters;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.U21Activity;
import pl.mkrstudio.truefootballnm.helpers.ColorHelper;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class U21Adapter extends ArrayAdapter {
    Context context;
    int showedParameter;

    public U21Adapter(Context context, int CustomFontTextViewResourceId, List objects, int showedParameter) {
        super(context, CustomFontTextViewResourceId, objects);
        this.context = context;
        this.showedParameter = showedParameter;
    }

    public void setSelection(int pos, String selection, String skill) {
        HashMap hashMap = (HashMap) getItem(pos);
        hashMap.put("selection", selection);
        if (!skill.equals("")) {
            hashMap.put("skill", skill);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View inflate = convertView == null ? ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_u21, (ViewGroup) null) : convertView;
        CustomFontTextView customFontTextView = (CustomFontTextView) inflate.findViewById(R.id.position);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) inflate.findViewById(R.id.name);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) inflate.findViewById(R.id.skill);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.shape);
        CustomFontTextView customFontTextView4 = (CustomFontTextView) inflate.findViewById(R.id.clubStatus);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.shapeLL);
        CustomFontTextView customFontTextView5 = (CustomFontTextView) inflate.findViewById(R.id.otherPositions);
        CustomFontTextView customFontTextView6 = (CustomFontTextView) inflate.findViewById(R.id.value);
        CustomFontTextView customFontTextView7 = (CustomFontTextView) inflate.findViewById(R.id.condition);
        CustomFontTextView customFontTextView8 = (CustomFontTextView) inflate.findViewById(R.id.morale);
        CustomFontTextView customFontTextView9 = (CustomFontTextView) inflate.findViewById(R.id.info);
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.nation);
        ArrayList<View> arrayList = new ArrayList();
        arrayList.add(customFontTextView3);
        arrayList.add(linearLayout);
        arrayList.add(customFontTextView5);
        arrayList.add(customFontTextView4);
        arrayList.add(customFontTextView6);
        arrayList.add(customFontTextView7);
        arrayList.add(customFontTextView8);
        final HashMap hashMap = (HashMap) getItem(position);
        customFontTextView.setText(hashMap.get("position").toString());
        customFontTextView2.setText(hashMap.get(AppMeasurementSdk.ConditionalUserProperty.NAME).toString());
        customFontTextView3.setText(hashMap.get("skill").toString());
        if (!hashMap.get("nation").toString().equals("")) {
            inflate.setBackgroundColor(ColorHelper.getBackgroundColor(hashMap.get("position").toString()));
            imageView2.setImageURI(Uri.parse(hashMap.get("nation").toString()));
            customFontTextView9.setText(hashMap.get("age").toString() + ", " + hashMap.get("team").toString() + ", " + hashMap.get("capsGoals").toString());
            customFontTextView3.setTextColor(ColorHelper.getColor(Byte.parseByte(hashMap.get("skill").toString())));
            customFontTextView.setTextColor(ColorHelper.getPositionColor(hashMap.get("position").toString()));
        } else {
            imageView2.setImageDrawable(null);
            customFontTextView9.setText("");
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.adapters.U21Adapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                ((U21Activity) U21Adapter.this.context).showPlayerInfo(Integer.parseInt(hashMap.get("nr").toString()));
            }
        };
        ((ViewFlipper) inflate.findViewById(R.id.vf)).setDisplayedChild(this.showedParameter);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setBackgroundColor(Color.argb(0, 0, 0, 0));
        }
        imageView.setImageURI(Uri.parse(hashMap.get("shape").toString()));
        if (hashMap.get("clubStatus").toString().equals("-1")) {
            customFontTextView4.setText("-");
        } else {
            customFontTextView4.setText(hashMap.get("clubStatus").toString() + "/6");
        }
        customFontTextView5.setText(hashMap.get("otherPositions").toString());
        customFontTextView6.setText(hashMap.get(AppMeasurementSdk.ConditionalUserProperty.VALUE).toString());
        customFontTextView7.setText(hashMap.get("condition").toString() + "%");
        customFontTextView8.setText(hashMap.get("morale").toString());
        customFontTextView7.setTextColor(ColorHelper.getConditionColor(Byte.parseByte(hashMap.get("condition").toString())));
        customFontTextView8.setTextColor(ColorHelper.getColor(Byte.parseByte(hashMap.get("morale").toString())));
        customFontTextView9.setOnClickListener(onClickListener);
        customFontTextView2.setOnClickListener(onClickListener);
        for (View view : arrayList) {
            if (this.showedParameter == arrayList.indexOf(view)) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
        if (hashMap.get("pausing").equals("true")) {
            customFontTextView2.setTextColor(ColorHelper.getRedColor());
        } else if (hashMap.get("edited") != null) {
            if (hashMap.get("edited").toString().equals("true")) {
                customFontTextView2.setTextColor(ColorHelper.getEditedPlayerColor());
            } else {
                customFontTextView2.setTextColor(-1);
            }
        } else {
            customFontTextView2.setTextColor(-1);
        }
        return inflate;
    }

    public int showNextParameter() {
        int i = this.showedParameter + 1;
        this.showedParameter = i;
        if (i > 6) {
            this.showedParameter = 0;
        }
        return this.showedParameter;
    }
}
