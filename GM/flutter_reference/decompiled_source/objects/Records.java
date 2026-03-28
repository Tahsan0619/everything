package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class Records implements Serializable {
    Match biggestAttendance;
    Match highestLoss;
    Match highestWin;
    Player mostApps;
    Match mostGoals;
    Player mostRedCards;
    Player mostYellowCards;
    Player topScorer;
    int apps = 0;
    int goals = 0;
    int yellowCards = 0;
    int redCards = 0;
    List<PlayerStatsTableItem> historicalScorers = new ArrayList();
    List<PlayerStatsTableItem> historicalApps = new ArrayList();
    List<PlayerStatsTableItem> historicalAssists = new ArrayList();
    List<PlayerStatsTableItem> historicalYellowCards = new ArrayList();
    List<PlayerStatsTableItem> historicalRedCards = new ArrayList();
    List<HistoricalCompetition> historicalCompetitions = new ArrayList();

    Records() {
    }

    public Match getHighestWin() {
        return this.highestWin;
    }

    public void setHighestWin(Match highestWin) {
        this.highestWin = highestWin;
    }

    public Match getHighestLoss() {
        return this.highestLoss;
    }

    public void setHighestLoss(Match highestLoss) {
        this.highestLoss = highestLoss;
    }

    public Match getMostGoals() {
        return this.mostGoals;
    }

    public void setMostGoals(Match mostGoals) {
        this.mostGoals = mostGoals;
    }

    public Player getMostApps() {
        return this.mostApps;
    }

    public void setMostApps(Player mostApps) {
        this.mostApps = mostApps;
    }

    public Player getTopScorer() {
        return this.topScorer;
    }

    public void setTopScorer(Player topScorer) {
        this.topScorer = topScorer;
    }

    public Player getMostYellowCards() {
        return this.mostYellowCards;
    }

    public void setMostYellowCards(Player mostYellowCards) {
        this.mostYellowCards = mostYellowCards;
    }

    public Player getMostRedCards() {
        return this.mostRedCards;
    }

    public void setMostRedCards(Player mostRedCards) {
        this.mostRedCards = mostRedCards;
    }

    public Match getBiggestAttendance() {
        return this.biggestAttendance;
    }

    public void setBiggestAttendance(Match biggestAttendance) {
        this.biggestAttendance = biggestAttendance;
    }

    public int getApps() {
        return this.apps;
    }

    public void setApps(int apps) {
        this.apps = apps;
    }

    public int getGoals() {
        return this.goals;
    }

    public void setGoals(int goals) {
        this.goals = goals;
    }

    public int getYellowCards() {
        return this.yellowCards;
    }

    public void setYellowCards(int yellowCards) {
        this.yellowCards = yellowCards;
    }

    public int getRedCards() {
        return this.redCards;
    }

    public void setRedCards(int redCards) {
        this.redCards = redCards;
    }

    public List<PlayerStatsTableItem> getHistoricalScorers() {
        return this.historicalScorers;
    }

    public void setHistoricalScorers(List<PlayerStatsTableItem> historicalScorers) {
        this.historicalScorers = historicalScorers;
    }

    public List<PlayerStatsTableItem> getHistoricalApps() {
        return this.historicalApps;
    }

    public void setHistoricalApps(List<PlayerStatsTableItem> historicalApps) {
        this.historicalApps = historicalApps;
    }

    public List<PlayerStatsTableItem> getHistoricalYellowCards() {
        return this.historicalYellowCards;
    }

    public void setHistoricalYellowCards(List<PlayerStatsTableItem> historicalYellowCards) {
        this.historicalYellowCards = historicalYellowCards;
    }

    public List<PlayerStatsTableItem> getHistoricalRedCards() {
        return this.historicalRedCards;
    }

    public void setHistoricalRedCards(List<PlayerStatsTableItem> historicalRedCards) {
        this.historicalRedCards = historicalRedCards;
    }

    public List<HistoricalCompetition> getHistoricalCompetitions() {
        return this.historicalCompetitions;
    }

    public void setHistoricalCompetitions(List<HistoricalCompetition> historicalCompetitions) {
        this.historicalCompetitions = historicalCompetitions;
    }

    public List<PlayerStatsTableItem> getHistoricalAssists() {
        return this.historicalAssists;
    }

    public void setHistoricalAssists(List<PlayerStatsTableItem> historicalAssists) {
        this.historicalAssists = historicalAssists;
    }
}
