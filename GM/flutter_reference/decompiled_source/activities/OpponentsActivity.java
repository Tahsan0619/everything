package pl.mkrstudio.truefootballnm.activities;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.adapters.CountrySpinnerNewGameAdapter;
import pl.mkrstudio.truefootballnm.adapters.TeamAnalysisAdapter;
import pl.mkrstudio.truefootballnm.dialogs.AnalysisResultDialog;
import pl.mkrstudio.truefootballnm.dialogs.AssistantDialog;
import pl.mkrstudio.truefootballnm.dialogs.TeamInfoDialog;
import pl.mkrstudio.truefootballnm.enums.Skill;
import pl.mkrstudio.truefootballnm.generators.PlayerGenerator;
import pl.mkrstudio.truefootballnm.helpers.DataBaseHelper;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.TeamAnalysis;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Zone;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class OpponentsActivity extends Activity {
    Button analyzeButton;
    Button arrowLeft1;
    Button arrowRight1;
    List<Country> countries = new ArrayList();
    Spinner countrySpinner;
    Button removeButton;
    Button resultsButton;
    TeamAnalysis selectedAnalysis;
    Button showSquadButton;
    UserData ud;

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_opponents);
        this.ud = (UserData) getApplication();
        initViews();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.getCustomConfig(newBase));
    }

    void initViews() {
        ((ImageView) findViewById(R.id.assistantIcon)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                new AssistantDialog(this, (byte) 3, OpponentsActivity.this.ud).show();
            }
        });
        ((ImageView) findViewById(R.id.exit_icon)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                OpponentsActivity.this.finish();
            }
        });
        this.arrowLeft1 = (Button) findViewById(R.id.arrowLeft1);
        this.arrowRight1 = (Button) findViewById(R.id.arrowRight1);
        initCountrySpinner();
        this.arrowLeft1.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (OpponentsActivity.this.countrySpinner.getSelectedItemPosition() - 1 >= 0) {
                    OpponentsActivity.this.countrySpinner.setSelection(OpponentsActivity.this.countrySpinner.getSelectedItemPosition() - 1, true);
                } else {
                    OpponentsActivity.this.countrySpinner.setSelection(OpponentsActivity.this.countrySpinner.getCount() - 1, true);
                }
            }
        });
        this.arrowRight1.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (OpponentsActivity.this.countrySpinner.getSelectedItemPosition() + 1 < OpponentsActivity.this.countrySpinner.getCount()) {
                    OpponentsActivity.this.countrySpinner.setSelection(OpponentsActivity.this.countrySpinner.getSelectedItemPosition() + 1, true);
                } else {
                    OpponentsActivity.this.countrySpinner.setSelection(0, true);
                }
            }
        });
        showAnalysedOpponents();
        initButtons();
    }

    private void initButtons() {
        this.showSquadButton = (Button) findViewById(R.id.show_squad);
        this.analyzeButton = (Button) findViewById(R.id.analyze);
        this.removeButton = (Button) findViewById(R.id.remove);
        this.resultsButton = (Button) findViewById(R.id.results);
        this.showSquadButton.setEnabled(true);
        this.ud.getCurrentAnalyzedTeams();
        this.analyzeButton.setEnabled(true);
        this.removeButton.setEnabled(false);
        this.resultsButton.setEnabled(false);
        this.showSquadButton.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Country country = OpponentsActivity.this.countries.get(OpponentsActivity.this.countrySpinner.getSelectedItemPosition());
                if (country.getGenerationStage() == 0) {
                    DataBaseHelper dataBaseHelper = new DataBaseHelper(OpponentsActivity.this, null);
                    try {
                        dataBaseHelper.copyDataBase();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    dataBaseHelper.open();
                    PlayerGenerator.generatePlayersForCountry(dataBaseHelper, country, OpponentsActivity.this, 30, Skill.TOP, OpponentsActivity.this.ud.getZones(), false, OpponentsActivity.this.ud.getEditedData(), OpponentsActivity.this.ud.isRandomNames());
                    dataBaseHelper.close();
                    country.setGenerationStage((byte) 1);
                }
                country.getNationalTeam().makeSelections();
                country.getNationalTeam().makeStartingLineup(null, country.getNationalTeam().getTactics());
                Collections.sort(country.getNationalTeam().getPlayers(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.5.1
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
                new TeamInfoDialog(this, country.getNationalTeam()).show();
            }
        });
        this.analyzeButton.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (OpponentsActivity.this.ud.getAnalyzedTeams().size() < 5) {
                    final Dialog dialog = new Dialog(this);
                    dialog.requestWindowFeature(1);
                    dialog.setContentView(R.layout.dialog_are_you_sure);
                    CustomFontTextView customFontTextView = (CustomFontTextView) dialog.findViewById(R.id.content);
                    String string = OpponentsActivity.this.getString(R.string.analysis_confirmation_dialog);
                    OpponentsActivity opponentsActivity = OpponentsActivity.this;
                    customFontTextView.setText(String.format(string, opponentsActivity.getString(opponentsActivity.getResources().getIdentifier(OpponentsActivity.this.countries.get(OpponentsActivity.this.countrySpinner.getSelectedItemPosition()).getCode(), "string", OpponentsActivity.this.getPackageName()))));
                    ((Button) dialog.findViewById(R.id.yes)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.6.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View arg0) {
                            OpponentsActivity.this.ud.addAnalyzedTeam(OpponentsActivity.this.countries.get(OpponentsActivity.this.countrySpinner.getSelectedItemPosition()));
                            OpponentsActivity.this.initCountrySpinner();
                            OpponentsActivity.this.showAnalysedOpponents();
                            dialog.dismiss();
                        }
                    });
                    ((Button) dialog.findViewById(R.id.no)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.6.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View arg0) {
                            dialog.cancel();
                        }
                    });
                    dialog.show();
                    return;
                }
                final Dialog dialog2 = new Dialog(this);
                dialog2.requestWindowFeature(1);
                dialog2.setContentView(R.layout.dialog_alert);
                ((CustomFontTextView) dialog2.findViewById(R.id.content)).setText(R.string.youCanAnalyzeUpToFiveTeams);
                ((Button) dialog2.findViewById(R.id.ok)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.6.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View arg0) {
                        dialog2.cancel();
                    }
                });
                dialog2.show();
            }
        });
        this.removeButton.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                OpponentsActivity opponentsActivity;
                int i;
                final Dialog dialog = new Dialog(this);
                dialog.requestWindowFeature(1);
                dialog.setContentView(R.layout.dialog_are_you_sure);
                CustomFontTextView customFontTextView = (CustomFontTextView) dialog.findViewById(R.id.content);
                if (OpponentsActivity.this.selectedAnalysis.getDaysLeftToResults() > 0) {
                    opponentsActivity = OpponentsActivity.this;
                    i = R.string.remove_analysis_confirmation_dialog;
                } else {
                    opponentsActivity = OpponentsActivity.this;
                    i = R.string.remove_results_confirmation_dialog;
                }
                String string = opponentsActivity.getString(i);
                OpponentsActivity opponentsActivity2 = OpponentsActivity.this;
                customFontTextView.setText(String.format(string, opponentsActivity2.getString(opponentsActivity2.getResources().getIdentifier(OpponentsActivity.this.selectedAnalysis.getAnalyzedTeam().getCountry().getCode(), "string", OpponentsActivity.this.getPackageName()))));
                ((Button) dialog.findViewById(R.id.yes)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.7.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View arg0) {
                        OpponentsActivity.this.ud.removeAnalyzedTeam(OpponentsActivity.this.selectedAnalysis.getAnalyzedTeam().getCountry());
                        OpponentsActivity.this.initCountrySpinner();
                        OpponentsActivity.this.showAnalysedOpponents();
                        OpponentsActivity.this.removeButton.setEnabled(false);
                        OpponentsActivity.this.resultsButton.setEnabled(false);
                        dialog.dismiss();
                    }
                });
                ((Button) dialog.findViewById(R.id.no)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.7.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View arg0) {
                        dialog.cancel();
                    }
                });
                dialog.show();
            }
        });
        this.resultsButton.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                new AnalysisResultDialog(this, OpponentsActivity.this.ud, OpponentsActivity.this.selectedAnalysis).show();
            }
        });
    }

    void initCountrySpinner() {
        this.countries.clear();
        this.countrySpinner = (Spinner) findViewById(R.id.countrySpinner);
        for (int i = 1; i <= 6; i++) {
            this.countries.addAll(Zone.getZoneWithId(i, this.ud.getZones()).getCountries());
        }
        this.countries.remove(this.ud.getChosenCountry());
        List<TeamAnalysis> analyzedTeams = this.ud.getAnalyzedTeams();
        ArrayList arrayList = new ArrayList();
        for (TeamAnalysis teamAnalysis : analyzedTeams) {
            for (Country country : this.countries) {
                if (teamAnalysis.getAnalyzedTeam().getCountry().getCode().equals(country.getCode())) {
                    arrayList.add(country);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.countries.remove((Country) it.next());
        }
        Collections.sort(this.countries, new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.9
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                return ((Country) o1).getNationalTeam().getName(this).compareTo(((Country) o2).getNationalTeam().getName(this));
            }
        });
        ArrayList arrayList2 = new ArrayList();
        Iterator<Country> it2 = this.countries.iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().getCode());
        }
        this.countrySpinner.setAdapter((SpinnerAdapter) new CountrySpinnerNewGameAdapter(this, R.layout.spinner_country_new_game, (String[]) arrayList2.toArray(new String[arrayList2.size()]), false, true));
        this.countrySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.10
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> arg0) {
            }
        });
        this.countrySpinner.setEnabled(true);
    }

    void showAnalysedOpponents() {
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.noTeamsAnalysedTV);
        if (this.ud.getAnalyzedTeams().isEmpty()) {
            customFontTextView.setVisibility(0);
        } else {
            customFontTextView.setVisibility(8);
        }
        ListView listView = (ListView) findViewById(R.id.teamsAnalysedLV);
        ArrayList arrayList = new ArrayList();
        final List<TeamAnalysis> analyzedTeams = this.ud.getAnalyzedTeams();
        Collections.sort(analyzedTeams, new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.11
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                TeamAnalysis teamAnalysis = (TeamAnalysis) o1;
                TeamAnalysis teamAnalysis2 = (TeamAnalysis) o2;
                if (teamAnalysis.getDaysLeftToResults() > teamAnalysis2.getDaysLeftToResults()) {
                    return -1;
                }
                return teamAnalysis.getDaysLeftToResults() < teamAnalysis2.getDaysLeftToResults() ? 1 : 0;
            }
        });
        for (TeamAnalysis teamAnalysis : analyzedTeams) {
            HashMap hashMap = new HashMap();
            hashMap.put("countryCode", teamAnalysis.getAnalyzedTeam().getCountry().getCode());
            hashMap.put("daysLeftToResults", Integer.valueOf(teamAnalysis.getDaysLeftToResults()));
            hashMap.put("daysLeftToExpire", Integer.valueOf(teamAnalysis.getDaysLeftToExpire()));
            arrayList.add(hashMap);
        }
        final TeamAnalysisAdapter teamAnalysisAdapter = new TeamAnalysisAdapter(this, 0, arrayList);
        teamAnalysisAdapter.setNotifyOnChange(true);
        listView.setAdapter((ListAdapter) teamAnalysisAdapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.OpponentsActivity.12
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
                teamAnalysisAdapter.setSelectedPosition(arg2);
                if (arg2 > -1) {
                    OpponentsActivity.this.selectedAnalysis = (TeamAnalysis) analyzedTeams.get(arg2);
                    if (OpponentsActivity.this.selectedAnalysis.getDaysLeftToResults() == 0) {
                        OpponentsActivity.this.resultsButton.setEnabled(true);
                    } else {
                        OpponentsActivity.this.resultsButton.setEnabled(false);
                    }
                    OpponentsActivity.this.removeButton.setEnabled(true);
                }
            }
        });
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
