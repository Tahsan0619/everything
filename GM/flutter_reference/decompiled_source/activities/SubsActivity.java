package pl.mkrstudio.truefootballnm.activities;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.adapters.SubstitutionAdapter;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.helpers.MessageHelper;
import pl.mkrstudio.truefootballnm.helpers.MoneyHelper;
import pl.mkrstudio.truefootballnm.objects.CompletePlayer;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class SubsActivity extends Activity {
    List<Player> bench;
    ListView firstTeam;
    List<Player> lineupBefore;
    private LayoutInflater mInflater;
    Button replace;
    ListView reserve;
    List<Player> startingLineup;
    SubstitutionAdapter subAdapter1;
    SubstitutionAdapter subAdapter2;
    UserData ud;
    int showedParameter = 0;
    boolean injuryMode = false;
    private List firstList = new ArrayList();
    private List secondList = new ArrayList();
    private int chosenPlayer1 = -1;
    private int chosenPlayer2 = -1;
    byte subLimit = 3;

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_substitutions);
        this.subLimit = getIntent().getExtras().getByte("subLimit");
        this.injuryMode = getIntent().getExtras().getBoolean("injuryMode");
        UserData userData = (UserData) getApplication();
        this.ud = userData;
        for (Player player : userData.getChosenCountry().getNationalTeam().getStartingLineup()) {
            if (player.isInjured()) {
                this.ud.getMessages().add(MessageHelper.buildInjuryMessage(this.ud.getTime().getDateString(), false, player.getName(), player.getInjury()));
            }
        }
        this.lineupBefore = this.ud.getChosenCountry().getNationalTeam().getStartingLineup();
        showSquad();
        initButton();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.getCustomConfig(newBase));
    }

    void initButton() {
        ((ImageView) findViewById(R.id.exit_icon)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SubsActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                SubsActivity.this.finish();
            }
        });
        Button button = (Button) findViewById(R.id.replace_button);
        this.replace = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SubsActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                SubsActivity subsActivity = SubsActivity.this;
                if (subsActivity.canSwap(subsActivity.chosenPlayer1, SubsActivity.this.chosenPlayer2)) {
                    Player player = SubsActivity.this.ud.getChosenCountry().getNationalTeam().getStartingLineup().get(SubsActivity.this.chosenPlayer1);
                    Player player2 = SubsActivity.this.ud.getChosenCountry().getNationalTeam().getBench().get(SubsActivity.this.chosenPlayer2);
                    byte selection = player.getSelection();
                    player.setSelection(player2.getSelection());
                    player2.setSelection(selection);
                    SubsActivity.this.chosenPlayer1 = -1;
                    SubsActivity.this.chosenPlayer2 = -1;
                    SubsActivity.this.showSquad();
                    SubsActivity.this.replace.setEnabled(false);
                }
            }
        });
        this.replace.setEnabled(false);
    }

    boolean canSwap(int c1, int c2) {
        if (c1 == -1 || c2 == -1 || this.ud.getChosenCountry().getNationalTeam().getStartingLineup().get(c1).isUnavailable()) {
            return false;
        }
        int i = 0;
        for (Player player : this.ud.getChosenCountry().getNationalTeam().getStartingLineup()) {
            if (player != this.ud.getChosenCountry().getNationalTeam().getStartingLineup().get(c1) && !this.lineupBefore.contains(player)) {
                i++;
            }
        }
        if (!this.lineupBefore.contains(this.ud.getChosenCountry().getNationalTeam().getBench().get(c2))) {
            i++;
        }
        return i <= this.subLimit;
    }

    void showSquad() {
        String str;
        this.firstList = new ArrayList();
        this.secondList = new ArrayList();
        SharedPreferences sharedPreferences = getSharedPreferences("settings", 0);
        float f = sharedPreferences.getFloat("currencyModifier", 1.0f);
        String string = sharedPreferences.getString("currencyName", "EUR");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.ud.getChosenCountry().getNationalTeam().getStartingLineup());
        arrayList.addAll(this.ud.getChosenCountry().getNationalTeam().getBench());
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Player player = (Player) it.next();
            HashMap hashMap = new HashMap();
            player.getName();
            if (player.isUnavailable() || player.isInjured()) {
                hashMap.put("pausing", "true");
            } else {
                hashMap.put("pausing", "false");
            }
            hashMap.put("nr", Integer.valueOf(i));
            hashMap.put("position", player.getFirstPosition().name());
            hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, player.getName());
            hashMap.put("skill", Byte.valueOf(player.getSkill()));
            hashMap.put("clubStatus", Integer.valueOf(((CompletePlayer) player).getClubStatus()));
            hashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, MoneyHelper.shortFormat(player.getValue(f), string));
            hashMap.put("shape", Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + player.getDrawableForShape(player.getShape(), getResources(), getPackageName())));
            hashMap.put("condition", Byte.valueOf(player.getCondition()));
            hashMap.put("capsGoals", player.getCaps() + "/" + player.getGoals());
            hashMap.put("age", Byte.valueOf(player.getAge()));
            hashMap.put("morale", Byte.valueOf(player.getMorale()));
            if (player.getSecondPosition() != null) {
                str = "" + player.getSecondPosition();
            } else {
                str = "-";
            }
            hashMap.put("otherPositions", str);
            if (player.getSelection() > -1 && player.getSelection() < 11) {
                hashMap.put("skill", Byte.valueOf(player.getSkill(this.ud.getChosenCountry().getNationalTeam().getTactics().getFormation().getPositions()[player.getSelection()])));
            }
            if (player.getSelection() > -1 && player.getSelection() < 11) {
                hashMap.put("skill", Byte.valueOf(player.getSkill(this.ud.getChosenCountry().getNationalTeam().getTactics().getFormation().getPositions()[player.getSelection()])));
                hashMap.put("position", this.ud.getChosenCountry().getNationalTeam().getTactics().getFormation().getPositions()[player.getSelection()].name());
                this.firstList.add(hashMap);
            } else if (player.getSelection() >= 11) {
                this.secondList.add(hashMap);
            }
            i++;
        }
        this.firstTeam = (ListView) findViewById(R.id.firstSquad);
        SubstitutionAdapter substitutionAdapter = new SubstitutionAdapter(this, 0, this.firstList);
        this.subAdapter1 = substitutionAdapter;
        this.firstTeam.setAdapter((ListAdapter) substitutionAdapter);
        this.reserve = (ListView) findViewById(R.id.reserve);
        SubstitutionAdapter substitutionAdapter2 = new SubstitutionAdapter(this, 0, this.secondList);
        this.subAdapter2 = substitutionAdapter2;
        this.reserve.setAdapter((ListAdapter) substitutionAdapter2);
        this.firstTeam.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SubsActivity.3
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
                SubsActivity.this.chosenPlayer1 = arg2;
                SubsActivity.this.subAdapter1.setSelectedPosition(arg2);
                SubsActivity subsActivity = SubsActivity.this;
                if (subsActivity.canSwap(subsActivity.chosenPlayer1, SubsActivity.this.chosenPlayer2)) {
                    SubsActivity.this.replace.setEnabled(true);
                } else {
                    SubsActivity.this.replace.setEnabled(false);
                }
            }
        });
        this.reserve.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SubsActivity.4
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
                SubsActivity.this.chosenPlayer2 = arg2;
                SubsActivity.this.subAdapter2.setSelectedPosition(arg2);
                SubsActivity subsActivity = SubsActivity.this;
                if (subsActivity.canSwap(subsActivity.chosenPlayer1, SubsActivity.this.chosenPlayer2)) {
                    SubsActivity.this.replace.setEnabled(true);
                } else {
                    SubsActivity.this.replace.setEnabled(false);
                }
            }
        });
        final CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.parameter);
        final int[] iArr = {R.string.skill, R.string.shape, R.string.otherPositions, R.string.statusInClub, R.string.value, R.string.age, R.string.capsGoals, R.string.morale};
        customFontTextView.setText(iArr[this.showedParameter]);
        customFontTextView.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SubsActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                SubsActivity subsActivity = SubsActivity.this;
                subsActivity.showedParameter = subsActivity.subAdapter1.showNextParameter();
                SubsActivity.this.subAdapter2.showNextParameter();
                customFontTextView.setText(iArr[SubsActivity.this.showedParameter]);
                SubsActivity.this.subAdapter1.notifyDataSetChanged();
                SubsActivity.this.subAdapter2.notifyDataSetChanged();
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        Iterator<Player> it = this.ud.getChosenCountry().getNationalTeam().getStartingLineup().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().isInjured()) {
                final Dialog dialog = new Dialog(this);
                dialog.requestWindowFeature(1);
                dialog.setContentView(R.layout.dialog_alert);
                ((CustomFontTextView) dialog.findViewById(R.id.content)).setText(R.string.playerIsInjured);
                ((Button) dialog.findViewById(R.id.ok)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SubsActivity.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View arg0) {
                        dialog.cancel();
                    }
                });
                dialog.show();
                z = true;
            }
        }
        if (z) {
            return;
        }
        super.onBackPressed();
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
