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
public class InterceptionOfPass extends MatchEvent {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterceptionOfPass(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl) {
        ActionType actionType;
        SeverityOfBallLoss severityOfBallLoss;
        DensityInPenaltyArea densityInPenaltyArea;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = defendingTeam;
        if (samePlayer) {
            this.player = previousPlayer;
        } else {
            this.player = getPlayerForTackle();
        }
        this.context = context;
        int nextInt = new Random().nextInt(100);
        float f = 10.0f;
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
                double d = 10.0f;
                Double.isNaN(d);
                f = (float) (d * 2.0d);
            }
            if (attackingTeam.getTactics().getGameplay() == Gameplay.OFFENSIVE) {
                double d2 = f;
                Double.isNaN(d2);
                f = (float) (d2 * 1.5d);
            }
            if (attackingTeam.getTactics().getGameplay() == Gameplay.DEFENSIVE) {
                double d3 = f;
                Double.isNaN(d3);
                f = (float) (d3 * 0.75d);
            }
            if (attackingTeam.getTactics().getGameplay() == Gameplay.ULTRA_DEFENSIVE) {
                double d4 = f;
                Double.isNaN(d4);
                f = (float) (d4 * 0.25d);
            }
            if (nextInt >= ((int) f)) {
                matchActivity.getEvents().add(new CounterAttack(defendingTeam, attackingTeam, context, severityOfBallLoss2, densityInPenaltyArea2, actionType2));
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
        if (nextInt >= ((int) f)) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.interceptionOfPassAction1), this.player.getName()), String.format(this.context.getResources().getString(R.string.interceptionOfPassAction2), this.player.getName()), String.format(this.context.getResources().getString(R.string.interceptionOfPassAction3), this.player.getName()), String.format(this.context.getResources().getString(R.string.interceptionOfPassAction4), this.player.getName())}[new Random().nextInt(4)]);
    }
}
