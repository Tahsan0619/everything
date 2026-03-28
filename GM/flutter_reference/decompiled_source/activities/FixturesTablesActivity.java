package pl.mkrstudio.truefootballnm.activities;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.adapters.DefaultSpinnerAdapter;
import pl.mkrstudio.truefootballnm.adapters.TableAdapter;
import pl.mkrstudio.truefootballnm.enums.Rule;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.objects.CompetitionRecord;
import pl.mkrstudio.truefootballnm.objects.Group;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Week;
import pl.mkrstudio.truefootballnm.objects.competitions.Competition;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;
import pl.mkrstudio.truefootballnm.views.OnSwipeTouchListener;

/* loaded from: classes2.dex */
public class FixturesTablesActivity extends Activity {
    Competition competition;
    Button leftButton;
    Spinner mainSpinner;
    Button rightButton;
    List<Object> weeksAndGroups = new ArrayList();

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_fixtures_tables);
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
        ((ImageView) findViewById(R.id.exit_icon)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.FixturesTablesActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                FixturesTablesActivity.this.finish();
            }
        });
        UserData userData = (UserData) getApplication();
        ((CustomFontTextView) findViewById(R.id.competition)).setText(getString(getResources().getIdentifier(this.competition.getId().toLowerCase(new Locale("en")), "string", getPackageName())));
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.hostYear);
        if (this.competition.getHost() != null) {
            customFontTextView.setText(getString(R.string.host) + ": " + getString(getResources().getIdentifier(this.competition.getHost().getCode().toUpperCase(new Locale("en")), "string", getPackageName())));
        } else {
            customFontTextView.setVisibility(8);
        }
        this.mainSpinner = (Spinner) findViewById(R.id.mainSpinner);
        this.leftButton = (Button) findViewById(R.id.arrowLeft1);
        this.rightButton = (Button) findViewById(R.id.arrowRight1);
        if (this.competition.hasKnockoutPhase0()) {
            Iterator<Week> it = this.competition.getKnockoutPhase0().iterator();
            while (it.hasNext()) {
                this.weeksAndGroups.add(it.next());
            }
        }
        if (this.competition.hasGroupPhase1()) {
            Iterator<Group> it2 = this.competition.getGroupPhase1().iterator();
            while (it2.hasNext()) {
                this.weeksAndGroups.add(it2.next());
            }
        }
        if (this.competition.hasKnockoutPhase1()) {
            Iterator<Week> it3 = this.competition.getKnockoutPhase1().iterator();
            while (it3.hasNext()) {
                this.weeksAndGroups.add(it3.next());
            }
        }
        if (this.competition.hasGroupPhase2()) {
            Iterator<Group> it4 = this.competition.getGroupPhase2().iterator();
            while (it4.hasNext()) {
                this.weeksAndGroups.add(it4.next());
            }
        }
        if (this.competition.hasKnockoutPhase2()) {
            Iterator<Week> it5 = this.competition.getKnockoutPhase2().iterator();
            while (it5.hasNext()) {
                this.weeksAndGroups.add(it5.next());
            }
        }
        if (this.competition.hasGroupPhase3()) {
            Iterator<Group> it6 = this.competition.getGroupPhase3().iterator();
            while (it6.hasNext()) {
                this.weeksAndGroups.add(it6.next());
            }
        }
        String[] strArr = new String[this.weeksAndGroups.size()];
        for (int i = 0; i < this.weeksAndGroups.size(); i++) {
            if (this.weeksAndGroups.get(i) instanceof Group) {
                strArr[i] = String.format(getString(R.string.groupX), "" + ((Group) this.weeksAndGroups.get(i)).getCode());
            } else if (this.weeksAndGroups.get(i) instanceof Week) {
                strArr[i] = getString(getResources().getIdentifier(((Week) this.weeksAndGroups.get(i)).getCode(), "string", getPackageName()));
            }
        }
        DefaultSpinnerAdapter defaultSpinnerAdapter = new DefaultSpinnerAdapter(this, R.layout.spinner_item, strArr);
        defaultSpinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        this.mainSpinner.setAdapter((SpinnerAdapter) defaultSpinnerAdapter);
        this.mainSpinner.setSelection(this.competition.getCurrentGroupOrWeek(userData.getChosenCountry()));
        this.mainSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: pl.mkrstudio.truefootballnm.activities.FixturesTablesActivity.2
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> arg0) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
                if (FixturesTablesActivity.this.mainSpinner.getCount() == 1) {
                    FixturesTablesActivity fixturesTablesActivity = FixturesTablesActivity.this;
                    fixturesTablesActivity.disableRightButton(fixturesTablesActivity.rightButton);
                    FixturesTablesActivity fixturesTablesActivity2 = FixturesTablesActivity.this;
                    fixturesTablesActivity2.disableLeftButton(fixturesTablesActivity2.leftButton);
                } else if (FixturesTablesActivity.this.mainSpinner.getSelectedItemPosition() == 0) {
                    FixturesTablesActivity fixturesTablesActivity3 = FixturesTablesActivity.this;
                    fixturesTablesActivity3.disableLeftButton(fixturesTablesActivity3.leftButton);
                    FixturesTablesActivity fixturesTablesActivity4 = FixturesTablesActivity.this;
                    fixturesTablesActivity4.enableRightButton(fixturesTablesActivity4.rightButton);
                } else if (FixturesTablesActivity.this.mainSpinner.getSelectedItemPosition() == FixturesTablesActivity.this.mainSpinner.getCount() - 1) {
                    FixturesTablesActivity fixturesTablesActivity5 = FixturesTablesActivity.this;
                    fixturesTablesActivity5.enableLeftButton(fixturesTablesActivity5.leftButton);
                    FixturesTablesActivity fixturesTablesActivity6 = FixturesTablesActivity.this;
                    fixturesTablesActivity6.disableRightButton(fixturesTablesActivity6.rightButton);
                } else {
                    FixturesTablesActivity fixturesTablesActivity7 = FixturesTablesActivity.this;
                    fixturesTablesActivity7.enableLeftButton(fixturesTablesActivity7.leftButton);
                    FixturesTablesActivity fixturesTablesActivity8 = FixturesTablesActivity.this;
                    fixturesTablesActivity8.enableRightButton(fixturesTablesActivity8.rightButton);
                }
                if (FixturesTablesActivity.this.mainSpinner.getSelectedItemPosition() >= 0) {
                    FixturesTablesActivity fixturesTablesActivity9 = FixturesTablesActivity.this;
                    fixturesTablesActivity9.showGroupOrWeek(arg2, fixturesTablesActivity9.competition, FixturesTablesActivity.this.mainSpinner.getSelectedItemPosition());
                } else {
                    FixturesTablesActivity fixturesTablesActivity10 = FixturesTablesActivity.this;
                    fixturesTablesActivity10.showGroupOrWeek(arg2, fixturesTablesActivity10.competition, 0);
                }
            }
        });
        this.leftButton.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.FixturesTablesActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                FixturesTablesActivity.this.handleLeftButton();
            }
        });
        this.rightButton.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.FixturesTablesActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                FixturesTablesActivity.this.handleRightButton();
            }
        });
    }

    void handleLeftButton() {
        if (this.mainSpinner.getSelectedItemPosition() > 0) {
            this.mainSpinner.setSelection(r0.getSelectedItemPosition() - 1);
            if (this.mainSpinner.getSelectedItemPosition() == 0) {
                disableLeftButton(this.leftButton);
                enableRightButton(this.rightButton);
            } else {
                enableLeftButton(this.leftButton);
                enableRightButton(this.rightButton);
            }
        }
    }

    void handleRightButton() {
        if (this.mainSpinner.getSelectedItemPosition() < this.mainSpinner.getCount() - 1) {
            Spinner spinner = this.mainSpinner;
            spinner.setSelection(spinner.getSelectedItemPosition() + 1);
            if (this.mainSpinner.getSelectedItemPosition() == this.mainSpinner.getCount() - 1) {
                enableLeftButton(this.leftButton);
                disableRightButton(this.rightButton);
            } else {
                enableLeftButton(this.leftButton);
                enableRightButton(this.rightButton);
            }
        }
    }

    void disableLeftButton(Button leftButton) {
        leftButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        leftButton.setEnabled(false);
    }

    void enableLeftButton(Button leftButton) {
        leftButton.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.arrow_left), (Drawable) null, (Drawable) null, (Drawable) null);
        leftButton.setEnabled(true);
    }

    void disableRightButton(Button rightButton) {
        rightButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        rightButton.setEnabled(false);
    }

    void enableRightButton(Button rightButton) {
        rightButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getResources().getDrawable(R.drawable.arrow_right), (Drawable) null);
        rightButton.setEnabled(true);
    }

    List<List<Match>> getDaysForWeekForGroup(Group group) {
        ArrayList<List> arrayList = new ArrayList();
        Iterator<Week> it = group.getWeeks().iterator();
        while (it.hasNext()) {
            for (Match match : it.next().getMatches()) {
                boolean z = false;
                for (List list : arrayList) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((Match) it2.next()).getDate().equals(match.getDate())) {
                            z = true;
                            if (!arrayList2.contains(match)) {
                                arrayList2.add(match);
                            }
                        }
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        list.add((Match) it3.next());
                    }
                }
                if (!z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(match);
                    arrayList.add(arrayList3);
                }
            }
        }
        return arrayList;
    }

    void showGroup(Group group) {
        FixturesTablesActivity fixturesTablesActivity;
        int i;
        Object obj;
        ArrayList arrayList;
        FixturesTablesActivity fixturesTablesActivity2 = this;
        UserData userData = (UserData) getApplication();
        LinearLayout linearLayout = (LinearLayout) fixturesTablesActivity2.findViewById(R.id.mainLinearLayout);
        linearLayout.removeAllViews();
        LinearLayout linearLayout2 = (LinearLayout) fixturesTablesActivity2.findViewById(R.id.tableLinearLayout);
        linearLayout2.removeAllViews();
        List<List<Match>> daysForWeekForGroup = getDaysForWeekForGroup(group);
        Collections.sort(daysForWeekForGroup, new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.FixturesTablesActivity.5
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                return ((Match) ((List) o1).get(0)).getDate().compareTo(((Match) ((List) o2).get(0)).getDate());
            }
        });
        Iterator<List<Match>> it = daysForWeekForGroup.iterator();
        while (it.hasNext()) {
            fixturesTablesActivity2.showDay(it.next(), linearLayout);
        }
        ListView listView = new ListView(fixturesTablesActivity2);
        listView.setCacheColorHint(0);
        listView.setScrollingCacheEnabled(false);
        listView.setSelector(R.layout.selector_list_bg);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if ((getResources().getConfiguration().screenLayout & 15) != 1) {
            layoutParams.setMargins(0, 0, 0, 20);
        }
        listView.setLayoutParams(layoutParams);
        listView.setBackgroundResource(R.layout.shape_background_transparent);
        ArrayList arrayList2 = new ArrayList();
        List<CompetitionRecord> order = group.getOrder(null);
        order.add(0, new CompetitionRecord());
        int i2 = 0;
        while (i2 < order.size()) {
            CompetitionRecord competitionRecord = order.get(i2);
            HashMap hashMap = new HashMap();
            List<CompetitionRecord> list = order;
            LinearLayout linearLayout3 = linearLayout;
            LinearLayout linearLayout4 = linearLayout2;
            ListView listView2 = listView;
            ArrayList arrayList3 = arrayList2;
            UserData userData2 = userData;
            int i3 = i2;
            if (competitionRecord.getTeam() == null) {
                hashMap.put("place", "");
                hashMap.put("team", "");
                hashMap.put("flag", "");
                hashMap.put("matches", getResources().getString(R.string.matchesTable));
                hashMap.put("wins", getResources().getString(R.string.winsTable));
                hashMap.put("draws", getResources().getString(R.string.drawsTable));
                hashMap.put("losses", getResources().getString(R.string.lossesTable));
                hashMap.put("goals", getResources().getString(R.string.goalsTable));
                hashMap.put("points", getResources().getString(R.string.pointsTable));
                hashMap.put("color", "none");
                hashMap.put("player", "false");
                fixturesTablesActivity = this;
                arrayList = arrayList3;
                i = i3;
            } else {
                hashMap.put("place", i3 + ".");
                fixturesTablesActivity = this;
                hashMap.put("team", fixturesTablesActivity.getString(getResources().getIdentifier(competitionRecord.getTeam().getCountry().getCode().toUpperCase(new Locale("en")), "string", getPackageName())));
                hashMap.put("matches", (competitionRecord.getWins() + competitionRecord.getDraws() + competitionRecord.getLosses()) + "");
                hashMap.put("wins", ((int) competitionRecord.getWins()) + "");
                hashMap.put("draws", ((int) competitionRecord.getDraws()) + "");
                hashMap.put("losses", ((int) competitionRecord.getLosses()) + "");
                hashMap.put("goals", competitionRecord.getGoalsScored() + ":" + competitionRecord.getGoalsLost());
                StringBuilder sb = new StringBuilder();
                sb.append((competitionRecord.getWins() * 3) + competitionRecord.getDraws());
                sb.append("");
                hashMap.put("points", sb.toString());
                hashMap.put("flag", Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + getResources().getIdentifier(competitionRecord.getTeam().getCountry().getCode().toLowerCase(new Locale("en")), "drawable", getPackageName())));
                if (userData2.getChosenCountry().getNationalTeam().equals(competitionRecord.getTeam())) {
                    hashMap.put("player", "true");
                } else {
                    hashMap.put("player", "false");
                }
                i = i3;
                if (i < group.getHighlightedPlaces()[0]) {
                    obj = "color";
                } else if (i <= group.getHighlightedPlaces()[1]) {
                    hashMap.put("color", "green");
                    arrayList = arrayList3;
                } else {
                    obj = "color";
                }
                if (i >= group.getHighlightedPlaces()[2] && i <= group.getHighlightedPlaces()[3]) {
                    hashMap.put(obj, "blue");
                } else if (i >= group.getHighlightedPlaces()[4] && i <= group.getHighlightedPlaces()[5]) {
                    hashMap.put(obj, "orange");
                } else if (i < group.getHighlightedPlaces()[6] || i > group.getHighlightedPlaces()[7]) {
                    hashMap.put(obj, "none");
                } else {
                    hashMap.put(obj, "red");
                }
                arrayList = arrayList3;
            }
            arrayList.add(hashMap);
            i2 = i + 1;
            arrayList2 = arrayList;
            fixturesTablesActivity2 = fixturesTablesActivity;
            order = list;
            linearLayout = linearLayout3;
            linearLayout2 = linearLayout4;
            listView = listView2;
            userData = userData2;
        }
        FixturesTablesActivity fixturesTablesActivity3 = fixturesTablesActivity2;
        LinearLayout linearLayout5 = linearLayout;
        LinearLayout linearLayout6 = linearLayout2;
        ListView listView3 = listView;
        listView3.setAdapter((ListAdapter) new TableAdapter(fixturesTablesActivity3, 0, arrayList2));
        linearLayout6.addView(listView3, -1, -2);
        OnSwipeTouchListener onSwipeTouchListener = new OnSwipeTouchListener(fixturesTablesActivity3) { // from class: pl.mkrstudio.truefootballnm.activities.FixturesTablesActivity.6
            @Override // pl.mkrstudio.truefootballnm.views.OnSwipeTouchListener
            public void onSwipeBottom() {
            }

            @Override // pl.mkrstudio.truefootballnm.views.OnSwipeTouchListener
            public void onSwipeTop() {
            }

            @Override // pl.mkrstudio.truefootballnm.views.OnSwipeTouchListener
            public void onSwipeRight() {
                FixturesTablesActivity.this.handleLeftButton();
            }

            @Override // pl.mkrstudio.truefootballnm.views.OnSwipeTouchListener
            public void onSwipeLeft() {
                FixturesTablesActivity.this.handleRightButton();
            }
        };
        linearLayout5.setOnTouchListener(onSwipeTouchListener);
        linearLayout6.setOnTouchListener(onSwipeTouchListener);
        listView3.setOnTouchListener(onSwipeTouchListener);
    }

    List<List<Match>> getDaysForWeek(Week week) {
        ArrayList<List> arrayList = new ArrayList();
        for (Match match : week.getMatches()) {
            boolean z = false;
            for (List<Match> list : arrayList) {
                ArrayList arrayList2 = new ArrayList();
                for (Match match2 : list) {
                    if (match2.getDay() == match.getDay() && match2.getWeek() == match.getWeek()) {
                        z = true;
                        if (!arrayList2.contains(match)) {
                            arrayList2.add(match);
                        }
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    list.add((Match) it.next());
                }
            }
            if (!z) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(match);
                arrayList.add(arrayList3);
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.FixturesTablesActivity.7
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                return ((Match) ((ArrayList) o1).get(0)).getDate().compareTo(((Match) ((ArrayList) o2).get(0)).getDate());
            }
        });
        return arrayList;
    }

    void showDay(List<Match> day, LinearLayout layout) {
        byte b;
        UserData userData = (UserData) getApplication();
        CustomFontTextView customFontTextView = new CustomFontTextView(this);
        int i = 0;
        customFontTextView.setText(day.get(0).getDate());
        customFontTextView.setTextColor(-1);
        customFontTextView.setGravity(17);
        customFontTextView.setTextSize((int) (getResources().getDimension(R.dimen.text_size_14) / getResources().getDisplayMetrics().density));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if ((getResources().getConfiguration().screenLayout & 15) != 1) {
            layoutParams.setMargins(0, 10, 0, 0);
        }
        layout.setOnTouchListener(new OnSwipeTouchListener(this) { // from class: pl.mkrstudio.truefootballnm.activities.FixturesTablesActivity.8
            @Override // pl.mkrstudio.truefootballnm.views.OnSwipeTouchListener
            public void onSwipeBottom() {
            }

            @Override // pl.mkrstudio.truefootballnm.views.OnSwipeTouchListener
            public void onSwipeTop() {
            }

            @Override // pl.mkrstudio.truefootballnm.views.OnSwipeTouchListener
            public void onSwipeRight() {
                FixturesTablesActivity.this.handleLeftButton();
            }

            @Override // pl.mkrstudio.truefootballnm.views.OnSwipeTouchListener
            public void onSwipeLeft() {
                FixturesTablesActivity.this.handleRightButton();
            }
        });
        layout.addView(customFontTextView, layoutParams);
        int i2 = 0;
        while (i2 < day.size()) {
            View inflate = ((LayoutInflater) getSystemService("layout_inflater")).inflate(R.layout.list_item_fixture, (ViewGroup) null);
            CustomFontTextView customFontTextView2 = (CustomFontTextView) inflate.findViewById(R.id.homeTeam);
            CustomFontTextView customFontTextView3 = (CustomFontTextView) inflate.findViewById(R.id.result);
            CustomFontTextView customFontTextView4 = (CustomFontTextView) inflate.findViewById(R.id.awayTeam);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.homeFlag);
            ImageView imageView2 = (ImageView) inflate.findViewById(R.id.awayFlag);
            customFontTextView2.setBackgroundColor(Color.argb(i, i, i, i));
            customFontTextView3.setBackgroundColor(Color.argb(i, i, i, i));
            customFontTextView4.setBackgroundColor(Color.argb(i, i, i, i));
            imageView.setBackgroundColor(Color.argb(i, i, i, i));
            imageView2.setBackgroundColor(Color.argb(i, i, i, i));
            Uri parse = Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + getResources().getIdentifier(day.get(i2).getHomeTeam().getCountry().getCode().toLowerCase(new Locale("en")), "drawable", getPackageName()));
            Uri parse2 = Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + getResources().getIdentifier(day.get(i2).getAwayTeam().getCountry().getCode().toLowerCase(new Locale("en")), "drawable", getPackageName()));
            if (!parse.toString().equals("")) {
                imageView.setImageURI(parse);
            }
            if (!parse2.toString().equals("")) {
                imageView2.setImageURI(parse2);
            }
            String string = getString(getResources().getIdentifier(day.get(i2).getHomeTeam().getCountry().getCode().toUpperCase(new Locale("en")), "string", getPackageName()));
            String string2 = getString(getResources().getIdentifier(day.get(i2).getAwayTeam().getCountry().getCode().toUpperCase(new Locale("en")), "string", getPackageName()));
            Rule rule = day.get(i2).getRule();
            if (day.get(i2).isHomeTeamWonByPenalties() || day.get(i2).isHomeTeamWonInExtraTime() || day.get(i2).homeTeamAdvanced(rule)) {
                customFontTextView2.setText(Html.fromHtml("<u>" + string + "</u>"));
                customFontTextView4.setText(string2);
            } else if (day.get(i2).isAwayTeamWonByPenalties() || day.get(i2).isAwayTeamWonInExtraTime() || day.get(i2).awayTeamAdvanced(rule)) {
                customFontTextView2.setText(string);
                customFontTextView4.setText(Html.fromHtml("<u>" + string2 + "</u>"));
            } else {
                customFontTextView2.setText(string);
                customFontTextView4.setText(string2);
            }
            if (customFontTextView2.getText().length() > 26) {
                customFontTextView2.setTextScaleX(0.6f);
            } else if (customFontTextView2.getText().length() > 22) {
                customFontTextView2.setTextScaleX(0.7f);
            } else if (customFontTextView2.getText().length() > 18) {
                customFontTextView2.setTextScaleX(0.8f);
            }
            if (customFontTextView4.getText().length() > 26) {
                customFontTextView4.setTextScaleX(0.6f);
            } else if (customFontTextView4.getText().length() > 22) {
                customFontTextView4.setTextScaleX(0.7f);
            } else if (customFontTextView4.getText().length() > 18) {
                customFontTextView4.setTextScaleX(0.8f);
            }
            char c = day.get(i2).getHomeTeam().getCountry() == userData.getChosenCountry() ? (char) 0 : (char) 65535;
            if (day.get(i2).getAwayTeam().getCountry() == userData.getChosenCountry()) {
                c = 1;
            }
            if (c == 0) {
                customFontTextView2.setTextColor(-16711936);
                b = -1;
                customFontTextView4.setTextColor(-1);
            } else {
                b = -1;
                if (c == 1) {
                    customFontTextView2.setTextColor(-1);
                    customFontTextView4.setTextColor(-16711936);
                } else {
                    customFontTextView2.setTextColor(-1);
                    customFontTextView4.setTextColor(-1);
                }
            }
            if (day.get(i2).getHomeResult() > b && !day.get(i2).isHomeTeamWonByPenalties() && !day.get(i2).isAwayTeamWonByPenalties()) {
                customFontTextView3.setText(((int) day.get(i2).getHomeResult()) + ":" + ((int) day.get(i2).getAwayResult()));
            } else if (day.get(i2).getHomeResult() > -1 && day.get(i2).isHomeTeamWonByPenalties()) {
                customFontTextView3.setText("*" + ((int) day.get(i2).getHomeResult()) + ":" + ((int) day.get(i2).getAwayResult()));
            } else if (day.get(i2).getHomeResult() > -1 && day.get(i2).isAwayTeamWonByPenalties()) {
                customFontTextView3.setText(((int) day.get(i2).getHomeResult()) + ":" + ((int) day.get(i2).getAwayResult()) + "*");
            } else {
                customFontTextView3.setText("-:-");
            }
            layout.addView(inflate, -1, -2);
            i2++;
            i = 0;
        }
    }

    void showWeek(Week week) {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mainLinearLayout);
        linearLayout.removeAllViews();
        if (week.getMatches().size() > 0) {
            Iterator<List<Match>> it = getDaysForWeek(week).iterator();
            while (it.hasNext()) {
                showDay(it.next(), linearLayout);
            }
        }
    }

    void showGroupOrWeek(final int groupOrWeekNumber, final Competition c, int groupNr) {
        ((LinearLayout) findViewById(R.id.mainLinearLayout)).removeAllViews();
        if (this.weeksAndGroups.get(groupOrWeekNumber) instanceof Group) {
            showGroup((Group) this.weeksAndGroups.get(groupOrWeekNumber));
            ((LinearLayout) findViewById(R.id.tableLinearLayout)).setVisibility(0);
        } else if (this.weeksAndGroups.get(groupOrWeekNumber) instanceof Week) {
            showWeek((Week) this.weeksAndGroups.get(groupOrWeekNumber));
            ((LinearLayout) findViewById(R.id.tableLinearLayout)).setVisibility(8);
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
