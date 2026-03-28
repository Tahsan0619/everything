package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import pl.mkrstudio.truefootballnm.enums.Captain;
import pl.mkrstudio.truefootballnm.enums.CloseFreeKicks;
import pl.mkrstudio.truefootballnm.enums.CornerKicks;
import pl.mkrstudio.truefootballnm.enums.Diving;
import pl.mkrstudio.truefootballnm.enums.Dribbling;
import pl.mkrstudio.truefootballnm.enums.FarFreeKicks;
import pl.mkrstudio.truefootballnm.enums.Passes;
import pl.mkrstudio.truefootballnm.enums.PenaltyKicks;
import pl.mkrstudio.truefootballnm.enums.Shots;
import pl.mkrstudio.truefootballnm.enums.Tackling;

/* loaded from: classes2.dex */
public class IndividualOrders implements Serializable {
    Captain captain;
    CloseFreeKicks closeFreeKicks;
    CornerKicks cornerKicks;
    Diving diving;
    Dribbling dribbling;
    FarFreeKicks farFreeKicks;
    Passes passes;
    PenaltyKicks penaltyKicks;
    Shots shots;
    Tackling tackling;

    public IndividualOrders(Shots shots, Dribbling dribbling, Tackling tackling, Passes passes, CornerKicks cornerKicks, FarFreeKicks farFreeKicks, CloseFreeKicks closeFreeKicks, PenaltyKicks penaltyKicks, Captain captain, Diving diving) {
        this.shots = shots;
        this.dribbling = dribbling;
        this.tackling = tackling;
        this.passes = passes;
        this.cornerKicks = cornerKicks;
        this.farFreeKicks = farFreeKicks;
        this.closeFreeKicks = closeFreeKicks;
        this.penaltyKicks = penaltyKicks;
        this.captain = captain;
        this.diving = diving;
    }

    public Shots getShots() {
        return this.shots;
    }

    public void setShots(Shots shots) {
        this.shots = shots;
    }

    public Dribbling getDribbling() {
        return this.dribbling;
    }

    public void setDribbling(Dribbling dribbling) {
        this.dribbling = dribbling;
    }

    public Tackling getTackling() {
        return this.tackling;
    }

    public void setTackling(Tackling tackling) {
        this.tackling = tackling;
    }

    public Passes getPasses() {
        return this.passes;
    }

    public void setPasses(Passes passes) {
        this.passes = passes;
    }

    public CornerKicks getCornerKicks() {
        return this.cornerKicks;
    }

    public void setCornerKicks(CornerKicks cornerKicks) {
        this.cornerKicks = cornerKicks;
    }

    public FarFreeKicks getFarFreeKicks() {
        return this.farFreeKicks;
    }

    public void setFarFreeKicks(FarFreeKicks farFreeKicks) {
        this.farFreeKicks = farFreeKicks;
    }

    public CloseFreeKicks getCloseFreeKicks() {
        return this.closeFreeKicks;
    }

    public void setCloseFreeKicks(CloseFreeKicks closeFreeKicks) {
        this.closeFreeKicks = closeFreeKicks;
    }

    public PenaltyKicks getPenaltyKicks() {
        return this.penaltyKicks;
    }

    public void setPenaltyKicks(PenaltyKicks penaltyKicks) {
        this.penaltyKicks = penaltyKicks;
    }

    public Captain getCaptain() {
        return this.captain;
    }

    public void setCaptain(Captain captain) {
        this.captain = captain;
    }

    public Diving getDiving() {
        return this.diving;
    }

    public void setDiving(Diving diving) {
        this.diving = diving;
    }
}
