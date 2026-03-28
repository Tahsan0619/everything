package pl.mkrstudio.truefootballnm.activities;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.shaded.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.StringTokenizer;
import java.util.Vector;
import org.shaded.apache.http.HttpStatus;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.adapters.PagerAdapter;
import pl.mkrstudio.truefootballnm.dialogs.InterviewDialog;
import pl.mkrstudio.truefootballnm.enums.CompetitionType;
import pl.mkrstudio.truefootballnm.enums.Skill;
import pl.mkrstudio.truefootballnm.fragments.ConfidenceFragment;
import pl.mkrstudio.truefootballnm.fragments.FixturesFragment;
import pl.mkrstudio.truefootballnm.fragments.InboxFragment;
import pl.mkrstudio.truefootballnm.generators.PlayerGenerator;
import pl.mkrstudio.truefootballnm.helpers.AchievementHelper;
import pl.mkrstudio.truefootballnm.helpers.CompetitionHelper;
import pl.mkrstudio.truefootballnm.helpers.DataBaseHelper;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.helpers.MessageHelper;
import pl.mkrstudio.truefootballnm.helpers.StringHelper;
import pl.mkrstudio.truefootballnm.objects.Draw;
import pl.mkrstudio.truefootballnm.objects.Interview;
import pl.mkrstudio.truefootballnm.objects.JobOffer;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Message;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.competitions.Competition;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class MainMenuActivity extends FragmentActivity implements TabHost.OnTabChangeListener, ViewPager.OnPageChangeListener {
    public static Draw draw;
    public static Match todayMatch;
    View cfrView;
    Button continueButton;
    List<Fragment> fragments;
    View ifrView;
    InterstitialAd interstitial;
    View ofrView;
    ViewPager pager;
    PagerAdapter pagerAdapter;
    TabHost tabHost;
    UserData ud;
    ViewFlipper viewFlipper;
    HashMap<String, TabInfo> mapTabInfo = new HashMap<>();
    List<Draw> drawsToShow = new ArrayList();
    List<Match> matchesToMakeSelections = new ArrayList();
    Competition competitionToMakeSelections = null;
    Interview interviewToMake = null;
    boolean newJobOffer = false;
    boolean loadedOrNew = true;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int arg0, float arg1, int arg2) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.viewFlipper.getDisplayedChild() > 0) {
            this.viewFlipper.setDisplayedChild(0);
            return;
        }
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.dialog_are_you_sure);
        ((CustomFontTextView) dialog.findViewById(R.id.content)).setText(R.string.returnToMainMenu);
        ((Button) dialog.findViewById(R.id.yes)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                Intent launchIntentForPackage = MainMenuActivity.this.getBaseContext().getPackageManager().getLaunchIntentForPackage(MainMenuActivity.this.getBaseContext().getPackageName());
                launchIntentForPackage.addFlags(67108864);
                MainMenuActivity.this.startActivity(launchIntentForPackage);
            }
        });
        ((Button) dialog.findViewById(R.id.no)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.getCustomConfig(newBase));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_main_menu);
        if (StartActivity.interstitial != null) {
            StartActivity.interstitial.show(this);
        }
        InterstitialAd.load(this, "ca-app-pub-1066342364129157/3854770227", new AdRequest.Builder().build(), new InterstitialAdLoadCallback() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.3
            @Override // com.google.android.gms.ads.AdLoadCallback
            public void onAdLoaded(InterstitialAd interstitialAd) {
                MainMenuActivity.this.interstitial = interstitialAd;
                Log.i("TFNM", "onAdLoaded");
            }

            @Override // com.google.android.gms.ads.AdLoadCallback
            public void onAdFailedToLoad(LoadAdError loadAdError) {
                Log.d("TFNM", loadAdError.toString());
                MainMenuActivity.this.interstitial = null;
            }
        });
        initialiseTabHost(savedInstanceState);
        if (savedInstanceState != null) {
            this.tabHost.setCurrentTabByTag(savedInstanceState.getString("tab"));
        }
        initialisePaging();
        this.viewFlipper = (ViewFlipper) findViewById(R.id.viewFlipper);
        UserData userData = (UserData) getApplication();
        this.ud = userData;
        showDate(userData.getTime().getDateString());
        Button button = (Button) findViewById(R.id.continueButton);
        this.continueButton = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (MainMenuActivity.this.ud.isGameOver()) {
                    final Dialog dialog = new Dialog(this);
                    dialog.requestWindowFeature(1);
                    dialog.setContentView(R.layout.dialog_alert);
                    ((CustomFontTextView) dialog.findViewById(R.id.content)).setText(R.string.fired);
                    ((Button) dialog.findViewById(R.id.ok)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.4.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View arg02) {
                            dialog.cancel();
                        }
                    });
                    dialog.show();
                    return;
                }
                MainMenuActivity.this.new ProgressTask(this).execute(new String[0]);
            }
        });
        setTextScale(this.continueButton);
        Button button2 = (Button) findViewById(R.id.competitionsButton);
        button2.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.viewFlipper.setDisplayedChild(1);
            }
        });
        setTextScale(button2);
        Button button3 = (Button) findViewById(R.id.worldRankingButton);
        button3.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.startActivity(new Intent(MainMenuActivity.this, (Class<?>) RankingActivity.class));
            }
        });
        setTextScale(button3);
        Button button4 = (Button) findViewById(R.id.opponentsButton);
        button4.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.startActivity(new Intent(MainMenuActivity.this, (Class<?>) OpponentsActivity.class));
            }
        });
        setTextScale(button4);
        Button button5 = (Button) findViewById(R.id.friendliesButton);
        button5.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.startActivity(new Intent(MainMenuActivity.this, (Class<?>) FriendliesActivity.class));
            }
        });
        setTextScale(button5);
        Button button6 = (Button) findViewById(R.id.federationButton);
        button6.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.startActivity(new Intent(MainMenuActivity.this, (Class<?>) FederationActivity.class));
            }
        });
        setTextScale(button6);
        Button button7 = (Button) findViewById(R.id.statsButton);
        button7.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.startActivity(new Intent(MainMenuActivity.this, (Class<?>) StatsActivity.class));
            }
        });
        setTextScale(button7);
        Button button8 = (Button) findViewById(R.id.tacticsButton);
        button8.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.startActivity(new Intent(MainMenuActivity.this, (Class<?>) TacticsActivity.class));
            }
        });
        setTextScale(button8);
        Button button9 = (Button) findViewById(R.id.trainingButton);
        button9.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.12
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.startActivity(new Intent(MainMenuActivity.this, (Class<?>) TrainingActivity.class));
            }
        });
        setTextScale(button9);
        Button button10 = (Button) findViewById(R.id.jobOffersButton);
        button10.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.startActivity(new Intent(MainMenuActivity.this, (Class<?>) JobOffersActivity.class));
            }
        });
        setTextScale(button10);
        Button button11 = (Button) findViewById(R.id.u21Button);
        button11.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.14
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.startActivity(new Intent(MainMenuActivity.this, (Class<?>) U21Activity.class));
            }
        });
        setTextScale(button11);
        Button button12 = (Button) findViewById(R.id.achievementsButton);
        button12.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.15
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.startActivity(new Intent(MainMenuActivity.this, (Class<?>) AchievementsActivity.class));
            }
        });
        setTextScale(button12);
        Button button13 = (Button) findViewById(R.id.settingsButton);
        button13.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.16
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.startActivity(new Intent(MainMenuActivity.this, (Class<?>) SettingsActivity.class));
            }
        });
        setTextScale(button13);
        Button button14 = (Button) findViewById(R.id.saveGameButton);
        button14.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.17
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                MainMenuActivity.this.startActivityForResult(new Intent(MainMenuActivity.this, (Class<?>) SaveGameActivity.class), 3);
            }
        });
        setTextScale(button14);
        Button button15 = (Button) findViewById(R.id.squadButton);
        button15.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.18
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                Intent intent = new Intent(MainMenuActivity.this, (Class<?>) SquadActivity.class);
                intent.putExtra("matchToday", false);
                MainMenuActivity.this.startActivity(intent);
            }
        });
        setTextScale(button15);
        initCompetitionButtons();
    }

    void setTextScale(Button button) {
        if (button.getText().length() > 24) {
            button.setTextScaleX(0.7f);
            return;
        }
        if (button.getText().length() > 22) {
            button.setTextScaleX(0.75f);
            return;
        }
        if (button.getText().length() > 20) {
            button.setTextScaleX(0.8f);
        } else if (button.getText().length() > 18) {
            button.setTextScaleX(0.85f);
        } else if (button.getText().length() > 16) {
            button.setTextScaleX(0.9f);
        }
    }

    void initCompetitionButtons() {
        UserData userData;
        boolean z;
        final UserData userData2 = (UserData) getApplication();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.competitionButtonsLayout);
        linearLayout.removeAllViews();
        Button button = (Button) findViewById(R.id.competitionsButton);
        if (userData2.getCompetitions().isEmpty()) {
            button.setEnabled(false);
            return;
        }
        HashMap hashMap = new HashMap();
        for (Competition competition : userData2.getCompetitions()) {
            Integer zone = CompetitionHelper.getZone(competition.getId());
            if (hashMap.get(zone) == null) {
                hashMap.put(zone, new ArrayList());
            }
            ((List) hashMap.get(zone)).add(competition);
        }
        button.setEnabled(true);
        ArrayList<Integer> arrayList = new ArrayList();
        if (hashMap.keySet().contains(0)) {
            arrayList.add(0);
        }
        if (hashMap.keySet().contains(Integer.valueOf(userData2.getChosenCountry().getContinent().getId()))) {
            arrayList.add(Integer.valueOf(userData2.getChosenCountry().getContinent().getId()));
        }
        for (int i = 1; i <= 6; i++) {
            if (hashMap.keySet().contains(Integer.valueOf(i)) && !arrayList.contains(Integer.valueOf(i))) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        for (Integer num : arrayList) {
            Collections.sort((List) hashMap.get(num), new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.19
                @Override // java.util.Comparator
                public int compare(Object o1, Object o2) {
                    boolean doesTeamCompete = ((Competition) o1).doesTeamCompete(userData2.getChosenCountry().getNationalTeam());
                    boolean doesTeamCompete2 = ((Competition) o2).doesTeamCompete(userData2.getChosenCountry().getNationalTeam());
                    if (!doesTeamCompete || doesTeamCompete2) {
                        return (doesTeamCompete2 || !doesTeamCompete) ? 0 : 1;
                    }
                    return -1;
                }
            });
            ViewGroup viewGroup = null;
            View inflate = View.inflate(this, R.layout.competition_button_divider, null);
            ((TextView) inflate.findViewById(R.id.zone_label)).setText(StringHelper.getZoneName(num, this));
            linearLayout.addView(inflate);
            for (final Competition competition2 : (List) hashMap.get(num)) {
                Button button2 = (Button) getLayoutInflater().inflate(R.layout.button, viewGroup);
                if (competition2.doesTeamCompete(userData2.getChosenCountry().getNationalTeam())) {
                    userData = userData2;
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), Bitmap.createScaledBitmap(((BitmapDrawable) getResources().getDrawable(getResources().getIdentifier(userData2.getChosenCountry().getCode().toLowerCase(new Locale("en")) + "_big", "drawable", getPackageName()))).getBitmap(), (int) TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()), true));
                    button2.setCompoundDrawablesWithIntrinsicBounds(bitmapDrawable, (Drawable) null, bitmapDrawable, (Drawable) null);
                    z = true;
                } else {
                    userData = userData2;
                    z = false;
                }
                button2.setBackgroundResource(R.layout.shape_button);
                button2.setText(getString(getResources().getIdentifier(competition2.getId().toLowerCase(new Locale("en")), "string", getPackageName())));
                final Button button3 = (Button) getLayoutInflater().inflate(R.layout.button, (ViewGroup) null);
                button3.setText(R.string.fixturesAndTables);
                button3.setBackgroundResource(R.layout.shape_button_green);
                final Button button4 = (Button) getLayoutInflater().inflate(R.layout.button, (ViewGroup) null);
                button4.setText(R.string.playerStats);
                button4.setBackgroundResource(R.layout.shape_button_green);
                button2.setVisibility(0);
                button2.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) getResources().getDimension(R.dimen.button_height)));
                button3.setVisibility(8);
                button4.setVisibility(8);
                button2.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.20
                    @Override // android.view.View.OnClickListener
                    public void onClick(View arg0) {
                        if (button3.getVisibility() == 0) {
                            button3.setVisibility(8);
                            button4.setVisibility(8);
                        } else {
                            button3.setVisibility(0);
                            button4.setVisibility(0);
                        }
                    }
                });
                button3.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.21
                    @Override // android.view.View.OnClickListener
                    public void onClick(View arg0) {
                        Intent intent = new Intent(MainMenuActivity.this, (Class<?>) FixturesTablesActivity.class);
                        intent.putExtra("competition", competition2.getId());
                        MainMenuActivity.this.startActivity(intent);
                    }
                });
                button4.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.22
                    @Override // android.view.View.OnClickListener
                    public void onClick(View arg0) {
                        Intent intent = new Intent(MainMenuActivity.this, (Class<?>) PlayerStatsActivity.class);
                        intent.putExtra("competition", competition2.getId());
                        MainMenuActivity.this.startActivity(intent);
                    }
                });
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.setMargins(0, 2, 0, 2);
                linearLayout.addView(button2, layoutParams);
                linearLayout.addView(button3, layoutParams);
                if (z || competition2.getId().equals("INTERCONTINENTAL_CUP") || competition2.getId().equals("WORLD_CUP")) {
                    linearLayout.addView(button4, layoutParams);
                }
                viewGroup = null;
                userData2 = userData;
            }
            UserData userData3 = userData2;
            View view = new View(this);
            view.setMinimumHeight(num.equals(arrayList.get(arrayList.size() - 1)) ? HttpStatus.SC_MULTIPLE_CHOICES : 50);
            linearLayout.addView(view);
            userData2 = userData3;
        }
    }

    void showDate(String date) {
        ((CustomFontTextView) findViewById(R.id.time)).setText(date);
    }

    void initialisePaging() {
        Vector vector = new Vector();
        this.fragments = vector;
        vector.add(Fragment.instantiate(this, FixturesFragment.class.getName()));
        this.fragments.add(Fragment.instantiate(this, InboxFragment.class.getName()));
        this.fragments.add(Fragment.instantiate(this, ConfidenceFragment.class.getName()));
        this.pagerAdapter = new PagerAdapter(super.getSupportFragmentManager(), this.fragments);
        ViewPager viewPager = (ViewPager) super.findViewById(R.id.pager);
        this.pager = viewPager;
        viewPager.setOffscreenPageLimit(3);
        this.pager.setAdapter(this.pagerAdapter);
        this.pager.setOnPageChangeListener(this);
    }

    void initialiseTabHost(Bundle args) {
        TabHost tabHost = (TabHost) findViewById(android.R.id.tabhost);
        this.tabHost = tabHost;
        tabHost.setup();
        UserData userData = (UserData) getApplication();
        this.ud = userData;
        Iterator<Message> it = userData.getMessages().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!it.next().isRead()) {
                i++;
            }
        }
        TabHost tabHost2 = this.tabHost;
        TabHost.TabSpec indicator = tabHost2.newTabSpec("Tab1").setIndicator(getView(getString(R.string.fixtures)));
        TabInfo tabInfo = new TabInfo("Tab1", FixturesFragment.class, args);
        AddTab(this, tabHost2, indicator, tabInfo);
        this.mapTabInfo.put(tabInfo.tag, tabInfo);
        TabHost tabHost3 = this.tabHost;
        TabHost.TabSpec indicator2 = tabHost3.newTabSpec("Tab2").setIndicator(getView(getString(R.string.inbox) + " (" + i + ")"));
        TabInfo tabInfo2 = new TabInfo("Tab2", InboxFragment.class, args);
        AddTab(this, tabHost3, indicator2, tabInfo2);
        this.mapTabInfo.put(tabInfo2.tag, tabInfo2);
        TabHost tabHost4 = this.tabHost;
        TabHost.TabSpec indicator3 = tabHost4.newTabSpec("Tab3").setIndicator(getView(getString(R.string.confidence)));
        TabInfo tabInfo3 = new TabInfo("Tab3", ConfidenceFragment.class, args);
        AddTab(this, tabHost4, indicator3, tabInfo3);
        this.mapTabInfo.put(tabInfo3.tag, tabInfo3);
        this.tabHost.setOnTabChangedListener(this);
        TabWidget tabWidget = this.tabHost.getTabWidget();
        CustomFontTextView customFontTextView = (CustomFontTextView) ((LinearLayout) tabWidget.getChildTabViewAt(1)).getChildAt(0);
        customFontTextView.setTextSize((int) (getResources().getDimension(R.dimen.text_size_12) / getResources().getDisplayMetrics().density));
        if (customFontTextView.getText().length() > 18) {
            customFontTextView.setTextScaleX(0.75f);
        } else if (customFontTextView.getText().length() > 16) {
            customFontTextView.setTextScaleX(0.8f);
        } else if (customFontTextView.getText().length() > 14) {
            customFontTextView.setTextScaleX(0.85f);
        } else if (customFontTextView.getText().length() > 12) {
            customFontTextView.setTextScaleX(0.9f);
        }
        CustomFontTextView customFontTextView2 = (CustomFontTextView) ((LinearLayout) tabWidget.getChildTabViewAt(2)).getChildAt(0);
        customFontTextView2.setTextSize((int) (getResources().getDimension(R.dimen.text_size_12) / getResources().getDisplayMetrics().density));
        if (customFontTextView2.getText().length() > 18) {
            customFontTextView2.setTextScaleX(0.75f);
        } else if (customFontTextView2.getText().length() > 16) {
            customFontTextView2.setTextScaleX(0.8f);
        } else if (customFontTextView2.getText().length() > 14) {
            customFontTextView2.setTextScaleX(0.85f);
        } else if (customFontTextView2.getText().length() > 12) {
            customFontTextView2.setTextScaleX(0.9f);
        }
        ((CustomFontTextView) ((LinearLayout) tabWidget.getChildTabViewAt(0)).getChildAt(0)).setTextSize((int) (getResources().getDimension(R.dimen.text_size_12) / getResources().getDisplayMetrics().density));
    }

    View getView(String text) {
        View inflate = LayoutInflater.from(this).inflate(R.layout.tabs_layout, (ViewGroup) null);
        ((CustomFontTextView) inflate.findViewById(R.id.tabsText)).setText(text);
        return inflate;
    }

    static void AddTab(MainMenuActivity activity, TabHost tabHost, TabHost.TabSpec tabSpec, TabInfo tabInfo) {
        Objects.requireNonNull(activity);
        tabSpec.setContent(activity.new TabFactory(activity));
        tabHost.addTab(tabSpec);
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(String tag) {
        this.pager.setCurrentItem(this.tabHost.getCurrentTab());
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int arg0) {
        this.tabHost.setCurrentTab(arg0);
    }

    class TabInfo {
        Bundle args;
        Class<?> clss;
        Fragment fragment;
        String tag;

        TabInfo(String tag, Class<?> clazz, Bundle args) {
            this.tag = tag;
            this.clss = clazz;
            this.args = args;
        }
    }

    class TabFactory implements TabHost.TabContentFactory {
        final Context mContext;

        public TabFactory(Context context) {
            this.mContext = context;
        }

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String tag) {
            View view = new View(this.mContext);
            view.setBackgroundColor(-16711681);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    public void updateNextMatches() {
        this.ud = (UserData) getApplication();
        FixturesFragment fixturesFragment = (FixturesFragment) this.fragments.get(0);
        if (this.ofrView == null) {
            this.ofrView = fixturesFragment.getView();
        }
        View view = this.ofrView;
        if (view != null) {
            fixturesFragment.showNextMatches(this.ud, view);
        }
    }

    public void updateConfidences() {
        this.ud = (UserData) getApplication();
        ConfidenceFragment confidenceFragment = (ConfidenceFragment) this.fragments.get(2);
        if (this.cfrView == null) {
            this.cfrView = confidenceFragment.getView();
        }
        View view = this.cfrView;
        if (view != null) {
            confidenceFragment.showConfidences(this.ud, view);
        }
    }

    public void updateNumberOfUnreadMessages(boolean refresh) {
        this.ud = (UserData) getApplication();
        int i = 0;
        CustomFontTextView customFontTextView = (CustomFontTextView) ((LinearLayout) this.tabHost.getTabWidget().getChildTabViewAt(1)).getChildAt(0);
        Iterator<Message> it = this.ud.getMessages().iterator();
        while (it.hasNext()) {
            if (!it.next().isRead()) {
                i++;
            }
        }
        customFontTextView.setText(getString(R.string.inbox) + " (" + i + ")");
        if (refresh) {
            InboxFragment inboxFragment = (InboxFragment) this.fragments.get(1);
            inboxFragment.sortMessages(this.ud);
            if (this.ifrView == null) {
                this.ifrView = inboxFragment.getView();
            }
            View view = this.ifrView;
            if (view != null) {
                inboxFragment.showMessageList(this.ud, view);
                inboxFragment.attachListener(this.ud, this.ifrView);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        InterstitialAd interstitialAd;
        if (requestCode == 1) {
            if (resultCode == -1) {
                if (!this.drawsToShow.isEmpty()) {
                    this.ud.getMessages().add(MessageHelper.buildGroupRivalsKnownArticle(this.ud.getTime().getDateString(), draw, this, this.ud.getChosenCountry()));
                    draw = this.drawsToShow.get(0);
                    this.drawsToShow.remove(0);
                    startActivityForResult(new Intent(this, (Class<?>) DrawActivity.class), 1);
                } else if (!this.matchesToMakeSelections.isEmpty()) {
                    openCallUpsActivity(this.matchesToMakeSelections);
                } else {
                    Competition competition = this.competitionToMakeSelections;
                    if (competition != null) {
                        openCallUpsActivity(competition);
                    } else {
                        this.ud.getMessages().add(MessageHelper.buildGroupRivalsKnownArticle(this.ud.getTime().getDateString(), draw, this, this.ud.getChosenCountry()));
                        showAchievements();
                        showTrophies();
                        updateNextMatches();
                        updateNumberOfUnreadMessages(true);
                        updateConfidences();
                        initCompetitionButtons();
                        showDate(this.ud.getTime().getDateString());
                        Interview interview = this.interviewToMake;
                        if (interview != null) {
                            openInterview(interview);
                        } else if (this.newJobOffer) {
                            startActivity(new Intent(this, (Class<?>) JobOffersActivity.class));
                            this.newJobOffer = false;
                        }
                    }
                }
            }
        } else if (requestCode == 2 && resultCode == -1) {
            this.ud.setSelectionsMade(true);
            this.matchesToMakeSelections.clear();
            this.competitionToMakeSelections = null;
            updateNextMatches();
            updateNumberOfUnreadMessages(true);
            updateConfidences();
            initCompetitionButtons();
            showDate(this.ud.getTime().getDateString());
        }
        if (requestCode == 3 && resultCode == 2 && (interstitialAd = this.interstitial) != null) {
            interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.23
                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdDismissedFullScreenContent() {
                    InterstitialAd.load(MainMenuActivity.this, "ca-app-pub-1066342364129157/3854770227", new AdRequest.Builder().build(), new InterstitialAdLoadCallback() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.23.1
                        @Override // com.google.android.gms.ads.AdLoadCallback
                        public void onAdLoaded(InterstitialAd interstitialAd2) {
                            MainMenuActivity.this.interstitial = interstitialAd2;
                            Log.i("TFNM", "onAdLoaded");
                        }

                        @Override // com.google.android.gms.ads.AdLoadCallback
                        public void onAdFailedToLoad(LoadAdError loadAdError) {
                            Log.d("TFNM", loadAdError.toString());
                            MainMenuActivity.this.interstitial = null;
                        }
                    });
                }
            });
            this.interstitial.show(this);
        }
    }

    void openInterview(final Interview interview) {
        InterviewDialog interviewDialog = new InterviewDialog(this, interview, this.ud);
        interviewDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.24
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface arg0) {
                MainMenuActivity.this.updateConfidences();
                MainMenuActivity.this.showAchievements();
                AchievementHelper.setAchievementResult(20, MainMenuActivity.this.ud.getFederationConfidence(), this);
                AchievementHelper.setAchievementResult(17, MainMenuActivity.this.ud.getFansConfidence(), this);
                AchievementHelper.setAchievementResult(9, MainMenuActivity.this.ud.getMaximumMoraleOfPlayer(), this);
                MainMenuActivity.this.ud.getInterviews().remove(interview);
                MainMenuActivity.this.interviewToMake = null;
            }
        });
        interviewDialog.show();
    }

    void showTrophies() {
        int i;
        SharedPreferences sharedPreferences = getSharedPreferences("trophies", 0);
        int i2 = 1;
        if (sharedPreferences.getBoolean("new_trophy", true)) {
            int i3 = sharedPreferences.getInt("trophies_size", 0);
            int i4 = 0;
            while (i4 < i3) {
                StringTokenizer stringTokenizer = new StringTokenizer(sharedPreferences.getString("trophies_" + i4, null), ";");
                String nextToken = stringTokenizer.nextToken();
                String nextToken2 = stringTokenizer.nextToken();
                String nextToken3 = stringTokenizer.nextToken();
                String nextToken4 = stringTokenizer.nextToken();
                String nextToken5 = stringTokenizer.nextToken();
                if (stringTokenizer.nextToken().equals("false")) {
                    final Dialog dialog = new Dialog(this);
                    dialog.requestWindowFeature(i2);
                    dialog.setContentView(R.layout.dialog_new_trophy);
                    CustomFontTextView customFontTextView = (CustomFontTextView) dialog.findViewById(R.id.trophy);
                    Button button = (Button) dialog.findViewById(R.id.ok);
                    StringBuilder sb = new StringBuilder();
                    i = i3;
                    sb.append(" - ");
                    sb.append(StringHelper.getCompetitionName(nextToken2, this));
                    sb.append(" (");
                    sb.append(nextToken4);
                    sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    sb.append(getString(R.string.points2));
                    sb.append(")\n");
                    customFontTextView.setText(sb.toString());
                    button.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.25
                        @Override // android.view.View.OnClickListener
                        public void onClick(View arg0) {
                            dialog.dismiss();
                        }
                    });
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putString("trophies_" + i4, nextToken + ";" + nextToken2 + ";" + nextToken3 + ";" + nextToken4 + ";" + nextToken5 + ";true");
                    edit.commit();
                    dialog.show();
                } else {
                    i = i3;
                }
                i4++;
                i3 = i;
                i2 = 1;
            }
        }
        SharedPreferences.Editor edit2 = sharedPreferences.edit();
        edit2.putBoolean("new_trophy", false);
        edit2.commit();
    }

    void showAchievements() {
        List<String> achievementsToShow = AchievementHelper.getAchievementsToShow(this);
        if (achievementsToShow.isEmpty()) {
            return;
        }
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.dialog_achievement_unlocked);
        CustomFontTextView customFontTextView = (CustomFontTextView) dialog.findViewById(R.id.achievements);
        Button button = (Button) dialog.findViewById(R.id.ok);
        for (String str : achievementsToShow) {
            StringBuilder sb = new StringBuilder();
            sb.append(" - ");
            sb.append(getString(getResources().getIdentifier("achievement" + str, "string", getPackageName())));
            sb.append("\n");
            customFontTextView.append(sb.toString());
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.MainMenuActivity.26
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    void openCallUpsActivity(List<Match> matchesToMakeSelections) {
        Intent intent = new Intent(this, (Class<?>) CallUpsActivity.class);
        String str = new String("");
        int i = 3;
        int i2 = -1;
        if (matchesToMakeSelections.size() > 1) {
            int i3 = 0;
            while (i3 < matchesToMakeSelections.size()) {
                if (matchesToMakeSelections.get(i3).getCompetition() == null) {
                    if (i2 < 0) {
                        i2 = 0;
                    }
                } else if (matchesToMakeSelections.get(i3).getCompetition().getType() == CompetitionType.FRIENDLY_CUP || matchesToMakeSelections.get(i3).getCompetition().getType() == CompetitionType.REGIONAL_CUP_QUALIFICATION) {
                    if (i2 < 1) {
                        i2 = 1;
                    }
                } else if (matchesToMakeSelections.get(i3).getCompetition().getType() == CompetitionType.REGIONAL_CUP || matchesToMakeSelections.get(i3).getCompetition().getType() == CompetitionType.CONTINENTAL_CUP) {
                    if (i2 < 2) {
                        i2 = 2;
                    }
                } else if ((matchesToMakeSelections.get(i3).getCompetition().getType() == CompetitionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION || matchesToMakeSelections.get(i3).getCompetition().getType() == CompetitionType.WORLD_CUP_QUALIFICATION) && i2 < 3) {
                    i2 = 3;
                }
                str = ((str + getString(getResources().getIdentifier(matchesToMakeSelections.get(i3).getHomeTeam().getCountry().getCode().toUpperCase(new Locale("en")), "string", getPackageName()))) + " - ") + getString(getResources().getIdentifier(matchesToMakeSelections.get(i3).getAwayTeam().getCountry().getCode().toUpperCase(new Locale("en")), "string", getPackageName()));
                i3++;
                if (i3 < matchesToMakeSelections.size()) {
                    str = str + ", ";
                }
            }
            intent.putExtra("matches", str);
        } else {
            if (matchesToMakeSelections.get(0).getCompetition() == null) {
                i = 0;
            } else if (matchesToMakeSelections.get(0).getCompetition().getType() == CompetitionType.FRIENDLY_CUP || matchesToMakeSelections.get(0).getCompetition().getType() == CompetitionType.REGIONAL_CUP_QUALIFICATION) {
                i = 1;
            } else if (matchesToMakeSelections.get(0).getCompetition().getType() == CompetitionType.REGIONAL_CUP || matchesToMakeSelections.get(0).getCompetition().getType() == CompetitionType.CONTINENTAL_CUP) {
                i = 2;
            } else if (matchesToMakeSelections.get(0).getCompetition().getType() != CompetitionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION && matchesToMakeSelections.get(0).getCompetition().getType() != CompetitionType.WORLD_CUP_QUALIFICATION) {
                i = -1;
            }
            intent.putExtra("match", ((str + getString(getResources().getIdentifier(matchesToMakeSelections.get(0).getHomeTeam().getCountry().getCode().toUpperCase(new Locale("en")), "string", getPackageName()))) + " - ") + getString(getResources().getIdentifier(matchesToMakeSelections.get(0).getAwayTeam().getCountry().getCode().toUpperCase(new Locale("en")), "string", getPackageName())));
            i2 = i;
        }
        intent.putExtra("importance", i2);
        startActivityForResult(intent, 2);
    }

    void openCallUpsActivity(Competition competitionToMakeSelections) {
        int i;
        Intent intent = new Intent(this, (Class<?>) CallUpsActivity.class);
        intent.putExtra("competition", getString(getResources().getIdentifier(competitionToMakeSelections.getId().toLowerCase(new Locale("en")), "string", getPackageName())));
        if (competitionToMakeSelections.getType() == CompetitionType.WORLD_CUP) {
            i = 5;
        } else if (competitionToMakeSelections.getType() == CompetitionType.CONTINENTAL_CHAMPIONSHIP) {
            i = 4;
        } else if (competitionToMakeSelections.getType() == CompetitionType.CONTINENTAL_CUP || competitionToMakeSelections.getType() == CompetitionType.REGIONAL_CUP) {
            i = 2;
        } else {
            i = competitionToMakeSelections.getType() == CompetitionType.FRIENDLY_CUP ? 1 : -1;
        }
        intent.putExtra("importance", i);
        startActivityForResult(intent, 2);
    }

    public class ProgressTask extends AsyncTask<String, Void, Boolean> {
        MainMenuActivity context;
        private Dialog dialog;
        private boolean matchToday = false;
        private byte event = 0;

        public ProgressTask(MainMenuActivity activity) {
            this.context = activity;
            this.dialog = new Dialog(activity);
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.dialog.requestWindowFeature(1);
            this.dialog.setContentView(R.layout.dialog_loading);
            this.dialog.setCancelable(false);
            this.dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            this.dialog.show();
            ((CustomFontTextView) this.dialog.findViewById(R.id.loadingTV)).setText(R.string.loading);
            MainMenuActivity.this.continueButton.setEnabled(false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(final Boolean success) {
            try {
                this.dialog.dismiss();
                this.dialog = null;
            } catch (Exception unused) {
            }
            if (MainMenuActivity.todayMatch != null) {
                if (MainMenuActivity.todayMatch.getHomeTeam() == MainMenuActivity.this.ud.getChosenCountry().getNationalTeam()) {
                    if (MainMenuActivity.todayMatch.getAwayTeam().getCountry().getGenerationStage() == 0) {
                        DataBaseHelper dataBaseHelper = new DataBaseHelper(this.context, null);
                        try {
                            dataBaseHelper.copyDataBase();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        dataBaseHelper.open();
                        PlayerGenerator.generatePlayersForCountry(dataBaseHelper, MainMenuActivity.todayMatch.getAwayTeam().getCountry(), this.context, 30, Skill.TOP, MainMenuActivity.this.ud.getZones(), false, MainMenuActivity.this.ud.getEditedData(), MainMenuActivity.this.ud.isRandomNames());
                        dataBaseHelper.close();
                        MainMenuActivity.todayMatch.getAwayTeam().getCountry().setGenerationStage((byte) 1);
                    }
                    MainMenuActivity.todayMatch.getAwayTeam().makeSelections();
                    MainMenuActivity.todayMatch.getAwayTeam().makeStartingLineup(MainMenuActivity.todayMatch.getCompetition(), MainMenuActivity.todayMatch.getAwayTeam().getTactics());
                } else {
                    if (MainMenuActivity.todayMatch.getHomeTeam().getCountry().getGenerationStage() == 0) {
                        DataBaseHelper dataBaseHelper2 = new DataBaseHelper(this.context, null);
                        try {
                            dataBaseHelper2.copyDataBase();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        dataBaseHelper2.open();
                        PlayerGenerator.generatePlayersForCountry(dataBaseHelper2, MainMenuActivity.todayMatch.getHomeTeam().getCountry(), this.context, 30, Skill.TOP, MainMenuActivity.this.ud.getZones(), false, MainMenuActivity.this.ud.getEditedData(), MainMenuActivity.this.ud.isRandomNames());
                        dataBaseHelper2.close();
                        MainMenuActivity.todayMatch.getHomeTeam().getCountry().setGenerationStage((byte) 1);
                    }
                    MainMenuActivity.todayMatch.getHomeTeam().makeSelections();
                    MainMenuActivity.todayMatch.getHomeTeam().makeStartingLineup(MainMenuActivity.todayMatch.getCompetition(), MainMenuActivity.todayMatch.getHomeTeam().getTactics());
                }
                Intent intent = new Intent(MainMenuActivity.this, (Class<?>) SquadActivity.class);
                intent.putExtra("matchToday", true);
                intent.putExtra("homeCountryCode", MainMenuActivity.todayMatch.getHomeTeam().getCountry().getCode());
                intent.putExtra("awayCountryCode", MainMenuActivity.todayMatch.getAwayTeam().getCountry().getCode());
                MainMenuActivity.this.startActivity(intent);
            } else if (!MainMenuActivity.this.drawsToShow.isEmpty()) {
                MainMenuActivity.draw = MainMenuActivity.this.drawsToShow.get(0);
                MainMenuActivity.this.drawsToShow.remove(0);
                MainMenuActivity.this.startActivityForResult(new Intent(MainMenuActivity.this, (Class<?>) DrawActivity.class), 1);
            } else if (!MainMenuActivity.this.matchesToMakeSelections.isEmpty()) {
                MainMenuActivity mainMenuActivity = MainMenuActivity.this;
                mainMenuActivity.openCallUpsActivity(mainMenuActivity.matchesToMakeSelections);
            } else if (MainMenuActivity.this.competitionToMakeSelections != null) {
                MainMenuActivity mainMenuActivity2 = MainMenuActivity.this;
                mainMenuActivity2.openCallUpsActivity(mainMenuActivity2.competitionToMakeSelections);
            } else {
                MainMenuActivity.this.showAchievements();
                MainMenuActivity.this.showTrophies();
                MainMenuActivity.this.updateNextMatches();
                MainMenuActivity.this.updateNumberOfUnreadMessages(true);
                MainMenuActivity.this.updateConfidences();
                MainMenuActivity.this.initCompetitionButtons();
                MainMenuActivity mainMenuActivity3 = MainMenuActivity.this;
                mainMenuActivity3.showDate(mainMenuActivity3.ud.getTime().getDateString());
                if (MainMenuActivity.this.interviewToMake != null) {
                    MainMenuActivity mainMenuActivity4 = MainMenuActivity.this;
                    mainMenuActivity4.openInterview(mainMenuActivity4.interviewToMake);
                } else if (MainMenuActivity.this.newJobOffer) {
                    MainMenuActivity.this.startActivity(new Intent(MainMenuActivity.this, (Class<?>) JobOffersActivity.class));
                    MainMenuActivity.this.newJobOffer = false;
                }
            }
            MainMenuActivity.this.continueButton.setEnabled(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(final String... args) {
            boolean z;
            int i = MainMenuActivity.this.getSharedPreferences("settings", 0).getInt("simulationMode", 2);
            int i2 = i != 1 ? i == 2 ? 7 : i == 3 ? 365 : 1 : 3;
            if (MainMenuActivity.todayMatch == null) {
                MainMenuActivity.this.drawsToShow = new ArrayList();
                int i3 = 0;
                boolean z2 = false;
                while (i3 < i2 && !z2 && !MainMenuActivity.this.ud.isGameOver()) {
                    List<Match> nextMatches = MainMenuActivity.this.ud.getNextMatches(MainMenuActivity.this.ud.getChosenCountry().getNationalTeam(), 1);
                    if (nextMatches.isEmpty() || !nextMatches.get(0).getDate().equals(MainMenuActivity.this.ud.getTime().getDateString())) {
                        z = false;
                    } else {
                        MainMenuActivity.todayMatch = nextMatches.get(0);
                        z = true;
                    }
                    if (z) {
                        z2 = true;
                    } else {
                        for (Object obj : MainMenuActivity.this.ud.nextDay(this.context, false)) {
                            if (obj instanceof Draw) {
                                Draw draw = (Draw) obj;
                                if (!draw.getCompetitionId().equals("") && !draw.getRivals(MainMenuActivity.this.ud.getChosenCountry()).isEmpty()) {
                                    MainMenuActivity.this.drawsToShow.add(draw);
                                    z2 = true;
                                }
                            }
                            if (obj instanceof List) {
                                MainMenuActivity.this.matchesToMakeSelections = (List) obj;
                                z2 = true;
                            }
                            if (obj instanceof Competition) {
                                MainMenuActivity.this.competitionToMakeSelections = (Competition) obj;
                                MainMenuActivity.this.ud.setGoalForCompetition(MainMenuActivity.this.competitionToMakeSelections, this.context);
                                z2 = true;
                            }
                            if (obj instanceof Interview) {
                                MainMenuActivity.this.interviewToMake = (Interview) obj;
                                z2 = true;
                            }
                            if (obj instanceof JobOffer) {
                                MainMenuActivity.this.newJobOffer = true;
                                z2 = true;
                            }
                        }
                        i3++;
                    }
                }
            }
            return true;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (StartActivity.backgrounds) {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mainLayout);
            int nextInt = new Random().nextInt(3);
            if (nextInt == 0) {
                linearLayout.setBackgroundResource(R.drawable.bg);
            } else if (nextInt == 1) {
                linearLayout.setBackgroundResource(R.drawable.bg2);
            } else if (nextInt == 2) {
                linearLayout.setBackgroundResource(R.drawable.bg3);
            }
        }
        todayMatch = null;
        UserData userData = this.ud;
        List<Match> nextMatches = userData.getNextMatches(userData.getChosenCountry().getNationalTeam(), 1);
        if (!nextMatches.isEmpty() && nextMatches.get(0).getDate().equals(this.ud.getTime().getDateString())) {
            todayMatch = nextMatches.get(0);
        }
        if (!this.loadedOrNew) {
            showAchievements();
            showTrophies();
            updateNextMatches();
            updateNumberOfUnreadMessages(true);
            updateConfidences();
            initCompetitionButtons();
            showDate(this.ud.getTime().getDateString());
        }
        this.loadedOrNew = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mainLayout);
        if (linearLayout.getBackground() != null) {
            linearLayout.getBackground().setCallback(null);
        }
        super.onPause();
    }
}
