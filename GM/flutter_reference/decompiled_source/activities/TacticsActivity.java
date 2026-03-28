package pl.mkrstudio.truefootballnm.activities;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ViewFlipper;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.adapters.IndividualOrdersAdapter;
import pl.mkrstudio.truefootballnm.dialogs.AssistantDialog;
import pl.mkrstudio.truefootballnm.dialogs.PlayerInfoDialog;
import pl.mkrstudio.truefootballnm.enums.Captain;
import pl.mkrstudio.truefootballnm.enums.CloseFreeKicks;
import pl.mkrstudio.truefootballnm.enums.CornerKicks;
import pl.mkrstudio.truefootballnm.enums.Diving;
import pl.mkrstudio.truefootballnm.enums.Dribbling;
import pl.mkrstudio.truefootballnm.enums.FarFreeKicks;
import pl.mkrstudio.truefootballnm.enums.Gameplay;
import pl.mkrstudio.truefootballnm.enums.OffsideTraps;
import pl.mkrstudio.truefootballnm.enums.Passes;
import pl.mkrstudio.truefootballnm.enums.PenaltyKicks;
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.enums.Pressing;
import pl.mkrstudio.truefootballnm.enums.Shots;
import pl.mkrstudio.truefootballnm.enums.Tackling;
import pl.mkrstudio.truefootballnm.enums.TimeWasting;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.objects.CompletePlayer;
import pl.mkrstudio.truefootballnm.objects.Formation;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class TacticsActivity extends Activity {
    Button arrowLeft1;
    Button arrowLeft2;
    Button arrowLeft3;
    Button arrowLeft4;
    Button arrowLeft5;
    Button arrowLeft6;
    Button arrowLeft7;
    Button arrowRight1;
    Button arrowRight2;
    Button arrowRight3;
    Button arrowRight4;
    Button arrowRight5;
    Button arrowRight6;
    Button arrowRight7;
    Spinner formation;
    Spinner gameplay;
    Spinner individualOrders;
    IndividualOrdersAdapter individualOrdersAdapter;
    Spinner offsideTraps;
    Spinner pressing;
    int showedParameter = 0;
    CustomFontTextView teamIndividual;
    ViewFlipper teamIndividualVF;
    Spinner timeWasting;
    UserData ud;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_tactics);
        this.ud = (UserData) getApplication();
        initViews();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.getCustomConfig(newBase));
    }

    void initViews() {
        ((ImageView) findViewById(R.id.exit_icon)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                TacticsActivity.this.finish();
            }
        });
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.teamIndividual);
        this.teamIndividual = customFontTextView;
        customFontTextView.setText(R.string.formation);
        this.teamIndividualVF = (ViewFlipper) findViewById(R.id.teamIndividualVF);
        this.arrowLeft1 = (Button) findViewById(R.id.arrowLeft1);
        this.arrowLeft2 = (Button) findViewById(R.id.arrowLeft2);
        this.arrowLeft3 = (Button) findViewById(R.id.arrowLeft3);
        this.arrowLeft4 = (Button) findViewById(R.id.arrowLeft4);
        this.arrowLeft5 = (Button) findViewById(R.id.arrowLeft5);
        this.arrowLeft6 = (Button) findViewById(R.id.arrowLeft6);
        this.arrowLeft7 = (Button) findViewById(R.id.arrowLeft7);
        this.arrowRight1 = (Button) findViewById(R.id.arrowRight1);
        this.arrowRight2 = (Button) findViewById(R.id.arrowRight2);
        this.arrowRight3 = (Button) findViewById(R.id.arrowRight3);
        this.arrowRight4 = (Button) findViewById(R.id.arrowRight4);
        this.arrowRight5 = (Button) findViewById(R.id.arrowRight5);
        this.arrowRight6 = (Button) findViewById(R.id.arrowRight6);
        this.arrowRight7 = (Button) findViewById(R.id.arrowRight7);
        this.formation = (Spinner) findViewById(R.id.formation);
        this.gameplay = (Spinner) findViewById(R.id.gameplay);
        this.pressing = (Spinner) findViewById(R.id.pressing);
        this.timeWasting = (Spinner) findViewById(R.id.timeWasting);
        this.offsideTraps = (Spinner) findViewById(R.id.offsideTraps);
        this.individualOrders = (Spinner) findViewById(R.id.individualOrders);
        final List<Formation> allFormations = Formation.getAllFormations();
        ArrayList arrayList = new ArrayList();
        Iterator<Formation> it = allFormations.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getName());
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, R.layout.spinner_item, arrayList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        this.formation.setAdapter((SpinnerAdapter) arrayAdapter);
        ArrayAdapter<CharSequence> createFromResource = ArrayAdapter.createFromResource(this, R.array.gameplays, R.layout.spinner_item_small);
        createFromResource.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        this.gameplay.setAdapter((SpinnerAdapter) createFromResource);
        ArrayAdapter<CharSequence> createFromResource2 = ArrayAdapter.createFromResource(this, R.array.pressings, R.layout.spinner_item_small);
        createFromResource2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        this.pressing.setAdapter((SpinnerAdapter) createFromResource2);
        ArrayAdapter<CharSequence> createFromResource3 = ArrayAdapter.createFromResource(this, R.array.timeWastings, R.layout.spinner_item_small);
        createFromResource3.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        this.timeWasting.setAdapter((SpinnerAdapter) createFromResource3);
        ArrayAdapter<CharSequence> createFromResource4 = ArrayAdapter.createFromResource(this, R.array.offsideTraps, R.layout.spinner_item_small);
        createFromResource4.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        this.offsideTraps.setAdapter((SpinnerAdapter) createFromResource4);
        ArrayAdapter<CharSequence> createFromResource5 = ArrayAdapter.createFromResource(this, R.array.individualOrders, R.layout.spinner_item_small);
        createFromResource5.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        this.individualOrders.setAdapter((SpinnerAdapter) createFromResource5);
        this.arrowLeft1.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.teamIndividualVF.getDisplayedChild() > 0) {
                    TacticsActivity.this.teamIndividualVF.showPrevious();
                    if (TacticsActivity.this.teamIndividualVF.getDisplayedChild() == 1) {
                        TacticsActivity.this.teamIndividual.setText(R.string.teamOrders);
                        TacticsActivity tacticsActivity = TacticsActivity.this;
                        tacticsActivity.enableLeftButton(tacticsActivity.arrowLeft1);
                        TacticsActivity tacticsActivity2 = TacticsActivity.this;
                        tacticsActivity2.enableRightButton(tacticsActivity2.arrowRight1);
                        return;
                    }
                    if (TacticsActivity.this.teamIndividualVF.getDisplayedChild() == 0) {
                        TacticsActivity.this.teamIndividual.setText(R.string.formation);
                        TacticsActivity tacticsActivity3 = TacticsActivity.this;
                        tacticsActivity3.disableLeftButton(tacticsActivity3.arrowLeft1);
                        TacticsActivity tacticsActivity4 = TacticsActivity.this;
                        tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight1);
                    }
                }
            }
        });
        this.arrowRight1.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (TacticsActivity.this.teamIndividualVF.getDisplayedChild() < 2) {
                    TacticsActivity.this.teamIndividualVF.showNext();
                    if (TacticsActivity.this.teamIndividualVF.getDisplayedChild() == 1) {
                        TacticsActivity.this.teamIndividual.setText(R.string.teamOrders);
                        TacticsActivity tacticsActivity = TacticsActivity.this;
                        tacticsActivity.enableLeftButton(tacticsActivity.arrowLeft1);
                        TacticsActivity tacticsActivity2 = TacticsActivity.this;
                        tacticsActivity2.enableRightButton(tacticsActivity2.arrowRight1);
                        return;
                    }
                    if (TacticsActivity.this.teamIndividualVF.getDisplayedChild() == 2) {
                        TacticsActivity.this.teamIndividual.setText(R.string.individualOrders);
                        TacticsActivity tacticsActivity3 = TacticsActivity.this;
                        tacticsActivity3.disableRightButton(tacticsActivity3.arrowRight1);
                        TacticsActivity tacticsActivity4 = TacticsActivity.this;
                        tacticsActivity4.enableLeftButton(tacticsActivity4.arrowLeft1);
                    }
                }
            }
        });
        disableLeftButton(this.arrowLeft1);
        enableRightButton(this.arrowRight1);
        this.gameplay.setSelection(this.ud.getChosenCountry().getNationalTeam().getTactics().getGameplay().ordinal());
        this.pressing.setSelection(this.ud.getChosenCountry().getNationalTeam().getTactics().getPressing().ordinal());
        this.timeWasting.setSelection(this.ud.getChosenCountry().getNationalTeam().getTactics().getTimeWasting().ordinal());
        this.offsideTraps.setSelection(this.ud.getChosenCountry().getNationalTeam().getTactics().getOffsideTraps().ordinal());
        this.individualOrders.setSelection(0);
        showIndividualOrders(0);
        this.formation.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.4
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> arg0) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                TacticsActivity.this.showFormation((Formation) allFormations.get(position));
                TacticsActivity.this.changeFormation((Formation) allFormations.get(position));
            }
        });
        this.formation.setEnabled(false);
        this.individualOrders.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.5
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> arg0) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                TacticsActivity.this.individualOrdersAdapter.setShowedOrder(TacticsActivity.this.individualOrders.getSelectedItemPosition());
                TacticsActivity.this.individualOrdersAdapter.notifyDataSetChanged();
            }
        });
        this.formation.setEnabled(false);
        this.arrowLeft2.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.formation.getSelectedItemPosition() - 1 >= 0) {
                    TacticsActivity.this.formation.setSelection(TacticsActivity.this.formation.getSelectedItemPosition() - 1, true);
                }
                if (TacticsActivity.this.formation.getSelectedItemPosition() == 0) {
                    TacticsActivity tacticsActivity = TacticsActivity.this;
                    tacticsActivity.disableLeftButton(tacticsActivity.arrowLeft2);
                    TacticsActivity tacticsActivity2 = TacticsActivity.this;
                    tacticsActivity2.enableRightButton(tacticsActivity2.arrowRight2);
                    return;
                }
                TacticsActivity tacticsActivity3 = TacticsActivity.this;
                tacticsActivity3.enableLeftButton(tacticsActivity3.arrowLeft2);
                TacticsActivity tacticsActivity4 = TacticsActivity.this;
                tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight2);
            }
        });
        this.arrowRight2.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.formation.getSelectedItemPosition() + 1 < TacticsActivity.this.formation.getCount()) {
                    TacticsActivity.this.formation.setSelection(TacticsActivity.this.formation.getSelectedItemPosition() + 1, true);
                }
                if (TacticsActivity.this.formation.getSelectedItemPosition() == TacticsActivity.this.formation.getCount() - 1) {
                    TacticsActivity tacticsActivity = TacticsActivity.this;
                    tacticsActivity.disableRightButton(tacticsActivity.arrowRight2);
                    TacticsActivity tacticsActivity2 = TacticsActivity.this;
                    tacticsActivity2.enableLeftButton(tacticsActivity2.arrowLeft2);
                    return;
                }
                TacticsActivity tacticsActivity3 = TacticsActivity.this;
                tacticsActivity3.enableLeftButton(tacticsActivity3.arrowLeft2);
                TacticsActivity tacticsActivity4 = TacticsActivity.this;
                tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight2);
            }
        });
        this.arrowLeft3.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.gameplay.getSelectedItemPosition() - 1 >= 0) {
                    TacticsActivity.this.gameplay.setSelection(TacticsActivity.this.gameplay.getSelectedItemPosition() - 1, true);
                }
                if (TacticsActivity.this.gameplay.getSelectedItemPosition() == 0) {
                    TacticsActivity tacticsActivity = TacticsActivity.this;
                    tacticsActivity.disableLeftButton(tacticsActivity.arrowLeft3);
                    TacticsActivity tacticsActivity2 = TacticsActivity.this;
                    tacticsActivity2.enableRightButton(tacticsActivity2.arrowRight3);
                    return;
                }
                TacticsActivity tacticsActivity3 = TacticsActivity.this;
                tacticsActivity3.enableLeftButton(tacticsActivity3.arrowLeft3);
                TacticsActivity tacticsActivity4 = TacticsActivity.this;
                tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight3);
            }
        });
        this.arrowRight3.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.gameplay.getSelectedItemPosition() + 1 < TacticsActivity.this.gameplay.getCount()) {
                    TacticsActivity.this.gameplay.setSelection(TacticsActivity.this.gameplay.getSelectedItemPosition() + 1, true);
                }
                if (TacticsActivity.this.gameplay.getSelectedItemPosition() == TacticsActivity.this.gameplay.getCount() - 1) {
                    TacticsActivity tacticsActivity = TacticsActivity.this;
                    tacticsActivity.disableRightButton(tacticsActivity.arrowRight3);
                    TacticsActivity tacticsActivity2 = TacticsActivity.this;
                    tacticsActivity2.enableLeftButton(tacticsActivity2.arrowLeft3);
                    return;
                }
                TacticsActivity tacticsActivity3 = TacticsActivity.this;
                tacticsActivity3.enableLeftButton(tacticsActivity3.arrowLeft3);
                TacticsActivity tacticsActivity4 = TacticsActivity.this;
                tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight3);
            }
        });
        this.arrowLeft4.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.pressing.getSelectedItemPosition() - 1 >= 0) {
                    TacticsActivity.this.pressing.setSelection(TacticsActivity.this.pressing.getSelectedItemPosition() - 1, true);
                }
                if (TacticsActivity.this.pressing.getSelectedItemPosition() == 0) {
                    TacticsActivity tacticsActivity = TacticsActivity.this;
                    tacticsActivity.disableLeftButton(tacticsActivity.arrowLeft4);
                    TacticsActivity tacticsActivity2 = TacticsActivity.this;
                    tacticsActivity2.enableRightButton(tacticsActivity2.arrowRight4);
                    return;
                }
                TacticsActivity tacticsActivity3 = TacticsActivity.this;
                tacticsActivity3.enableLeftButton(tacticsActivity3.arrowLeft4);
                TacticsActivity tacticsActivity4 = TacticsActivity.this;
                tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight4);
            }
        });
        this.arrowRight4.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.pressing.getSelectedItemPosition() + 1 < TacticsActivity.this.pressing.getCount()) {
                    TacticsActivity.this.pressing.setSelection(TacticsActivity.this.pressing.getSelectedItemPosition() + 1, true);
                }
                if (TacticsActivity.this.pressing.getSelectedItemPosition() == TacticsActivity.this.pressing.getCount() - 1) {
                    TacticsActivity tacticsActivity = TacticsActivity.this;
                    tacticsActivity.disableRightButton(tacticsActivity.arrowRight4);
                    TacticsActivity tacticsActivity2 = TacticsActivity.this;
                    tacticsActivity2.enableLeftButton(tacticsActivity2.arrowLeft4);
                    return;
                }
                TacticsActivity tacticsActivity3 = TacticsActivity.this;
                tacticsActivity3.enableLeftButton(tacticsActivity3.arrowLeft4);
                TacticsActivity tacticsActivity4 = TacticsActivity.this;
                tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight4);
            }
        });
        this.arrowLeft5.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.12
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.timeWasting.getSelectedItemPosition() - 1 >= 0) {
                    TacticsActivity.this.timeWasting.setSelection(TacticsActivity.this.timeWasting.getSelectedItemPosition() - 1, true);
                }
                if (TacticsActivity.this.timeWasting.getSelectedItemPosition() == 0) {
                    TacticsActivity tacticsActivity = TacticsActivity.this;
                    tacticsActivity.disableLeftButton(tacticsActivity.arrowLeft5);
                    TacticsActivity tacticsActivity2 = TacticsActivity.this;
                    tacticsActivity2.enableRightButton(tacticsActivity2.arrowRight5);
                    return;
                }
                TacticsActivity tacticsActivity3 = TacticsActivity.this;
                tacticsActivity3.enableLeftButton(tacticsActivity3.arrowLeft5);
                TacticsActivity tacticsActivity4 = TacticsActivity.this;
                tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight5);
            }
        });
        this.arrowRight5.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.timeWasting.getSelectedItemPosition() + 1 < TacticsActivity.this.timeWasting.getCount()) {
                    TacticsActivity.this.timeWasting.setSelection(TacticsActivity.this.timeWasting.getSelectedItemPosition() + 1, true);
                }
                if (TacticsActivity.this.timeWasting.getSelectedItemPosition() == TacticsActivity.this.timeWasting.getCount() - 1) {
                    TacticsActivity tacticsActivity = TacticsActivity.this;
                    tacticsActivity.disableRightButton(tacticsActivity.arrowRight5);
                    TacticsActivity tacticsActivity2 = TacticsActivity.this;
                    tacticsActivity2.enableLeftButton(tacticsActivity2.arrowLeft5);
                    return;
                }
                TacticsActivity tacticsActivity3 = TacticsActivity.this;
                tacticsActivity3.enableLeftButton(tacticsActivity3.arrowLeft5);
                TacticsActivity tacticsActivity4 = TacticsActivity.this;
                tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight5);
            }
        });
        this.arrowLeft6.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.14
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.offsideTraps.getSelectedItemPosition() - 1 >= 0) {
                    TacticsActivity.this.offsideTraps.setSelection(TacticsActivity.this.offsideTraps.getSelectedItemPosition() - 1, true);
                }
                if (TacticsActivity.this.offsideTraps.getSelectedItemPosition() == 0) {
                    TacticsActivity tacticsActivity = TacticsActivity.this;
                    tacticsActivity.disableLeftButton(tacticsActivity.arrowLeft6);
                    TacticsActivity tacticsActivity2 = TacticsActivity.this;
                    tacticsActivity2.enableRightButton(tacticsActivity2.arrowRight6);
                    return;
                }
                TacticsActivity tacticsActivity3 = TacticsActivity.this;
                tacticsActivity3.enableLeftButton(tacticsActivity3.arrowLeft6);
                TacticsActivity tacticsActivity4 = TacticsActivity.this;
                tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight6);
            }
        });
        this.arrowRight6.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.15
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.offsideTraps.getSelectedItemPosition() + 1 < TacticsActivity.this.offsideTraps.getCount()) {
                    TacticsActivity.this.offsideTraps.setSelection(TacticsActivity.this.offsideTraps.getSelectedItemPosition() + 1, true);
                }
                if (TacticsActivity.this.offsideTraps.getSelectedItemPosition() == TacticsActivity.this.offsideTraps.getCount() - 1) {
                    TacticsActivity tacticsActivity = TacticsActivity.this;
                    tacticsActivity.disableRightButton(tacticsActivity.arrowRight6);
                    TacticsActivity tacticsActivity2 = TacticsActivity.this;
                    tacticsActivity2.enableLeftButton(tacticsActivity2.arrowLeft6);
                    return;
                }
                TacticsActivity tacticsActivity3 = TacticsActivity.this;
                tacticsActivity3.enableLeftButton(tacticsActivity3.arrowLeft6);
                TacticsActivity tacticsActivity4 = TacticsActivity.this;
                tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight6);
            }
        });
        this.arrowLeft7.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.16
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.individualOrders.getSelectedItemPosition() - 1 >= 0) {
                    TacticsActivity.this.individualOrders.setSelection(TacticsActivity.this.individualOrders.getSelectedItemPosition() - 1, true);
                }
                if (TacticsActivity.this.individualOrders.getSelectedItemPosition() == 0) {
                    TacticsActivity tacticsActivity = TacticsActivity.this;
                    tacticsActivity.disableLeftButton(tacticsActivity.arrowLeft7);
                    TacticsActivity tacticsActivity2 = TacticsActivity.this;
                    tacticsActivity2.enableRightButton(tacticsActivity2.arrowRight7);
                    return;
                }
                TacticsActivity tacticsActivity3 = TacticsActivity.this;
                tacticsActivity3.enableLeftButton(tacticsActivity3.arrowLeft7);
                TacticsActivity tacticsActivity4 = TacticsActivity.this;
                tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight7);
            }
        });
        this.arrowRight7.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.17
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (TacticsActivity.this.individualOrders.getSelectedItemPosition() + 1 < TacticsActivity.this.individualOrders.getCount()) {
                    TacticsActivity.this.individualOrders.setSelection(TacticsActivity.this.individualOrders.getSelectedItemPosition() + 1, true);
                }
                if (TacticsActivity.this.individualOrders.getSelectedItemPosition() == TacticsActivity.this.individualOrders.getCount() - 1) {
                    TacticsActivity tacticsActivity = TacticsActivity.this;
                    tacticsActivity.disableRightButton(tacticsActivity.arrowRight7);
                    TacticsActivity tacticsActivity2 = TacticsActivity.this;
                    tacticsActivity2.enableLeftButton(tacticsActivity2.arrowLeft7);
                    return;
                }
                TacticsActivity tacticsActivity3 = TacticsActivity.this;
                tacticsActivity3.enableLeftButton(tacticsActivity3.arrowLeft7);
                TacticsActivity tacticsActivity4 = TacticsActivity.this;
                tacticsActivity4.enableRightButton(tacticsActivity4.arrowRight7);
            }
        });
        for (int i = 0; i < allFormations.size(); i++) {
            if (allFormations.get(i).getName().equals(this.ud.getChosenCountry().getNationalTeam().getTactics().getFormation().getName())) {
                this.formation.setSelection(i);
            }
        }
        this.gameplay.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.18
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> arg0) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                TacticsActivity.this.ud.getChosenCountry().getNationalTeam().getTactics().setGameplay(Gameplay.values()[position]);
            }
        });
        this.gameplay.setEnabled(false);
        this.pressing.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.19
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> arg0) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                TacticsActivity.this.ud.getChosenCountry().getNationalTeam().getTactics().setPressing(Pressing.values()[position]);
            }
        });
        this.pressing.setEnabled(false);
        this.timeWasting.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.20
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> arg0) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                TacticsActivity.this.ud.getChosenCountry().getNationalTeam().getTactics().setTimeWasting(TimeWasting.values()[position]);
            }
        });
        this.timeWasting.setEnabled(false);
        this.offsideTraps.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.21
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> arg0) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                TacticsActivity.this.ud.getChosenCountry().getNationalTeam().getTactics().setOffsideTraps(OffsideTraps.values()[position]);
            }
        });
        this.offsideTraps.setEnabled(false);
        if (this.formation.getSelectedItemPosition() == 0) {
            disableLeftButton(this.arrowLeft2);
        }
        if (this.formation.getSelectedItemPosition() == this.formation.getCount() - 1) {
            disableRightButton(this.arrowRight2);
        }
        if (this.gameplay.getSelectedItemPosition() == 0) {
            disableLeftButton(this.arrowLeft3);
        }
        if (this.gameplay.getSelectedItemPosition() == this.gameplay.getCount() - 1) {
            disableRightButton(this.arrowRight3);
        }
        if (this.pressing.getSelectedItemPosition() == 0) {
            disableLeftButton(this.arrowLeft4);
        }
        if (this.pressing.getSelectedItemPosition() == this.pressing.getCount() - 1) {
            disableRightButton(this.arrowRight4);
        }
        if (this.timeWasting.getSelectedItemPosition() == 0) {
            disableLeftButton(this.arrowLeft5);
        }
        if (this.timeWasting.getSelectedItemPosition() == this.timeWasting.getCount() - 1) {
            disableRightButton(this.arrowRight5);
        }
        if (this.offsideTraps.getSelectedItemPosition() == 0) {
            disableLeftButton(this.arrowLeft6);
        }
        if (this.offsideTraps.getSelectedItemPosition() == this.offsideTraps.getCount() - 1) {
            disableRightButton(this.arrowRight6);
        }
        ((ImageView) findViewById(R.id.assistantIcon)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.22
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                new AssistantDialog(this, (byte) 0, TacticsActivity.this.ud).show();
            }
        });
        final CustomFontTextView customFontTextView2 = (CustomFontTextView) findViewById(R.id.parameter);
        final int[] iArr = {R.string.tackling, R.string.strength, R.string.heading, R.string.passing, R.string.crossing, R.string.technique, R.string.agility, R.string.shooting, R.string.charisma};
        customFontTextView2.setText(iArr[this.showedParameter]);
        customFontTextView2.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.TacticsActivity.23
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                TacticsActivity tacticsActivity = TacticsActivity.this;
                tacticsActivity.showedParameter = tacticsActivity.individualOrdersAdapter.showNextParameter();
                customFontTextView2.setText(iArr[TacticsActivity.this.showedParameter]);
                TacticsActivity.this.individualOrdersAdapter.notifyDataSetChanged();
            }
        });
    }

    void showIndividualOrders(int showedOrder) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 11; i++) {
            HashMap hashMap = new HashMap();
            hashMap.put("nr", Integer.valueOf(i));
            hashMap.put("position", this.ud.getChosenCountry().getNationalTeam().getTactics().getFormation().getPositions()[i]);
            Player player = null;
            for (Player player2 : this.ud.getChosenCountry().getNationalTeam().getPlayers()) {
                if (player2.getSelection() == i) {
                    player = player2;
                }
            }
            String str2 = "-";
            if (player != null) {
                hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, player.getName());
            } else {
                hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, "-");
            }
            hashMap.put("age", player != null ? Byte.valueOf(player.getAge()) : "-");
            hashMap.put("capsGoals", player != null ? player.getCaps() + "/" + player.getGoals() : "");
            hashMap.put("edited", player != null ? player.isEdited() + "" : "");
            if (player != null) {
                CompletePlayer completePlayer = (CompletePlayer) player;
                str = completePlayer.getClub() == null ? "-" : completePlayer.getClub().getName();
            } else {
                str = "";
            }
            hashMap.put("team", str);
            hashMap.put("nation", Uri.parse("android.resource://pl.mkrstudio.truefootballnm/" + getResources().getIdentifier(this.ud.getChosenCountry().getCode().toLowerCase(new Locale("en")), "drawable", getPackageName())));
            hashMap.put("captain", this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getCaptain());
            hashMap.put("closeFreeKicks", this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getCloseFreeKicks());
            hashMap.put("cornerKicks", this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getCornerKicks());
            hashMap.put("diving", this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getDiving());
            hashMap.put("dribbling", this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getDribbling());
            hashMap.put("farFreeKicks", this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getFarFreeKicks());
            hashMap.put("passes", this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getPasses());
            hashMap.put("penaltyKicks", this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getPenaltyKicks());
            hashMap.put("shots", this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getShots());
            hashMap.put("tackling", this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getTackling());
            hashMap.put("tacklingParameter", player != null ? ((int) player.getTackling()) + "" : "-");
            hashMap.put("strengthParameter", player != null ? ((int) player.getStrength()) + "" : "-");
            hashMap.put("headingParameter", player != null ? ((int) player.getHeading()) + "" : "-");
            hashMap.put("passingParameter", player != null ? ((int) player.getPassing()) + "" : "-");
            hashMap.put("crossingParameter", player != null ? ((int) player.getCrossing()) + "" : "-");
            hashMap.put("techniqueParameter", player != null ? ((int) player.getTechnique()) + "" : "-");
            hashMap.put("agilityParameter", player != null ? ((int) player.getAgility()) + "" : "-");
            hashMap.put("shootingParameter", player != null ? ((int) player.getShooting()) + "" : "-");
            if (player != null) {
                str2 = ((int) player.getCharisma()) + "";
            }
            hashMap.put("charismaParameter", str2);
            arrayList.add(hashMap);
        }
        ListView listView = (ListView) findViewById(R.id.ordersLV);
        IndividualOrdersAdapter individualOrdersAdapter = new IndividualOrdersAdapter(this, 0, arrayList, showedOrder, this.showedParameter);
        this.individualOrdersAdapter = individualOrdersAdapter;
        listView.setAdapter((ListAdapter) individualOrdersAdapter);
    }

    public void onCaptainClick(int which) {
        int ordinal = (this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getCaptain().ordinal() + 1) % 2;
        Captain[] captainArr = {Captain.NO, Captain.YES};
        this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].setCaptain(captainArr[ordinal]);
        if (captainArr[ordinal] == Captain.YES) {
            for (int i = 0; i < 11; i++) {
                if (which != i) {
                    this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].setCaptain(Captain.NO);
                }
            }
        }
        this.individualOrdersAdapter.changeValue("captain", which, "" + this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getCaptain());
        this.individualOrdersAdapter.notifyDataSetChanged();
    }

    public void onCloseFreeKicksClick(int which) {
        int ordinal = (this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getCloseFreeKicks().ordinal() + 1) % 3;
        CloseFreeKicks[] closeFreeKicksArr = {CloseFreeKicks.STAY_AWAY, CloseFreeKicks.PENALTY_AREA, CloseFreeKicks.EXECUTE};
        this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].setCloseFreeKicks(closeFreeKicksArr[ordinal]);
        if (closeFreeKicksArr[ordinal] == CloseFreeKicks.EXECUTE) {
            for (int i = 0; i < 11; i++) {
                if (which != i && this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getCloseFreeKicks() == CloseFreeKicks.EXECUTE) {
                    this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].setCloseFreeKicks(CloseFreeKicks.STAY_AWAY);
                }
            }
        }
        this.individualOrdersAdapter.changeValue("closeFreeKicks", which, "" + this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getCloseFreeKicks());
        this.individualOrdersAdapter.notifyDataSetChanged();
    }

    public void onCornerKicksClick(int which) {
        int ordinal = (this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getCornerKicks().ordinal() + 1) % 3;
        CornerKicks[] cornerKicksArr = {CornerKicks.STAY_AWAY, CornerKicks.PENALTY_AREA, CornerKicks.EXECUTE};
        this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].setCornerKicks(cornerKicksArr[ordinal]);
        if (cornerKicksArr[ordinal] == CornerKicks.EXECUTE) {
            for (int i = 0; i < 11; i++) {
                if (which != i && this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getCornerKicks() == CornerKicks.EXECUTE) {
                    this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].setCornerKicks(CornerKicks.STAY_AWAY);
                }
            }
        }
        this.individualOrdersAdapter.changeValue("cornerKicks", which, "" + this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getCornerKicks());
        this.individualOrdersAdapter.notifyDataSetChanged();
    }

    public void onDivingClick(int which) {
        this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].setDiving(new Diving[]{Diving.NEVER, Diving.SOMETIMES, Diving.OFTEN}[(this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getDiving().ordinal() + 1) % 3]);
        this.individualOrdersAdapter.changeValue("diving", which, "" + this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getDiving());
        this.individualOrdersAdapter.notifyDataSetChanged();
    }

    public void onDribblingClick(int which) {
        this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].setDribbling(new Dribbling[]{Dribbling.NEVER, Dribbling.SOMETIMES, Dribbling.OFTEN}[(this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getDribbling().ordinal() + 1) % 3]);
        this.individualOrdersAdapter.changeValue("dribbling", which, "" + this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getDribbling());
        this.individualOrdersAdapter.notifyDataSetChanged();
    }

    public void onFarFreeKicksClick(int which) {
        int ordinal = (this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getFarFreeKicks().ordinal() + 1) % 3;
        FarFreeKicks[] farFreeKicksArr = {FarFreeKicks.STAY_AWAY, FarFreeKicks.PENALTY_AREA, FarFreeKicks.EXECUTE};
        this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].setFarFreeKicks(farFreeKicksArr[ordinal]);
        if (farFreeKicksArr[ordinal] == FarFreeKicks.EXECUTE) {
            for (int i = 0; i < 11; i++) {
                if (which != i && this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getFarFreeKicks() == FarFreeKicks.EXECUTE) {
                    this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].setFarFreeKicks(FarFreeKicks.STAY_AWAY);
                }
            }
        }
        this.individualOrdersAdapter.changeValue("farFreeKicks", which, "" + this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getFarFreeKicks());
        this.individualOrdersAdapter.notifyDataSetChanged();
    }

    public void onPassesClick(int which) {
        this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].setPasses(new Passes[]{Passes.SHORT_PASSES, Passes.MIXED, Passes.LONG_PASSES}[(this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getPasses().ordinal() + 1) % 3]);
        this.individualOrdersAdapter.changeValue("passes", which, "" + this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getPasses());
        this.individualOrdersAdapter.notifyDataSetChanged();
    }

    public void onPenaltyKicksClick(int which) {
        int ordinal = (this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getPenaltyKicks().ordinal() + 1) % 2;
        PenaltyKicks[] penaltyKicksArr = {PenaltyKicks.STAY_AWAY, PenaltyKicks.EXECUTE};
        this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].setPenaltyKicks(penaltyKicksArr[ordinal]);
        if (penaltyKicksArr[ordinal] == PenaltyKicks.EXECUTE) {
            for (int i = 0; i < 11; i++) {
                if (which != i && this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].getPenaltyKicks() == PenaltyKicks.EXECUTE) {
                    this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[i].setPenaltyKicks(PenaltyKicks.STAY_AWAY);
                }
            }
        }
        this.individualOrdersAdapter.changeValue("penaltyKicks", which, "" + this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getPenaltyKicks());
        this.individualOrdersAdapter.notifyDataSetChanged();
    }

    public void onShotsClick(int which) {
        this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].setShots(new Shots[]{Shots.NEVER, Shots.SOMETIMES, Shots.OFTEN, Shots.ALWAYS}[(this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getShots().ordinal() + 1) % 4]);
        this.individualOrdersAdapter.changeValue("shots", which, "" + this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getShots());
        this.individualOrdersAdapter.notifyDataSetChanged();
    }

    public void onTacklingClick(int which) {
        this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].setTackling(new Tackling[]{Tackling.LIGHT, Tackling.NORMAL, Tackling.AGGRESIVE}[(this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getTackling().ordinal() + 1) % 3]);
        this.individualOrdersAdapter.changeValue("tackling", which, "" + this.ud.getChosenCountry().getNationalTeam().getTactics().getIndividualOrders()[which].getTackling());
        this.individualOrdersAdapter.notifyDataSetChanged();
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

    void showFormation(Formation formation) {
        int i;
        int i2;
        int i3;
        TacticsActivity tacticsActivity = this;
        LinearLayout linearLayout = (LinearLayout) tacticsActivity.findViewById(R.id.goalkeeper);
        LinearLayout linearLayout2 = (LinearLayout) tacticsActivity.findViewById(R.id.sweepers);
        LinearLayout linearLayout3 = (LinearLayout) tacticsActivity.findViewById(R.id.defenders);
        LinearLayout linearLayout4 = (LinearLayout) tacticsActivity.findViewById(R.id.defensiveMidfielders);
        LinearLayout linearLayout5 = (LinearLayout) tacticsActivity.findViewById(R.id.midfielders);
        LinearLayout linearLayout6 = (LinearLayout) tacticsActivity.findViewById(R.id.offensiveMidfielders);
        LinearLayout linearLayout7 = (LinearLayout) tacticsActivity.findViewById(R.id.forwards);
        linearLayout.removeAllViews();
        linearLayout2.removeAllViews();
        linearLayout3.removeAllViews();
        linearLayout4.removeAllViews();
        linearLayout5.removeAllViews();
        linearLayout6.removeAllViews();
        linearLayout7.removeAllViews();
        int i4 = 0;
        while (i4 < formation.getPositions().length) {
            ImageView imageView = new ImageView(tacticsActivity);
            imageView.setImageResource(R.drawable.shirt);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) getResources().getDimension(R.dimen.shirt_size), (int) getResources().getDimension(R.dimen.shirt_size));
            layoutParams.gravity = 17;
            imageView.setLayoutParams(layoutParams);
            if (formation.getPositions()[i4] == Position.GK) {
                linearLayout.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.SW) {
                linearLayout2.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.LB) {
                linearLayout3.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.CB) {
                linearLayout3.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.RB) {
                linearLayout3.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.LWB) {
                if (formation.getName().equals("5-3-2 (2)") || formation.getName().equals("5-4-1 (2)")) {
                    layoutParams.gravity = 3;
                    layoutParams.width = ((int) getResources().getDimension(R.dimen.shirt_size)) * 3;
                    imageView.setLayoutParams(layoutParams);
                }
                linearLayout4.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.DM) {
                linearLayout4.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.RWB) {
                if (formation.getName().equals("5-3-2 (2)") || formation.getName().equals("5-4-1 (2)")) {
                    layoutParams.gravity = 5;
                    layoutParams.width = ((int) getResources().getDimension(R.dimen.shirt_size)) * 3;
                    imageView.setLayoutParams(layoutParams);
                }
                linearLayout4.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.LM) {
                if (formation.getName().equals("4-3-2-1") || formation.getName().equals("4-1-2-1-2")) {
                    layoutParams.gravity = 3;
                    layoutParams.width = ((int) getResources().getDimension(R.dimen.shirt_size)) * 3;
                    imageView.setLayoutParams(layoutParams);
                }
                linearLayout5.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.CM) {
                linearLayout5.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.RM) {
                if (formation.getName().equals("4-3-2-1") || formation.getName().equals("4-1-2-1-2")) {
                    layoutParams.gravity = 5;
                    layoutParams.width = ((int) getResources().getDimension(R.dimen.shirt_size)) * 3;
                    imageView.setLayoutParams(layoutParams);
                }
                linearLayout5.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.LW) {
                if (formation.getName().equals("4-4-2 (2)") || formation.getName().equals("4-3-3") || formation.getName().equals("4-5-1 (2)")) {
                    layoutParams.gravity = 3;
                    i3 = 3;
                    layoutParams.width = ((int) getResources().getDimension(R.dimen.shirt_size)) * 3;
                    imageView.setLayoutParams(layoutParams);
                } else {
                    i3 = 3;
                }
                if (formation.getName().equals("4-5-1")) {
                    layoutParams.gravity = i3;
                    layoutParams.width = ((int) getResources().getDimension(R.dimen.shirt_size)) * 2;
                    imageView.setLayoutParams(layoutParams);
                }
                linearLayout6.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.AM) {
                linearLayout6.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.RW) {
                if (formation.getName().equals("4-4-2 (2)") || formation.getName().equals("4-3-3") || formation.getName().equals("4-5-1 (2)")) {
                    i = 5;
                    layoutParams.gravity = 5;
                    Resources resources = getResources();
                    i2 = R.dimen.shirt_size;
                    layoutParams.width = ((int) resources.getDimension(R.dimen.shirt_size)) * 3;
                    imageView.setLayoutParams(layoutParams);
                } else {
                    i = 5;
                    i2 = R.dimen.shirt_size;
                }
                if (formation.getName().equals("4-5-1")) {
                    layoutParams.gravity = i;
                    layoutParams.width = ((int) getResources().getDimension(i2)) * 2;
                    imageView.setLayoutParams(layoutParams);
                }
                linearLayout6.addView(imageView);
            }
            if (formation.getPositions()[i4] == Position.CF) {
                linearLayout7.addView(imageView);
            }
            i4++;
            tacticsActivity = this;
        }
    }

    void changeFormation(Formation formation) {
        this.ud.getChosenCountry().getNationalTeam().getTactics().setFormation(formation);
        showIndividualOrders(0);
    }

    public void showPlayerInfo(int i) {
        for (Player player : this.ud.getChosenCountry().getNationalTeam().getPlayers()) {
            if (player.getSelection() == i) {
                new PlayerInfoDialog(this, player, this.ud.isSelectionsMade()).show();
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
