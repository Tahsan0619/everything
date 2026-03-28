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
import java.util.List;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.SquadActivity;
import pl.mkrstudio.truefootballnm.helpers.ColorHelper;
import pl.mkrstudio.truefootballnm.interfaces.ShowPlayerContext;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class SquadAdapter extends ArrayAdapter {
    Context context;
    ShowPlayerContext showPlayerContext;
    int showedParameter;

    public SquadAdapter(Context context, int CustomFontTextViewResourceId, List objects, int showedParameter, ShowPlayerContext showPlayerContext) {
        super(context, CustomFontTextViewResourceId, objects);
        this.context = context;
        this.showPlayerContext = showPlayerContext;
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
        ImageView imageView;
        CustomFontTextView customFontTextView;
        View inflate = convertView == null ? ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.list_item_squad, (ViewGroup) null) : convertView;
        CustomFontTextView customFontTextView2 = (CustomFontTextView) inflate.findViewById(R.id.position);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) inflate.findViewById(R.id.name);
        CustomFontTextView customFontTextView4 = (CustomFontTextView) inflate.findViewById(R.id.skill);
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.shape);
        CustomFontTextView customFontTextView5 = (CustomFontTextView) inflate.findViewById(R.id.clubStatus);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.shapeLL);
        CustomFontTextView customFontTextView6 = (CustomFontTextView) inflate.findViewById(R.id.otherPositions);
        CustomFontTextView customFontTextView7 = (CustomFontTextView) inflate.findViewById(R.id.value);
        CustomFontTextView customFontTextView8 = (CustomFontTextView) inflate.findViewById(R.id.condition);
        CustomFontTextView customFontTextView9 = (CustomFontTextView) inflate.findViewById(R.id.info);
        CustomFontTextView customFontTextView10 = (CustomFontTextView) inflate.findViewById(R.id.morale);
        CustomFontTextView customFontTextView11 = (CustomFontTextView) inflate.findViewById(R.id.selection);
        ImageView imageView3 = (ImageView) inflate.findViewById(R.id.nation);
        ArrayList<View> arrayList = new ArrayList();
        arrayList.add(customFontTextView4);
        arrayList.add(linearLayout);
        arrayList.add(customFontTextView6);
        arrayList.add(customFontTextView5);
        arrayList.add(customFontTextView7);
        arrayList.add(customFontTextView8);
        arrayList.add(customFontTextView10);
        final HashMap hashMap = (HashMap) getItem(position);
        customFontTextView2.setText(hashMap.get("position").toString());
        customFontTextView3.setText(hashMap.get(AppMeasurementSdk.ConditionalUserProperty.NAME).toString());
        customFontTextView4.setText(hashMap.get("skill").toString());
        if (!hashMap.get("nation").toString().equals("")) {
            inflate.setBackgroundColor(ColorHelper.getBackgroundColor(hashMap.get("position").toString()));
            imageView3.setImageURI(Uri.parse(hashMap.get("nation").toString()));
            customFontTextView = customFontTextView5;
            imageView = imageView2;
            if (hashMap.get("team") != null) {
                customFontTextView9.setText(hashMap.get("age").toString() + ", " + hashMap.get("team").toString() + ", " + hashMap.get("capsGoals").toString());
            } else {
                customFontTextView9.setText(hashMap.get("age").toString() + ", " + hashMap.get("capsGoals").toString());
            }
            customFontTextView4.setTextColor(ColorHelper.getColor(Byte.parseByte(hashMap.get("skill").toString())));
            customFontTextView2.setTextColor(ColorHelper.getPositionColor(hashMap.get("position").toString()));
        } else {
            imageView = imageView2;
            customFontTextView = customFontTextView5;
            imageView3.setImageDrawable(null);
            customFontTextView9.setText("");
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.adapters.SquadAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SquadAdapter.this.showPlayerContext.showPlayerInfo(Integer.parseInt(hashMap.get("nr").toString()));
            }
        };
        ((ViewFlipper) inflate.findViewById(R.id.vf)).setDisplayedChild(this.showedParameter);
        customFontTextView11.setBackgroundColor(Color.argb(0, 0, 0, 0));
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.adapters.SquadAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (SquadAdapter.this.context instanceof SquadActivity) {
                    ((SquadActivity) SquadAdapter.this.context).select(Integer.parseInt(hashMap.get("nr").toString()));
                }
            }
        };
        customFontTextView11.setOnClickListener(onClickListener2);
        customFontTextView11.setText(hashMap.get("selection").toString());
        for (View view : arrayList) {
            view.setBackgroundColor(Color.argb(0, 0, 0, 0));
            view.setOnClickListener(onClickListener2);
        }
        imageView.setImageURI(Uri.parse(hashMap.get("shape").toString()));
        if (hashMap.get("clubStatus") == null || hashMap.get("clubStatus").toString().equals("-1")) {
            customFontTextView.setText("-");
        } else {
            customFontTextView.setText(hashMap.get("clubStatus").toString() + "/6");
        }
        customFontTextView6.setText(hashMap.get("otherPositions").toString());
        customFontTextView7.setText(hashMap.get(AppMeasurementSdk.ConditionalUserProperty.VALUE).toString());
        customFontTextView8.setText(hashMap.get("condition").toString() + "%");
        customFontTextView10.setText(hashMap.get("morale").toString());
        customFontTextView8.setTextColor(ColorHelper.getConditionColor(Byte.parseByte(hashMap.get("condition").toString())));
        customFontTextView10.setTextColor(ColorHelper.getColor(Byte.parseByte(hashMap.get("morale").toString())));
        customFontTextView9.setOnClickListener(onClickListener);
        customFontTextView3.setOnClickListener(onClickListener);
        for (View view2 : arrayList) {
            if (this.showedParameter == arrayList.indexOf(view2)) {
                view2.setVisibility(0);
            } else {
                view2.setVisibility(8);
            }
        }
        if (hashMap.get("pausing").equals("true")) {
            customFontTextView3.setTextColor(ColorHelper.getRedColor());
            customFontTextView11.setTextColor(ColorHelper.getRedColor());
        } else if (hashMap.get("edited") != null) {
            if (hashMap.get("edited").toString().equals("true")) {
                customFontTextView3.setTextColor(ColorHelper.getEditedPlayerColor());
            } else {
                customFontTextView3.setTextColor(-1);
            }
        } else {
            customFontTextView3.setTextColor(-1);
        }
        if (hashMap.get("selection").toString().equals("") || hashMap.get("selection").toString().equals("SUB")) {
            customFontTextView11.setBackgroundColor(Color.argb(0, 7, 65, 7));
        } else {
            customFontTextView11.setBackgroundColor(Color.argb(150, 7, 65, 7));
        }
        customFontTextView11.setTextColor(ColorHelper.getPositionColor(hashMap.get("selection").toString()));
        customFontTextView2.setBackgroundColor(Color.argb(200, 5, 41, 5));
        customFontTextView2.setTextColor(ColorHelper.getPositionColor(hashMap.get("position").toString()));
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
