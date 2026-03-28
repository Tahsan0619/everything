package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.Map;
import pl.mkrstudio.truefootballnm.enums.Gameplay;
import pl.mkrstudio.truefootballnm.enums.OffsideTraps;
import pl.mkrstudio.truefootballnm.enums.Pressing;
import pl.mkrstudio.truefootballnm.enums.TimeWasting;

/* loaded from: classes2.dex */
public class AnalysisResult implements Serializable {
    private static final long serialVersionUID = -4287214563615739193L;
    private Formation formation;
    private Gameplay gameplay;
    private OffsideTraps offsideTraps;
    private Map otherInstructions;
    private Pressing pressing;
    private boolean recommended;
    private TimeWasting timeWasting;

    public AnalysisResult() {
    }

    public AnalysisResult(boolean recommended, Formation formation, Gameplay gameplay, Pressing pressing, TimeWasting timeWasting, OffsideTraps offsideTraps) {
        this.recommended = recommended;
        this.formation = formation;
        this.gameplay = gameplay;
        this.pressing = pressing;
        this.timeWasting = timeWasting;
        this.offsideTraps = offsideTraps;
    }

    public boolean isRecommended() {
        return this.recommended;
    }

    public void setRecommended(boolean recommended) {
        this.recommended = recommended;
    }

    public Formation getFormation() {
        return this.formation;
    }

    public void setFormation(Formation formation) {
        this.formation = formation;
    }

    public Gameplay getGameplay() {
        return this.gameplay;
    }

    public void setGameplay(Gameplay gameplay) {
        this.gameplay = gameplay;
    }

    public Pressing getPressing() {
        return this.pressing;
    }

    public void setPressing(Pressing pressing) {
        this.pressing = pressing;
    }

    public TimeWasting getTimeWasting() {
        return this.timeWasting;
    }

    public void setTimeWasting(TimeWasting timeWasting) {
        this.timeWasting = timeWasting;
    }

    public OffsideTraps getOffsideTraps() {
        return this.offsideTraps;
    }

    public void setOffsideTraps(OffsideTraps offsideTraps) {
        this.offsideTraps = offsideTraps;
    }

    public Map getOtherInstructions() {
        return this.otherInstructions;
    }

    public void setOtherInstructions(Map otherInstructions) {
        this.otherInstructions = otherInstructions;
    }
}
