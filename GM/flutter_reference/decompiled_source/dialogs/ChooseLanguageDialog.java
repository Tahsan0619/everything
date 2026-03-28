package pl.mkrstudio.truefootballnm.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.StartActivity;
import pl.mkrstudio.truefootballnm.adapters.LanguagesAdapter;

/* loaded from: classes2.dex */
public class ChooseLanguageDialog extends Dialog {
    StartActivity act;
    String[] locales;

    public ChooseLanguageDialog(final Context context, String[] flags, String[] languages, String[] locales, StartActivity act) {
        super(context);
        requestWindowFeature(1);
        setContentView(R.layout.dialog_languages);
        this.act = act;
        this.locales = locales;
        showLanguages(flags, languages);
    }

    void showLanguages(String[] flags, String[] languages) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < languages.length; i++) {
            HashMap hashMap = new HashMap();
            hashMap.put("flag", flags[i]);
            hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, languages[i]);
            arrayList.add(hashMap);
        }
        ((ListView) findViewById(R.id.languagesLV)).setAdapter((ListAdapter) new LanguagesAdapter(getContext(), 0, arrayList, this));
    }

    public void changeLanguage(int position) {
        Locale locale = new Locale(this.locales[position]);
        if (!Locale.getDefault().getLanguage().equals(locale.getLanguage())) {
            this.act.changeLanguage(locale);
        } else {
            dismiss();
        }
    }
}
