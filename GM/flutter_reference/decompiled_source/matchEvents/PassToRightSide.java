package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.ActionType;
import pl.mkrstudio.truefootballnm.enums.DensityInPenaltyArea;
import pl.mkrstudio.truefootballnm.enums.Dribbling;
import pl.mkrstudio.truefootballnm.enums.Passes;
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.enums.Pressing;
import pl.mkrstudio.truefootballnm.enums.SeverityOfBallLoss;
import pl.mkrstudio.truefootballnm.enums.Shots;
import pl.mkrstudio.truefootballnm.objects.IndividualOrders;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class PassToRightSide extends MatchEvent {
    /* JADX WARN: Removed duplicated region for block: B:11:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PassToRightSide(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        double d;
        double d2;
        double d3;
        double d4;
        double defending;
        int i;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        if (samePlayer) {
            this.player = previousPlayer;
        } else {
            this.player = getPlayerForAction(previousPlayer, false);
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
                Double.isNaN(r4);
                Double.isNaN(d7);
                double d8 = (float) (d7 * (r4 / 50.0d));
                double attacking = attackingTeam.getTraining().getAttacking();
                Double.isNaN(attacking);
                Double.isNaN(d8);
                d4 = (float) (d8 * ((attacking * (-0.1d)) + 1.5d));
                defending = defendingTeam.getTraining().getDefending();
                Double.isNaN(defending);
                Double.isNaN(d4);
                if (random.nextInt(100) >= ((float) (d4 * ((defending * 0.1d) + 0.5d)))) {
                    matchActivity.getEvents().add(new InterceptionOfPass(this.player, this.team, defendingTeam, false, context, sobl));
                    return;
                }
                int i2 = 0;
                Player playerForAction = getPlayerForAction(new Position[]{Position.RB, Position.RWB, Position.RM, Position.RW}, this.player);
                IndividualOrders individualOrders = getIndividualOrders(attackingTeam, playerForAction);
                if (individualOrders.getShots() == Shots.ALWAYS) {
                    i = 100;
                } else if (individualOrders.getShots() == Shots.OFTEN) {
                    i = 66;
                } else {
                    i = individualOrders.getShots() == Shots.SOMETIMES ? 33 : 0;
                }
                if (random.nextInt(100) < i) {
                    int nextInt = random.nextInt(100);
                    if (nextInt < 10) {
                        matchActivity.getEvents().add(new LowShot(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at, this.player));
                        return;
                    } else if (nextInt < 20) {
                        matchActivity.getEvents().add(new HighShot(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at, this.player));
                        return;
                    } else {
                        if (nextInt < 100) {
                            matchActivity.getEvents().add(new DistanceShot(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at, this.player));
                            return;
                        }
                        return;
                    }
                }
                if (individualOrders.getDribbling() == Dribbling.OFTEN) {
                    i2 = 66;
                } else if (individualOrders.getDribbling() == Dribbling.SOMETIMES) {
                    i2 = 33;
                } else {
                    individualOrders.getDribbling();
                    Dribbling dribbling = Dribbling.NEVER;
                }
                if (random.nextInt(100) < i2) {
                    matchActivity.getEvents().add(new DribblingRightSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                    return;
                }
                if (individualOrders.getPasses() == Passes.LONG_PASSES) {
                    int nextInt2 = random.nextInt(100);
                    if (nextInt2 < 20) {
                        matchActivity.getEvents().add(new PossesionRightSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    }
                    if (nextInt2 < 55) {
                        matchActivity.getEvents().add(new PassToLeftSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    }
                    if (nextInt2 < 80) {
                        matchActivity.getEvents().add(new CrossFromRight(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    } else if (nextInt2 < 82) {
                        matchActivity.getEvents().add(new PassToCenter(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    } else {
                        if (nextInt2 < 100) {
                            matchActivity.getEvents().add(new PassIntoPenaltyArea(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        }
                        return;
                    }
                }
                if (individualOrders.getPasses() == Passes.MIXED) {
                    int nextInt3 = random.nextInt(100);
                    if (nextInt3 < 20) {
                        matchActivity.getEvents().add(new PossesionRightSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    }
                    if (nextInt3 < 40) {
                        matchActivity.getEvents().add(new PassToLeftSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    }
                    if (nextInt3 < 60) {
                        matchActivity.getEvents().add(new CrossFromRight(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    } else if (nextInt3 < 80) {
                        matchActivity.getEvents().add(new PassToCenter(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    } else {
                        if (nextInt3 < 100) {
                            matchActivity.getEvents().add(new PassIntoPenaltyArea(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        }
                        return;
                    }
                }
                if (individualOrders.getPasses() == Passes.SHORT_PASSES) {
                    int nextInt4 = random.nextInt(100);
                    if (nextInt4 < 20) {
                        matchActivity.getEvents().add(new PossesionRightSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    }
                    if (nextInt4 < 22) {
                        matchActivity.getEvents().add(new PassToLeftSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    }
                    if (nextInt4 < 42) {
                        matchActivity.getEvents().add(new CrossFromRight(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    } else if (nextInt4 < 71) {
                        matchActivity.getEvents().add(new PassToCenter(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                        return;
                    } else {
                        if (nextInt4 < 100) {
                            matchActivity.getEvents().add(new PassIntoPenaltyArea(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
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
        Double.isNaN(r4);
        Double.isNaN(d72);
        double d82 = (float) (d72 * (r4 / 50.0d));
        double attacking2 = attackingTeam.getTraining().getAttacking();
        Double.isNaN(attacking2);
        Double.isNaN(d82);
        d4 = (float) (d82 * ((attacking2 * (-0.1d)) + 1.5d));
        defending = defendingTeam.getTraining().getDefending();
        Double.isNaN(defending);
        Double.isNaN(d4);
        if (random.nextInt(100) >= ((float) (d4 * ((defending * 0.1d) + 0.5d)))) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.passToRightSideAction1), this.player.getName()), String.format(this.context.getResources().getString(R.string.passToRightSideAction2), this.player.getName())}[new Random().nextInt(2)]);
    }
}
