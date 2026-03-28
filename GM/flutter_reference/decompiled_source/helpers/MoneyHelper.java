package pl.mkrstudio.truefootballnm.helpers;

import com.google.android.gms.ads.RequestConfiguration;
import com.shaded.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* loaded from: classes2.dex */
public class MoneyHelper {
    public static double round(double value, int places) {
        if (places < 0) {
            throw new IllegalArgumentException();
        }
        double pow = (long) Math.pow(10.0d, places);
        Double.isNaN(pow);
        double round = Math.round(value * pow);
        Double.isNaN(round);
        Double.isNaN(pow);
        return round / pow;
    }

    public static String formatSmallSum(int sum, String currency) {
        if (sum == 0) {
            return "0";
        }
        if (sum < 1000) {
            return sum + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + currency;
        }
        if (sum < 1000000) {
            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(new Locale("en", "US"));
            decimalFormatSymbols.setGroupingSeparator(' ');
            return new DecimalFormat("###,###", decimalFormatSymbols).format(sum) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + currency;
        }
        return sum + "";
    }

    public static String shortFormat(long sum, String currency) {
        if (sum == 0) {
            return "0 ";
        }
        if (sum < 1000) {
            return sum + "k";
        }
        if (sum < 1000000) {
            StringBuilder sb = new StringBuilder();
            double d = sum;
            Double.isNaN(d);
            sb.append(round(d / 1000.0d, 1));
            sb.append("M");
            return sb.toString();
        }
        if (sum < 1000000000) {
            StringBuilder sb2 = new StringBuilder();
            double d2 = sum;
            Double.isNaN(d2);
            sb2.append(round(d2 / 1000000.0d, 1));
            sb2.append(RequestConfiguration.MAX_AD_CONTENT_RATING_G);
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        double d3 = sum;
        Double.isNaN(d3);
        sb3.append(round(d3 / 1.0E9d, 1));
        sb3.append(RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        return sb3.toString();
    }

    public static String format(long sum, String currency) {
        if (sum == 0) {
            return "0 " + currency;
        }
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(new Locale("en", "US"));
        decimalFormatSymbols.setGroupingSeparator(' ');
        return new DecimalFormat("###,###", decimalFormatSymbols).format(sum) + " 000 " + currency;
    }
}
