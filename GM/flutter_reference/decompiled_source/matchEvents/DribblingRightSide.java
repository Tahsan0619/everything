package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.ActionType;
import pl.mkrstudio.truefootballnm.enums.DensityInPenaltyArea;
import pl.mkrstudio.truefootballnm.enums.Pressing;
import pl.mkrstudio.truefootballnm.enums.SeverityOfBallLoss;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class DribblingRightSide extends MatchEvent {
    /* JADX WARN: Removed duplicated region for block: B:10:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DribblingRightSide(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        double d;
        double d2;
        double d3;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        if (samePlayer) {
            this.player = previousPlayer;
        } else {
            this.player = getPlayerForAction(previousPlayer, false);
        }
        this.context = context;
        Random random = new Random();
        double d4 = 20.0f;
        double tacklingAverage = getTacklingAverage(defendingTeam);
        Double.isNaN(tacklingAverage);
        Double.isNaN(d4);
        float f = (float) (d4 * (tacklingAverage / 50.0d));
        if (defendingTeam.getTactics().getPressing() == Pressing.HIGH) {
            d = f;
            d2 = 2.0d;
            Double.isNaN(d);
        } else {
            if (defendingTeam.getTactics().getPressing() != Pressing.NORMAL) {
                if (defendingTeam.getTactics().getPressing() == Pressing.LOW) {
                    d = f;
                    d2 = 0.5d;
                    Double.isNaN(d);
                }
                double d5 = f;
                Double.isNaN(r11);
                Double.isNaN(d5);
                d3 = (float) (d5 * (r11 / 50.0d));
                Double.isNaN(100 - this.player.getAgility());
                Double.isNaN(d3);
                if (random.nextInt(100) >= ((int) (d3 * (r11 / 50.0d)))) {
                    matchActivity.getEvents().add(new BallLoss(this.player, this.team, defendingTeam, true, context, sobl, at));
                    return;
                }
                int nextInt = random.nextInt(100);
                if (nextInt < 85) {
                    matchActivity.getEvents().add(new CrossFromRight(this.player, this.team, defendingTeam, true, context, sobl, dipa, at));
                    return;
                }
                if (nextInt < 90) {
                    matchActivity.getEvents().add(new LowShot(this.player, this.team, defendingTeam, true, context, sobl, dipa, at, null));
                    return;
                } else if (nextInt < 95) {
                    matchActivity.getEvents().add(new HighShot(this.player, this.team, defendingTeam, true, context, sobl, dipa, at, null));
                    return;
                } else {
                    if (nextInt < 100) {
                        matchActivity.getEvents().add(new DistanceShot(this.player, this.team, defendingTeam, true, context, sobl, dipa, at, null));
                        return;
                    }
                    return;
                }
            }
            d = f;
            d2 = 1.0d;
            Double.isNaN(d);
        }
        f = (float) (d * d2);
        double d52 = f;
        Double.isNaN(r11);
        Double.isNaN(d52);
        d3 = (float) (d52 * (r11 / 50.0d));
        Double.isNaN(100 - this.player.getAgility());
        Double.isNaN(d3);
        if (random.nextInt(100) >= ((int) (d3 * (r11 / 50.0d)))) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.dribblingAction1), this.player.getName()), String.format(this.context.getResources().getString(R.string.dribblingAction2), this.player.getName()), String.format(this.context.getResources().getString(R.string.dribblingAction3), this.player.getName()), String.format(this.context.getResources().getString(R.string.dribblingAction4), this.player.getName())}[new Random().nextInt(4)]);
    }
}
