package pl.mkrstudio.truefootballnm.objects;

import com.shaded.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class U21Match implements Serializable {
    private static final long serialVersionUID = -5287284263695732193L;
    byte awayResult;
    String awayTeamCode;
    String date;
    byte homeResult;
    String homeTeamCode;
    List<String> userPlayerList = new ArrayList();
    List<String> userGoalScorers = new ArrayList();

    public String getUserGoalScorersString() {
        Collections.sort(this.userGoalScorers);
        String str = "";
        for (int i = 0; i < this.userGoalScorers.size(); i++) {
            if (i == 0 || !this.userGoalScorers.get(i - 1).equals(this.userGoalScorers.get(i))) {
                if (i != 0) {
                    str = str + ", ";
                }
                str = str + this.userGoalScorers.get(i);
                int i2 = 0;
                for (int i3 = i; i3 < this.userGoalScorers.size(); i3++) {
                    if (this.userGoalScorers.get(i).equals(this.userGoalScorers.get(i3))) {
                        i2++;
                    }
                }
                if (i2 >= 2) {
                    str = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + i2;
                }
            }
        }
        return str;
    }

    public String getUserPlayerListString() {
        String str = "";
        int i = 0;
        while (i < this.userPlayerList.size()) {
            str = str + this.userPlayerList.get(i);
            i++;
            if (i < this.userPlayerList.size()) {
                str = str + ", ";
            }
        }
        return str;
    }

    public String getHomeTeamCode() {
        return this.homeTeamCode;
    }

    public void setHomeTeamCode(String homeTeamCode) {
        this.homeTeamCode = homeTeamCode;
    }

    public String getAwayTeamCode() {
        return this.awayTeamCode;
    }

    public void setAwayTeamCode(String awayTeamCode) {
        this.awayTeamCode = awayTeamCode;
    }

    public byte getHomeResult() {
        return this.homeResult;
    }

    public void setHomeResult(byte homeResult) {
        this.homeResult = homeResult;
    }

    public byte getAwayResult() {
        return this.awayResult;
    }

    public void setAwayResult(byte awayResult) {
        this.awayResult = awayResult;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<String> getUserPlayerList() {
        return this.userPlayerList;
    }

    public void setUserPlayerList(List<String> userPlayerList) {
        this.userPlayerList = userPlayerList;
    }

    public List<String> getUserGoalScorers() {
        return this.userGoalScorers;
    }

    public void setUserGoalScorers(List<String> userGoalScorers) {
        this.userGoalScorers = userGoalScorers;
    }
}
