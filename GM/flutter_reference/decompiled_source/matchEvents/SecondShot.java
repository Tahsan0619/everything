package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.ActionType;
import pl.mkrstudio.truefootballnm.enums.DensityInPenaltyArea;
import pl.mkrstudio.truefootballnm.enums.SeverityOfBallLoss;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class SecondShot extends MatchEvent {
    public SecondShot(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        this.player = getPlayerForAction(previousPlayer, true);
        this.context = context;
        int nextInt = new Random().nextInt(100);
        if (nextInt < 5) {
            matchActivity.getEvents().add(new OffTheBar(this.team, defendingTeam, context, sobl, dipa, at));
            return;
        }
        if (nextInt < 40) {
            matchActivity.getEvents().add(new KeeperSave(defendingTeam, this.team, context, sobl, dipa, at));
            return;
        }
        if (nextInt < 60) {
            matchActivity.getEvents().add(new KeeperReflect(defendingTeam, this.team, context, sobl, dipa, at));
        } else if (nextInt < 70) {
            matchActivity.getEvents().add(new Goal(this.player, null, this.team, defendingTeam, context, false, true));
        } else if (nextInt < 100) {
            matchActivity.getEvents().add(new ShotMissed(context));
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.secondShotAction1), this.player.getName()), String.format(this.context.getResources().getString(R.string.secondShotAction2), this.player.getName()), String.format(this.context.getResources().getString(R.string.secondShotAction3), this.player.getName())}[new Random().nextInt(3)]);
    }
}
