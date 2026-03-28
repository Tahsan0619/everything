package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;

/* loaded from: classes.dex */
public class Journalist implements Serializable {
    String face;
    boolean known = false;
    String name;
    int relationsWithPlayer;

    public Journalist(String name, String face, int relationsWithPlayer) {
        this.relationsWithPlayer = 50;
        this.name = name;
        this.face = face;
        this.relationsWithPlayer = relationsWithPlayer;
    }

    public void improveRelations() {
        int i = this.relationsWithPlayer + 20;
        this.relationsWithPlayer = i;
        if (i > 100) {
            this.relationsWithPlayer = 100;
        }
    }

    public void worsenRelations() {
        int i = this.relationsWithPlayer - 20;
        this.relationsWithPlayer = i;
        if (i < 0) {
            this.relationsWithPlayer = 0;
        }
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFace() {
        return this.face;
    }

    public void setFace(String face) {
        this.face = face;
    }

    public int getRelationsWithPlayer() {
        return this.relationsWithPlayer;
    }

    public void setRelationsWithPlayer(int relationsWithPlayer) {
        this.relationsWithPlayer = relationsWithPlayer;
    }

    public boolean isKnown() {
        return this.known;
    }

    public void setKnown(boolean known) {
        this.known = known;
    }
}
