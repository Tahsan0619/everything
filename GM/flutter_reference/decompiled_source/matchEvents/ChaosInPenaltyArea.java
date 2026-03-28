package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.ActionType;
import pl.mkrstudio.truefootballnm.enums.DensityInPenaltyArea;
import pl.mkrstudio.truefootballnm.enums.SeverityOfBallLoss;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class ChaosInPenaltyArea extends MatchEvent {
    public ChaosInPenaltyArea(Team attackingTeam, Team defendingTeam, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        this.context = context;
        Random random = new Random();
        float f = 45.0f;
        if (dipa == DensityInPenaltyArea.INCREDIBLY_HIGH) {
            f = 5.0f;
        } else if (dipa == DensityInPenaltyArea.VERY_HIGH) {
            f = 7.5f;
        } else if (dipa == DensityInPenaltyArea.HIGH) {
            f = 12.5f;
        } else if (dipa == DensityInPenaltyArea.QUITE_HIGH) {
            f = 25.0f;
        } else if (dipa == DensityInPenaltyArea.NOT_VERY_HIGH) {
            f = 35.0f;
        } else if (dipa != DensityInPenaltyArea.NOT_HIGH && dipa == DensityInPenaltyArea.NONE) {
            f = 250.0f;
        }
        Double.isNaN(getTacklingAverage(defendingTeam));
        Double.isNaN(f);
        if (random.nextInt(100) < ((int) (r9 * (r11 / 50.0d)))) {
            matchActivity.getEvents().add(new BallLoss(null, this.team, defendingTeam, false, context, sobl, at));
            return;
        }
        int nextInt = random.nextInt(200);
        if (nextInt < 30) {
            matchActivity.getEvents().add(new HighShot(null, this.team, defendingTeam, false, context, sobl, dipa, at, null));
            return;
        }
        if (nextInt < 100) {
            matchActivity.getEvents().add(new LowShot(null, this.team, defendingTeam, false, context, sobl, dipa, at, null));
            return;
        }
        if (nextInt < 160) {
            matchActivity.getEvents().add(new PassInPenaltyArea(null, this.team, defendingTeam, false, context, sobl, dipa, at));
        } else if (nextInt < 161) {
            matchActivity.getEvents().add(new OwnGoal(this.team, defendingTeam, context));
        } else if (nextInt < 200) {
            matchActivity.getEvents().add(new GoalAfterChaos(this.team, defendingTeam, context));
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{this.context.getResources().getString(R.string.chaosInPenaltyAreaAction1), this.context.getResources().getString(R.string.chaosInPenaltyAreaAction2), this.context.getResources().getString(R.string.chaosInPenaltyAreaAction3), this.context.getResources().getString(R.string.chaosInPenaltyAreaAction4)}[new Random().nextInt(4)]);
    }
}
