package pl.mkrstudio.truefootballnm.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EditText;
import java.util.Locale;
import pl.mkrstudio.truefootballnm.activities.StartActivity;

/* loaded from: classes2.dex */
public class CustomFontEditText extends EditText {
    public CustomFontEditText(Context context) {
        super(context);
        setFonts();
    }

    public CustomFontEditText(Context context, AttributeSet attrSet) {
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
