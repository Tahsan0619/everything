package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pl.mkrstudio.truefootballnm.enums.Rule;

/* loaded from: classes.dex */
public class Week implements Serializable {
    String code;
    List<Match> matches = new ArrayList();
    Rule rule;

    public List<Match> getTodayMatches(Time time) {
        ArrayList arrayList = new ArrayList();
        for (Match match : this.matches) {
            if (match.getHomeResult() == -1 && match.getAwayResult() == -1 && match.getDate().equals(time.getDateString())) {
                arrayList.add(match);
            }
        }
        return arrayList;
    }

    public List<Match> getMatches(List<String> dates, Team team) {
        ArrayList arrayList = new ArrayList();
        for (Match match : getMatches()) {
            if (match.getHomeResult() == -1 && match.getAwayResult() == -1 && (match.getHomeTeam() == team || match.getAwayTeam() == team)) {
                String date = match.getDate();
                Iterator<String> it = dates.iterator();
                while (it.hasNext()) {
                    if (it.next().equals(date)) {
                        arrayList.add(match);
                    }
                }
            }
        }
        return arrayList;
    }

    public Week(String code) {
        this.code = code;
    }

    public List<Match> getMatches() {
        return this.matches;
    }

    public void setMatches(List<Match> matches) {
        this.matches = matches;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Rule getRule() {
        return this.rule;
    }

    public void setRule(Rule rule) {
        this.rule = rule;
    }
}
