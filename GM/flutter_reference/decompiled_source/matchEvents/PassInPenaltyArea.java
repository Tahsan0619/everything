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
public class PassInPenaltyArea extends MatchEvent {
    /* JADX WARN: Removed duplicated region for block: B:115:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PassInPenaltyArea(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        int i;
        int nextInt;
        int i2;
        int i3;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        if (samePlayer) {
            this.player = previousPlayer;
        } else {
            if (at == ActionType.CLOSE_FREE_KICK) {
                this.player = attackingTeam.getTactics().getCloseFreeKickPenaltyAreaPlayer(attackingTeam.getStartingLineup());
            } else if (at == ActionType.FAR_FREE_KICK) {
                this.player = attackingTeam.getTactics().getFarFreeKickPenaltyAreaPlayer(attackingTeam.getStartingLineup());
            } else if (at == ActionType.CORNER_KICK) {
                this.player = attackingTeam.getTactics().getCornerKickPenaltyAreaPlayer(attackingTeam.getStartingLineup());
            }
            if (this.player == null || this.player == previousPlayer) {
                this.player = getPlayerForAction(new Position[]{Position.CF, Position.AM, Position.LW, Position.RW}, previousPlayer);
            }
        }
        this.context = context;
        Random random = new Random();
        float f = 45.0f;
        if (dipa == DensityInPenaltyArea.INCREDIBLY_HIGH) {
            f = 1.0f;
        } else if (dipa == DensityInPenaltyArea.VERY_HIGH) {
            f = 1.5f;
        } else if (dipa == DensityInPenaltyArea.HIGH) {
            f = 2.5f;
        } else if (dipa == DensityInPenaltyArea.QUITE_HIGH) {
            f = 5.0f;
        } else if (dipa == DensityInPenaltyArea.NOT_VERY_HIGH) {
            f = 7.0f;
        } else if (dipa == DensityInPenaltyArea.NOT_HIGH) {
            f = 9.0f;
        } else if (dipa == DensityInPenaltyArea.NONE) {
            f = 50.0f;
        }
        double d7 = f;
        double tacklingAverage = getTacklingAverage(defendingTeam);
        Double.isNaN(tacklingAverage);
        Double.isNaN(d7);
        double d8 = (float) (d7 * (tacklingAverage / 50.0d));
        Double.isNaN(r12);
        Double.isNaN(d8);
        double d9 = (float) (d8 * (r12 / 50.0d));
        double attacking = attackingTeam.getTraining().getAttacking();
        Double.isNaN(attacking);
        Double.isNaN(d9);
        double d10 = (float) (d9 * ((attacking * (-0.1d)) + 1.5d));
        double defending = defendingTeam.getTraining().getDefending();
        Double.isNaN(defending);
        Double.isNaN(d10);
        float f2 = (float) (d10 * ((defending * 0.1d) + 0.5d));
        if (defendingTeam.getTactics().getPressing() == Pressing.HIGH) {
            d2 = f2;
            d3 = 2.0d;
            Double.isNaN(d2);
        } else if (defendingTeam.getTactics().getPressing() == Pressing.NORMAL) {
            d2 = f2;
            d3 = 1.0d;
            Double.isNaN(d2);
        } else {
            if (defendingTeam.getTactics().getPressing() == Pressing.LOW) {
                double d11 = f2;
                Double.isNaN(d11);
                d = d11 * 0.5d;
                f2 = (float) d;
            }
            if (random.nextInt(100) >= ((int) f2)) {
                matchActivity.getEvents().add(new InterceptionOfPass(null, this.team, defendingTeam, false, context, sobl));
                return;
            }
            double d12 = 2.0f;
            Double.isNaN(r7);
            Double.isNaN(d12);
            float f3 = (float) (d12 * (r7 / 50.0d));
            if (at == ActionType.INCREDIBLY_SEVERE_COUNTER_ATTACK) {
                d5 = f3;
                d6 = 40.0d;
                Double.isNaN(d5);
            } else if (at == ActionType.VERY_SEVERE_COUNTER_ATTACK) {
                d5 = f3;
                d6 = 20.0d;
                Double.isNaN(d5);
            } else if (at == ActionType.SEVERE_COUNTER_ATTACK) {
                d5 = f3;
                d6 = 5.5d;
                Double.isNaN(d5);
            } else {
                if (at == ActionType.QUITE_SEVERE_COUNTER_ATTACK) {
                    double d13 = f3;
                    Double.isNaN(d13);
                    d4 = d13 * 1.5d;
                } else {
                    if (at != ActionType.NOT_VERY_SEVERE_COUNTER_ATTACK) {
                        if (at == ActionType.NOT_SEVERE_COUNTER_ATTACK) {
                            double d14 = f3;
                            Double.isNaN(d14);
                            d4 = d14 * 0.5d;
                        }
                        if (dipa == DensityInPenaltyArea.INCREDIBLY_HIGH) {
                            i = 18;
                        } else if (dipa == DensityInPenaltyArea.VERY_HIGH) {
                            i = 12;
                        } else if (dipa == DensityInPenaltyArea.HIGH) {
                            i = 8;
                        } else if (dipa == DensityInPenaltyArea.QUITE_HIGH) {
                            i = 5;
                        } else if (dipa == DensityInPenaltyArea.NOT_VERY_HIGH) {
                            i = 3;
                        } else {
                            i = (dipa != DensityInPenaltyArea.NOT_HIGH && dipa == DensityInPenaltyArea.NONE) ? 1 : 2;
                        }
                        nextInt = random.nextInt(200);
                        if (nextInt < 1) {
                            matchActivity.getEvents().add(new OwnGoal(this.team, defendingTeam, context));
                            return;
                        }
                        if (nextInt < i) {
                            matchActivity.getEvents().add(new ChaosInPenaltyArea(this.team, defendingTeam, context, sobl, dipa, at));
                            return;
                        }
                        if (random.nextInt(100) < ((int) f3)) {
                            matchActivity.getEvents().add(new OneOnOne(this.player, this.team, defendingTeam, false, context, sobl, dipa, at));
                            return;
                        }
                        Player playerForAction = getPlayerForAction(new Position[]{Position.LW, Position.RW, Position.AM, Position.CF}, this.player);
                        IndividualOrders individualOrders = getIndividualOrders(attackingTeam, playerForAction);
                        if (individualOrders.getShots() == Shots.ALWAYS) {
                            i2 = 100;
                        } else if (individualOrders.getShots() == Shots.OFTEN) {
                            i2 = 66;
                        } else {
                            i2 = individualOrders.getShots() == Shots.SOMETIMES ? 33 : 0;
                        }
                        if (random.nextInt(100) < i2) {
                            int nextInt2 = random.nextInt(100);
                            if (nextInt2 < 50) {
                                matchActivity.getEvents().add(new LowShot(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at, this.player));
                                return;
                            } else if (nextInt2 < 99) {
                                matchActivity.getEvents().add(new HighShot(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at, this.player));
                                return;
                            } else {
                                if (nextInt2 < 100) {
                                    matchActivity.getEvents().add(new HeelShot(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at, this.player));
                                    return;
                                }
                                return;
                            }
                        }
                        if (individualOrders.getDribbling() == Dribbling.OFTEN) {
                            i3 = 66;
                        } else if (individualOrders.getDribbling() == Dribbling.SOMETIMES) {
                            i3 = 33;
                        } else {
                            individualOrders.getDribbling();
                            Dribbling dribbling = Dribbling.NEVER;
                            i3 = 0;
                        }
                        if (random.nextInt(100) < i3) {
                            matchActivity.getEvents().add(new DribblingCenter(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        }
                        if (individualOrders.getPasses() == Passes.LONG_PASSES) {
                            int nextInt3 = random.nextInt(200);
                            if (nextInt3 < 90) {
                                matchActivity.getEvents().add(new PassToLeftSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                                return;
                            } else if (nextInt3 < 180) {
                                matchActivity.getEvents().add(new PassToRightSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                                return;
                            } else {
                                if (nextInt3 < 200) {
                                    matchActivity.getEvents().add(new PassInPenaltyArea(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                                    return;
                                }
                                return;
                            }
                        }
                        if (individualOrders.getPasses() == Passes.MIXED) {
                            int nextInt4 = random.nextInt(200);
                            if (nextInt4 < 40) {
                                matchActivity.getEvents().add(new PassToLeftSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                                return;
                            } else if (nextInt4 < 120) {
                                matchActivity.getEvents().add(new PassToRightSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                                return;
                            } else {
                                if (nextInt4 < 200) {
                                    matchActivity.getEvents().add(new PassInPenaltyArea(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                                    return;
                                }
                                return;
                            }
                        }
                        if (individualOrders.getPasses() == Passes.SHORT_PASSES) {
                            int nextInt5 = random.nextInt(200);
                            if (nextInt5 < 1) {
                                matchActivity.getEvents().add(new PassToLeftSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                                return;
                            } else if (nextInt5 < 2) {
                                matchActivity.getEvents().add(new PassToRightSide(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                                return;
                            } else {
                                if (nextInt5 < 200) {
                                    matchActivity.getEvents().add(new PassInPenaltyArea(playerForAction, this.team, defendingTeam, true, context, sobl, dipa, at));
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    d5 = f3;
                    d6 = 0.8d;
                    Double.isNaN(d5);
                }
                f3 = (float) d4;
                if (dipa == DensityInPenaltyArea.INCREDIBLY_HIGH) {
                }
                nextInt = random.nextInt(200);
                if (nextInt < 1) {
                }
            }
            d4 = d5 * d6;
            f3 = (float) d4;
            if (dipa == DensityInPenaltyArea.INCREDIBLY_HIGH) {
            }
            nextInt = random.nextInt(200);
            if (nextInt < 1) {
            }
        }
        d = d2 * d3;
        f2 = (float) d;
        if (random.nextInt(100) >= ((int) f2)) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.passInPenaltyAreaAction1), this.player.getName()), String.format(this.context.getResources().getString(R.string.passInPenaltyAreaAction2), this.player.getName()), String.format(this.context.getResources().getString(R.string.passInPenaltyAreaAction3), this.player.getName()), String.format(this.context.getResources().getString(R.string.passInPenaltyAreaAction4), this.player.getName())}[new Random().nextInt(4)]);
    }
}
