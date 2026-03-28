package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.MatchEventType;
import pl.mkrstudio.truefootballnm.enums.OffsideTraps;
import pl.mkrstudio.truefootballnm.objects.MatchReportEvent;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.UserData;

/* loaded from: classes2.dex */
public class Goal extends MatchEvent {
    Player assistant;
    boolean canBeOffside;
    Team defendingTeam;
    boolean offside;
    boolean penalty;

    public Goal(Player scorer, Player assistant, Team attackingTeam, Team defendingTeam, Context context, boolean penalty, boolean canBeOffside) {
        this.canBeOffside = canBeOffside;
        this.penalty = penalty;
        this.team = attackingTeam;
        this.defendingTeam = defendingTeam;
        this.player = scorer;
        this.assistant = assistant;
        this.context = context;
        int nextInt = new Random().nextInt(100);
        float f = 7.0f;
        if (defendingTeam.getTactics().getOffsideTraps() == OffsideTraps.ALWAYS) {
            double d = 7.0f;
            Double.isNaN(d);
            f = (float) (d * 1.75d);
        }
        this.offside = false;
        if (!this.canBeOffside) {
            ((MatchActivity) context).getEvents().add(new ActionEnd(context));
        } else if (nextInt < ((int) f)) {
            ((MatchActivity) context).getEvents().add(new Offside(true, context));
            this.offside = true;
        } else if (nextInt < 100) {
            ((MatchActivity) context).getEvents().add(new ActionEnd(context));
        }
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = this.offside ? matchActivity.getCommentarySpeed() : matchActivity.getCommentarySpeed() * 7;
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent
    public void simulate() {
        if (this.offside) {
            return;
        }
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
        int commentarySpeed = this.offside ? ((MatchActivity) this.context).getCommentarySpeed() : ((MatchActivity) this.context).getCommentarySpeed() * 4;
        for (int i = 0; i < commentarySpeed / 75; i++) {
            if (i % 2 == 0) {
                ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.Goal.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ((MatchActivity) Goal.this.context).getCommentaryTV().setText(Goal.this.context.getResources().getString(R.string.goal));
                    }
                }, i * 75);
            } else {
                ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.Goal.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ((MatchActivity) Goal.this.context).getCommentaryTV().setText("");
                    }
                }, i * 75);
            }
        }
        changeResult();
        if (!this.offside) {
            updateMatchReport();
            ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.Goal.3
                @Override // java.lang.Runnable
                public void run() {
                    int diff = Goal.this.getDiff();
                    if (diff > 3) {
                        ((MatchActivity) Goal.this.context).getCommentaryTV().setText(new String[]{String.format(Goal.this.context.getResources().getString(R.string.goal1Text1), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal1Text2), Goal.this.defendingTeam.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal1Text3), Goal.this.team.getName(Goal.this.context)), Goal.this.context.getResources().getString(R.string.goal1Text4), Goal.this.context.getResources().getString(R.string.goal1Text5), String.format(Goal.this.context.getResources().getString(R.string.goal1Text6), Goal.this.defendingTeam.getName(Goal.this.context)), Goal.this.context.getResources().getString(R.string.goal1Text7), String.format(Goal.this.context.getResources().getString(R.string.goal1Text8), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal1Text9), Goal.this.defendingTeam.getName(Goal.this.context)), Goal.this.context.getResources().getString(R.string.goal1Text10)}[new Random().nextInt(10)]);
                        return;
                    }
                    if (diff > 1) {
                        ((MatchActivity) Goal.this.context).getCommentaryTV().setText(new String[]{String.format(Goal.this.context.getResources().getString(R.string.goal2Text1), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal2Text2), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal2Text3), Goal.this.defendingTeam.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal2Text4), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal2Text5), Goal.this.team.getName(Goal.this.context)), Goal.this.context.getResources().getString(R.string.goal2Text6), String.format(Goal.this.context.getResources().getString(R.string.goal2Text7), Goal.this.defendingTeam.getName(Goal.this.context))}[new Random().nextInt(7)]);
                        return;
                    }
                    if (diff == 1 && ((MatchActivity) Goal.this.context).getTime() > 87 && ((MatchActivity) Goal.this.context).getTime() <= 90) {
                        ((MatchActivity) Goal.this.context).getCommentaryTV().setText(new String[]{String.format(Goal.this.context.getResources().getString(R.string.goal7Text1), Goal.this.player.getName(), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal7Text2), Goal.this.team.getName(Goal.this.context)), Goal.this.context.getResources().getString(R.string.goal7Text3), Goal.this.context.getResources().getString(R.string.goal7Text4)}[new Random().nextInt(4)]);
                        return;
                    }
                    if (diff == 1 && ((MatchActivity) Goal.this.context).getTime() <= 87) {
                        ((MatchActivity) Goal.this.context).getCommentaryTV().setText(new String[]{String.format(Goal.this.context.getResources().getString(R.string.goal3Text1), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal3Text2), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal3Text3), Goal.this.defendingTeam.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal3Text4), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal3Text5), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal3Text6), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal3Text7), Goal.this.defendingTeam.getName(Goal.this.context))}[new Random().nextInt(7)]);
                        return;
                    }
                    if (diff == 0 && ((MatchActivity) Goal.this.context).getTime() > 87 && ((MatchActivity) Goal.this.context).getTime() <= 90) {
                        ((MatchActivity) Goal.this.context).getCommentaryTV().setText(new String[]{String.format(Goal.this.context.getResources().getString(R.string.goal7Text1), Goal.this.player.getName(), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal7Text2), Goal.this.team.getName(Goal.this.context)), Goal.this.context.getResources().getString(R.string.goal7Text3), Goal.this.context.getResources().getString(R.string.goal7Text4)}[new Random().nextInt(4)]);
                        return;
                    }
                    if (diff == 0 && ((MatchActivity) Goal.this.context).getTime() <= 87) {
                        ((MatchActivity) Goal.this.context).getCommentaryTV().setText(new String[]{String.format(Goal.this.context.getResources().getString(R.string.goal6Text1), Goal.this.defendingTeam.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal6Text2), Goal.this.team.getName(Goal.this.context)), Goal.this.context.getResources().getString(R.string.goal6Text3), Goal.this.context.getResources().getString(R.string.goal6Text4), Goal.this.context.getResources().getString(R.string.goal6Text5)}[new Random().nextInt(5)]);
                    } else if (diff == -1) {
                        ((MatchActivity) Goal.this.context).getCommentaryTV().setText(new String[]{String.format(Goal.this.context.getResources().getString(R.string.goal4Text1), Goal.this.team.getName(Goal.this.context)), Goal.this.context.getResources().getString(R.string.goal4Text2), String.format(Goal.this.context.getResources().getString(R.string.goal4Text3), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal4Text4), Goal.this.defendingTeam.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal4Text5), Goal.this.team.getName(Goal.this.context)), String.format(Goal.this.context.getResources().getString(R.string.goal4Text6), Goal.this.defendingTeam.getName(Goal.this.context)), Goal.this.context.getResources().getString(R.string.goal4Text7), String.format(Goal.this.context.getResources().getString(R.string.goal4Text8), Goal.this.team.getName(Goal.this.context))}[new Random().nextInt(8)]);
                    } else {
                        ((MatchActivity) Goal.this.context).getCommentaryTV().setText(new String[]{Goal.this.context.getResources().getString(R.string.goal5Text1), Goal.this.context.getResources().getString(R.string.goal5Text2), Goal.this.context.getResources().getString(R.string.goal5Text3), Goal.this.context.getResources().getString(R.string.goal5Text4), String.format(Goal.this.context.getResources().getString(R.string.goal5Text5), Goal.this.defendingTeam.getName(Goal.this.context)), Goal.this.context.getResources().getString(R.string.goal5Text6), String.format(Goal.this.context.getResources().getString(R.string.goal5Text7), Goal.this.team.getName(Goal.this.context)), Goal.this.context.getResources().getString(R.string.goal5Text8), String.format(Goal.this.context.getResources().getString(R.string.goal5Text9), Goal.this.team.getName(Goal.this.context)), Goal.this.context.getResources().getString(R.string.goal5Text10)}[new Random().nextInt(10)]);
                    }
                }
            }, ((MatchActivity) this.context).getCommentarySpeed() * 5);
        } else {
            ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.Goal.4
                @Override // java.lang.Runnable
                public void run() {
                    Goal.this.undoChangeResult();
                }
            }, ((MatchActivity) this.context).getCommentarySpeed() * 1);
        }
    }

    int getDiff() {
        byte awayResult;
        byte homeResult;
        UserData userData = (UserData) this.context.getApplicationContext();
        if (userData.getCurrentMatch().getHomeTeam() == this.team) {
            awayResult = userData.getCurrentMatch().getHomeResult();
            homeResult = userData.getCurrentMatch().getAwayResult();
        } else {
            awayResult = userData.getCurrentMatch().getAwayResult();
            homeResult = userData.getCurrentMatch().getHomeResult();
        }
        return awayResult - homeResult;
    }

    void changeResult() {
        UserData userData = (UserData) this.context.getApplicationContext();
        boolean z = userData.getCurrentMatch().getHomeTeam().getCountry() == userData.getCurrentMatch().getVenue().getCountry();
        boolean z2 = userData.getCurrentMatch().getAwayTeam().getCountry() == userData.getCurrentMatch().getVenue().getCountry();
        if (userData.getCurrentMatch().getHomeTeam() == this.team) {
            userData.getCurrentMatch().setHomeResult((byte) (userData.getCurrentMatch().getHomeResult() + 1));
            ((MatchActivity) this.context).getHomeGoalsTV().setText(((int) userData.getCurrentMatch().getHomeResult()) + "");
            if (this.offside || !((MatchActivity) this.context).goalSounds) {
                return;
            }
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
        if (this.offside || !((MatchActivity) this.context).goalSounds) {
            return;
        }
        if (z2 || (!z && !z2)) {
            ((MatchActivity) this.context).playHomeGoalSound(this.team.getCountry());
        } else {
            ((MatchActivity) this.context).playAwayGoalSound();
        }
    }

    void undoChangeResult() {
        UserData userData = (UserData) this.context.getApplicationContext();
        if (userData.getCurrentMatch().getHomeTeam() == this.team) {
            userData.getCurrentMatch().setHomeResult((byte) (userData.getCurrentMatch().getHomeResult() - 1));
            ((MatchActivity) this.context).getHomeGoalsTV().setText(((int) userData.getCurrentMatch().getHomeResult()) + "");
            return;
        }
        userData.getCurrentMatch().setAwayResult((byte) (userData.getCurrentMatch().getAwayResult() - 1));
        ((MatchActivity) this.context).getAwayGoalsTV().setText(((int) userData.getCurrentMatch().getAwayResult()) + "");
    }

    void updateMatchReport() {
        MatchReportEvent matchReportEvent = new MatchReportEvent(this.player, this.team, (byte) ((MatchActivity) this.context).getTime(), MatchEventType.GOAL);
        if (this.penalty) {
            matchReportEvent.setType(MatchEventType.PENALTY_GOAL);
        }
        UserData userData = (UserData) this.context.getApplicationContext();
        if (userData.getCurrentMatch().getCompetition() != null) {
            userData.getCurrentMatch().getCompetition().addToStats(this.player, MatchEventType.GOAL, 1, userData);
            if (this.assistant != null) {
                userData.getCurrentMatch().getCompetition().addToStats(this.assistant, MatchEventType.ASSIST, 1, userData);
            }
        }
        this.player.setGoals(this.player.getGoals() + 1);
        ((MatchActivity) this.context).getReport().getEvents().add(matchReportEvent);
        Player player = this.assistant;
        if (player != null) {
            ((MatchActivity) this.context).getReport().getEvents().add(new MatchReportEvent(player, this.team, (byte) ((MatchActivity) this.context).getTime(), MatchEventType.ASSIST));
        }
        ((MatchActivity) this.context).updateReport();
    }
}
