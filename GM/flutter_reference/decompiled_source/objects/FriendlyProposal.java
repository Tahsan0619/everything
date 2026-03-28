package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;

/* loaded from: classes.dex */
public class FriendlyProposal implements Serializable {
    byte daysToResponse;
    boolean home;
    Country rival;
    int week;
    int year;

    public FriendlyProposal(Country rival, int week, int year, boolean home, byte daysToResponse) {
        this.rival = rival;
        this.week = week;
        this.year = year;
        this.home = home;
        this.daysToResponse = daysToResponse;
    }

    public Country getRival() {
        return this.rival;
    }

    public void setRival(Country rival) {
        this.rival = rival;
    }

    public int getWeek() {
        return this.week;
    }

    public void setWeek(int week) {
        this.week = week;
    }

    public int getYear() {
        return this.year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isHome() {
        return this.home;
    }

    public void setHome(boolean home) {
        this.home = home;
    }

    public byte getDaysToResponse() {
        return this.daysToResponse;
    }

    public void setDaysToResponse(byte daysToResponse) {
        this.daysToResponse = daysToResponse;
    }
}
