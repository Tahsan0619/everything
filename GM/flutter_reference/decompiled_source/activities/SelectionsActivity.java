package pl.mkrstudio.truefootballnm.activities;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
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
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.helpers.MoneyHelper;
import pl.mkrstudio.truefootballnm.objects.CompletePlayer;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class SelectionsActivity extends Activity {
    List<Player> players;
    int selectedIndex;
    SelectionsAdapter selectionsAdapter;
    List selectionsList;
    UserData ud;
    int showedParameter = 0;
    Position position = null;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_selections);
        this.ud = (UserData) getApplication();
        initViews();
        showAllPlayers(null);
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

    void showAllPlayers(Position position) {
        new SelectionsProgressTask(this, position).execute(new String[0]);
    }

    public void showPlayerInfo(int position, int i) {
        this.selectedIndex = position;
        new PlayerInfoDialog(this, this.players.get(i), this.ud.isSelectionsMade()).show();
    }

    void initViews() {
        ((ImageView) findViewById(R.id.exit_icon)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SelectionsActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                SelectionsActivity.this.finish();
            }
        });
        ((LinearLayout) findViewById(R.id.playersLL)).setVisibility(8);
        final Spinner spinner = (Spinner) findViewById(R.id.playerPosition);
        final ArrayList arrayList = new ArrayList();
        arrayList.add(Position.GK);
        arrayList.add(Position.SW);
        arrayList.add(Position.LB);
        arrayList.add(Position.CB);
        arrayList.add(Position.RB);
        arrayList.add(Position.LWB);
        arrayList.add(Position.RWB);
        arrayList.add(Position.LM);
        arrayList.add(Position.DM);
        arrayList.add(Position.CM);
        arrayList.add(Position.AM);
        arrayList.add(Position.RM);
        arrayList.add(Position.LW);
        arrayList.add(Position.RW);
        arrayList.add(Position.CF);
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, R.layout.spinner_item, arrayList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        spinner.setSelection(0, true);
        spinner.setEnabled(false);
        Button button = (Button) findViewById(R.id.arrowLeft);
        Button button2 = (Button) findViewById(R.id.arrowRight);
        button.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SelectionsActivity.2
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
        button2.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SelectionsActivity.3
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
        ((Button) findViewById(R.id.ok)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SelectionsActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                SelectionsActivity.this.position = (Position) arrayList.get((int) spinner.getSelectedItemId());
                SelectionsActivity selectionsActivity = SelectionsActivity.this;
                selectionsActivity.showAllPlayers(selectionsActivity.position);
            }
        });
        ((Button) findViewById(R.id.u21)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SelectionsActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                SelectionsActivity.this.startActivityForResult(new Intent(SelectionsActivity.this, (Class<?>) U21Activity.class), 1);
            }
        });
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1) {
            showAllPlayers(null);
        }
    }

    public void refreshList() {
        this.selectionsList.remove(this.selectedIndex);
        this.selectionsAdapter.notifyDataSetChanged();
        ((CustomFontTextView) findViewById(R.id.knownPlayers)).setText(String.format(getResources().getString(R.string.knownPlayers), Integer.valueOf(this.selectionsList.size())));
    }

    public class SelectionsProgressTask extends AsyncTask<String, Void, Boolean> {
        SelectionsActivity activity;
        Dialog dialog;
        Position position;

        public SelectionsProgressTask(SelectionsActivity activity, Position position) {
            this.activity = activity;
            this.position = position;
            this.dialog = new Dialog(activity);
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.dialog.requestWindowFeature(1);
            this.dialog.setContentView(R.layout.dialog_loading);
            this.dialog.setCancelable(false);
            this.dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            this.dialog.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(final Boolean success) {
            ListView listView = (ListView) SelectionsActivity.this.findViewById(R.id.selectionsLV);
            SelectionsActivity.this.selectionsAdapter = new SelectionsAdapter(this.activity, 0, SelectionsActivity.this.selectionsList, SelectionsActivity.this.showedParameter);
            listView.setAdapter((ListAdapter) SelectionsActivity.this.selectionsAdapter);
            ((CustomFontTextView) SelectionsActivity.this.findViewById(R.id.knownPlayers)).setText(String.format(SelectionsActivity.this.getResources().getString(R.string.knownPlayers), Integer.valueOf(SelectionsActivity.this.selectionsList.size())));
            final CustomFontTextView customFontTextView = (CustomFontTextView) SelectionsActivity.this.findViewById(R.id.parameter);
            final int[] iArr = {R.string.skill, R.string.shape, R.string.otherPositions, R.string.statusInClub, R.string.value, R.string.condition, R.string.morale};
            customFontTextView.setText(iArr[SelectionsActivity.this.showedParameter]);
            customFontTextView.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SelectionsActivity.SelectionsProgressTask.1
                @Override // android.view.View.OnClickListener
                public void onClick(View arg0) {
                    SelectionsActivity.this.showedParameter = SelectionsActivity.this.selectionsAdapter.showNextParameter();
                    customFontTextView.setText(iArr[SelectionsActivity.this.showedParameter]);
                    SelectionsActivity.this.selectionsAdapter.notifyDataSetChanged();
                }
            });
            ((LinearLayout) SelectionsActivity.this.findViewById(R.id.playersLL)).setVisibility(0);
            try {
                this.dialog.dismiss();
                this.dialog = null;
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Removed duplicated region for block: B:36:0x01be  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0217 A[Catch: Exception -> 0x0244, TryCatch #0 {Exception -> 0x0244, blocks: (B:3:0x0007, B:5:0x0044, B:7:0x004e, B:9:0x0054, B:10:0x005c, B:12:0x0062, B:13:0x0076, B:14:0x0090, B:16:0x0096, B:18:0x00a0, B:20:0x00a8, B:26:0x00b5, B:29:0x00d2, B:32:0x00d9, B:33:0x00e4, B:37:0x01cb, B:39:0x0217, B:40:0x022a, B:42:0x01c0, B:43:0x00df, B:45:0x023e), top: B:2:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x01c0 A[Catch: Exception -> 0x0244, TRY_ENTER, TryCatch #0 {Exception -> 0x0244, blocks: (B:3:0x0007, B:5:0x0044, B:7:0x004e, B:9:0x0054, B:10:0x005c, B:12:0x0062, B:13:0x0076, B:14:0x0090, B:16:0x0096, B:18:0x00a0, B:20:0x00a8, B:26:0x00b5, B:29:0x00d2, B:32:0x00d9, B:33:0x00e4, B:37:0x01cb, B:39:0x0217, B:40:0x022a, B:42:0x01c0, B:43:0x00df, B:45:0x023e), top: B:2:0x0007 }] */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Boolean doInBackground(final String... args) {
            String str;
            String str2 = "android.resource://pl.mkrstudio.truefootballnm/";
            try {
                SelectionsActivity.this.selectionsList = new ArrayList();
                SharedPreferences sharedPreferences = SelectionsActivity.this.getSharedPreferences("settings", 0);
                float f = sharedPreferences.getFloat("currencyModifier", 1.0f);
                String string = sharedPreferences.getString("currencyName", "EUR");
                List<Match> nextMatches = SelectionsActivity.this.ud.getNextMatches(SelectionsActivity.this.ud.getChosenCountry().getNationalTeam(), 1);
                CompetitionType competitionType = null;
                Match match = !nextMatches.isEmpty() ? nextMatches.get(0) : null;
                if (match != null && match.getCompetition() != null) {
                    competitionType = match.getCompetition().getType();
                }
                if (SelectionsActivity.this.showedParameter == 0) {
                    Collections.sort(SelectionsActivity.this.ud.getChosenCountry().getPlayers(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.SelectionsActivity.SelectionsProgressTask.2
                        @Override // java.util.Comparator
                        public int compare(Object o1, Object o2) {
                            Player player = (Player) o1;
                            Player player2 = (Player) o2;
                            if (player.getSkill() > player2.getSkill()) {
                                return -1;
                            }
                            return player.getSkill() < player2.getSkill() ? 1 : 0;
                        }
                    });
                }
                SelectionsActivity.this.players = new ArrayList();
                int i = 0;
                for (Player player : SelectionsActivity.this.ud.getChosenCountry().getPlayers()) {
                    if (this.position != null && player.getFirstPosition() != this.position && player.getSecondPosition() != this.position) {
                        str = str2;
                        str2 = str;
                    }
                    SelectionsActivity.this.players.add(player);
                    HashMap hashMap = new HashMap();
                    hashMap.put("nr", Integer.valueOf(i));
                    if (!player.isSuspended(competitionType) && !player.isInjured()) {
                        hashMap.put("pausing", "false");
                        hashMap.put("position", player.getFirstPosition().name());
                        hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, player.getName());
                        hashMap.put("skill", Byte.valueOf(player.getSkill()));
                        hashMap.put("clubStatus", Integer.valueOf(((CompletePlayer) player).getClubStatus()));
                        hashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, MoneyHelper.shortFormat(player.getValue(f), string));
                        hashMap.put("shape", Uri.parse(str2 + player.getDrawableForShape(player.getShape(), SelectionsActivity.this.getResources(), SelectionsActivity.this.getPackageName())));
                        hashMap.put("condition", Byte.valueOf(player.getCondition()));
                        hashMap.put("capsGoals", player.getCaps() + "/" + player.getGoals());
                        hashMap.put("age", Byte.valueOf(player.getAge()));
                        hashMap.put("morale", Byte.valueOf(player.getMorale()));
                        hashMap.put("edited", player.isEdited() + "");
                        hashMap.put("team", ((CompletePlayer) player).getClub() != null ? "-" : ((CompletePlayer) player).getClub().getName());
                        StringBuilder sb = new StringBuilder();
                        sb.append(str2);
                        str = str2;
                        sb.append(SelectionsActivity.this.getResources().getIdentifier(SelectionsActivity.this.ud.getChosenCountry().getCode().toLowerCase(new Locale("en")), "drawable", SelectionsActivity.this.getPackageName()));
                        hashMap.put("nation", Uri.parse(sb.toString()));
                        hashMap.put("otherPositions", player.getSecondPosition() != null ? "" + player.getSecondPosition() : "-");
                        i++;
                        SelectionsActivity.this.selectionsList.add(hashMap);
                        str2 = str;
                    }
                    hashMap.put("pausing", "true");
                    hashMap.put("position", player.getFirstPosition().name());
                    hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, player.getName());
                    hashMap.put("skill", Byte.valueOf(player.getSkill()));
                    hashMap.put("clubStatus", Integer.valueOf(((CompletePlayer) player).getClubStatus()));
                    hashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, MoneyHelper.shortFormat(player.getValue(f), string));
                    hashMap.put("shape", Uri.parse(str2 + player.getDrawableForShape(player.getShape(), SelectionsActivity.this.getResources(), SelectionsActivity.this.getPackageName())));
                    hashMap.put("condition", Byte.valueOf(player.getCondition()));
                    hashMap.put("capsGoals", player.getCaps() + "/" + player.getGoals());
                    hashMap.put("age", Byte.valueOf(player.getAge()));
                    hashMap.put("morale", Byte.valueOf(player.getMorale()));
                    hashMap.put("edited", player.isEdited() + "");
                    hashMap.put("team", ((CompletePlayer) player).getClub() != null ? "-" : ((CompletePlayer) player).getClub().getName());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str2);
                    str = str2;
                    sb2.append(SelectionsActivity.this.getResources().getIdentifier(SelectionsActivity.this.ud.getChosenCountry().getCode().toLowerCase(new Locale("en")), "drawable", SelectionsActivity.this.getPackageName()));
                    hashMap.put("nation", Uri.parse(sb2.toString()));
                    if (player.getSecondPosition() != null) {
                    }
                    hashMap.put("otherPositions", player.getSecondPosition() != null ? "" + player.getSecondPosition() : "-");
                    i++;
                    SelectionsActivity.this.selectionsList.add(hashMap);
                    str2 = str;
                }
                return true;
            } catch (Exception e) {
                Log.e("tag", "error", e);
                return false;
            }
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
