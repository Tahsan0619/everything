package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import androidx.core.view.InputDeviceCompat;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.MatchEventType;
import pl.mkrstudio.truefootballnm.objects.MatchReportEvent;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.UserData;

/* loaded from: classes2.dex */
public class YellowCard extends MatchEvent {
    public YellowCard(Team foulingTeam, Context context) {
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed() * 2;
        this.team = foulingTeam;
        this.context = context;
        this.player = getPlayerForCard(foulingTeam);
        if (matchActivity.hasYellowCard(this.player)) {
            matchActivity.getEvents().add(new SecondYellowCard(this.player, foulingTeam, context));
        } else {
            matchActivity.getEvents().add(new ActionEnd(context));
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent
    public void simulate() {
        updateMatchReport();
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        updateMatchReport();
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(InputDeviceCompat.SOURCE_ANY);
        ((MatchActivity) this.context).getCommentaryTV().setText(this.context.getResources().getString(R.string.yellowCard));
        ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.YellowCard.1
            @Override // java.lang.Runnable
            public void run() {
                ((MatchActivity) YellowCard.this.context).getCommentaryTV().setText(new String[]{String.format(YellowCard.this.context.getResources().getString(R.string.xBookedYellow), YellowCard.this.player.getName(), YellowCard.this.team.getName(YellowCard.this.context))}[new Random().nextInt(1)]);
            }
        }, ((MatchActivity) this.context).getCommentarySpeed());
    }

    void updateMatchReport() {
        MatchReportEvent matchReportEvent = new MatchReportEvent(this.player, this.team, (byte) ((MatchActivity) this.context).getTime(), MatchEventType.YELLOW_CARD);
        UserData userData = (UserData) this.context.getApplicationContext();
        if (userData.getCurrentMatch().getCompetition() != null) {
            userData.getCurrentMatch().getCompetition().addToStats(this.player, MatchEventType.YELLOW_CARD, 1, userData);
        }
        ((MatchActivity) this.context).getReport().getEvents().add(matchReportEvent);
        ((MatchActivity) this.context).updateReport();
    }
}
