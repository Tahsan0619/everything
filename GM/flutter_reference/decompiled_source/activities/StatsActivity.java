package pl.mkrstudio.truefootballnm.activities;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ViewFlipper;
import androidx.room.RoomDatabase;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.adapters.DefaultSpinnerAdapter;
import pl.mkrstudio.truefootballnm.adapters.StatsMatchesAdapter;
import pl.mkrstudio.truefootballnm.adapters.StatsPlayersAdapter;
import pl.mkrstudio.truefootballnm.enums.MatchEventType;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.objects.ArchivedMatch;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.StatsPlayerItem;
import pl.mkrstudio.truefootballnm.objects.Trophy;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.YearRank;
import pl.mkrstudio.truefootballnm.views.CustomFontButton;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class StatsActivity extends Activity {
    Button arrowLeft1;
    Button arrowLeft2;
    Button arrowRight1;
    Button arrowRight2;
    Button sortButton;
    StatsPlayersAdapter statsPlayersAdapter;
    Spinner statsTypeSpinner;
    UserData ud;
    ViewFlipper vf;
    Spinner yearsSpinner;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_stats);
        this.ud = (UserData) getApplication();
        initViews();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.getCustomConfig(newBase));
    }

    void initStatsTypeSpinner() {
        this.statsTypeSpinner = (Spinner) findViewById(R.id.statsTypeSpinner);
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R.string.matches));
        arrayList.add(getString(R.string.players));
        arrayList.add(getString(R.string.records));
        arrayList.add(getString(R.string.trophies));
        this.statsTypeSpinner.setAdapter((SpinnerAdapter) new DefaultSpinnerAdapter(this, R.layout.spinner_item, (String[]) arrayList.toArray(new String[arrayList.size()])));
        this.statsTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: pl.mkrstudio.truefootballnm.activities.StatsActivity.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> arg0) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                StatsActivity.this.vf.setDisplayedChild(StatsActivity.this.statsTypeSpinner.getSelectedItemPosition());
            }
        });
    }

    void initYearsSpinner() {
        this.yearsSpinner = (Spinner) findViewById(R.id.yearsSpinner);
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R.string.allTime));
        Iterator<ArchivedMatch> it = this.ud.getArchivedMatches().iterator();
        while (it.hasNext()) {
            String substring = it.next().getDate().substring(0, 4);
            if (!arrayList.contains(substring)) {
                arrayList.add(substring);
            }
        }
        this.yearsSpinner.setAdapter((SpinnerAdapter) new DefaultSpinnerAdapter(this, R.layout.spinner_item, (String[]) arrayList.toArray(new String[arrayList.size()])));
        this.yearsSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: pl.mkrstudio.truefootballnm.activities.StatsActivity.2
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> arg0) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                StatsActivity.this.showContent();
            }
        });
        if (arrayList.size() == 1) {
            this.arrowLeft2.setEnabled(false);
            this.arrowRight2.setEnabled(false);
            this.arrowLeft2.setVisibility(4);
            this.arrowRight2.setVisibility(4);
            return;
        }
        this.arrowLeft2.setEnabled(true);
        this.arrowRight2.setEnabled(true);
        this.arrowLeft2.setVisibility(0);
        this.arrowRight2.setVisibility(0);
    }

    void initViews() {
        this.vf = (ViewFlipper) findViewById(R.id.vf);
        this.arrowLeft1 = (Button) findViewById(R.id.arrowLeft1);
        this.arrowLeft2 = (Button) findViewById(R.id.arrowLeft2);
        this.arrowRight1 = (Button) findViewById(R.id.arrowRight1);
        this.arrowRight2 = (Button) findViewById(R.id.arrowRight2);
        ((ImageView) findViewById(R.id.exit_icon)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.StatsActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                StatsActivity.this.finish();
            }
        });
        initStatsTypeSpinner();
        initYearsSpinner();
        this.arrowLeft1.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.StatsActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (StatsActivity.this.statsTypeSpinner.getSelectedItemPosition() - 1 >= 0) {
                    StatsActivity.this.statsTypeSpinner.setSelection(StatsActivity.this.statsTypeSpinner.getSelectedItemPosition() - 1, true);
                } else {
                    StatsActivity.this.statsTypeSpinner.setSelection(StatsActivity.this.statsTypeSpinner.getCount() - 1, true);
                }
            }
        });
        this.arrowLeft2.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.StatsActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (StatsActivity.this.yearsSpinner.getSelectedItemPosition() - 1 >= 0) {
                    StatsActivity.this.yearsSpinner.setSelection(StatsActivity.this.yearsSpinner.getSelectedItemPosition() - 1, true);
                } else {
                    StatsActivity.this.yearsSpinner.setSelection(StatsActivity.this.yearsSpinner.getCount() - 1, true);
                }
            }
        });
        this.arrowRight1.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.StatsActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (StatsActivity.this.statsTypeSpinner.getSelectedItemPosition() + 1 < StatsActivity.this.statsTypeSpinner.getCount()) {
                    StatsActivity.this.statsTypeSpinner.setSelection(StatsActivity.this.statsTypeSpinner.getSelectedItemPosition() + 1, true);
                } else {
                    StatsActivity.this.statsTypeSpinner.setSelection(0, true);
                }
            }
        });
        this.arrowRight2.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.StatsActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (StatsActivity.this.yearsSpinner.getSelectedItemPosition() + 1 < StatsActivity.this.yearsSpinner.getCount()) {
                    StatsActivity.this.yearsSpinner.setSelection(StatsActivity.this.yearsSpinner.getSelectedItemPosition() + 1, true);
                } else {
                    StatsActivity.this.yearsSpinner.setSelection(0, true);
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x01f7, code lost:
    
        if (java.lang.Math.abs(r22.getHomeResult() - r22.getAwayResult()) < java.lang.Math.abs(r13.getHomeResult() - r13.getAwayResult())) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0201, code lost:
    
        r2 = r18;
        r5 = r20;
        r10 = r21;
        r4 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0244, code lost:
    
        if (java.lang.Math.abs(r20.getHomeResult() - r20.getAwayResult()) < java.lang.Math.abs(r13.getHomeResult() - r13.getAwayResult())) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0286, code lost:
    
        r2 = r18;
        r5 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0280, code lost:
    
        if (java.lang.Math.abs(r20.getHomeResult() - r20.getAwayResult()) < java.lang.Math.abs(r13.getHomeResult() - r13.getAwayResult())) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02d1, code lost:
    
        if (java.lang.Math.abs(r22.getAwayResult() - r22.getHomeResult()) < java.lang.Math.abs(r13.getAwayResult() - r13.getHomeResult())) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void showContent() {
        ArrayList<StatsPlayerItem> arrayList;
        ArrayList arrayList2;
        String str;
        String str2;
        String name;
        char c;
        int[] iArr;
        String name2;
        char c2;
        char c3;
        int[] iArr2;
        String name3;
        Iterator<YearRank> it;
        String str3;
        Iterator<ArchivedMatch> it2;
        ArrayList arrayList3;
        Iterator<Player> it3;
        ArrayList arrayList4;
        ArchivedMatch archivedMatch;
        ArrayList arrayList5 = new ArrayList();
        Collections.sort(this.ud.getArchivedMatches(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.StatsActivity.8
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                return ((ArchivedMatch) o1).getDate().compareTo(((ArchivedMatch) o2).getDate());
            }
        });
        ArrayList arrayList6 = new ArrayList();
        Iterator<ArchivedMatch> it4 = this.ud.getArchivedMatches().iterator();
        ArchivedMatch archivedMatch2 = null;
        ArchivedMatch archivedMatch3 = null;
        ArchivedMatch archivedMatch4 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            arrayList = arrayList6;
            arrayList2 = arrayList5;
            if (!it4.hasNext()) {
                break;
            }
            ArchivedMatch next = it4.next();
            if (this.yearsSpinner.getSelectedItemPosition() != 0) {
                it2 = it4;
                if (!next.getDate().contains(this.yearsSpinner.getSelectedItem().toString())) {
                    arrayList6 = arrayList;
                    arrayList3 = arrayList2;
                    arrayList5 = arrayList3;
                    it4 = it2;
                }
            } else {
                it2 = it4;
            }
            HashMap hashMap = new HashMap();
            ArchivedMatch archivedMatch5 = archivedMatch4;
            hashMap.put("date", next.getDate());
            hashMap.put("venue", next.getVenue().getCity());
            hashMap.put("homeName", next.getHomeTeam().getCountry().getCode());
            StringBuilder sb = new StringBuilder();
            sb.append("android.resource://pl.mkrstudio.truefootballnm/");
            int i6 = i3;
            int i7 = i2;
            ArchivedMatch archivedMatch6 = archivedMatch3;
            int i8 = i;
            sb.append(getResources().getIdentifier(next.getHomeTeam().getCountry().getCode().toLowerCase(new Locale("en")), "drawable", getPackageName()));
            hashMap.put("homeFlag", Uri.parse(sb.toString()));
            hashMap.put("awayName", next.getAwayTeam().getCountry().getCode());
            hashMap.put("awayFlag", Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + getResources().getIdentifier(next.getAwayTeam().getCountry().getCode().toLowerCase(new Locale("en")), "drawable", getPackageName())));
            hashMap.put("result", ((int) next.getHomeResult()) + ":" + ((int) next.getAwayResult()));
            if (next.getCompetitionId().equals("")) {
                hashMap.put("competition", "");
            } else {
                hashMap.put("competition", getString(getResources().getIdentifier(next.getCompetitionId().toLowerCase(new Locale("en")) + "_short", "string", getPackageName())));
            }
            if (next.getVenue().getCountry() == this.ud.getChosenCountry() && (archivedMatch2 == null || archivedMatch2.getAttendance() < next.getAttendance())) {
                archivedMatch2 = next;
            }
            if (next.getHomeTeam() == this.ud.getChosenCountry().getNationalTeam()) {
                i4 += next.getHomeResult();
                i5 += next.getAwayResult();
                if (next.getHomeResult() > next.getAwayResult()) {
                    hashMap.put("win", "yes");
                    hashMap.put("loss", "no");
                    i = i8 + 1;
                    if (archivedMatch6 != null) {
                    }
                    archivedMatch3 = next;
                    arrayList3 = arrayList2;
                    archivedMatch4 = archivedMatch5;
                    i3 = i6;
                    i2 = i7;
                    arrayList3.add(hashMap);
                    it3 = next.getUserPlayers().iterator();
                    while (it3.hasNext()) {
                        Player next2 = it3.next();
                        boolean z = false;
                        for (StatsPlayerItem statsPlayerItem : arrayList) {
                            Iterator<Player> it5 = it3;
                            if (statsPlayerItem.getPlayer() == next2) {
                                statsPlayerItem.setApps(statsPlayerItem.getApps() + 1);
                                archivedMatch = archivedMatch2;
                                statsPlayerItem.setAssists(statsPlayerItem.getAssists() + next.getReport().getStatsForPlayer(next2, MatchEventType.ASSIST));
                                statsPlayerItem.setGoals(statsPlayerItem.getGoals() + next.getReport().getStatsForPlayer(next2, MatchEventType.GOAL));
                                statsPlayerItem.setYellowCards(statsPlayerItem.getYellowCards() + next.getReport().getStatsForPlayer(next2, MatchEventType.YELLOW_CARD));
                                statsPlayerItem.setRedCards(statsPlayerItem.getRedCards() + next.getReport().getStatsForPlayer(next2, MatchEventType.RED_CARD));
                                z = true;
                            } else {
                                archivedMatch = archivedMatch2;
                            }
                            it3 = it5;
                            archivedMatch2 = archivedMatch;
                        }
                        Iterator<Player> it6 = it3;
                        ArchivedMatch archivedMatch7 = archivedMatch2;
                        if (z) {
                            arrayList4 = arrayList;
                        } else {
                            StatsPlayerItem statsPlayerItem2 = new StatsPlayerItem(next2, next.getReport().getStatsForPlayer(next2, MatchEventType.GOAL), 1, next.getReport().getStatsForPlayer(next2, MatchEventType.ASSIST), next.getReport().getStatsForPlayer(next2, MatchEventType.YELLOW_CARD), next.getReport().getStatsForPlayer(next2, MatchEventType.RED_CARD));
                            arrayList4 = arrayList;
                            arrayList4.add(statsPlayerItem2);
                        }
                        arrayList = arrayList4;
                        it3 = it6;
                        archivedMatch2 = archivedMatch7;
                    }
                    arrayList6 = arrayList;
                } else if (next.getHomeResult() == next.getAwayResult()) {
                    hashMap.put("win", "no");
                    hashMap.put("loss", "no");
                    i2 = i7 + 1;
                    arrayList3 = arrayList2;
                    archivedMatch4 = archivedMatch5;
                    i3 = i6;
                    archivedMatch3 = archivedMatch6;
                    i = i8;
                    arrayList3.add(hashMap);
                    it3 = next.getUserPlayers().iterator();
                    while (it3.hasNext()) {
                    }
                    arrayList6 = arrayList;
                } else {
                    hashMap.put("win", "no");
                    hashMap.put("loss", "yes");
                    i3 = i6 + 1;
                    if (archivedMatch5 != null) {
                    }
                    archivedMatch4 = next;
                    arrayList3 = arrayList2;
                    archivedMatch3 = archivedMatch6;
                    i2 = i7;
                    i = i8;
                    arrayList3.add(hashMap);
                    it3 = next.getUserPlayers().iterator();
                    while (it3.hasNext()) {
                    }
                    arrayList6 = arrayList;
                }
            } else {
                i5 += next.getHomeResult();
                i4 += next.getAwayResult();
                if (next.getHomeResult() > next.getAwayResult()) {
                    hashMap.put("win", "no");
                    hashMap.put("loss", "yes");
                    i3 = i6 + 1;
                    if (archivedMatch5 != null) {
                    }
                    archivedMatch4 = next;
                    arrayList3 = arrayList2;
                    archivedMatch3 = archivedMatch6;
                    i2 = i7;
                    i = i8;
                    arrayList3.add(hashMap);
                    it3 = next.getUserPlayers().iterator();
                    while (it3.hasNext()) {
                    }
                    arrayList6 = arrayList;
                } else if (next.getHomeResult() == next.getAwayResult()) {
                    hashMap.put("win", "no");
                    hashMap.put("loss", "no");
                    i2 = i7 + 1;
                    arrayList3 = arrayList2;
                    archivedMatch4 = archivedMatch5;
                    i3 = i6;
                    archivedMatch3 = archivedMatch6;
                    i = i8;
                    arrayList3.add(hashMap);
                    it3 = next.getUserPlayers().iterator();
                    while (it3.hasNext()) {
                    }
                    arrayList6 = arrayList;
                } else {
                    hashMap.put("win", "yes");
                    hashMap.put("loss", "no");
                    i = i8 + 1;
                    if (archivedMatch6 != null) {
                    }
                    archivedMatch3 = next;
                    arrayList3 = arrayList2;
                    archivedMatch4 = archivedMatch5;
                    i3 = i6;
                    i2 = i7;
                    arrayList3.add(hashMap);
                    it3 = next.getUserPlayers().iterator();
                    while (it3.hasNext()) {
                    }
                    arrayList6 = arrayList;
                }
            }
            arrayList5 = arrayList3;
            it4 = it2;
        }
        ArchivedMatch archivedMatch8 = archivedMatch3;
        ArchivedMatch archivedMatch9 = archivedMatch4;
        int i9 = i;
        int i10 = i2;
        int i11 = i3;
        ListView listView = (ListView) findViewById(R.id.matchesLV);
        listView.setAdapter((ListAdapter) new StatsMatchesAdapter(this, 0, arrayList2));
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.winsDrawsLosses);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) findViewById(R.id.noMatchesToShow);
        if (arrayList2.isEmpty()) {
            customFontTextView2.setVisibility(0);
            listView.setVisibility(8);
            customFontTextView.setVisibility(8);
        } else {
            customFontTextView2.setVisibility(8);
            listView.setVisibility(0);
            customFontTextView.setVisibility(0);
            customFontTextView.setText(i9 + "-" + i10 + "-" + i11 + ", " + i4 + ":" + i5);
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.StatsActivity.9
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                StatsPlayerItem statsPlayerItem3 = (StatsPlayerItem) o1;
                StatsPlayerItem statsPlayerItem4 = (StatsPlayerItem) o2;
                if (statsPlayerItem3.getPlayer().getFirstPosition().ordinal() < statsPlayerItem4.getPlayer().getFirstPosition().ordinal()) {
                    return -1;
                }
                return statsPlayerItem3.getPlayer().getFirstPosition().ordinal() > statsPlayerItem4.getPlayer().getFirstPosition().ordinal() ? 1 : 0;
            }
        });
        ArrayList arrayList7 = new ArrayList();
        Iterator it7 = arrayList.iterator();
        while (true) {
            boolean hasNext = it7.hasNext();
            str = AppMeasurementSdk.ConditionalUserProperty.NAME;
            if (!hasNext) {
                break;
            }
            StatsPlayerItem statsPlayerItem3 = (StatsPlayerItem) it7.next();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("position", statsPlayerItem3.getPlayer().getFirstPosition());
            hashMap2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, statsPlayerItem3.getPlayer().getName());
            hashMap2.put("apps", Integer.valueOf(statsPlayerItem3.getApps()));
            hashMap2.put("assists", Integer.valueOf(statsPlayerItem3.getAssists()));
            hashMap2.put("goals", Integer.valueOf(statsPlayerItem3.getGoals()));
            hashMap2.put("yellowCards", Integer.valueOf(statsPlayerItem3.getYellowCards()));
            hashMap2.put("redCards", Integer.valueOf(statsPlayerItem3.getRedCards()));
            arrayList7.add(hashMap2);
        }
        ListView listView2 = (ListView) findViewById(R.id.playersLV);
        StatsPlayersAdapter statsPlayersAdapter = new StatsPlayersAdapter(this, 0, arrayList7);
        this.statsPlayersAdapter = statsPlayersAdapter;
        listView2.setAdapter((ListAdapter) statsPlayersAdapter);
        CustomFontButton customFontButton = (CustomFontButton) findViewById(R.id.sortButton);
        this.sortButton = customFontButton;
        customFontButton.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.StatsActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (StatsActivity.this.statsPlayersAdapter != null) {
                    StatsActivity.this.statsPlayersAdapter.change();
                }
            }
        });
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.icons);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) findViewById(R.id.noPlayersToShow);
        if (arrayList7.isEmpty()) {
            customFontTextView3.setVisibility(0);
            listView2.setVisibility(8);
            linearLayout.setVisibility(8);
            this.sortButton.setVisibility(8);
        } else {
            customFontTextView3.setVisibility(8);
            listView2.setVisibility(0);
            linearLayout.setVisibility(0);
            this.sortButton.setVisibility(0);
        }
        CustomFontTextView customFontTextView4 = (CustomFontTextView) findViewById(R.id.highestWin);
        CustomFontTextView customFontTextView5 = (CustomFontTextView) findViewById(R.id.highestLoss);
        CustomFontTextView customFontTextView6 = (CustomFontTextView) findViewById(R.id.biggestAttendance);
        CustomFontTextView customFontTextView7 = (CustomFontTextView) findViewById(R.id.highestRank);
        CustomFontTextView customFontTextView8 = (CustomFontTextView) findViewById(R.id.lowestRank);
        Iterator<YearRank> it8 = this.ud.getHighestRanks().iterator();
        int i12 = RoomDatabase.MAX_BIND_PARAMETER_CNT;
        while (it8.hasNext()) {
            YearRank next3 = it8.next();
            Iterator<YearRank> it9 = it8;
            if (this.yearsSpinner.getSelectedItemPosition() != 0) {
                StringBuilder sb2 = new StringBuilder();
                str3 = str;
                sb2.append(next3.getYear());
                sb2.append("");
                if (!sb2.toString().equals(this.yearsSpinner.getSelectedItem().toString())) {
                    it8 = it9;
                    str = str3;
                }
            } else {
                str3 = str;
            }
            if (i12 > next3.getRank()) {
                i12 = next3.getRank();
            }
            it8 = it9;
            str = str3;
        }
        String str4 = str;
        customFontTextView7.setText(i12 == 999 ? "-" : i12 + ".");
        int i13 = -1;
        for (Iterator<YearRank> it10 = this.ud.getLowestRanks().iterator(); it10.hasNext(); it10 = it) {
            YearRank next4 = it10.next();
            if (this.yearsSpinner.getSelectedItemPosition() != 0) {
                StringBuilder sb3 = new StringBuilder();
                it = it10;
                sb3.append(next4.getYear());
                sb3.append("");
                if (!sb3.toString().equals(this.yearsSpinner.getSelectedItem().toString())) {
                }
            } else {
                it = it10;
            }
            if (i13 < next4.getRank()) {
                i13 = next4.getRank();
            }
        }
        customFontTextView8.setText(i13 == -1 ? "-" : i13 + ".");
        if (archivedMatch8 != null) {
            if (this.ud.getChosenCountry() == archivedMatch8.getHomeTeam().getCountry()) {
                c2 = 0;
                c3 = 1;
                iArr2 = new int[]{archivedMatch8.getHomeResult(), archivedMatch8.getAwayResult()};
            } else {
                c2 = 0;
                c3 = 1;
                iArr2 = new int[]{archivedMatch8.getAwayResult(), archivedMatch8.getHomeResult()};
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append(iArr2[c2]);
            sb4.append(":");
            sb4.append(iArr2[c3]);
            sb4.append(" (vs ");
            if (this.ud.getChosenCountry() == archivedMatch8.getHomeTeam().getCountry()) {
                name3 = archivedMatch8.getAwayTeam().getName(this);
            } else {
                name3 = archivedMatch8.getHomeTeam().getName(this);
            }
            sb4.append(name3);
            sb4.append(", ");
            sb4.append(archivedMatch8.getDate());
            sb4.append(")");
            customFontTextView4.setText(sb4.toString());
        } else {
            customFontTextView4.setText("-");
        }
        if (archivedMatch9 != null) {
            if (this.ud.getChosenCountry() == archivedMatch9.getHomeTeam().getCountry()) {
                c = 0;
                iArr = new int[]{archivedMatch9.getHomeResult(), archivedMatch9.getAwayResult()};
            } else {
                c = 0;
                iArr = new int[]{archivedMatch9.getAwayResult(), archivedMatch9.getHomeResult()};
            }
            StringBuilder sb5 = new StringBuilder();
            sb5.append(iArr[c]);
            sb5.append(":");
            sb5.append(iArr[1]);
            sb5.append(" (vs ");
            if (this.ud.getChosenCountry() == archivedMatch9.getHomeTeam().getCountry()) {
                name2 = archivedMatch9.getAwayTeam().getName(this);
            } else {
                name2 = archivedMatch9.getHomeTeam().getName(this);
            }
            sb5.append(name2);
            sb5.append(", ");
            sb5.append(archivedMatch9.getDate());
            sb5.append(")");
            customFontTextView5.setText(sb5.toString());
        } else {
            customFontTextView5.setText("-");
        }
        if (archivedMatch2 != null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(archivedMatch2.getAttendance());
            sb6.append(" (vs ");
            if (this.ud.getChosenCountry() == archivedMatch2.getHomeTeam().getCountry()) {
                name = archivedMatch2.getAwayTeam().getName(this);
            } else {
                name = archivedMatch2.getHomeTeam().getName(this);
            }
            sb6.append(name);
            sb6.append(", ");
            sb6.append(archivedMatch2.getDate());
            sb6.append(")");
            customFontTextView6.setText(sb6.toString());
        } else {
            customFontTextView6.setText("-");
        }
        ArrayList arrayList8 = new ArrayList();
        for (Trophy trophy : this.ud.getTrophies()) {
            if (this.yearsSpinner.getSelectedItemPosition() != 0) {
                if (!(trophy.getYear() + "").equals(this.yearsSpinner.getSelectedItem().toString())) {
                    str2 = str4;
                    str4 = str2;
                }
            }
            HashMap hashMap3 = new HashMap();
            if (this.yearsSpinner.getSelectedItemPosition() == 0) {
                str2 = str4;
                hashMap3.put(str2, getString(getResources().getIdentifier(trophy.getCompetitionId().toLowerCase(new Locale("en")), "string", getPackageName())) + " (" + trophy.getYear() + ")");
            } else {
                str2 = str4;
                hashMap3.put(str2, getString(getResources().getIdentifier(trophy.getCompetitionId().toLowerCase(new Locale("en")), "string", getPackageName())));
            }
            arrayList8.add(hashMap3);
            str4 = str2;
        }
        ListView listView3 = (ListView) findViewById(R.id.trophiesList);
        listView3.setAdapter((ListAdapter) new SimpleAdapter(this, arrayList8, R.layout.list_item_trophy, new String[]{str4}, new int[]{R.id.name}));
        CustomFontTextView customFontTextView9 = (CustomFontTextView) findViewById(R.id.noTrophiesToShow);
        if (arrayList8.isEmpty()) {
            customFontTextView9.setVisibility(0);
            listView3.setVisibility(8);
        } else {
            customFontTextView9.setVisibility(8);
            listView3.setVisibility(0);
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
