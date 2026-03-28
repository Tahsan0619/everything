package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.CompetitionType;
import pl.mkrstudio.truefootballnm.enums.MatchEventType;
import pl.mkrstudio.truefootballnm.helpers.ColorHelper;
import pl.mkrstudio.truefootballnm.objects.MatchReportEvent;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Suspension;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.UserData;

/* loaded from: classes2.dex */
public class SecondYellowCard extends MatchEvent {
    public SecondYellowCard(Player player, Team foulingTeam, Context context) {
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = foulingTeam;
        this.context = context;
        this.player = player;
        matchActivity.getEvents().add(new ActionEnd(context));
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        updateMatchReport();
        String[] strArr = {String.format(this.context.getResources().getString(R.string.secondYellowCard), this.player.getName(), this.team.getName(this.context))};
        Random random = new Random();
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(ColorHelper.getRedColor());
        ((MatchActivity) this.context).getCommentaryTV().setText(strArr[random.nextInt(1)]);
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent
    public void simulate() {
        updateMatchReport();
    }

    void updateMatchReport() {
        suspendPlayer();
        MatchReportEvent matchReportEvent = new MatchReportEvent(this.player, this.team, (byte) ((MatchActivity) this.context).getTime(), MatchEventType.RED_CARD);
        UserData userData = (UserData) this.context.getApplicationContext();
        if (userData.getCurrentMatch().getCompetition() != null) {
            userData.getCurrentMatch().getCompetition().addToStats(this.player, MatchEventType.RED_CARD, 1, userData);
        }
        ((MatchActivity) this.context).getReport().getEvents().add(matchReportEvent);
        ((MatchActivity) this.context).updateReport();
    }

    void suspendPlayer() {
        UserData userData = (UserData) this.context.getApplicationContext();
        if (userData.getCurrentMatch().getCompetition() != null) {
            if (userData.getCurrentMatch().getCompetition().getType() == CompetitionType.CONTINENTAL_CHAMPIONSHIP || userData.getCurrentMatch().getCompetition().getType() == CompetitionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION || userData.getCurrentMatch().getCompetition().getType() == CompetitionType.WORLD_CUP || userData.getCurrentMatch().getCompetition().getType() == CompetitionType.WORLD_CUP_QUALIFICATION) {
                this.player.setSuspension(new Suspension(userData.getCurrentMatch().getCompetition().getType(), (byte) 1));
            }
            this.player.setUnavailable(true);
            return;
        }
        this.player.setUnavailable(true);
    }
}
