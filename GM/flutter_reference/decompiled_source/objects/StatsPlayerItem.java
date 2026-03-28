package pl.mkrstudio.truefootballnm.objects;

/* loaded from: classes2.dex */
public class StatsPlayerItem {
    int apps;
    int assists;
    int goals;
    Player player;
    int redCards;
    int yellowCards;

    public StatsPlayerItem(Player player, int goals, int apps, int assists, int yellowCards, int redCards) {
        this.player = player;
        this.goals = goals;
        this.apps = apps;
        this.assists = assists;
        this.yellowCards = yellowCards;
        this.redCards = redCards;
    }

    public Player getPlayer() {
        return this.player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public int getGoals() {
        return this.goals;
    }

    public void setGoals(int goals) {
        this.goals = goals;
    }

    public int getApps() {
        return this.apps;
    }

    public void setApps(int apps) {
        this.apps = apps;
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

    public int getAssists() {
        return this.assists;
    }

    public void setAssists(int assists) {
        this.assists = assists;
    }
}
