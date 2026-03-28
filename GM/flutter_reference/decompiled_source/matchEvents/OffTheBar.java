package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.ActionType;
import pl.mkrstudio.truefootballnm.enums.DensityInPenaltyArea;
import pl.mkrstudio.truefootballnm.enums.Gameplay;
import pl.mkrstudio.truefootballnm.enums.SeverityOfBallLoss;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class OffTheBar extends MatchEvent {
    public OffTheBar(Team attackingTeam, Team defendingTeam, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        ActionType actionType;
        SeverityOfBallLoss severityOfBallLoss;
        DensityInPenaltyArea densityInPenaltyArea;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        this.context = context;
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
            actionType = sobl == SeverityOfBallLoss.NOT_SEVERE ? ActionType.NOT_SEVERE_COUNTER_ATTACK : null;
        }
        ActionType actionType2 = actionType;
        if (defendingTeam.getTactics().getGameplay() == Gameplay.ULTRA_OFFENSIVE) {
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
        SeverityOfBallLoss severityOfBallLoss2 = severityOfBallLoss;
        DensityInPenaltyArea densityInPenaltyArea2 = densityInPenaltyArea;
        int nextInt = new Random().nextInt(10);
        if (nextInt < 1) {
            matchActivity.getEvents().add(new CounterAttack(defendingTeam, this.team, context, severityOfBallLoss2, densityInPenaltyArea2, actionType2));
        } else if (nextInt < 10) {
            matchActivity.getEvents().add(new ActionEnd(context));
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{this.context.getResources().getString(R.string.offTheBarAction1), this.context.getResources().getString(R.string.offTheBarAction2)}[new Random().nextInt(2)]);
    }
}
