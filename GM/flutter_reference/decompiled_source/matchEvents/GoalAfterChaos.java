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
public class GoalAfterChaos extends MatchEvent {
    public GoalAfterChaos(Team attackingTeam, Team defendingTeam, Context context) {
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed() * 3;
        this.team = attackingTeam;
        this.player = getGoalScorer(attackingTeam);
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
        ((MatchActivity) this.context).getReport().getEvents().add(new MatchReportEvent(this.player, this.team, (byte) ((MatchActivity) this.context).getTime(), MatchEventType.GOAL));
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        changeResult();
        updateMatchReport();
        int commentarySpeed = ((MatchActivity) this.context).getCommentarySpeed() * 2;
        for (int i = 0; i < commentarySpeed / 75; i++) {
            if (i % 2 == 0) {
                ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.GoalAfterChaos.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ((MatchActivity) GoalAfterChaos.this.context).getCommentaryTV().setText(GoalAfterChaos.this.context.getResources().getString(R.string.goal));
                    }
                }, i * 75);
            } else {
                ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.GoalAfterChaos.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ((MatchActivity) GoalAfterChaos.this.context).getCommentaryTV().setText("");
                    }
                }, i * 75);
            }
        }
        ((MatchActivity) this.context).getCommentaryTV().setText(this.context.getResources().getString(R.string.goal));
        ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.GoalAfterChaos.3
            @Override // java.lang.Runnable
            public void run() {
                ((MatchActivity) GoalAfterChaos.this.context).getCommentaryTV().setText(new String[]{GoalAfterChaos.this.context.getResources().getString(R.string.goalAfterChaosAction1), GoalAfterChaos.this.context.getResources().getString(R.string.goalAfterChaosAction2), String.format(GoalAfterChaos.this.context.getResources().getString(R.string.goalAfterChaosAction3), GoalAfterChaos.this.player.getName()), String.format(GoalAfterChaos.this.context.getResources().getString(R.string.goalAfterChaosAction4), GoalAfterChaos.this.player.getName())}[new Random().nextInt(4)]);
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
            if (((MatchActivity) this.context).goalSounds) {
                if (z || (!z && !z2)) {
                    ((MatchActivity) this.context).playHomeGoalSound(this.team.getCountry());
                    return;
                } else {
                    ((MatchActivity) this.context).playAwayGoalSound();
                    return;
                }
            }
            return;
        }
        userData.getCurrentMatch().setAwayResult((byte) (userData.getCurrentMatch().getAwayResult() + 1));
        ((MatchActivity) this.context).getAwayGoalsTV().setText(((int) userData.getCurrentMatch().getAwayResult()) + "");
        if (((MatchActivity) this.context).goalSounds) {
            if (z2 || (!z && !z2)) {
                ((MatchActivity) this.context).playHomeGoalSound(this.team.getCountry());
            } else {
                ((MatchActivity) this.context).playAwayGoalSound();
            }
        }
    }

    void updateMatchReport() {
        MatchReportEvent matchReportEvent = new MatchReportEvent(this.player, this.team, (byte) ((MatchActivity) this.context).getTime(), MatchEventType.GOAL);
        UserData userData = (UserData) this.context.getApplicationContext();
        if (userData.getCurrentMatch().getCompetition() != null) {
            userData.getCurrentMatch().getCompetition().addToStats(this.player, MatchEventType.GOAL, 1, userData);
        }
        this.player.setGoals(this.player.getGoals() + 1);
        ((MatchActivity) this.context).getReport().getEvents().add(matchReportEvent);
        ((MatchActivity) this.context).updateReport();
    }
}
