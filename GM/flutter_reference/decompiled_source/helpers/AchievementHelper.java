package pl.mkrstudio.truefootballnm.helpers;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import org.shaded.apache.http.HttpStatus;

/* loaded from: classes.dex */
public class AchievementHelper {
    static final String AB = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static int achievementCount = 32;
    static boolean achievementsModeOn = true;
    static int[] achievementPts = {1, 1, 1, 1, 3, 5, 10, 10, 10, 10, 15, 40, 50, 50, 50, 50, 50, 75, 75, 100, 100, 100, 100, 100, 200, 200, 250, 250, HttpStatus.SC_INTERNAL_SERVER_ERROR, 750, 1000, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED};
    static int[] achievementReq = {1, 1, 1, 1, 1, 3, 3, 10, 20, 99, 10, 6, 50, 10, 1, 100, 50, 100, 25, 10, 100, 10, 25, 100, 100, 50, 25, 50, HttpStatus.SC_INTERNAL_SERVER_ERROR, 100, 150, 100};
    static Random rnd = new Random();

    public static int[] getAchievementPts() {
        return achievementPts;
    }

    public static int[] getAchievementReq() {
        return achievementReq;
    }

    public static List<String> getAchievementsToShow(Context context) {
        ArrayList arrayList = new ArrayList();
        SharedPreferences sharedPreferences = context.getSharedPreferences("achievementShow", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("achievementUnlocked", 0);
        for (int i = 0; i < achievementCount; i++) {
            if (sharedPreferences.getBoolean("" + i, false)) {
                if (!sharedPreferences2.getBoolean("" + i, false)) {
                    arrayList.add("" + i);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putBoolean("" + i, false);
                    edit.commit();
                    SharedPreferences.Editor edit2 = sharedPreferences2.edit();
                    edit2.putBoolean("" + i, true);
                    edit2.commit();
                }
            }
        }
        return arrayList;
    }

    public static int getAchievementUserResult(int which, Context context) {
        return context.getSharedPreferences("achievementUser", 0).getInt("" + which, 0);
    }

    public static void setAchievementResult(int which, int howMany, Context context) {
        if (achievementsModeOn) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("achievementUser", 0);
            int i = sharedPreferences.getInt("" + which, 0);
            if (i >= howMany || i >= achievementReq[which]) {
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putInt("" + which, howMany);
            edit.commit();
            if (howMany >= achievementReq[which]) {
                SharedPreferences.Editor edit2 = context.getSharedPreferences("achievementShow", 0).edit();
                edit2.putBoolean("" + which, true);
                edit2.commit();
            }
        }
    }

    public static void addToAchievementResult(int which, int howMany, Context context) {
        if (achievementsModeOn) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("achievementUser", 0);
            int i = sharedPreferences.getInt("" + which, 0);
            if (i < achievementReq[which]) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                int i2 = i + howMany;
                edit.putInt("" + which, i2);
                edit.commit();
                if (i2 >= achievementReq[which]) {
                    SharedPreferences.Editor edit2 = context.getSharedPreferences("achievementShow", 0).edit();
                    edit2.putBoolean("" + which, true);
                    edit2.commit();
                }
            }
        }
    }

    public static String randomString(int len) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            sb.append(AB.charAt(rnd.nextInt(62)));
        }
        return sb.toString();
    }

    static String[] generateUserAndPass() {
        return new String[]{randomString(15), randomString(15)};
    }

    public static void initAchievements(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("userPass", 0);
        if (sharedPreferences.getBoolean("initialized", false)) {
            return;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String[] generateUserAndPass = generateUserAndPass();
        edit.putString("user", generateUserAndPass[0]);
        edit.putString("pass", generateUserAndPass[1]);
        edit.putString("displayedName", "");
        if (Locale.getDefault().getLanguage().equals("cs")) {
            edit.putString("country", "CZE");
        } else if (Locale.getDefault().getLanguage().equals("de")) {
            edit.putString("country", "GER");
        } else if (Locale.getDefault().getLanguage().equals("el")) {
            edit.putString("country", "GRE");
        } else if (Locale.getDefault().getLanguage().equals("es")) {
            edit.putString("country", "ESP");
        } else if (Locale.getDefault().getLanguage().equals("fr")) {
            edit.putString("country", "FRA");
        } else if (Locale.getDefault().getLanguage().equals("hr")) {
            edit.putString("country", "CRO");
        } else if (Locale.getDefault().getLanguage().equals("in")) {
            edit.putString("country", "IDN");
        } else if (Locale.getDefault().getLanguage().equals("it")) {
            edit.putString("country", "ITA");
        } else if (Locale.getDefault().getLanguage().equals("pl")) {
            edit.putString("country", "POL");
        } else if (Locale.getDefault().getLanguage().equals("pt")) {
            edit.putString("country", "POR");
        } else if (Locale.getDefault().getLanguage().equals("ro")) {
            edit.putString("country", "ROM");
        } else if (Locale.getDefault().getLanguage().equals("ru")) {
            edit.putString("country", "RUS");
        } else if (Locale.getDefault().getLanguage().equals("sw")) {
            edit.putString("country", "KEN");
        } else if (Locale.getDefault().getLanguage().equals("tr")) {
            edit.putString("country", "TUR");
        } else if (Locale.getDefault().getLanguage().equals("vi")) {
            edit.putString("country", "VIE");
        } else if (Locale.getDefault().getLanguage().equals("zh")) {
            edit.putString("country", "CHN");
        } else {
            edit.putString("country", "ENG");
        }
        edit.putBoolean("initialized", true);
        edit.commit();
        SharedPreferences.Editor edit2 = context.getSharedPreferences("achievementUser", 0).edit();
        for (int i = 0; i < achievementCount; i++) {
            edit2.putInt("" + i, 0);
        }
        edit2.commit();
        SharedPreferences.Editor edit3 = context.getSharedPreferences("achievementShow", 0).edit();
        for (int i2 = 0; i2 < achievementCount; i2++) {
            edit3.putBoolean("" + i2, false);
        }
        edit3.commit();
        SharedPreferences.Editor edit4 = context.getSharedPreferences("achievementUnlocked", 0).edit();
        for (int i3 = 0; i3 < achievementCount; i3++) {
            edit4.putBoolean("" + i3, false);
        }
        edit4.commit();
        SharedPreferences.Editor edit5 = context.getSharedPreferences("trophies", 0).edit();
        edit5.putInt("trophies_size", 0);
        edit5.commit();
        setAchievementResult(9, 50, context);
        addToAchievementResult(15, 50, context);
        addToAchievementResult(17, 50, context);
        addToAchievementResult(20, 50, context);
    }
}
