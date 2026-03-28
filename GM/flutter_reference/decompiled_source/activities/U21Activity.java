package pl.mkrstudio.truefootballnm.activities;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ViewFlipper;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.adapters.U21Adapter;
import pl.mkrstudio.truefootballnm.adapters.U21MatchesAdapter;
import pl.mkrstudio.truefootballnm.dialogs.PlayerInfoDialog;
import pl.mkrstudio.truefootballnm.enums.CompetitionType;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.helpers.MoneyHelper;
import pl.mkrstudio.truefootballnm.objects.CompletePlayer;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.U21Match;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class U21Activity extends Activity {
    Button arrowLeft;
    Button arrowRight;
    int showedParameter = 0;
    CustomFontTextView teamIndividual;
    ViewFlipper teamIndividualVF;
    U21Adapter u21Adapter;
    UserData ud;

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_u21);
        this.ud = (UserData) getApplication();
        initViews();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.getCustomConfig(newBase));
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

    void initViews() {
        ((ImageView) findViewById(R.id.exit_icon)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.U21Activity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                U21Activity.this.finish();
            }
        });
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.u21_header);
        this.teamIndividual = customFontTextView;
        customFontTextView.setText(R.string.squad);
        this.teamIndividualVF = (ViewFlipper) findViewById(R.id.u21VF);
        this.arrowLeft = (Button) findViewById(R.id.arrowLeft);
        this.arrowRight = (Button) findViewById(R.id.arrowRight);
        this.arrowLeft.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.U21Activity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (U21Activity.this.teamIndividualVF.getDisplayedChild() > 0) {
                    U21Activity.this.teamIndividualVF.showPrevious();
                    U21Activity.this.teamIndividual.setText(R.string.squad);
                    U21Activity u21Activity = U21Activity.this;
                    u21Activity.disableLeftButton(u21Activity.arrowLeft);
                    U21Activity u21Activity2 = U21Activity.this;
                    u21Activity2.enableRightButton(u21Activity2.arrowRight);
                }
            }
        });
        this.arrowRight.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.U21Activity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (U21Activity.this.teamIndividualVF.getDisplayedChild() < 1) {
                    U21Activity.this.teamIndividualVF.showNext();
                    U21Activity.this.teamIndividual.setText(R.string.matches);
                    U21Activity u21Activity = U21Activity.this;
                    u21Activity.disableRightButton(u21Activity.arrowRight);
                    U21Activity u21Activity2 = U21Activity.this;
                    u21Activity2.enableLeftButton(u21Activity2.arrowLeft);
                }
            }
        });
        disableLeftButton(this.arrowLeft);
        ((ImageView) findViewById(R.id.nation)).setImageResource(getResources().getIdentifier("pl.mkrstudio.truefootballnm:drawable/" + this.ud.getChosenCountry().getCode().toLowerCase(new Locale("en")), null, null));
        final CustomFontTextView customFontTextView2 = (CustomFontTextView) findViewById(R.id.parameter);
        final int[] iArr = {R.string.skill, R.string.shape, R.string.otherPositions, R.string.statusInClub, R.string.value, R.string.condition, R.string.morale};
        customFontTextView2.setText(iArr[this.showedParameter]);
        customFontTextView2.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.U21Activity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                U21Activity u21Activity = U21Activity.this;
                u21Activity.showedParameter = u21Activity.u21Adapter.showNextParameter();
                customFontTextView2.setText(iArr[U21Activity.this.showedParameter]);
                U21Activity.this.u21Adapter.notifyDataSetChanged();
            }
        });
        showSquad();
        showMatches();
    }

    void showMatches() {
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.noMatches);
        if (this.ud.getU21Matches().isEmpty()) {
            customFontTextView.setVisibility(0);
            return;
        }
        customFontTextView.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        Collections.sort(this.ud.getU21Matches(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.U21Activity.5
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                return ((U21Match) o1).getDate().compareTo(((U21Match) o2).getDate());
            }
        });
        for (U21Match u21Match : this.ud.getU21Matches()) {
            if (this.ud.getChosenCountry().getCode().equals(u21Match.getHomeTeamCode()) || this.ud.getChosenCountry().getCode().equals(u21Match.getAwayTeamCode())) {
                HashMap hashMap = new HashMap();
                hashMap.put("date", u21Match.getDate());
                hashMap.put("scorers", u21Match.getUserGoalScorersString());
                hashMap.put("startingLineup", u21Match.getUserPlayerListString());
                hashMap.put("homeName", u21Match.getHomeTeamCode());
                hashMap.put("homeFlag", Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + getResources().getIdentifier(u21Match.getHomeTeamCode().toLowerCase(new Locale("en")), "drawable", getPackageName())));
                hashMap.put("awayName", u21Match.getAwayTeamCode());
                hashMap.put("awayFlag", Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + getResources().getIdentifier(u21Match.getAwayTeamCode().toLowerCase(new Locale("en")), "drawable", getPackageName())));
                if (u21Match.getHomeResult() == -1) {
                    hashMap.put("result", "-:-");
                    hashMap.put("win", "no");
                    hashMap.put("loss", "no");
                } else {
                    hashMap.put("result", ((int) u21Match.getHomeResult()) + ":" + ((int) u21Match.getAwayResult()));
                    if (u21Match.getHomeTeamCode() == this.ud.getChosenCountry().getCode()) {
                        if (u21Match.getHomeResult() > u21Match.getAwayResult()) {
                            hashMap.put("win", "yes");
                            hashMap.put("loss", "no");
                        } else if (u21Match.getHomeResult() == u21Match.getAwayResult()) {
                            hashMap.put("win", "no");
                            hashMap.put("loss", "no");
                        } else {
                            hashMap.put("win", "no");
                            hashMap.put("loss", "yes");
                        }
                    } else if (u21Match.getHomeResult() > u21Match.getAwayResult()) {
                        hashMap.put("win", "no");
                        hashMap.put("loss", "yes");
                    } else if (u21Match.getHomeResult() == u21Match.getAwayResult()) {
                        hashMap.put("win", "no");
                        hashMap.put("loss", "no");
                    } else {
                        hashMap.put("win", "yes");
                        hashMap.put("loss", "no");
                    }
                }
                arrayList.add(hashMap);
            }
        }
        ((ListView) findViewById(R.id.u21matchesListView)).setAdapter((ListAdapter) new U21MatchesAdapter(this, 0, arrayList));
    }

    public void showSquad() {
        ArrayList arrayList = new ArrayList();
        SharedPreferences sharedPreferences = getSharedPreferences("settings", 0);
        float f = sharedPreferences.getFloat("currencyModifier", 1.0f);
        String string = sharedPreferences.getString("currencyName", "EUR");
        UserData userData = this.ud;
        List<Match> nextMatches = userData.getNextMatches(userData.getChosenCountry().getNationalTeam(), 1);
        CompetitionType competitionType = null;
        Match match = !nextMatches.isEmpty() ? nextMatches.get(0) : null;
        if (match != null && match.getCompetition() != null) {
            competitionType = match.getCompetition().getType();
        }
        Collections.sort(this.ud.getU21Team(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.U21Activity.6
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Player player = (Player) o1;
                Player player2 = (Player) o2;
                if (player.getFirstPosition().ordinal() > player2.getFirstPosition().ordinal()) {
                    return 1;
                }
                return player.getFirstPosition().ordinal() < player2.getFirstPosition().ordinal() ? -1 : 0;
            }
        });
        int i = 0;
        for (Player player : this.ud.getU21Team()) {
            HashMap hashMap = new HashMap();
            player.getName();
            if (player.isSuspended(competitionType) || player.isInjured()) {
                hashMap.put("pausing", "true");
            } else {
                hashMap.put("pausing", "false");
            }
            hashMap.put("nr", Integer.valueOf(i));
            hashMap.put("position", player.getFirstPosition().name());
            hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, player.getName());
            hashMap.put("skill", Byte.valueOf(player.getSkill()));
            CompletePlayer completePlayer = (CompletePlayer) player;
            hashMap.put("clubStatus", Integer.valueOf(completePlayer.getClubStatus()));
            hashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, MoneyHelper.shortFormat(player.getValue(f), string));
            hashMap.put("shape", Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + player.getDrawableForShape(player.getShape(), getResources(), getPackageName())));
            hashMap.put("condition", Byte.valueOf(player.getCondition()));
            hashMap.put("capsGoals", player.getCaps() + "/" + player.getGoals());
            hashMap.put("age", Byte.valueOf(player.getAge()));
            hashMap.put("morale", Byte.valueOf(player.getMorale()));
            String str = "-";
            hashMap.put("otherPositions", player.getSecondPosition() != null ? "" + player.getSecondPosition() : "-");
            String str2 = string;
            if (player.getSelection() > -1 && player.getSelection() < 11) {
                hashMap.put("selection", this.ud.getChosenCountry().getNationalTeam().getTactics().getFormation().getPositions()[player.getSelection()].name());
                hashMap.put("skill", Byte.valueOf(player.getSkill(this.ud.getChosenCountry().getNationalTeam().getTactics().getFormation().getPositions()[player.getSelection()])));
            } else if (player.getSelection() >= 11) {
                hashMap.put("selection", "SUB");
            } else {
                hashMap.put("selection", "");
            }
            hashMap.put("edited", player.isEdited() + "");
            if (completePlayer.getClub() != null) {
                str = completePlayer.getClub().getName();
            }
            hashMap.put("team", str);
            hashMap.put("nation", Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + getResources().getIdentifier(this.ud.getChosenCountry().getCode().toLowerCase(new Locale("en")), "drawable", getPackageName())));
            i++;
            arrayList.add(hashMap);
            string = str2;
        }
        ListView listView = (ListView) findViewById(R.id.squadLV);
        U21Adapter u21Adapter = new U21Adapter(this, 0, arrayList, this.showedParameter);
        this.u21Adapter = u21Adapter;
        listView.setAdapter((ListAdapter) u21Adapter);
    }

    public void refreshList() {
        showSquad();
    }

    public void showPlayerInfo(int i) {
        new PlayerInfoDialog(this, this.ud.getU21Team().get(i), this.ud.isSelectionsMade()).show();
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
