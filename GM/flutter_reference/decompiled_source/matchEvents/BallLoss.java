package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.ActionType;
import pl.mkrstudio.truefootballnm.enums.DensityInPenaltyArea;
import pl.mkrstudio.truefootballnm.enums.Gameplay;
import pl.mkrstudio.truefootballnm.enums.SeverityOfBallLoss;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class BallLoss extends MatchEvent {
    /* JADX WARN: Removed duplicated region for block: B:10:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BallLoss(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl, ActionType at) {
        ActionType actionType;
        SeverityOfBallLoss severityOfBallLoss;
        DensityInPenaltyArea densityInPenaltyArea;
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
                this.player = getPlayerForAction(previousPlayer, false);
            }
        }
        this.context = context;
        int nextInt = new Random().nextInt(100);
        int i = 10;
        ActionType actionType2 = null;
        if (sobl == SeverityOfBallLoss.INCREDIBLY_SEVERE) {
            actionType = ActionType.INCREDIBLY_SEVERE_COUNTER_ATTACK;
        } else if (sobl == SeverityOfBallLoss.VERY_SEVERE) {
            actionType = ActionType.VERY_SEVERE_COUNTER_ATTACK;
        } else if (sobl == SeverityOfBallLoss.SEVERE) {
            actionType = ActionType.SEVERE_COUNTER_ATTACK;
        } else if (sobl == SeverityOfBallLoss.QUITE_SEVERE) {
            actionType = ActionType.QUITE_SEVERE_COUNTER_ATTACK;
        } else if (sobl == SeverityOfBallLoss.NOT_VERY_SEVERE) {
            actionType = ActionType.NOT_VERY_SEVERE_COUNTER_ATTACK;
        } else {
            if (sobl == SeverityOfBallLoss.NOT_SEVERE) {
                actionType = ActionType.NOT_SEVERE_COUNTER_ATTACK;
            }
            if (defendingTeam.getTactics().getGameplay() != Gameplay.ULTRA_OFFENSIVE) {
                severityOfBallLoss = SeverityOfBallLoss.SEVERE;
                densityInPenaltyArea = DensityInPenaltyArea.HIGH;
            } else if (defendingTeam.getTactics().getGameplay() == Gameplay.OFFENSIVE) {
                severityOfBallLoss = SeverityOfBallLoss.QUITE_SEVERE;
                densityInPenaltyArea = DensityInPenaltyArea.QUITE_HIGH;
            } else if (defendingTeam.getTactics().getGameplay() == Gameplay.NORMAL) {
                severityOfBallLoss = SeverityOfBallLoss.NOT_VERY_SEVERE;
                densityInPenaltyArea = DensityInPenaltyArea.NOT_VERY_HIGH;
            } else {
                severityOfBallLoss = SeverityOfBallLoss.NOT_SEVERE;
                densityInPenaltyArea = DensityInPenaltyArea.NOT_HIGH;
            }
            DensityInPenaltyArea densityInPenaltyArea2 = densityInPenaltyArea;
            SeverityOfBallLoss severityOfBallLoss2 = severityOfBallLoss;
            if (attackingTeam.getTactics().getGameplay() == Gameplay.ULTRA_OFFENSIVE) {
                double d = 10;
                Double.isNaN(d);
                i = (int) (d * 2.0d);
            }
            if (attackingTeam.getTactics().getGameplay() == Gameplay.OFFENSIVE) {
                double d2 = i;
                Double.isNaN(d2);
                i = (int) (d2 * 1.5d);
            }
            if (attackingTeam.getTactics().getGameplay() == Gameplay.DEFENSIVE) {
                double d3 = i;
                Double.isNaN(d3);
                i = (int) (d3 * 0.75d);
            }
            if (attackingTeam.getTactics().getGameplay() == Gameplay.ULTRA_DEFENSIVE) {
                double d4 = i;
                Double.isNaN(d4);
                i = (int) (d4 * 0.25d);
            }
            if (nextInt >= i) {
                matchActivity.getEvents().add(new CounterAttack(defendingTeam, this.team, context, severityOfBallLoss2, densityInPenaltyArea2, actionType2));
                return;
            } else {
                if (nextInt < 100) {
                    matchActivity.getEvents().add(new ActionEnd(context));
                    return;
                }
                return;
            }
        }
        actionType2 = actionType;
        if (defendingTeam.getTactics().getGameplay() != Gameplay.ULTRA_OFFENSIVE) {
        }
        DensityInPenaltyArea densityInPenaltyArea22 = densityInPenaltyArea;
        SeverityOfBallLoss severityOfBallLoss22 = severityOfBallLoss;
        if (attackingTeam.getTactics().getGameplay() == Gameplay.ULTRA_OFFENSIVE) {
        }
        if (attackingTeam.getTactics().getGameplay() == Gameplay.OFFENSIVE) {
        }
        if (attackingTeam.getTactics().getGameplay() == Gameplay.DEFENSIVE) {
        }
        if (attackingTeam.getTactics().getGameplay() == Gameplay.ULTRA_DEFENSIVE) {
        }
        if (nextInt >= i) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.ballLossAction1), this.player.getName()), String.format(this.context.getResources().getString(R.string.ballLossAction2), this.team.getName(this.context)), this.context.getResources().getString(R.string.ballLossAction3), String.format(this.context.getResources().getString(R.string.ballLossAction4), this.player.getName())}[new Random().nextInt(4)]);
    }
}
