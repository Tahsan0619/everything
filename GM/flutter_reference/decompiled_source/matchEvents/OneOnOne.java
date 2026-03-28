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
public class OneOnOne extends MatchEvent {
    /* JADX WARN: Removed duplicated region for block: B:10:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OneOnOne(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        double d;
        double d2;
        Random random;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        if (samePlayer) {
            this.player = previousPlayer;
        } else {
            if (at == ActionType.CLOSE_FREE_KICK) {
                this.player = attackingTeam.getTactics().getCloseFreeKickPenaltyAreaPlayer(attackingTeam.getStartingLineup());
            } else if (at == ActionType.FAR_FREE_KICK) {
                this.player = attackingTeam.getTactics().getFarFreeKickPenaltyAreaPlayer(attackingTeam.getStartingLineup());
            } else if (at == ActionType.CORNER_KICK) {
                this.player = attackingTeam.getTactics().getCornerKickPenaltyAreaPlayer(attackingTeam.getStartingLineup());
            }
            if (this.player == null || this.player == previousPlayer) {
                this.player = getPlayerForAction(new Position[]{Position.CF, Position.AM, Position.LW, Position.RW}, previousPlayer);
            }
        }
        this.context = context;
        double d3 = 20.0f;
        Double.isNaN(r10);
        Double.isNaN(d3);
        double d4 = (float) (d3 * (r10 / 50.0d));
        Double.isNaN(r10);
        Double.isNaN(d4);
        double d5 = (float) (d4 * (r10 / 50.0d));
        Double.isNaN(r10);
        Double.isNaN(d5);
        double d6 = (float) (d5 * (r10 / 50.0d));
        Double.isNaN(r10);
        Double.isNaN(d6);
        float f = (float) (d6 * (r10 / 50.0d));
        if (at == ActionType.INCREDIBLY_SEVERE_COUNTER_ATTACK) {
            d = f;
            d2 = 0.05d;
            Double.isNaN(d);
        } else if (at == ActionType.VERY_SEVERE_COUNTER_ATTACK) {
            d = f;
            d2 = 0.1d;
            Double.isNaN(d);
        } else {
            if (at != ActionType.SEVERE_COUNTER_ATTACK) {
                if (at == ActionType.QUITE_SEVERE_COUNTER_ATTACK) {
                    d = f;
                    d2 = 0.5d;
                    Double.isNaN(d);
                }
                random = new Random();
                if (random.nextInt(100) >= ((int) f)) {
                    matchActivity.getEvents().add(new Goal(this.player, null, this.team, defendingTeam, context, false, false));
                    return;
                }
                int nextInt = random.nextInt(100);
                if (nextInt < 3) {
                    matchActivity.getEvents().add(new OffTheBar(this.team, defendingTeam, context, sobl, dipa, at));
                    return;
                }
                if (nextInt < 55) {
                    matchActivity.getEvents().add(new KeeperSave(defendingTeam, this.team, context, sobl, dipa, at));
                    return;
                } else if (nextInt < 60) {
                    matchActivity.getEvents().add(new KeeperReflect(defendingTeam, this.team, context, sobl, dipa, at));
                    return;
                } else {
                    if (nextInt < 100) {
                        matchActivity.getEvents().add(new ShotMissed(context));
                        return;
                    }
                    return;
                }
            }
            d = f;
            d2 = 0.2d;
            Double.isNaN(d);
        }
        f = (float) (d * d2);
        random = new Random();
        if (random.nextInt(100) >= ((int) f)) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{this.context.getResources().getString(R.string.oneOnOneAction1), this.context.getResources().getString(R.string.oneOnOneAction2), String.format(this.context.getResources().getString(R.string.oneOnOneAction3), this.player.getName())}[new Random().nextInt(3)]);
    }
}
