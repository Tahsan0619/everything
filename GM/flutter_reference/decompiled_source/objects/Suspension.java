package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import pl.mkrstudio.truefootballnm.enums.CompetitionType;
import pl.mkrstudio.truefootballnm.enums.SuspensionType;

/* loaded from: classes2.dex */
public class Suspension implements Serializable {
    private int description;
    private byte matchesLeft;
    private byte matchesSuspended;
    SuspensionType type;

    public Suspension() {
    }

    public Suspension(CompetitionType ct, byte matches) {
        if (ct == CompetitionType.WORLD_CUP) {
            this.type = SuspensionType.WORLD_CUP;
        } else if (ct == CompetitionType.WORLD_CUP_QUALIFICATION) {
            this.type = SuspensionType.WORLD_CUP_QUALIFICATION;
        } else if (ct == CompetitionType.CONTINENTAL_CHAMPIONSHIP) {
            this.type = SuspensionType.CONTINENTAL_CHAMPIONSHIP;
        } else if (ct == CompetitionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION) {
            this.type = SuspensionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION;
        }
        this.matchesSuspended = matches;
        this.matchesLeft = matches;
    }

    public Suspension(byte matches) {
        this.matchesSuspended = matches;
        this.matchesLeft = matches;
    }

    public boolean reduce() {
        byte b = (byte) (this.matchesLeft - 1);
        this.matchesLeft = b;
        return b == 0;
    }

    public byte getMatchesSuspended() {
        return this.matchesSuspended;
    }

    public void setMatchesSuspended(byte matchesSuspended) {
        this.matchesSuspended = matchesSuspended;
    }

    public byte getMatchesLeft() {
        return this.matchesLeft;
    }

    public void setMatchesLeft(byte matchesLeft) {
        this.matchesLeft = matchesLeft;
    }

    public int getDescription() {
        return this.description;
    }

    public void setDescription(int description) {
        this.description = description;
    }

    public SuspensionType getType() {
        return this.type;
    }

    public void setType(SuspensionType type) {
        this.type = type;
    }
}
