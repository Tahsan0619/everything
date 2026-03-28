package pl.mkrstudio.truefootballnm.activities;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ViewFlipper;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.adapters.PlayerStatsAdapter;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.objects.PlayerStatsTableItem;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.competitions.Competition;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class PlayerStatsActivity extends Activity {
    Competition competition;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_player_stats);
        for (Competition competition : ((UserData) getApplication()).getCompetitions()) {
            if (getIntent().getExtras().getString("competition").equals(competition.getId())) {
                this.competition = competition;
            }
        }
        initViews();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.getCustomConfig(newBase));
    }

    void initViews() {
        int i;
        Iterator<PlayerStatsTableItem> it;
        Iterator<PlayerStatsTableItem> it2;
        Iterator<PlayerStatsTableItem> it3;
        UserData userData = (UserData) getApplication();
        ((CustomFontTextView) findViewById(R.id.competition)).setText(getString(getResources().getIdentifier(this.competition.getId().toLowerCase(new Locale("en")), "string", getPackageName())));
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.hostYear);
        if (this.competition.getHost() != null) {
            customFontTextView.setText(getString(R.string.host) + ": " + getString(getResources().getIdentifier(this.competition.getHost().getCode().toUpperCase(new Locale("en")), "string", getPackageName())));
        } else {
            customFontTextView.setVisibility(8);
        }
        final Spinner spinner = (Spinner) findViewById(R.id.stats);
        final ViewFlipper viewFlipper = (ViewFlipper) findViewById(R.id.statsVF);
        ArrayAdapter<CharSequence> createFromResource = ArrayAdapter.createFromResource(this, R.array.stats, R.layout.spinner_item_small);
        createFromResource.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) createFromResource);
        final Button button = (Button) findViewById(R.id.arrowLeft);
        final Button button2 = (Button) findViewById(R.id.arrowRight);
        button.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.PlayerStatsActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (spinner.getSelectedItemPosition() - 1 >= 0) {
                    Spinner spinner2 = spinner;
                    spinner2.setSelection(spinner2.getSelectedItemPosition() - 1, true);
                }
                if (spinner.getSelectedItemPosition() == 0) {
                    PlayerStatsActivity.this.disableLeftButton(button);
                    PlayerStatsActivity.this.enableRightButton(button2);
                } else {
                    PlayerStatsActivity.this.enableLeftButton(button);
                    PlayerStatsActivity.this.enableRightButton(button2);
                }
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.PlayerStatsActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (spinner.getSelectedItemPosition() + 1 < spinner.getCount()) {
                    Spinner spinner2 = spinner;
                    spinner2.setSelection(spinner2.getSelectedItemPosition() + 1, true);
                }
                if (spinner.getSelectedItemPosition() == spinner.getCount() - 1) {
                    PlayerStatsActivity.this.disableRightButton(button2);
                    PlayerStatsActivity.this.enableLeftButton(button);
                } else {
                    PlayerStatsActivity.this.enableLeftButton(button);
                    PlayerStatsActivity.this.enableRightButton(button2);
                }
            }
        });
        disableLeftButton(button);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: pl.mkrstudio.truefootballnm.activities.PlayerStatsActivity.3
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> arg0) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                viewFlipper.setDisplayedChild(spinner.getSelectedItemPosition());
            }
        });
        spinner.setEnabled(false);
        ArrayList arrayList = new ArrayList();
        Collections.sort(this.competition.getScorers(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.PlayerStatsActivity.4
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                PlayerStatsTableItem playerStatsTableItem = (PlayerStatsTableItem) o1;
                PlayerStatsTableItem playerStatsTableItem2 = (PlayerStatsTableItem) o2;
                if (playerStatsTableItem.getResult() > playerStatsTableItem2.getResult()) {
                    return -1;
                }
                return playerStatsTableItem.getResult() < playerStatsTableItem2.getResult() ? 1 : 0;
            }
        });
        Iterator<PlayerStatsTableItem> it4 = this.competition.getScorers().iterator();
        int i2 = 1;
        while (true) {
            i = 51;
            if (!it4.hasNext()) {
                break;
            }
            PlayerStatsTableItem next = it4.next();
            if (i2 < 51) {
                HashMap hashMap = new HashMap();
                hashMap.put("place", i2 + ".");
                hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, next.getPlayer().getName());
                hashMap.put("country", next.getPlayer().getNationality().getCode());
                if (next.getPlayer().getNationality() == userData.getChosenCountry()) {
                    hashMap.put("player", "true");
                } else {
                    hashMap.put("player", "false");
                }
                hashMap.put("result", Integer.valueOf(next.getResult()));
                i2++;
                arrayList.add(hashMap);
            }
        }
        ListView listView = (ListView) findViewById(R.id.mostGoalsLV);
        PlayerStatsAdapter playerStatsAdapter = new PlayerStatsAdapter(this, 0, arrayList);
        listView.setAdapter((ListAdapter) playerStatsAdapter);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) findViewById(R.id.noGoalsToShow);
        if (playerStatsAdapter.getCount() > 0) {
            customFontTextView2.setVisibility(8);
        } else {
            customFontTextView2.setVisibility(0);
        }
        ArrayList arrayList2 = new ArrayList();
        Collections.sort(this.competition.getAssists(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.PlayerStatsActivity.5
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                PlayerStatsTableItem playerStatsTableItem = (PlayerStatsTableItem) o1;
                PlayerStatsTableItem playerStatsTableItem2 = (PlayerStatsTableItem) o2;
                if (playerStatsTableItem.getResult() > playerStatsTableItem2.getResult()) {
                    return -1;
                }
                return playerStatsTableItem.getResult() < playerStatsTableItem2.getResult() ? 1 : 0;
            }
        });
        Iterator<PlayerStatsTableItem> it5 = this.competition.getAssists().iterator();
        int i3 = 1;
        while (it5.hasNext()) {
            PlayerStatsTableItem next2 = it5.next();
            if (i3 < i) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("place", i3 + ".");
                hashMap2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, next2.getPlayer().getName());
                hashMap2.put("country", next2.getPlayer().getNationality().getCode());
                it3 = it5;
                if (next2.getPlayer().getNationality() == userData.getChosenCountry()) {
                    hashMap2.put("player", "true");
                } else {
                    hashMap2.put("player", "false");
                }
                hashMap2.put("result", Integer.valueOf(next2.getResult()));
                i3++;
                arrayList2.add(hashMap2);
            } else {
                it3 = it5;
            }
            it5 = it3;
            i = 51;
        }
        ListView listView2 = (ListView) findViewById(R.id.mostAssistsLV);
        PlayerStatsAdapter playerStatsAdapter2 = new PlayerStatsAdapter(this, 0, arrayList2);
        listView2.setAdapter((ListAdapter) playerStatsAdapter2);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) findViewById(R.id.noAssistsToShow);
        if (playerStatsAdapter2.getCount() > 0) {
            customFontTextView3.setVisibility(8);
        } else {
            customFontTextView3.setVisibility(0);
        }
        ArrayList arrayList3 = new ArrayList();
        Collections.sort(this.competition.getYellowCards(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.PlayerStatsActivity.6
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                PlayerStatsTableItem playerStatsTableItem = (PlayerStatsTableItem) o1;
                PlayerStatsTableItem playerStatsTableItem2 = (PlayerStatsTableItem) o2;
                if (playerStatsTableItem.getResult() > playerStatsTableItem2.getResult()) {
                    return -1;
                }
                return playerStatsTableItem.getResult() < playerStatsTableItem2.getResult() ? 1 : 0;
            }
        });
        Iterator<PlayerStatsTableItem> it6 = this.competition.getYellowCards().iterator();
        int i4 = 1;
        while (it6.hasNext()) {
            PlayerStatsTableItem next3 = it6.next();
            if (i4 < 51) {
                HashMap hashMap3 = new HashMap();
                hashMap3.put("place", i4 + ".");
                hashMap3.put(AppMeasurementSdk.ConditionalUserProperty.NAME, next3.getPlayer().getName());
                hashMap3.put("country", next3.getPlayer().getNationality().getCode());
                it2 = it6;
                if (next3.getPlayer().getNationality() == userData.getChosenCountry()) {
                    hashMap3.put("player", "true");
                } else {
                    hashMap3.put("player", "false");
                }
                hashMap3.put("result", Integer.valueOf(next3.getResult()));
                i4++;
                arrayList3.add(hashMap3);
            } else {
                it2 = it6;
            }
            it6 = it2;
        }
        ListView listView3 = (ListView) findViewById(R.id.mostYellowCardsLV);
        PlayerStatsAdapter playerStatsAdapter3 = new PlayerStatsAdapter(this, 0, arrayList3);
        listView3.setAdapter((ListAdapter) playerStatsAdapter3);
        CustomFontTextView customFontTextView4 = (CustomFontTextView) findViewById(R.id.noYellowCardsToShow);
        if (playerStatsAdapter3.getCount() > 0) {
            customFontTextView4.setVisibility(8);
        } else {
            customFontTextView4.setVisibility(0);
        }
        ArrayList arrayList4 = new ArrayList();
        Collections.sort(this.competition.getRedCards(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.PlayerStatsActivity.7
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                PlayerStatsTableItem playerStatsTableItem = (PlayerStatsTableItem) o1;
                PlayerStatsTableItem playerStatsTableItem2 = (PlayerStatsTableItem) o2;
                if (playerStatsTableItem.getResult() > playerStatsTableItem2.getResult()) {
                    return -1;
                }
                return playerStatsTableItem.getResult() < playerStatsTableItem2.getResult() ? 1 : 0;
            }
        });
        Iterator<PlayerStatsTableItem> it7 = this.competition.getRedCards().iterator();
        int i5 = 1;
        while (it7.hasNext()) {
            PlayerStatsTableItem next4 = it7.next();
            if (i5 < 51) {
                HashMap hashMap4 = new HashMap();
                hashMap4.put("place", i5 + ".");
                hashMap4.put(AppMeasurementSdk.ConditionalUserProperty.NAME, next4.getPlayer().getName());
                hashMap4.put("country", next4.getPlayer().getNationality().getCode());
                it = it7;
                if (next4.getPlayer().getNationality() == userData.getChosenCountry()) {
                    hashMap4.put("player", "true");
                } else {
                    hashMap4.put("player", "false");
                }
                hashMap4.put("result", Integer.valueOf(next4.getResult()));
                i5++;
                arrayList4.add(hashMap4);
            } else {
                it = it7;
            }
            it7 = it;
        }
        ListView listView4 = (ListView) findViewById(R.id.mostRedCardsLV);
        PlayerStatsAdapter playerStatsAdapter4 = new PlayerStatsAdapter(this, 0, arrayList4);
        listView4.setAdapter((ListAdapter) playerStatsAdapter4);
        CustomFontTextView customFontTextView5 = (CustomFontTextView) findViewById(R.id.noRedCardsToShow);
        if (playerStatsAdapter4.getCount() > 0) {
            customFontTextView5.setVisibility(8);
        } else {
            customFontTextView5.setVisibility(0);
        }
    }

    void disableLeftButton(Button button) {
        button.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        button.setEnabled(false);
    }

    void enableLeftButton(Button button) {
        button.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.arrow_left), (Drawable) null, (Drawable) null, (Drawable) null);
        button.setEnabled(true);
    }

    void disableRightButton(Button button) {
        button.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        button.setEnabled(false);
    }

    void enableRightButton(Button button) {
        button.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getResources().getDrawable(R.drawable.arrow_right), (Drawable) null);
        button.setEnabled(true);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (StartActivity.backgrounds) {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mainLayout);
            int nextInt = new Random().nextInt(3);
            if (nextInt == 0) {
                linearLayout.setBackgroundResource(R.drawable.bg);
            } else if (nextInt == 1) {
                linearLayout.setBackgroundResource(R.drawable.bg2);
            } else {
                if (nextInt != 2) {
                    return;
                }
                linearLayout.setBackgroundResource(R.drawable.bg3);
            }
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mainLayout);
        if (linearLayout.getBackground() != null) {
            linearLayout.getBackground().setCallback(null);
        }
        super.onPause();
    }
}
