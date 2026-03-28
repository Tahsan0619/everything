package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class Training implements Serializable {
    public static Training AI_TRAINING = new Training();
    public static Training USER_TRAINING = new Training();
    byte ballPossession = 5;
    byte setPieces = 5;
    byte fitness = 5;
    byte defending = 5;
    byte attacking = 5;
    byte mental = 5;

    public byte getSumOfIntensities() {
        return (byte) (this.ballPossession + this.setPieces + this.fitness + this.defending + this.attacking + this.mental);
    }

    public byte getBallPossession() {
        return this.ballPossession;
    }

    public void setBallPossession(byte ballPossession) {
        this.ballPossession = ballPossession;
    }

    public byte getSetPieces() {
        return this.setPieces;
    }

    public void setSetPieces(byte setPieces) {
        this.setPieces = setPieces;
    }

    public byte getFitness() {
        return this.fitness;
    }

    public void setFitness(byte fitness) {
        this.fitness = fitness;
    }

    public byte getDefending() {
        return this.defending;
    }

    public void setDefending(byte defending) {
        this.defending = defending;
    }

    public byte getAttacking() {
        return this.attacking;
    }

    public void setAttacking(byte attacking) {
        this.attacking = attacking;
    }

    public byte getMental() {
        return this.mental;
    }

    public void setMental(byte mental) {
        this.mental = mental;
    }
}
