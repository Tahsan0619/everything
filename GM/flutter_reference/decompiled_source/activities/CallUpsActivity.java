package pl.mkrstudio.truefootballnm.activities;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.adapters.SelectionsAdapter;
import pl.mkrstudio.truefootballnm.dialogs.PlayerInfoDialog;
import pl.mkrstudio.truefootballnm.enums.CompetitionType;
import pl.mkrstudio.truefootballnm.helpers.AchievementHelper;
import pl.mkrstudio.truefootballnm.helpers.ColorHelper;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.helpers.MessageHelper;
import pl.mkrstudio.truefootballnm.helpers.MoneyHelper;
import pl.mkrstudio.truefootballnm.objects.CompletePlayer;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class CallUpsActivity extends Activity {
    List<Player> players;
    UserData ud;
    int showedParameter = 0;
    int playerLimit = 23;

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_callups);
        this.ud = (UserData) getApplication();
        initViews();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.getCustomConfig(newBase));
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(-1, new Intent());
        super.finish();
    }

    void initViews() {
        ((ImageView) findViewById(R.id.nation)).setImageResource(getResources().getIdentifier("pl.mkrstudio.truefootballnm:drawable/" + this.ud.getChosenCountry().getCode().toLowerCase(new Locale("en")), null, null));
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.callUps);
        if (getIntent().getExtras().getString("matches") != null) {
            customFontTextView.setText(String.format(getString(R.string.selectPlayersMatches), getIntent().getExtras().getString("matches")));
        } else if (getIntent().getExtras().getString("match") != null) {
            customFontTextView.setText(String.format(getString(R.string.selectPlayersMatch), getIntent().getExtras().getString("match")));
        } else if (getIntent().getExtras().getString("competition") != null) {
            this.playerLimit = 26;
            customFontTextView.setText(String.format(getString(R.string.selectPlayersTournament), getIntent().getExtras().getString("competition")));
        }
        showPlayers();
        ((Button) findViewById(R.id.searchPlayers)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.CallUpsActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                CallUpsActivity.this.startActivityForResult(new Intent(CallUpsActivity.this, (Class<?>) SelectionsActivity.class), 1);
            }
        });
        ((Button) findViewById(R.id.continueGame)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.CallUpsActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                String str;
                String string;
                byte b = 1;
                if (CallUpsActivity.this.isSquadCorrect()) {
                    List<Player> players = CallUpsActivity.this.ud.getChosenCountry().getNationalTeam().getPlayers();
                    String str2 = "";
                    if (CallUpsActivity.this.getIntent().getExtras().getString("matches") != null) {
                        string = CallUpsActivity.this.getIntent().getExtras().getString("matches");
                    } else if (CallUpsActivity.this.getIntent().getExtras().getString("match") != null) {
                        b = 0;
                        string = CallUpsActivity.this.getIntent().getExtras().getString("match");
                    } else {
                        if (CallUpsActivity.this.getIntent().getExtras().getString("competition") != null) {
                            b = 2;
                            str2 = CallUpsActivity.this.getIntent().getExtras().getString("competition");
                            str = str2;
                        } else {
                            str = "";
                            b = -1;
                        }
                        CallUpsActivity.this.ud.getMessages().add(MessageHelper.buildCallUpsMadeArticle(CallUpsActivity.this.ud.getTime().getDateString(), players, b, str2));
                        CallUpsActivity.this.ud.reactForCallUps(CallUpsActivity.this.getIntent().getExtras().getInt("importance"), str, this);
                        AchievementHelper.setAchievementResult(9, CallUpsActivity.this.ud.getMaximumMoraleOfPlayer(), this);
                        CallUpsActivity.this.finish();
                        return;
                    }
                    str2 = string;
                    str = "";
                    CallUpsActivity.this.ud.getMessages().add(MessageHelper.buildCallUpsMadeArticle(CallUpsActivity.this.ud.getTime().getDateString(), players, b, str2));
                    CallUpsActivity.this.ud.reactForCallUps(CallUpsActivity.this.getIntent().getExtras().getInt("importance"), str, this);
                    AchievementHelper.setAchievementResult(9, CallUpsActivity.this.ud.getMaximumMoraleOfPlayer(), this);
                    CallUpsActivity.this.finish();
                    return;
                }
                final Dialog dialog = new Dialog(this);
                dialog.requestWindowFeature(1);
                dialog.setContentView(R.layout.dialog_alert);
                ((CustomFontTextView) dialog.findViewById(R.id.content)).setText(R.string.invalidSquad);
                ((Button) dialog.findViewById(R.id.ok)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.CallUpsActivity.2.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View arg02) {
                        dialog.cancel();
                    }
                });
                dialog.show();
            }
        });
        enableOrDisableButton();
    }

    boolean isSquadComplete() {
        return this.ud.getChosenCountry().getNationalTeam().getPlayers().size() >= 18 && this.ud.getChosenCountry().getNationalTeam().getPlayers().size() <= this.playerLimit;
    }

    boolean isSquadCorrect() {
        UserData userData = this.ud;
        List<Match> nextMatches = userData.getNextMatches(userData.getChosenCountry().getNationalTeam(), 1);
        CompetitionType competitionType = null;
        Match match = !nextMatches.isEmpty() ? nextMatches.get(0) : null;
        if (match != null && match.getCompetition() != null) {
            competitionType = match.getCompetition().getType();
        }
        boolean z = true;
        for (Player player : this.ud.getChosenCountry().getNationalTeam().getPlayers()) {
            if (player.isSuspended(competitionType) || player.isInjured()) {
                z = false;
            }
        }
        return z;
    }

    public void enableOrDisableButton() {
        Button button = (Button) findViewById(R.id.continueGame);
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.xPlayersSelected);
        if (this.ud.getChosenCountry().getNationalTeam().getPlayers().size() >= 18 && this.ud.getChosenCountry().getNationalTeam().getPlayers().size() <= this.playerLimit) {
            button.setEnabled(true);
            customFontTextView.setTextColor(-1);
        } else {
            button.setEnabled(false);
            customFontTextView.setTextColor(ColorHelper.getRedColor());
        }
    }

    public void showPlayers() {
        ArrayList arrayList = new ArrayList();
        SharedPreferences sharedPreferences = getSharedPreferences("settings", 0);
        float f = sharedPreferences.getFloat("currencyModifier", 1.0f);
        String string = sharedPreferences.getString("currencyName", "EUR");
        Collections.sort(this.ud.getChosenCountry().getNationalTeam().getPlayers(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.CallUpsActivity.3
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                return ((Player) o1).getFirstPosition().compareTo(((Player) o2).getFirstPosition());
            }
        });
        UserData userData = this.ud;
        List<Match> nextMatches = userData.getNextMatches(userData.getChosenCountry().getNationalTeam(), 1);
        CompetitionType competitionType = null;
        Match match = !nextMatches.isEmpty() ? nextMatches.get(0) : null;
        if (match != null && match.getCompetition() != null) {
            competitionType = match.getCompetition().getType();
        }
        this.players = new ArrayList();
        int i = 0;
        for (Player player : this.ud.getChosenCountry().getNationalTeam().getPlayers()) {
            this.players.add(player);
            HashMap hashMap = new HashMap();
            hashMap.put("nr", Integer.valueOf(i));
            if (player.isSuspended(competitionType) || player.isInjured()) {
                hashMap.put("pausing", "true");
            } else {
                hashMap.put("pausing", "false");
            }
            hashMap.put("position", player.getFirstPosition().name());
            hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, player.getName());
            hashMap.put("skill", Byte.valueOf(player.getSkill()));
            CompletePlayer completePlayer = (CompletePlayer) player;
            hashMap.put("clubStatus", Integer.valueOf(completePlayer.getClubStatus()));
            hashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, MoneyHelper.shortFormat(player.getValue(f), string));
            hashMap.put("shape", Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + player.getDrawableForShape(player.getShape(), getResources(), getPackageName())));
            hashMap.put("condition", Byte.valueOf(player.getCondition()));
            hashMap.put("capsGoals", player.getCaps() + "/" + player.getGoals());
            hashMap.put("charisma", Byte.valueOf(player.getCharisma()));
            hashMap.put("age", Byte.valueOf(player.getAge()));
            hashMap.put("morale", Byte.valueOf(player.getMorale()));
            hashMap.put("edited", player.isEdited() + "");
            String str = "-";
            hashMap.put("team", completePlayer.getClub() == null ? "-" : completePlayer.getClub().getName());
            hashMap.put("nation", Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + getResources().getIdentifier(this.ud.getChosenCountry().getCode().toLowerCase(new Locale("en")), "drawable", getPackageName())));
            if (player.getSecondPosition() != null) {
                str = "" + player.getSecondPosition();
            }
            hashMap.put("otherPositions", str);
            i++;
            arrayList.add(hashMap);
        }
        ListView listView = (ListView) findViewById(R.id.selectionsLV);
        final SelectionsAdapter selectionsAdapter = new SelectionsAdapter(this, 0, arrayList, this.showedParameter);
        listView.setAdapter((ListAdapter) selectionsAdapter);
        final CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.parameter);
        final int[] iArr = {R.string.skill, R.string.shape, R.string.otherPositions, R.string.statusInClub, R.string.value, R.string.condition, R.string.morale};
        customFontTextView.setText(iArr[this.showedParameter]);
        customFontTextView.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.CallUpsActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                CallUpsActivity.this.showedParameter = selectionsAdapter.showNextParameter();
                customFontTextView.setText(iArr[CallUpsActivity.this.showedParameter]);
                selectionsAdapter.notifyDataSetChanged();
            }
        });
        ((CustomFontTextView) findViewById(R.id.xPlayersSelected)).setText(String.format(getString(R.string.xPlayersSelected), Integer.valueOf(this.ud.getChosenCountry().getNationalTeam().getPlayers().size())));
    }

    public void showPlayerInfo(int i) {
        new PlayerInfoDialog(this, this.players.get(i), this.ud.isSelectionsMade()).show();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1) {
            showPlayers();
            enableOrDisableButton();
        }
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
