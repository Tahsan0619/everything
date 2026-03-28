package pl.mkrstudio.truefootballnm.helpers;

import android.graphics.Color;
import org.shaded.apache.http.HttpStatus;
import pl.mkrstudio.truefootballnm.enums.Position;

/* loaded from: classes2.dex */
public class ColorHelper {
    public static int getColor(byte value) {
        int i = value - 50;
        return Color.rgb(Math.max(0, Math.min(255 - ((i * 255) / 50), 255)), Math.min(((value * 2) * 255) / 100, 255), Math.max(0, Math.min(255 - ((Math.abs(i) * 255) / 50), 255)));
    }

    public static int getRedColor() {
        return Color.rgb(255, 85, 0);
    }

    public static int getConditionColor(byte condition) {
        int max = Math.max(155, 255 - ((100 - condition) * 2));
        return Color.rgb(max, max, max);
    }

    public static int getBackgroundColor(String position) {
        if (position.equals("GK")) {
            return Color.parseColor("#55000000");
        }
        if (position.equals("LB") || position.equals("CB") || position.equals("RB") || position.equals("SW") || position.equals("LWB") || position.equals("RWB")) {
            return Color.parseColor("#11000000");
        }
        if (position.equals("LM") || position.equals("CM") || position.equals("RM") || position.equals("DM") || position.equals("AM") || position.equals("LW") || position.equals("RW")) {
            return Color.parseColor("#55000000");
        }
        if (position.equals("CF")) {
            return Color.parseColor("#11000000");
        }
        if (position.equals("SUB")) {
            return Color.rgb(255, 255, 255);
        }
        return Color.rgb(255, 255, 255);
    }

    public static int getEditedPlayerColor() {
        return Color.rgb(255, 255, 200);
    }

    public static int getPositionColor(String position) {
        if (position.equals("GK")) {
            return Color.rgb(15, 240, 42);
        }
        if (position.equals("LB") || position.equals("CB") || position.equals("RB") || position.equals("SW") || position.equals("LWB") || position.equals("RWB")) {
            return Color.rgb(224, 209, 0);
        }
        if (position.equals("LM") || position.equals("CM") || position.equals("RM") || position.equals("DM") || position.equals("AM") || position.equals("LW") || position.equals("RW")) {
            return Color.rgb(HttpStatus.SC_SWITCHING_PROTOCOLS, 181, 243);
        }
        if (position.equals("CF")) {
            return Color.rgb(253, HttpStatus.SC_SWITCHING_PROTOCOLS, 45);
        }
        if (position.equals("SUB")) {
            return Color.rgb(255, 255, 255);
        }
        return Color.rgb(255, 255, 255);
    }

    public static int getPositionColor(Position position) {
        return getPositionColor(position.toString());
    }

    static String colorDecToHex(int p_red, int p_green, int p_blue) {
        String hexString = Integer.toHexString(p_red);
        String hexString2 = Integer.toHexString(p_green);
        String hexString3 = Integer.toHexString(p_blue);
        if (hexString.length() == 1) {
            hexString = "0" + hexString;
        }
        if (hexString2.length() == 1) {
            hexString2 = "0" + hexString2;
        }
        if (hexString3.length() == 1) {
            hexString3 = "0" + hexString3;
        }
        return "#" + hexString + hexString2 + hexString3;
    }
}
