package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.ActionType;
import pl.mkrstudio.truefootballnm.enums.DensityInPenaltyArea;
import pl.mkrstudio.truefootballnm.enums.Dribbling;
import pl.mkrstudio.truefootballnm.enums.Passes;
import pl.mkrstudio.truefootballnm.enums.Pressing;
import pl.mkrstudio.truefootballnm.enums.SeverityOfBallLoss;
import pl.mkrstudio.truefootballnm.enums.Shots;
import pl.mkrstudio.truefootballnm.objects.IndividualOrders;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class PossesionCenter extends MatchEvent {
    /* JADX WARN: Removed duplicated region for block: B:10:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x034e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PossesionCenter(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        double d;
        int i;
        int i2;
        int i3;
        int nextInt;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        int i4 = 0;
        if (samePlayer) {
            this.player = previousPlayer;
        } else {
            this.player = getPlayerForAction(previousPlayer, false);
        }
        this.context = context;
        Random random = new Random();
        double d2 = 5.0f;
        double tacklingAverage = getTacklingAverage(defendingTeam);
        Double.isNaN(tacklingAverage);
        Double.isNaN(d2);
        double d3 = (float) (d2 * (tacklingAverage / 50.0d));
        double attacking = attackingTeam.getTraining().getAttacking();
        Double.isNaN(attacking);
        Double.isNaN(d3);
        double d4 = (float) (d3 * ((attacking * (-0.1d)) + 1.5d));
        double defending = defendingTeam.getTraining().getDefending();
        Double.isNaN(defending);
        double d5 = 0.5d;
        Double.isNaN(d4);
        float f = (float) (d4 * ((defending * 0.1d) + 0.5d));
        if (defendingTeam.getTactics().getPressing() == Pressing.HIGH) {
            d = f;
            d5 = 2.0d;
            Double.isNaN(d);
        } else if (defendingTeam.getTactics().getPressing() == Pressing.NORMAL) {
            d = f;
            d5 = 1.0d;
            Double.isNaN(d);
        } else {
            if (defendingTeam.getTactics().getPressing() == Pressing.LOW) {
                d = f;
                Double.isNaN(d);
            }
            if (random.nextInt(100) >= ((int) f)) {
                matchActivity.getEvents().add(new BallLoss(this.player, this.team, defendingTeam, true, context, sobl, at));
                return;
            }
            IndividualOrders individualOrders = getIndividualOrders(attackingTeam, this.player);
            if (individualOrders.getShots() == Shots.ALWAYS) {
                i = 100;
            } else if (individualOrders.getShots() == Shots.OFTEN) {
                i = 66;
            } else {
                i = individualOrders.getShots() == Shots.SOMETIMES ? 33 : 0;
            }
            if (random.nextInt(100) < i) {
                int nextInt2 = random.nextInt(100);
                if (nextInt2 < 25) {
                    matchActivity.getEvents().add(new LowShot(this.player, this.team, defendingTeam, true, context, sobl, dipa, at, null));
                } else if (nextInt2 < 50) {
                    matchActivity.getEvents().add(new HighShot(this.player, this.team, defendingTeam, true, context, sobl, dipa, at, null));
                } else if (nextInt2 < 100) {
                    matchActivity.getEvents().add(new DistanceShot(this.player, this.team, defendingTeam, true, context, sobl, dipa, at, null));
                }
            } else {
                if (individualOrders.getDribbling() == Dribbling.OFTEN) {
                    i2 = 100;
                    i4 = 66;
                } else if (individualOrders.getDribbling() == Dribbling.SOMETIMES) {
                    i2 = 100;
                    i4 = 33;
                } else {
                    individualOrders.getDribbling();
                    Dribbling dribbling = Dribbling.NEVER;
                    i2 = 100;
                }
                if (random.nextInt(i2) < i4) {
                    matchActivity.getEvents().add(new DribblingCenter(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                } else if (individualOrders.getPasses() == Passes.LONG_PASSES) {
                    int nextInt3 = random.nextInt(100);
                    if (nextInt3 < 5) {
                        matchActivity.getEvents().add(new PassToRightSide(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                    } else if (nextInt3 < 10) {
                        matchActivity.getEvents().add(new PassToLeftSide(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                    } else if (nextInt3 < 100) {
                        matchActivity.getEvents().add(new PassIntoPenaltyArea(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                    }
                } else if (individualOrders.getPasses() == Passes.MIXED) {
                    int nextInt4 = random.nextInt(100);
                    if (nextInt4 < 30) {
                        matchActivity.getEvents().add(new PassToRightSide(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                    } else if (nextInt4 < 60) {
                        matchActivity.getEvents().add(new PassToLeftSide(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                    } else if (nextInt4 < 100) {
                        matchActivity.getEvents().add(new PassIntoPenaltyArea(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                    }
                } else if (individualOrders.getPasses() == Passes.SHORT_PASSES) {
                    int nextInt5 = random.nextInt(100);
                    if (nextInt5 < 40) {
                        matchActivity.getEvents().add(new PassToRightSide(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                    } else if (nextInt5 < 80) {
                        matchActivity.getEvents().add(new PassToLeftSide(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                    } else {
                        i3 = 100;
                        if (nextInt5 < 100) {
                            matchActivity.getEvents().add(new PassIntoPenaltyArea(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                        }
                        nextInt = random.nextInt(i3);
                        if (nextInt >= 25) {
                            matchActivity.getEvents().add(new PassToLeftSide(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        }
                        if (nextInt < 50) {
                            matchActivity.getEvents().add(new PassToRightSide(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        }
                        if (nextInt < 70) {
                            matchActivity.getEvents().add(new PassIntoPenaltyArea(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                            return;
                        }
                        if (nextInt < 75) {
                            matchActivity.getEvents().add(new LowShot(this.player, this.team, defendingTeam, true, context, sobl, dipa, at, null));
                            return;
                        } else if (nextInt < 84) {
                            matchActivity.getEvents().add(new HighShot(this.player, this.team, defendingTeam, true, context, sobl, dipa, at, null));
                            return;
                        } else {
                            if (nextInt < 100) {
                                matchActivity.getEvents().add(new DistanceShot(this.player, this.team, defendingTeam, true, context, sobl, dipa, at, null));
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            i3 = 100;
            nextInt = random.nextInt(i3);
            if (nextInt >= 25) {
            }
        }
        f = (float) (d * d5);
        if (random.nextInt(100) >= ((int) f)) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.possesionCenterAction1), this.player.getName()), String.format(this.context.getResources().getString(R.string.possesionCenterAction2), this.player.getName()), String.format(this.context.getResources().getString(R.string.possesionCenterAction3), this.player.getName())}[new Random().nextInt(3)]);
    }
}
