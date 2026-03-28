package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import pl.mkrstudio.truefootballnm.enums.Captain;
import pl.mkrstudio.truefootballnm.enums.CloseFreeKicks;
import pl.mkrstudio.truefootballnm.enums.CornerKicks;
import pl.mkrstudio.truefootballnm.enums.DensityInPenaltyArea;
import pl.mkrstudio.truefootballnm.enums.Diving;
import pl.mkrstudio.truefootballnm.enums.Dribbling;
import pl.mkrstudio.truefootballnm.enums.FarFreeKicks;
import pl.mkrstudio.truefootballnm.enums.Gameplay;
import pl.mkrstudio.truefootballnm.enums.OffsideTraps;
import pl.mkrstudio.truefootballnm.enums.Passes;
import pl.mkrstudio.truefootballnm.enums.PenaltyKicks;
import pl.mkrstudio.truefootballnm.enums.Pressing;
import pl.mkrstudio.truefootballnm.enums.SeverityOfBallLoss;
import pl.mkrstudio.truefootballnm.enums.Shots;
import pl.mkrstudio.truefootballnm.enums.Tackling;
import pl.mkrstudio.truefootballnm.enums.TimeWasting;

/* loaded from: classes.dex */
public class Tactics implements Serializable {
    Formation formation;
    Gameplay gameplay;
    IndividualOrders[] individualOrders = new IndividualOrders[11];
    OffsideTraps offsideTraps;
    Pressing pressing;
    TimeWasting timeWasting;
    public static Tactics AI_TACTICS_451 = new Tactics(Formation.REGULAR_451);
    public static Tactics AI_TACTICS_442 = new Tactics(Formation.OFFENSIVE_442);
    public static Tactics USER_TACTICS_451 = new Tactics(Formation.REGULAR_451);
    public static Tactics USER_TACTICS_442 = new Tactics(Formation.OFFENSIVE_442);

    public Tactics(Formation f) {
        if (f.getName().equals("4-5-1")) {
            this.formation = Formation.REGULAR_451;
            this.gameplay = Gameplay.NORMAL;
            this.pressing = Pressing.NORMAL;
            this.timeWasting = TimeWasting.NEVER;
            this.offsideTraps = OffsideTraps.NEVER;
            this.individualOrders[0] = new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.LONG_PASSES, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[1] = new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[2] = new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.YES, Diving.NEVER);
            this.individualOrders[3] = new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[4] = new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[5] = new IndividualOrders(Shots.SOMETIMES, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[6] = new IndividualOrders(Shots.SOMETIMES, Dribbling.SOMETIMES, Tackling.NORMAL, Passes.MIXED, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.PENALTY_AREA, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[7] = new IndividualOrders(Shots.OFTEN, Dribbling.SOMETIMES, Tackling.NORMAL, Passes.MIXED, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.PENALTY_AREA, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[8] = new IndividualOrders(Shots.OFTEN, Dribbling.OFTEN, Tackling.NORMAL, Passes.MIXED, CornerKicks.EXECUTE, FarFreeKicks.EXECUTE, CloseFreeKicks.EXECUTE, PenaltyKicks.EXECUTE, Captain.NO, Diving.NEVER);
            this.individualOrders[9] = new IndividualOrders(Shots.SOMETIMES, Dribbling.OFTEN, Tackling.NORMAL, Passes.SHORT_PASSES, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.PENALTY_AREA, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[10] = new IndividualOrders(Shots.OFTEN, Dribbling.OFTEN, Tackling.NORMAL, Passes.SHORT_PASSES, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.PENALTY_AREA, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            return;
        }
        if (f.getName().equals("4-4-2 (2)")) {
            this.formation = Formation.OFFENSIVE_442;
            this.gameplay = Gameplay.NORMAL;
            this.pressing = Pressing.NORMAL;
            this.timeWasting = TimeWasting.NEVER;
            this.offsideTraps = OffsideTraps.NEVER;
            this.individualOrders[0] = new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.LONG_PASSES, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[1] = new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[2] = new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.YES, Diving.NEVER);
            this.individualOrders[3] = new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[4] = new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[5] = new IndividualOrders(Shots.OFTEN, Dribbling.SOMETIMES, Tackling.NORMAL, Passes.MIXED, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[6] = new IndividualOrders(Shots.SOMETIMES, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.PENALTY_AREA, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[7] = new IndividualOrders(Shots.OFTEN, Dribbling.SOMETIMES, Tackling.NORMAL, Passes.MIXED, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.PENALTY_AREA, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[8] = new IndividualOrders(Shots.SOMETIMES, Dribbling.OFTEN, Tackling.NORMAL, Passes.MIXED, CornerKicks.EXECUTE, FarFreeKicks.EXECUTE, CloseFreeKicks.EXECUTE, PenaltyKicks.EXECUTE, Captain.NO, Diving.NEVER);
            this.individualOrders[9] = new IndividualOrders(Shots.OFTEN, Dribbling.SOMETIMES, Tackling.NORMAL, Passes.SHORT_PASSES, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.PENALTY_AREA, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
            this.individualOrders[10] = new IndividualOrders(Shots.OFTEN, Dribbling.OFTEN, Tackling.NORMAL, Passes.SHORT_PASSES, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.PENALTY_AREA, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER);
        }
    }

    public Player getPenaltyKickTaker(List<Player> lineup) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 11; i++) {
            if (!lineup.get(i).isUnavailable() && !lineup.get(i).isInjured() && this.individualOrders[i].getPenaltyKicks() == PenaltyKicks.EXECUTE) {
                arrayList.add(lineup.get(i));
            }
        }
        Random random = new Random();
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Player) arrayList.get(random.nextInt(arrayList.size()));
    }

    public Player getCloseFreeKickTaker(List<Player> lineup) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 11; i++) {
            if (!lineup.get(i).isUnavailable() && !lineup.get(i).isInjured() && this.individualOrders[i].getCloseFreeKicks() == CloseFreeKicks.EXECUTE) {
                arrayList.add(lineup.get(i));
            }
        }
        Random random = new Random();
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Player) arrayList.get(random.nextInt(arrayList.size()));
    }

    public Player getCloseFreeKickPenaltyAreaPlayer(List<Player> lineup) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 11; i++) {
            if (!lineup.get(i).isUnavailable() && !lineup.get(i).isInjured() && this.individualOrders[i].getCloseFreeKicks() == CloseFreeKicks.PENALTY_AREA) {
                arrayList.add(lineup.get(i));
            }
        }
        Random random = new Random();
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Player) arrayList.get(random.nextInt(arrayList.size()));
    }

    public Player getFarFreeKickTaker(List<Player> lineup) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 11; i++) {
            if (!lineup.get(i).isUnavailable() && !lineup.get(i).isInjured() && this.individualOrders[i].getFarFreeKicks() == FarFreeKicks.EXECUTE) {
                arrayList.add(lineup.get(i));
            }
        }
        Random random = new Random();
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Player) arrayList.get(random.nextInt(arrayList.size()));
    }

    public Player getFarFreeKickPenaltyAreaPlayer(List<Player> lineup) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 11; i++) {
            if (!lineup.get(i).isUnavailable() && !lineup.get(i).isInjured() && this.individualOrders[i].getFarFreeKicks() == FarFreeKicks.PENALTY_AREA) {
                arrayList.add(lineup.get(i));
            }
        }
        Random random = new Random();
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Player) arrayList.get(random.nextInt(arrayList.size()));
    }

    public Player getCornerKickTaker(List<Player> lineup) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 11; i++) {
            if (!lineup.get(i).isUnavailable() && !lineup.get(i).isInjured() && this.individualOrders[i].getCornerKicks() == CornerKicks.EXECUTE) {
                arrayList.add(lineup.get(i));
            }
        }
        Random random = new Random();
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Player) arrayList.get(random.nextInt(arrayList.size()));
    }

    public Player getCornerKickPenaltyAreaPlayer(List<Player> lineup) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 11; i++) {
            if (!lineup.get(i).isUnavailable() && !lineup.get(i).isInjured() && this.individualOrders[i].getCornerKicks() == CornerKicks.PENALTY_AREA) {
                arrayList.add(lineup.get(i));
            }
        }
        Random random = new Random();
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Player) arrayList.get(random.nextInt(arrayList.size()));
    }

    public List<Object> getParametersAfterCloseFreeKick(List<Player> lineup, Player taker) {
        SeverityOfBallLoss severityOfBallLoss;
        DensityInPenaltyArea densityInPenaltyArea;
        ArrayList arrayList = new ArrayList();
        boolean z = taker == lineup.get(0);
        int i = 0;
        for (int i2 = 0; i2 < 11; i2++) {
            if (!lineup.get(i2).isUnavailable() && !lineup.get(i2).isInjured() && this.individualOrders[i2].getCloseFreeKicks() == CloseFreeKicks.PENALTY_AREA) {
                i++;
                if (i2 == 0) {
                    z = true;
                }
            }
        }
        if (z && i >= 10) {
            severityOfBallLoss = SeverityOfBallLoss.INCREDIBLY_SEVERE;
        } else if ((z && i >= 5) || i >= 9) {
            severityOfBallLoss = SeverityOfBallLoss.VERY_SEVERE;
        } else if (i >= 7) {
            severityOfBallLoss = SeverityOfBallLoss.SEVERE;
        } else if (i >= 5) {
            severityOfBallLoss = SeverityOfBallLoss.QUITE_SEVERE;
        } else if (i >= 3) {
            severityOfBallLoss = SeverityOfBallLoss.NOT_VERY_SEVERE;
        } else {
            severityOfBallLoss = SeverityOfBallLoss.NOT_SEVERE;
        }
        if (i >= 10) {
            densityInPenaltyArea = DensityInPenaltyArea.INCREDIBLY_HIGH;
        } else if (i >= 8) {
            densityInPenaltyArea = DensityInPenaltyArea.VERY_HIGH;
        } else if (i >= 6) {
            densityInPenaltyArea = DensityInPenaltyArea.HIGH;
        } else if (i >= 5) {
            densityInPenaltyArea = DensityInPenaltyArea.QUITE_HIGH;
        } else if (i >= 4) {
            densityInPenaltyArea = DensityInPenaltyArea.NOT_VERY_HIGH;
        } else {
            densityInPenaltyArea = DensityInPenaltyArea.NOT_HIGH;
        }
        arrayList.add(severityOfBallLoss);
        arrayList.add(densityInPenaltyArea);
        return arrayList;
    }

    public List<Object> getParametersAfterFarFreeKick(List<Player> lineup, Player taker) {
        SeverityOfBallLoss severityOfBallLoss;
        DensityInPenaltyArea densityInPenaltyArea;
        ArrayList arrayList = new ArrayList();
        boolean z = taker == lineup.get(0);
        int i = 0;
        for (int i2 = 0; i2 < 11; i2++) {
            if (!lineup.get(i2).isUnavailable() && !lineup.get(i2).isInjured() && this.individualOrders[i2].getFarFreeKicks() == FarFreeKicks.PENALTY_AREA) {
                i++;
                if (i2 == 0) {
                    z = true;
                }
            }
        }
        if (z && i >= 10) {
            severityOfBallLoss = SeverityOfBallLoss.INCREDIBLY_SEVERE;
        } else if ((z && i >= 5) || i >= 9) {
            severityOfBallLoss = SeverityOfBallLoss.VERY_SEVERE;
        } else if (i >= 7) {
            severityOfBallLoss = SeverityOfBallLoss.SEVERE;
        } else if (i >= 5) {
            severityOfBallLoss = SeverityOfBallLoss.QUITE_SEVERE;
        } else if (i >= 3) {
            severityOfBallLoss = SeverityOfBallLoss.NOT_VERY_SEVERE;
        } else {
            severityOfBallLoss = SeverityOfBallLoss.NOT_SEVERE;
        }
        if (i >= 10) {
            densityInPenaltyArea = DensityInPenaltyArea.INCREDIBLY_HIGH;
        } else if (i >= 8) {
            densityInPenaltyArea = DensityInPenaltyArea.VERY_HIGH;
        } else if (i >= 6) {
            densityInPenaltyArea = DensityInPenaltyArea.HIGH;
        } else if (i >= 5) {
            densityInPenaltyArea = DensityInPenaltyArea.QUITE_HIGH;
        } else if (i >= 4) {
            densityInPenaltyArea = DensityInPenaltyArea.NOT_VERY_HIGH;
        } else {
            densityInPenaltyArea = DensityInPenaltyArea.NOT_HIGH;
        }
        arrayList.add(severityOfBallLoss);
        arrayList.add(densityInPenaltyArea);
        return arrayList;
    }

    public List<Object> getParametersAfterCornerKick(List<Player> lineup, Player taker) {
        SeverityOfBallLoss severityOfBallLoss;
        DensityInPenaltyArea densityInPenaltyArea;
        ArrayList arrayList = new ArrayList();
        boolean z = taker == lineup.get(0);
        int i = 0;
        for (int i2 = 0; i2 < 11; i2++) {
            if (!lineup.get(i2).isUnavailable() && !lineup.get(i2).isInjured() && this.individualOrders[i2].getCornerKicks() == CornerKicks.PENALTY_AREA) {
                i++;
                if (i2 == 0) {
                    z = true;
                }
            }
        }
        if (z && i >= 10) {
            severityOfBallLoss = SeverityOfBallLoss.INCREDIBLY_SEVERE;
        } else if ((z && i >= 5) || i >= 9) {
            severityOfBallLoss = SeverityOfBallLoss.VERY_SEVERE;
        } else if (i >= 7) {
            severityOfBallLoss = SeverityOfBallLoss.SEVERE;
        } else if (i >= 5) {
            severityOfBallLoss = SeverityOfBallLoss.QUITE_SEVERE;
        } else if (i >= 3) {
            severityOfBallLoss = SeverityOfBallLoss.NOT_VERY_SEVERE;
        } else {
            severityOfBallLoss = SeverityOfBallLoss.NOT_SEVERE;
        }
        if (i >= 10) {
            densityInPenaltyArea = DensityInPenaltyArea.INCREDIBLY_HIGH;
        } else if (i >= 8) {
            densityInPenaltyArea = DensityInPenaltyArea.VERY_HIGH;
        } else if (i >= 6) {
            densityInPenaltyArea = DensityInPenaltyArea.HIGH;
        } else if (i >= 5) {
            densityInPenaltyArea = DensityInPenaltyArea.QUITE_HIGH;
        } else if (i >= 4) {
            densityInPenaltyArea = DensityInPenaltyArea.NOT_VERY_HIGH;
        } else {
            densityInPenaltyArea = DensityInPenaltyArea.NOT_HIGH;
        }
        arrayList.add(severityOfBallLoss);
        arrayList.add(densityInPenaltyArea);
        return arrayList;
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

    public IndividualOrders[] getIndividualOrders() {
        return this.individualOrders;
    }

    public void setIndividualOrders(IndividualOrders[] individualOrders) {
        this.individualOrders = individualOrders;
    }
}
