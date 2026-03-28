package pl.mkrstudio.truefootballnm.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RadioButton;
import java.util.Locale;
import pl.mkrstudio.truefootballnm.activities.StartActivity;

/* loaded from: classes2.dex */
public class CustomFontRadioButton extends RadioButton {
    public CustomFontRadioButton(Context context) {
        super(context);
        setFonts();
    }

    public CustomFontRadioButton(Context context, AttributeSet attrSet) {
        super(context, attrSet);
        setFonts();
    }

    private void setFonts() {
        if (Locale.getDefault().getLanguage().equals("km")) {
            setTypeface(StartActivity.khmerTF);
        } else {
            setTypeface(StartActivity.defaultFont);
        }
    }
}
