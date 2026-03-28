package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public class ArchivedMatch implements Serializable {
    int attendance;
    byte awayResult;
    Team awayTeam;
    String competitionId;
    String date;
    Formation formation;
    byte homeResult;
    Team homeTeam;
    MatchReport report;
    List<Player> userPlayers;
    Stadium venue;

    public ArchivedMatch(Team homeTeam, Team awayTeam, int attendance, Stadium venue, byte homeResult, byte awayResult, Formation formation, MatchReport report, List<Player> userPlayers, String date, String competitionId) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.attendance = attendance;
        this.venue = venue;
        this.homeResult = homeResult;
        this.awayResult = awayResult;
        this.formation = formation;
        this.report = report;
        this.userPlayers = userPlayers;
        this.date = date;
        this.competitionId = competitionId;
    }

    public Team getHomeTeam() {
        return this.homeTeam;
    }

    public void setHomeTeam(Team homeTeam) {
        this.homeTeam = homeTeam;
    }

    public Team getAwayTeam() {
        return this.awayTeam;
    }

    public void setAwayTeam(Team awayTeam) {
        this.awayTeam = awayTeam;
    }

    public int getAttendance() {
        return this.attendance;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }

    public Stadium getVenue() {
        return this.venue;
    }

    public void setVenue(Stadium venue) {
        this.venue = venue;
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

    public Formation getFormation() {
        return this.formation;
    }

    public void setFormation(Formation formation) {
        this.formation = formation;
    }

    public MatchReport getReport() {
        return this.report;
    }

    public void setReport(MatchReport report) {
        this.report = report;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getCompetitionId() {
        return this.competitionId;
    }

    public void setCompetitionId(String competitionId) {
        this.competitionId = competitionId;
    }

    public List<Player> getUserPlayers() {
        return this.userPlayers;
    }

    public void setUserPlayers(List<Player> userPlayers) {
        this.userPlayers = userPlayers;
    }
}
