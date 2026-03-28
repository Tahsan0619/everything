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
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.adapters.JobOfferAdapter;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.JobOffer;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class JobOffersActivity extends Activity {
    JobOffersActivity joa = this;
    JobOffer offer;
    UserData ud;

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_job_offers);
        this.ud = (UserData) getApplication();
        initViews();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.getCustomConfig(newBase));
    }

    void initViews() {
        initJobOffersList();
        ((ImageView) findViewById(R.id.exit_icon)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.JobOffersActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                JobOffersActivity.this.finish();
            }
        });
    }

    void initJobOffersList() {
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.noOffers);
        if (this.ud.getJobOffers().isEmpty()) {
            customFontTextView.setVisibility(0);
        } else {
            customFontTextView.setVisibility(8);
        }
        ListView listView = (ListView) findViewById(R.id.jobOffers);
        ArrayList arrayList = new ArrayList();
        final List<JobOffer> jobOffers = this.ud.getJobOffers();
        Collections.sort(this.ud.getCountries(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.activities.JobOffersActivity.2
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Country country = (Country) o1;
                Country country2 = (Country) o2;
                if (country.getRankingPoints() > country2.getRankingPoints()) {
                    return -1;
                }
                return country.getRankingPoints() < country2.getRankingPoints() ? 1 : 0;
            }
        });
        for (JobOffer jobOffer : jobOffers) {
            HashMap hashMap = new HashMap();
            hashMap.put("countryCode", jobOffer.getCountry().getCode());
            hashMap.put("countryRank", Integer.valueOf(this.ud.getCountries().indexOf(jobOffer.getCountry()) + 1));
            arrayList.add(hashMap);
        }
        final JobOfferAdapter jobOfferAdapter = new JobOfferAdapter(this, 0, arrayList);
        jobOfferAdapter.setNotifyOnChange(true);
        listView.setAdapter((ListAdapter) jobOfferAdapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.JobOffersActivity.3
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
                jobOfferAdapter.setSelectedPosition(arg2);
                if (arg2 > -1) {
                    JobOffersActivity.this.offer = (JobOffer) jobOffers.get(arg2);
                    final Dialog dialog = new Dialog(JobOffersActivity.this.joa);
                    dialog.requestWindowFeature(1);
                    dialog.setContentView(R.layout.dialog_are_you_sure);
                    ((CustomFontTextView) dialog.findViewById(R.id.content)).setText(R.string.wantToTakeThisTeam);
                    ((Button) dialog.findViewById(R.id.yes)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.JobOffersActivity.3.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View arg02) {
                            JobOffersActivity.this.ud.changeTeam(JobOffersActivity.this.offer.getCountry(), JobOffersActivity.this.joa);
                            JobOffersActivity.this.finish();
                        }
                    });
                    ((Button) dialog.findViewById(R.id.no)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.JobOffersActivity.3.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View arg02) {
                            dialog.cancel();
                        }
                    });
                    dialog.show();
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
