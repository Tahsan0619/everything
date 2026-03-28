package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;

/* loaded from: classes.dex */
public class PlayerStatsTableItem implements Serializable {
    Player player;
    int result;

    public PlayerStatsTableItem(Player player, int result) {
        this.player = player;
        this.result = result;
    }

    public PlayerStatsTableItem(Player player) {
        this.player = player;
        this.result = 0;
    }

    public PlayerStatsTableItem() {
    }

    public int getResult() {
        return this.result;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public Player getPlayer() {
        return this.player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
