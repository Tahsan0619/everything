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
public class HeaderShot extends MatchEvent {
    Player assistant;

    /* JADX WARN: Removed duplicated region for block: B:14:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HeaderShot(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at, Player assistant) {
        double d;
        double d2;
        double d3;
        double d4;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        this.assistant = assistant;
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
        Random random = new Random();
        int nextInt = random.nextInt(100);
        double d5 = 15.0f;
        Double.isNaN(r10);
        Double.isNaN(d5);
        float f = (float) (d5 * (r10 / 50.0d));
        Player player = defendingTeam.getStartingLineup().get(0);
        double d6 = 0.5d;
        if (player.getSkill(Position.GK) > 90) {
            double d7 = f;
            Double.isNaN(d7);
            d3 = d7 * 0.5d;
        } else {
            if (player.getSkill(Position.GK) > 85) {
                d = f;
                d2 = 0.6d;
                Double.isNaN(d);
            } else if (player.getSkill(Position.GK) > 80) {
                d = f;
                d2 = 0.65d;
                Double.isNaN(d);
            } else if (player.getSkill(Position.GK) > 70) {
                d = f;
                d2 = 0.7d;
                Double.isNaN(d);
            } else if (player.getSkill(Position.GK) > 60) {
                d = f;
                d2 = 0.75d;
                Double.isNaN(d);
            } else if (player.getSkill(Position.GK) > 40) {
                d = f;
                d2 = 1.25d;
                Double.isNaN(d);
            } else if (player.getSkill(Position.GK) > 20) {
                d = f;
                d2 = 2.0d;
                Double.isNaN(d);
            } else if (player.getSkill(Position.GK) > 10) {
                d = f;
                d2 = 3.5d;
                Double.isNaN(d);
            } else {
                d = f;
                d2 = 5.0d;
                Double.isNaN(d);
            }
            d3 = d * d2;
        }
        float f2 = (float) d3;
        if (at == ActionType.INCREDIBLY_SEVERE_COUNTER_ATTACK) {
            d4 = f2;
            d6 = 40.0d;
            Double.isNaN(d4);
        } else if (at == ActionType.VERY_SEVERE_COUNTER_ATTACK) {
            d4 = f2;
            d6 = 20.0d;
            Double.isNaN(d4);
        } else if (at == ActionType.SEVERE_COUNTER_ATTACK) {
            d4 = f2;
            d6 = 8.0d;
            Double.isNaN(d4);
        } else if (at == ActionType.QUITE_SEVERE_COUNTER_ATTACK) {
            d4 = f2;
            d6 = 2.5d;
            Double.isNaN(d4);
        } else {
            if (at != ActionType.NOT_VERY_SEVERE_COUNTER_ATTACK) {
                if (at == ActionType.NOT_SEVERE_COUNTER_ATTACK) {
                    d4 = f2;
                    Double.isNaN(d4);
                }
                if (nextInt >= ((int) (((double) f2) > 90.0d ? 90.0f : f2))) {
                    matchActivity.getEvents().add(new Goal(this.player, this.assistant, this.team, defendingTeam, context, false, true));
                    return;
                }
                int nextInt2 = random.nextInt(100);
                if (nextInt2 < 5) {
                    matchActivity.getEvents().add(new OffTheBar(this.team, defendingTeam, context, sobl, dipa, at));
                    return;
                }
                if (nextInt2 < 40) {
                    matchActivity.getEvents().add(new KeeperSave(defendingTeam, this.team, context, sobl, dipa, at));
                    return;
                } else if (nextInt2 < 70) {
                    matchActivity.getEvents().add(new KeeperReflect(defendingTeam, this.team, context, sobl, dipa, at));
                    return;
                } else {
                    if (nextInt2 < 100) {
                        matchActivity.getEvents().add(new ShotMissed(context));
                        return;
                    }
                    return;
                }
            }
            d4 = f2;
            d6 = 0.8d;
            Double.isNaN(d4);
        }
        f2 = (float) (d4 * d6);
        if (nextInt >= ((int) (((double) f2) > 90.0d ? 90.0f : f2))) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.headerShotAction1), this.player.getName()), String.format(this.context.getResources().getString(R.string.headerShotAction2), this.player.getName()), String.format(this.context.getResources().getString(R.string.headerShotAction3), this.player.getName())}[new Random().nextInt(3)]);
    }
}
