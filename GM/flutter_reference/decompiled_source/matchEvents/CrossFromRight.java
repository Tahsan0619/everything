package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.ActionType;
import pl.mkrstudio.truefootballnm.enums.DensityInPenaltyArea;
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.enums.SeverityOfBallLoss;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class CrossFromRight extends MatchEvent {
    /* JADX WARN: Removed duplicated region for block: B:10:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CrossFromRight(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        double d;
        double d2;
        int i;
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
                this.player = getPlayerForAction(new Position[]{Position.RM, Position.RW, Position.RWB, Position.RB}, previousPlayer);
            }
        }
        this.context = context;
        Random random = new Random();
        int nextInt = random.nextInt(100);
        int crossing = this.player.getCrossing();
        if (dipa == DensityInPenaltyArea.INCREDIBLY_HIGH) {
            d = crossing;
            d2 = 2.0d;
            Double.isNaN(d);
        } else if (dipa == DensityInPenaltyArea.VERY_HIGH) {
            d = crossing;
            d2 = 1.75d;
            Double.isNaN(d);
        } else if (dipa == DensityInPenaltyArea.HIGH) {
            d = crossing;
            d2 = 1.5d;
            Double.isNaN(d);
        } else if (dipa == DensityInPenaltyArea.QUITE_HIGH) {
            d = crossing;
            d2 = 1.25d;
            Double.isNaN(d);
        } else if (dipa == DensityInPenaltyArea.NOT_VERY_HIGH) {
            d = crossing;
            d2 = 0.75d;
            Double.isNaN(d);
        } else {
            if (dipa != DensityInPenaltyArea.NOT_HIGH) {
                if (dipa == DensityInPenaltyArea.NONE) {
                    d = crossing;
                    d2 = 0.0d;
                    Double.isNaN(d);
                }
                double d3 = crossing;
                double strengthAverageOfPlayersInPenaltyArea = getStrengthAverageOfPlayersInPenaltyArea(attackingTeam, at);
                Double.isNaN(strengthAverageOfPlayersInPenaltyArea);
                Double.isNaN(d3);
                i = (int) (d3 * (strengthAverageOfPlayersInPenaltyArea / 50.0d));
                if (nextInt >= (i > 90 ? 90 : i)) {
                    int nextInt2 = random.nextInt(200);
                    if (nextInt2 < 36) {
                        matchActivity.getEvents().add(new HeaderShot(this.player, this.team, defendingTeam, false, context, sobl, dipa, at, this.player));
                        return;
                    }
                    if (nextInt2 < 72) {
                        matchActivity.getEvents().add(new LowShot(this.player, this.team, defendingTeam, false, context, sobl, dipa, at, this.player));
                        return;
                    }
                    if (nextInt2 < 108) {
                        matchActivity.getEvents().add(new HighShot(this.player, this.team, defendingTeam, false, context, sobl, dipa, at, this.player));
                        return;
                    }
                    if (nextInt2 < 116) {
                        matchActivity.getEvents().add(new TechnicalShot(this.player, this.team, defendingTeam, false, context, sobl, dipa, at, this.player));
                        return;
                    }
                    if (nextInt2 < 124) {
                        matchActivity.getEvents().add(new HeelShot(this.player, this.team, defendingTeam, false, context, sobl, dipa, at, this.player));
                        return;
                    }
                    if (nextInt2 < 150) {
                        matchActivity.getEvents().add(new Offside(false, context));
                        return;
                    }
                    if (nextInt2 < 176) {
                        matchActivity.getEvents().add(new PassInPenaltyArea(this.player, this.team, defendingTeam, false, context, sobl, dipa, at));
                        return;
                    } else if (nextInt2 < 199) {
                        matchActivity.getEvents().add(new ChaosInPenaltyArea(this.team, defendingTeam, context, sobl, dipa, at));
                        return;
                    } else {
                        if (nextInt2 < 200) {
                            matchActivity.getEvents().add(new OwnGoal(this.team, defendingTeam, context));
                            return;
                        }
                        return;
                    }
                }
                int nextInt3 = random.nextInt(100);
                if (nextInt3 < 20) {
                    matchActivity.getEvents().add(new Offside(false, context));
                    return;
                }
                if (nextInt3 < 80) {
                    matchActivity.getEvents().add(new InterceptionOfPass(this.player, this.team, defendingTeam, false, context, sobl));
                    return;
                } else if (nextInt3 < 85) {
                    matchActivity.getEvents().add(new PassInPenaltyArea(this.player, this.team, defendingTeam, false, context, sobl, dipa, at));
                    return;
                } else {
                    if (nextInt3 < 100) {
                        matchActivity.getEvents().add(new ChaosInPenaltyArea(this.team, defendingTeam, context, sobl, dipa, at));
                        return;
                    }
                    return;
                }
            }
            d = crossing;
            d2 = 0.4d;
            Double.isNaN(d);
        }
        crossing = (int) (d * d2);
        double d32 = crossing;
        double strengthAverageOfPlayersInPenaltyArea2 = getStrengthAverageOfPlayersInPenaltyArea(attackingTeam, at);
        Double.isNaN(strengthAverageOfPlayersInPenaltyArea2);
        Double.isNaN(d32);
        i = (int) (d32 * (strengthAverageOfPlayersInPenaltyArea2 / 50.0d));
        if (nextInt >= (i > 90 ? 90 : i)) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.crossAction1), this.player.getName()), String.format(this.context.getResources().getString(R.string.crossAction2), this.player.getName()), String.format(this.context.getResources().getString(R.string.crossAction3), this.player.getName())}[new Random().nextInt(3)]);
    }
}
