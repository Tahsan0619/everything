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
public class HeelShot extends MatchEvent {
    Player assistant;

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HeelShot(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at, Player assistant) {
        double d;
        Player player;
        int i;
        double d2;
        double d3;
        double d4;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        this.assistant = assistant;
        int i2 = 3;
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
        if (this.player.getTechnique() > 85) {
            double d5 = 3;
            Double.isNaN(d5);
            d = d5 * 2.5d;
        } else {
            if (this.player.getTechnique() > 70) {
                double d6 = 3;
                Double.isNaN(d6);
                d = d6 * 1.75d;
            }
            player = defendingTeam.getStartingLineup().get(0);
            if (player.getSkill(Position.GK) <= 80) {
                d3 = i2;
                d4 = 0.5d;
                Double.isNaN(d3);
            } else if (player.getSkill(Position.GK) > 60) {
                d3 = i2;
                d4 = 0.75d;
                Double.isNaN(d3);
            } else if (player.getSkill(Position.GK) > 40) {
                d3 = i2;
                d4 = 1.25d;
                Double.isNaN(d3);
            } else if (player.getSkill(Position.GK) > 20) {
                d3 = i2;
                d4 = 1.5d;
                Double.isNaN(d3);
            } else {
                if (player.getSkill(Position.GK) > 10) {
                    double d7 = i2;
                    Double.isNaN(d7);
                    d2 = d7 * 2.5d;
                    i = (int) d2;
                    if (nextInt >= (i > 90 ? 90 : i)) {
                        matchActivity.getEvents().add(new Goal(this.player, this.assistant, this.team, defendingTeam, context, false, true));
                        return;
                    }
                    int nextInt2 = random.nextInt(100);
                    if (nextInt2 < 70) {
                        matchActivity.getEvents().add(new KeeperSave(defendingTeam, this.team, context, sobl, dipa, at));
                        return;
                    } else if (nextInt2 < 75) {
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
                i = i2 * 5;
                if (nextInt >= (i > 90 ? 90 : i)) {
                }
            }
            d2 = d3 * d4;
            i = (int) d2;
            if (nextInt >= (i > 90 ? 90 : i)) {
            }
        }
        i2 = (int) d;
        player = defendingTeam.getStartingLineup().get(0);
        if (player.getSkill(Position.GK) <= 80) {
        }
        d2 = d3 * d4;
        i = (int) d2;
        if (nextInt >= (i > 90 ? 90 : i)) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.heelShotAction1), this.player.getName()), String.format(this.context.getResources().getString(R.string.heelShotAction2), this.player.getName())}[new Random().nextInt(2)]);
    }
}
