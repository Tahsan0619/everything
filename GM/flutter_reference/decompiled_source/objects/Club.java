package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;

/* loaded from: classes.dex */
public class Club implements Serializable {
    String name;
    int playerCount = 0;
    float skill;

    public Club(String name, float skill) {
        this.name = name;
        this.skill = skill;
    }

    public boolean canPlay(Player player) {
        return this.playerCount <= 25;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getSkill() {
        return this.skill;
    }

    public void setSkill(float skill) {
        this.skill = skill;
    }

    public int getPlayerCount() {
        return this.playerCount;
    }

    public void setPlayerCount(int playerCount) {
        this.playerCount = playerCount;
    }
}
