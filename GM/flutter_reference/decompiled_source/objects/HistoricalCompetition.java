package pl.mkrstudio.truefootballnm.objects;

import pl.mkrstudio.truefootballnm.objects.competitions.Competition;

/* loaded from: classes2.dex */
public class HistoricalCompetition {
    String id;
    int[] playerRecord;
    boolean won;
    int year;

    public HistoricalCompetition() {
    }

    public HistoricalCompetition(Competition competition, Team chosenTeam, UserData ud, boolean won) {
        this.id = competition.getId();
        competition.getYear();
        this.playerRecord = new int[]{competition.getTeamWins(chosenTeam), competition.getTeamDraws(chosenTeam), competition.getTeamLosses(chosenTeam), competition.getTeamGoalsScored(chosenTeam), competition.getTeamGoalsLost(chosenTeam)};
        this.won = won;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int[] getPlayerRecord() {
        return this.playerRecord;
    }

    public void setPlayerRecord(int[] playerRecord) {
        this.playerRecord = playerRecord;
    }

    public boolean isWon() {
        return this.won;
    }

    public void setWon(boolean won) {
        this.won = won;
    }

    public int getYear() {
        return this.year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
