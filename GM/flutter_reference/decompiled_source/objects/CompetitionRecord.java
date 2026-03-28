package pl.mkrstudio.truefootballnm.objects;

/* loaded from: classes2.dex */
public class CompetitionRecord {
    byte draws;
    int goalsLost;
    int goalsScored;
    byte losses;
    Team team;
    byte wins;

    public void init() {
        this.wins = (byte) 0;
        this.draws = (byte) 0;
        this.losses = (byte) 0;
        this.goalsScored = 0;
        this.goalsLost = 0;
    }

    public void init(Team team) {
        this.team = team;
        this.wins = (byte) 0;
        this.draws = (byte) 0;
        this.losses = (byte) 0;
        this.goalsScored = 0;
        this.goalsLost = 0;
    }

    public Team getTeam() {
        return this.team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public byte getWins() {
        return this.wins;
    }

    public void setWins(byte wins) {
        this.wins = wins;
    }

    public byte getDraws() {
        return this.draws;
    }

    public void setDraws(byte draws) {
        this.draws = draws;
    }

    public byte getLosses() {
        return this.losses;
    }

    public void setLosses(byte losses) {
        this.losses = losses;
    }

    public int getGoalsScored() {
        return this.goalsScored;
    }

    public void setGoalsScored(int goalsScored) {
        this.goalsScored = goalsScored;
    }

    public int getGoalsLost() {
        return this.goalsLost;
    }

    public void setGoalsLost(int goalsLost) {
        this.goalsLost = goalsLost;
    }
}
