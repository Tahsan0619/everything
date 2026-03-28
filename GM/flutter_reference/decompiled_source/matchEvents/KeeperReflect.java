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
public class KeeperReflect extends MatchEvent {
    public KeeperReflect(Team defendingTeam, Team attackingTeam, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        ActionType actionType;
        SeverityOfBallLoss severityOfBallLoss;
        DensityInPenaltyArea densityInPenaltyArea;
        double d;
        double d2;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.player = getGoalkeeper(defendingTeam);
        this.context = context;
        Random random = new Random();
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
        if (dipa == DensityInPenaltyArea.INCREDIBLY_HIGH) {
            d = 10.0f;
            d2 = 0.2d;
            Double.isNaN(d);
        } else if (dipa == DensityInPenaltyArea.VERY_HIGH) {
            d = 10.0f;
            d2 = 0.45d;
            Double.isNaN(d);
        } else if (dipa == DensityInPenaltyArea.HIGH) {
            d = 10.0f;
            d2 = 0.65d;
            Double.isNaN(d);
        } else if (dipa == DensityInPenaltyArea.QUITE_HIGH) {
            d = 10.0f;
            d2 = 0.8d;
            Double.isNaN(d);
        } else if (dipa == DensityInPenaltyArea.NOT_VERY_HIGH) {
            d = 10.0f;
            d2 = 1.1d;
            Double.isNaN(d);
        } else {
            d = 10.0f;
            d2 = 1.25d;
            Double.isNaN(d);
        }
        float f = (float) (d * d2);
        int nextInt = random.nextInt(100);
        if (nextInt < ((int) f)) {
            matchActivity.getEvents().add(new CounterAttack(defendingTeam, attackingTeam, context, severityOfBallLoss2, densityInPenaltyArea2, actionType2));
            return;
        }
        if (nextInt < 30) {
            matchActivity.getEvents().add(new PassInPenaltyArea(null, attackingTeam, defendingTeam, false, context, sobl, dipa, at));
            return;
        }
        if (nextInt < 45) {
            matchActivity.getEvents().add(new SecondShot(null, attackingTeam, defendingTeam, false, context, sobl, dipa, at));
        } else if (nextInt < 60) {
            matchActivity.getEvents().add(new ChaosInPenaltyArea(attackingTeam, defendingTeam, context, sobl, dipa, at));
        } else if (nextInt < 100) {
            matchActivity.getEvents().add(new ActionEnd(context));
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{this.context.getResources().getString(R.string.keeperReflectAction1), String.format(this.context.getResources().getString(R.string.keeperReflectAction2), this.player.getName()), String.format(this.context.getResources().getString(R.string.keeperReflectAction3), this.player.getName())}[new Random().nextInt(3)]);
    }
}
