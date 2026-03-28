package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.ActionType;
import pl.mkrstudio.truefootballnm.enums.DensityInPenaltyArea;
import pl.mkrstudio.truefootballnm.enums.Passes;
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.enums.Pressing;
import pl.mkrstudio.truefootballnm.enums.SeverityOfBallLoss;
import pl.mkrstudio.truefootballnm.enums.Shots;
import pl.mkrstudio.truefootballnm.objects.IndividualOrders;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class PassFarFromPenaltyArea extends MatchEvent {
    /* JADX WARN: Removed duplicated region for block: B:11:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PassFarFromPenaltyArea(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        double d;
        double d2;
        double d3;
        double d4;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        int i = 0;
        if (samePlayer) {
            this.player = previousPlayer;
        } else {
            this.player = getPlayerForAction(new Position[]{Position.SW, Position.CB, Position.LB, Position.RB, Position.LWB, Position.RWB, Position.DM}, previousPlayer);
        }
        this.context = context;
        Random random = new Random();
        float f = 3.0f;
        if (defendingTeam.getTactics().getPressing() == Pressing.HIGH) {
            d2 = 3.0f;
            d3 = 3.0d;
            Double.isNaN(d2);
        } else {
            if (defendingTeam.getTactics().getPressing() != Pressing.NORMAL) {
                if (defendingTeam.getTactics().getPressing() == Pressing.LOW) {
                    double d5 = 3.0f;
                    Double.isNaN(d5);
                    d = d5 * 0.5d;
                    f = (float) d;
                }
                double d6 = f;
                double tacklingAverage = getTacklingAverage(defendingTeam);
                Double.isNaN(tacklingAverage);
                Double.isNaN(d6);
                double d7 = (float) (d6 * (tacklingAverage / 50.0d));
                Double.isNaN(r7);
                Double.isNaN(d7);
                double d8 = (float) (d7 * (r7 / 50.0d));
                double attacking = attackingTeam.getTraining().getAttacking();
                Double.isNaN(attacking);
                Double.isNaN(d8);
                d4 = (float) (d8 * ((attacking * (-0.1d)) + 1.5d));
                Double.isNaN(defendingTeam.getTraining().getDefending());
                Double.isNaN(d4);
                if (random.nextInt(100) >= ((int) (d4 * ((r14 * 0.1d) + 0.5d)))) {
                    matchActivity.getEvents().add(new InterceptionOfPass(this.player, this.team, defendingTeam, false, context, sobl));
                    return;
                }
                Position[] positionArr = {Position.SW, Position.CB, Position.RB, Position.RWB, Position.RM, Position.LB, Position.LWB, Position.LM, Position.DM, Position.CM};
                Player playerForAction = getPlayerForAction(positionArr, this.player);
                IndividualOrders individualOrders = getIndividualOrders(attackingTeam, playerForAction);
                if (individualOrders.getShots() == Shots.ALWAYS) {
                    i = 100;
                } else if (individualOrders.getShots() == Shots.OFTEN) {
                    i = 66;
                } else if (individualOrders.getShots() == Shots.SOMETIMES) {
                    i = 33;
                }
                if (random.nextInt(100) < i) {
                    matchActivity.getEvents().add(new DistanceShot(this.player, this.team, defendingTeam, false, context, sobl, dipa, at, this.player));
                    return;
                }
                if (individualOrders.getPasses() == Passes.LONG_PASSES) {
                    int nextInt = random.nextInt(200);
                    if (nextInt < 10) {
                        Position position = this.team.getTactics().getFormation().getPositions()[this.team.getStartingLineup().indexOf(playerForAction)];
                        if (position != Position.LM && position != Position.LB && position != Position.LWB && position != Position.LM) {
                            matchActivity.getEvents().add(new PassToLeftSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        } else {
                            matchActivity.getEvents().add(new PassToRightSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        }
                    }
                    if (nextInt < 180) {
                        matchActivity.getEvents().add(new PassIntoPenaltyArea(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    } else if (nextInt < 190) {
                        matchActivity.getEvents().add(new PassFarFromPenaltyArea(getPlayerForAction(positionArr, this.player), this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    } else {
                        if (nextInt < 200) {
                            matchActivity.getEvents().add(new PossesionCenter(getPlayerForAction(positionArr, this.player), this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        }
                        return;
                    }
                }
                if (individualOrders.getPasses() == Passes.MIXED) {
                    int nextInt2 = random.nextInt(200);
                    if (nextInt2 < 70) {
                        Position position2 = this.team.getTactics().getFormation().getPositions()[this.team.getStartingLineup().indexOf(playerForAction)];
                        if (position2 != Position.LM && position2 != Position.LB && position2 != Position.LWB && position2 != Position.LM) {
                            matchActivity.getEvents().add(new PassToLeftSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        } else {
                            matchActivity.getEvents().add(new PassToRightSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        }
                    }
                    if (nextInt2 < 110) {
                        matchActivity.getEvents().add(new PassIntoPenaltyArea(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    } else if (nextInt2 < 160) {
                        matchActivity.getEvents().add(new PassFarFromPenaltyArea(getPlayerForAction(positionArr, this.player), this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    } else {
                        if (nextInt2 < 200) {
                            matchActivity.getEvents().add(new PossesionCenter(getPlayerForAction(positionArr, this.player), this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        }
                        return;
                    }
                }
                if (individualOrders.getPasses() == Passes.SHORT_PASSES) {
                    int nextInt3 = random.nextInt(200);
                    if (nextInt3 < 60) {
                        Position position3 = this.team.getTactics().getFormation().getPositions()[this.team.getStartingLineup().indexOf(playerForAction)];
                        if (position3 != Position.LM && position3 != Position.LB && position3 != Position.LWB && position3 != Position.LM) {
                            matchActivity.getEvents().add(new PassToLeftSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        } else {
                            matchActivity.getEvents().add(new PassToRightSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        }
                    }
                    if (nextInt3 < 70) {
                        matchActivity.getEvents().add(new PassIntoPenaltyArea(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    } else if (nextInt3 < 170) {
                        matchActivity.getEvents().add(new PassFarFromPenaltyArea(getPlayerForAction(positionArr, this.player), this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    } else {
                        if (nextInt3 < 200) {
                            matchActivity.getEvents().add(new PossesionCenter(getPlayerForAction(positionArr, this.player), this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            d2 = 3.0f;
            d3 = 1.0d;
            Double.isNaN(d2);
        }
        d = d2 * d3;
        f = (float) d;
        double d62 = f;
        double tacklingAverage2 = getTacklingAverage(defendingTeam);
        Double.isNaN(tacklingAverage2);
        Double.isNaN(d62);
        double d72 = (float) (d62 * (tacklingAverage2 / 50.0d));
        Double.isNaN(r7);
        Double.isNaN(d72);
        double d82 = (float) (d72 * (r7 / 50.0d));
        double attacking2 = attackingTeam.getTraining().getAttacking();
        Double.isNaN(attacking2);
        Double.isNaN(d82);
        d4 = (float) (d82 * ((attacking2 * (-0.1d)) + 1.5d));
        Double.isNaN(defendingTeam.getTraining().getDefending());
        Double.isNaN(d4);
        if (random.nextInt(100) >= ((int) (d4 * ((r14 * 0.1d) + 0.5d)))) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.passFarFromPenaltyAreaAction1), this.player.getName()), String.format(this.context.getResources().getString(R.string.passFarFromPenaltyAreaAction2), this.player.getName()), String.format(this.context.getResources().getString(R.string.passFarFromPenaltyAreaAction3), this.player.getName()), String.format(this.context.getResources().getString(R.string.passFarFromPenaltyAreaAction4), this.player.getName())}[new Random().nextInt(4)]);
    }
}
