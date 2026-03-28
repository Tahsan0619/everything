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
public class CounterAttack extends MatchEvent {
    public CounterAttack(Team attackingTeam, Team defendingTeam, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        this.context = context;
        int nextInt = new Random().nextInt(4);
        if (nextInt < 1) {
            matchActivity.getEvents().add(new PassToLeftSide(getPlayerForAction(new Position[]{Position.SW, Position.CB, Position.RB, Position.RWB, Position.RM, Position.DM, Position.CM}, (Player) null), this.team, defendingTeam, true, context, sobl, dipa, at));
            return;
        }
        if (nextInt < 2) {
            matchActivity.getEvents().add(new PassToRightSide(getPlayerForAction(new Position[]{Position.SW, Position.CB, Position.LB, Position.LWB, Position.LM, Position.DM, Position.CM}, (Player) null), this.team, defendingTeam, true, context, sobl, dipa, at));
        } else if (nextInt < 3) {
            matchActivity.getEvents().add(new PossesionCenter(getPlayerForAction(new Position[]{Position.SW, Position.CB, Position.DM, Position.CM}, (Player) null), this.team, defendingTeam, true, context, sobl, dipa, at));
        } else if (nextInt < 4) {
            matchActivity.getEvents().add(new PassFarFromPenaltyArea(getPlayerForAction(new Position[]{Position.SW, Position.CB, Position.LB, Position.LWB, Position.RB, Position.RWB, Position.DM, Position.CM}, (Player) null), this.team, defendingTeam, true, context, sobl, dipa, at));
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.counterAttackAction1), this.team.getName(this.context)), this.context.getResources().getString(R.string.counterAttackAction2), String.format(this.context.getResources().getString(R.string.counterAttackAction3), this.team.getName(this.context))}[new Random().nextInt(3)]);
    }
}
