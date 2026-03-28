package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;

/* loaded from: classes.dex */
public class Trophy implements Serializable {
    String competitionId;
    int year;

    public Trophy(String competitionId, int year) {
        this.competitionId = competitionId;
        this.year = year;
    }

    public String getCompetitionId() {
        return this.competitionId;
    }

    public void setCompetitionId(String competitionId) {
        this.competitionId = competitionId;
    }

    public int getYear() {
        return this.year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
