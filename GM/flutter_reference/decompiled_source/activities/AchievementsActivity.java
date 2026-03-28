package pl.mkrstudio.truefootballnm.activities;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ViewFlipper;
import com.firebase.client.ChildEventListener;
import com.firebase.client.DataSnapshot;
import com.firebase.client.Firebase;
import com.firebase.client.FirebaseError;
import com.firebase.client.GenericTypeIndicator;
import com.firebase.simplelogin.SimpleLogin;
import com.firebase.simplelogin.SimpleLoginAuthenticatedHandler;
import com.firebase.simplelogin.User;
import com.firebase.simplelogin.enums.Error;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.StringTokenizer;
import java.util.TimeZone;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.adapters.AchievementAdapter;
import pl.mkrstudio.truefootballnm.adapters.CountrySpinnerAdapter;
import pl.mkrstudio.truefootballnm.adapters.LeaderboardAdapter;
import pl.mkrstudio.truefootballnm.adapters.TrophyAchievementAdapter;
import pl.mkrstudio.truefootballnm.helpers.AchievementHelper;
import pl.mkrstudio.truefootballnm.helpers.DataBaseHelper;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.helpers.StringHelper;
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class AchievementsActivity extends Activity {
    ViewFlipper achievementsTrophiesVF;
    Button leftButton;
    Dialog loadingDialog;
    Button rightButton;
    UserData ud;
    String userDisplayedName;
    String userName;
    String userNationality;
    int userScore;
    int x = 10;
    int threshold = 5000;

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_achievements);
        UserData userData = (UserData) getApplication();
        this.ud = userData;
        if (userData.getCountries() == null) {
            DataBaseHelper dataBaseHelper = new DataBaseHelper(this, null);
            try {
                dataBaseHelper.copyDataBase();
            } catch (IOException e) {
                e.printStackTrace();
            }
            dataBaseHelper.open();
            this.ud.setCountries(dataBaseHelper.getAllCountries(dataBaseHelper.getAllZones(), this));
            dataBaseHelper.close();
        }
        initViews();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.getCustomConfig(newBase));
    }

    void showView(int view) {
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.achievementsTrophies);
        if (view == 0) {
            customFontTextView.setText(R.string.achievements);
        } else {
            if (view != 1) {
                return;
            }
            customFontTextView.setText(R.string.trophies);
        }
    }

    void initViews() {
        ((ImageView) findViewById(R.id.exit_icon)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                AchievementsActivity.this.finish();
            }
        });
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.pointsForAchievements);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) findViewById(R.id.pointsForTrophies);
        SharedPreferences sharedPreferences = getSharedPreferences("achievementUnlocked", 0);
        SharedPreferences sharedPreferences2 = getSharedPreferences("trophies", 0);
        int i = 0;
        for (int i2 = 0; i2 < AchievementHelper.achievementCount; i2++) {
            if (sharedPreferences.getBoolean("" + i2, false)) {
                i += AchievementHelper.getAchievementPts()[i2];
            }
        }
        customFontTextView.setText(i + "");
        ArrayList arrayList = new ArrayList();
        int i3 = sharedPreferences2.getInt("trophies_size", 0);
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            HashMap hashMap = new HashMap();
            StringTokenizer stringTokenizer = new StringTokenizer(sharedPreferences2.getString("trophies_" + i5, null), ";");
            stringTokenizer.nextToken();
            String nextToken = stringTokenizer.nextToken();
            String nextToken2 = stringTokenizer.nextToken();
            String nextToken3 = stringTokenizer.nextToken();
            String nextToken4 = stringTokenizer.nextToken();
            hashMap.put("id", StringHelper.getCompetitionName(nextToken, this));
            hashMap.put("date", nextToken2);
            hashMap.put("points", nextToken3);
            hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, nextToken4);
            i4 += Integer.parseInt(nextToken3);
            arrayList.add(hashMap);
        }
        customFontTextView2.setText(i4 + "");
        final int i6 = i + i4;
        ((CustomFontTextView) findViewById(R.id.yourScore)).setText(i6 + "");
        ListView listView = (ListView) findViewById(R.id.achievements);
        ArrayList arrayList2 = new ArrayList();
        for (int i7 = 0; i7 < AchievementHelper.achievementCount; i7++) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("nr", Integer.valueOf(i7));
            arrayList2.add(hashMap2);
        }
        AchievementAdapter achievementAdapter = new AchievementAdapter(this, 0, arrayList2);
        achievementAdapter.setNotifyOnChange(true);
        listView.setAdapter((ListAdapter) achievementAdapter);
        ListView listView2 = (ListView) findViewById(R.id.trophies);
        TrophyAchievementAdapter trophyAchievementAdapter = new TrophyAchievementAdapter(this, 0, arrayList);
        trophyAchievementAdapter.setNotifyOnChange(true);
        listView2.setAdapter((ListAdapter) trophyAchievementAdapter);
        showView(0);
        this.achievementsTrophiesVF = (ViewFlipper) findViewById(R.id.achievementsTrophiesVF);
        this.leftButton = (Button) findViewById(R.id.arrowLeft);
        this.rightButton = (Button) findViewById(R.id.arrowRight);
        this.leftButton.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                AchievementsActivity.this.achievementsTrophiesVF.showPrevious();
                if (AchievementsActivity.this.achievementsTrophiesVF.getDisplayedChild() == 0) {
                    AchievementsActivity.this.disableLeftButton();
                    AchievementsActivity.this.enableRightButton();
                } else {
                    AchievementsActivity.this.enableLeftButton();
                    AchievementsActivity.this.enableRightButton();
                }
                AchievementsActivity achievementsActivity = AchievementsActivity.this;
                achievementsActivity.showView(achievementsActivity.achievementsTrophiesVF.getDisplayedChild());
            }
        });
        this.rightButton.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                AchievementsActivity.this.achievementsTrophiesVF.showNext();
                if (AchievementsActivity.this.achievementsTrophiesVF.getDisplayedChild() == AchievementsActivity.this.achievementsTrophiesVF.getChildCount() - 1) {
                    AchievementsActivity.this.disableRightButton();
                    AchievementsActivity.this.enableLeftButton();
                } else {
                    AchievementsActivity.this.enableLeftButton();
                    AchievementsActivity.this.enableRightButton();
                }
                AchievementsActivity achievementsActivity = AchievementsActivity.this;
                achievementsActivity.showView(achievementsActivity.achievementsTrophiesVF.getDisplayedChild());
            }
        });
        disableLeftButton();
        enableRightButton();
        this.achievementsTrophiesVF.setDisplayedChild(0);
        ((Button) findViewById(R.id.submitScore)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                AchievementsActivity.this.new SubmitScoreDialog(this, i6).show();
            }
        });
    }

    public class LeaderboardDialog extends Dialog {
        List<LeaderboardAdapter> adapters;
        int q;
        List<List<Map<String, String>>> ranges;

        void showLeaderboards() {
            int i = 0;
            while (i < 5) {
                ArrayList arrayList = new ArrayList();
                Resources resources = AchievementsActivity.this.getResources();
                StringBuilder sb = new StringBuilder();
                sb.append("leaderboard");
                i++;
                sb.append(i);
                ListView listView = (ListView) findViewById(resources.getIdentifier(sb.toString(), "id", AchievementsActivity.this.getPackageName()));
                LeaderboardAdapter leaderboardAdapter = new LeaderboardAdapter(getContext(), 0, arrayList, -1);
                listView.setAdapter((ListAdapter) leaderboardAdapter);
                this.adapters.add(leaderboardAdapter);
            }
        }

        public LeaderboardDialog(final Context context) {
            super(context);
            this.q = 0;
            this.ranges = new ArrayList();
            this.adapters = new ArrayList();
            requestWindowFeature(1);
            setContentView(R.layout.dialog_leaderboard);
            getWindow().setFlags(1024, 1024);
            ((ViewFlipper) findViewById(R.id.flipper)).setDisplayedChild(1);
            for (int i = 0; i < 5; i++) {
                this.ranges.add(new ArrayList());
            }
            showLeaderboards();
            final Spinner spinner = (Spinner) findViewById(R.id.range);
            spinner.setEnabled(false);
            ArrayAdapter<CharSequence> createFromResource = ArrayAdapter.createFromResource(context, R.array.ranges, R.layout.spinner_item_small);
            createFromResource.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            try {
                spinner.setAdapter((SpinnerAdapter) createFromResource);
            } catch (Exception e) {
                Log.e("True Football NM", "I has a error", e);
            }
            final LinearLayout linearLayout = (LinearLayout) findViewById(R.id.userPlace);
            final ViewFlipper viewFlipper = (ViewFlipper) findViewById(R.id.leaderboards);
            spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.LeaderboardDialog.1
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> arg0) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                    viewFlipper.setDisplayedChild(position);
                }
            });
            Button button = (Button) findViewById(R.id.arrowLeft1);
            Button button2 = (Button) findViewById(R.id.arrowRight1);
            CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.name);
            ImageView imageView = (ImageView) findViewById(R.id.nation);
            CustomFontTextView customFontTextView2 = (CustomFontTextView) findViewById(R.id.points);
            customFontTextView.setText(AchievementsActivity.this.userDisplayedName);
            imageView.setImageURI(Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + AchievementsActivity.this.getResources().getIdentifier(AchievementsActivity.this.userNationality.toLowerCase(new Locale("en")), "drawable", AchievementsActivity.this.getPackageName())));
            customFontTextView2.setText(AchievementsActivity.this.userScore + "");
            spinner.setSelection(0);
            button.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.LeaderboardDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View arg0) {
                    if (spinner.getSelectedItemPosition() - 1 >= 0) {
                        Spinner spinner2 = spinner;
                        spinner2.setSelection(spinner2.getSelectedItemPosition() - 1, true);
                    } else {
                        Spinner spinner3 = spinner;
                        spinner3.setSelection(spinner3.getCount() - 1, true);
                    }
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.LeaderboardDialog.3
                @Override // android.view.View.OnClickListener
                public void onClick(View arg0) {
                    if (spinner.getSelectedItemPosition() + 1 < spinner.getCount()) {
                        Spinner spinner2 = spinner;
                        spinner2.setSelection(spinner2.getSelectedItemPosition() + 1, true);
                    } else {
                        spinner.setSelection(0, true);
                    }
                }
            });
            new Firebase("https://true-football-nm.firebaseio.com").child("users").startAt(1.0d).limit(50).addChildEventListener(new ChildEventListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.LeaderboardDialog.4
                @Override // com.firebase.client.ChildEventListener
                public void onCancelled(FirebaseError arg0) {
                }

                @Override // com.firebase.client.ChildEventListener
                public void onChildChanged(DataSnapshot snapshot, String previousChildName) {
                }

                @Override // com.firebase.client.ChildEventListener
                public void onChildMoved(DataSnapshot snapshot, String previousChildName) {
                }

                @Override // com.firebase.client.ChildEventListener
                public void onChildRemoved(DataSnapshot snapshot) {
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0103  */
                @Override // com.firebase.client.ChildEventListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onChildAdded(DataSnapshot snapshot, String previousChildName) {
                    Map map = (Map) snapshot.getValue(new GenericTypeIndicator<Map<String, String>>() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.LeaderboardDialog.4.1
                    });
                    HashMap hashMap = new HashMap();
                    hashMap.put("place", "" + (LeaderboardDialog.this.q + 1));
                    hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, map.get("displayedname"));
                    hashMap.put("points", map.get("score"));
                    hashMap.put("imageUri", Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + AchievementsActivity.this.getResources().getIdentifier(((String) map.get("nationality")).toLowerCase(new Locale("en")), "drawable", AchievementsActivity.this.getPackageName())));
                    if (((String) map.get("displayedname")).equals(AchievementsActivity.this.userDisplayedName)) {
                        if (((String) map.get("score")).equals(AchievementsActivity.this.userScore + "") && ((String) map.get("nationality")).equals(AchievementsActivity.this.userNationality)) {
                            hashMap.put("user", "true");
                            linearLayout.setVisibility(8);
                            spinner.setSelection(LeaderboardDialog.this.q / AchievementsActivity.this.x);
                            if (LeaderboardDialog.this.adapters.size() > LeaderboardDialog.this.q / AchievementsActivity.this.x) {
                                LeaderboardDialog.this.adapters.get(LeaderboardDialog.this.q / AchievementsActivity.this.x).add(hashMap);
                            }
                            LeaderboardDialog.this.q++;
                        }
                    }
                    hashMap.put("user", "false");
                    if (LeaderboardDialog.this.adapters.size() > LeaderboardDialog.this.q / AchievementsActivity.this.x) {
                    }
                    LeaderboardDialog.this.q++;
                }
            });
            ((Button) findViewById(R.id.submitScore)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.LeaderboardDialog.5
                @Override // android.view.View.OnClickListener
                public void onClick(View arg0) {
                    LeaderboardDialog.this.dismiss();
                }
            });
        }
    }

    public class SubmitScoreDialog extends Dialog {
        public SubmitScoreDialog(final Context context, final int points) {
            super(context);
            requestWindowFeature(1);
            setContentView(R.layout.dialog_submit_score);
            getWindow().setFlags(1024, 1024);
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            List<Country> countries = AchievementsActivity.this.ud.getCountries();
            Collections.sort(countries, new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.SubmitScoreDialog.1
                @Override // java.util.Comparator
                public int compare(Object o1, Object o2) {
                    return ((Country) o1).getCode().compareTo(((Country) o2).getCode());
                }
            });
            final Spinner spinner = (Spinner) findViewById(R.id.yourCountry);
            ArrayList arrayList = new ArrayList();
            Iterator<Country> it = countries.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getCode());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            spinner.setAdapter((SpinnerAdapter) new CountrySpinnerAdapter(AchievementsActivity.this, R.layout.spinner_country_row, strArr, true));
            ((Button) findViewById(R.id.arrowLeft1)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.SubmitScoreDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View arg0) {
                    if (spinner.getSelectedItemPosition() - 1 >= 0) {
                        Spinner spinner2 = spinner;
                        spinner2.setSelection(spinner2.getSelectedItemPosition() - 1, true);
                    } else {
                        Spinner spinner3 = spinner;
                        spinner3.setSelection(spinner3.getCount() - 1, true);
                    }
                }
            });
            ((Button) findViewById(R.id.arrowRight1)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.SubmitScoreDialog.3
                @Override // android.view.View.OnClickListener
                public void onClick(View arg0) {
                    if (spinner.getSelectedItemPosition() + 1 < spinner.getCount()) {
                        Spinner spinner2 = spinner;
                        spinner2.setSelection(spinner2.getSelectedItemPosition() + 1, true);
                    } else {
                        spinner.setSelection(0, true);
                    }
                }
            });
            Context context2 = getContext();
            EditText editText = (EditText) findViewById(R.id.yourName);
            SharedPreferences sharedPreferences = context2.getSharedPreferences("userPass", 0);
            editText.setText(sharedPreferences.getString("displayedname", ""));
            spinner.setSelection(Arrays.asList(strArr).indexOf(sharedPreferences.getString("country", "POL")));
            ((Button) findViewById(R.id.submitScore)).setOnClickListener(new AnonymousClass4(AchievementsActivity.this, context, context2, editText, strArr, spinner, points));
        }

        /* renamed from: pl.mkrstudio.truefootballnm.activities.AchievementsActivity$SubmitScoreDialog$4, reason: invalid class name */
        class AnonymousClass4 implements View.OnClickListener {
            final /* synthetic */ Context val$act;
            final /* synthetic */ Context val$context;
            final /* synthetic */ String[] val$countriesTab;
            final /* synthetic */ Spinner val$countrySpinner;
            final /* synthetic */ int val$points;
            final /* synthetic */ AchievementsActivity val$this$0;
            final /* synthetic */ EditText val$yourName;

            AnonymousClass4(final AchievementsActivity val$this$0, final Context val$context, final Context val$act, final EditText val$yourName, final String[] val$countriesTab, final Spinner val$countrySpinner, final int val$points) {
                this.val$this$0 = val$this$0;
                this.val$context = val$context;
                this.val$act = val$act;
                this.val$yourName = val$yourName;
                this.val$countriesTab = val$countriesTab;
                this.val$countrySpinner = val$countrySpinner;
                this.val$points = val$points;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                SubmitScoreDialog.this.dismiss();
                AchievementsActivity.this.runOnUiThread(new Runnable() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.SubmitScoreDialog.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AchievementsActivity.this.loadingDialog = new Dialog(AnonymousClass4.this.val$context);
                        AchievementsActivity.this.loadingDialog.requestWindowFeature(1);
                        AchievementsActivity.this.loadingDialog.setContentView(R.layout.dialog_loading);
                        AchievementsActivity.this.loadingDialog.setCancelable(false);
                        AchievementsActivity.this.loadingDialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                        ((CustomFontTextView) AchievementsActivity.this.loadingDialog.findViewById(R.id.loadingTV)).setText(R.string.loading);
                        AchievementsActivity.this.loadingDialog.show();
                    }
                });
                SharedPreferences sharedPreferences = this.val$act.getSharedPreferences("userPass", 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString("displayedname", this.val$yourName.getText().toString());
                edit.putString("country", this.val$countriesTab[this.val$countrySpinner.getSelectedItemPosition()]);
                edit.commit();
                String string = sharedPreferences.getString("user", "user");
                sharedPreferences.getString("pass", "pass");
                AchievementsActivity.this.userName = string;
                AchievementsActivity.this.userDisplayedName = this.val$yourName.getText().toString();
                AchievementsActivity.this.userNationality = this.val$countriesTab[this.val$countrySpinner.getSelectedItemPosition()];
                AchievementsActivity.this.userScore = this.val$points;
                if (AchievementsActivity.this.userScore > AchievementsActivity.this.threshold) {
                    Firebase firebase = new Firebase("https://true-football-nm.firebaseio.com");
                    SimpleLogin simpleLogin = new SimpleLogin(firebase);
                    simpleLogin.loginAnonymously(new AnonymousClass2(firebase, string, simpleLogin));
                    return;
                }
                AchievementsActivity.this.runOnUiThread(new Runnable() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.SubmitScoreDialog.4.3
                    @Override // java.lang.Runnable
                    public void run() {
                        AchievementsActivity.this.new LeaderboardDialog(AnonymousClass4.this.val$act).show();
                        if (AchievementsActivity.this.loadingDialog != null) {
                            AchievementsActivity.this.loadingDialog.dismiss();
                        }
                    }
                });
            }

            /* renamed from: pl.mkrstudio.truefootballnm.activities.AchievementsActivity$SubmitScoreDialog$4$2, reason: invalid class name */
            class AnonymousClass2 implements SimpleLoginAuthenticatedHandler {
                final /* synthetic */ SimpleLogin val$authClient;
                final /* synthetic */ String val$name;
                final /* synthetic */ Firebase val$ref;

                AnonymousClass2(final Firebase val$ref, final String val$name, final SimpleLogin val$authClient) {
                    this.val$ref = val$ref;
                    this.val$name = val$name;
                    this.val$authClient = val$authClient;
                }

                @Override // com.firebase.simplelogin.SimpleLoginAuthenticatedHandler
                public void authenticated(Error arg0, User arg1) {
                    if (arg0 == null) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("displayedname", AnonymousClass4.this.val$yourName.getText().toString());
                        hashMap.put("score", AnonymousClass4.this.val$points + "");
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                        hashMap.put("timestamp", "" + simpleDateFormat.format(new Date(System.currentTimeMillis())));
                        hashMap.put("nationality", AnonymousClass4.this.val$countriesTab[AnonymousClass4.this.val$countrySpinner.getSelectedItemPosition()]);
                        this.val$ref.child("users").child(this.val$name).setValue(hashMap, Integer.valueOf(1000000 - AnonymousClass4.this.val$points), new Firebase.CompletionListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.SubmitScoreDialog.4.2.1
                            @Override // com.firebase.client.Firebase.CompletionListener
                            public void onComplete(FirebaseError arg02, Firebase arg12) {
                                AnonymousClass2.this.val$authClient.logout();
                                AchievementsActivity.this.runOnUiThread(new Runnable() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.SubmitScoreDialog.4.2.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        AchievementsActivity.this.new LeaderboardDialog(AnonymousClass4.this.val$act).show();
                                        if (AchievementsActivity.this.loadingDialog != null) {
                                            AchievementsActivity.this.loadingDialog.dismiss();
                                        }
                                    }
                                });
                            }
                        });
                        return;
                    }
                    AchievementsActivity.this.runOnUiThread(new Runnable() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.SubmitScoreDialog.4.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AchievementsActivity.this.loadingDialog != null) {
                                AchievementsActivity.this.loadingDialog.dismiss();
                            }
                            final Dialog dialog = new Dialog(AnonymousClass4.this.val$context);
                            dialog.requestWindowFeature(1);
                            dialog.setContentView(R.layout.dialog_alert);
                            ((CustomFontTextView) dialog.findViewById(R.id.content)).setText(R.string.noInternetConnection);
                            ((Button) dialog.findViewById(R.id.ok)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.AchievementsActivity.SubmitScoreDialog.4.2.2.1
                                @Override // android.view.View.OnClickListener
                                public void onClick(View arg02) {
                                    dialog.cancel();
                                }
                            });
                            dialog.show();
                        }
                    });
                }
            }
        }
    }

    void disableLeftButton() {
        this.leftButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        this.leftButton.setEnabled(false);
    }

    void enableLeftButton() {
        this.leftButton.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.arrow_left), (Drawable) null, (Drawable) null, (Drawable) null);
        this.leftButton.setEnabled(true);
    }

    void disableRightButton() {
        this.rightButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        this.rightButton.setEnabled(false);
    }

    void enableRightButton() {
        this.rightButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getResources().getDrawable(R.drawable.arrow_right), (Drawable) null);
        this.rightButton.setEnabled(true);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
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

    @Override // android.app.Activity
    protected void onPause() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mainLayout);
        if (linearLayout.getBackground() != null) {
            linearLayout.getBackground().setCallback(null);
        }
        super.onPause();
    }
}
