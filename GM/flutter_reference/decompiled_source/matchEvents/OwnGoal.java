package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.MatchEventType;
import pl.mkrstudio.truefootballnm.objects.MatchReportEvent;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.UserData;

/* loaded from: classes2.dex */
public class OwnGoal extends MatchEvent {
    public OwnGoal(Team attackingTeam, Team defendingTeam, Context context) {
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed() * 3;
        this.team = attackingTeam;
        this.player = getOwnGoalScorer(defendingTeam);
        this.context = context;
        matchActivity.getEvents().add(new ActionEnd(context));
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent
    public void simulate() {
        UserData userData = (UserData) this.context.getApplicationContext();
        if (userData.getCurrentMatch().getHomeTeam() == this.team) {
            userData.getCurrentMatch().setHomeResult((byte) (userData.getCurrentMatch().getHomeResult() + 1));
        } else {
            userData.getCurrentMatch().setAwayResult((byte) (userData.getCurrentMatch().getAwayResult() + 1));
        }
        ((MatchActivity) this.context).getReport().getEvents().add(new MatchReportEvent(this.player, this.team, (byte) ((MatchActivity) this.context).getTime(), MatchEventType.OWN_GOAL));
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        changeResult();
        updateMatchReport();
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{this.context.getResources().getString(R.string.ownGoalAction1), this.context.getResources().getString(R.string.ownGoalAction2)}[new Random().nextInt(2)]);
        ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.OwnGoal.1
            @Override // java.lang.Runnable
            public void run() {
                ((MatchActivity) OwnGoal.this.context).getCommentaryTV().setText(new String[]{String.format(OwnGoal.this.context.getResources().getString(R.string.afterOwnGoalAction1), OwnGoal.this.player.getName()), String.format(OwnGoal.this.context.getResources().getString(R.string.afterOwnGoalAction2), OwnGoal.this.player.getName())}[new Random().nextInt(2)]);
            }
        }, ((MatchActivity) this.context).getCommentarySpeed() * 2);
    }

    void changeResult() {
        UserData userData = (UserData) this.context.getApplicationContext();
        boolean z = userData.getCurrentMatch().getHomeTeam().getCountry() == userData.getCurrentMatch().getVenue().getCountry();
        boolean z2 = userData.getCurrentMatch().getAwayTeam().getCountry() == userData.getCurrentMatch().getVenue().getCountry();
        if (userData.getCurrentMatch().getHomeTeam() == this.team) {
            userData.getCurrentMatch().setHomeResult((byte) (userData.getCurrentMatch().getHomeResult() + 1));
            ((MatchActivity) this.context).getHomeGoalsTV().setText(((int) userData.getCurrentMatch().getHomeResult()) + "");
            if (z || (!z && !z2)) {
                ((MatchActivity) this.context).playHomeGoalSound(this.team.getCountry());
                return;
            } else {
                ((MatchActivity) this.context).playAwayGoalSound();
                return;
            }
        }
        userData.getCurrentMatch().setAwayResult((byte) (userData.getCurrentMatch().getAwayResult() + 1));
        ((MatchActivity) this.context).getAwayGoalsTV().setText(((int) userData.getCurrentMatch().getAwayResult()) + "");
        if (z2 || (!z && !z2)) {
            ((MatchActivity) this.context).playHomeGoalSound(this.team.getCountry());
        } else {
            ((MatchActivity) this.context).playAwayGoalSound();
        }
    }

    void updateMatchReport() {
        MatchReportEvent matchReportEvent = new MatchReportEvent(this.player, this.team, (byte) ((MatchActivity) this.context).getTime(), MatchEventType.OWN_GOAL);
        ((MatchActivity) this.context).getReport().getEvents().add(matchReportEvent);
        ((MatchActivity) this.context).updateReport();
    }
}
