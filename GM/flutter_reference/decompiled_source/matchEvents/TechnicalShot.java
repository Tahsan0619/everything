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
public class TechnicalShot extends MatchEvent {
    Player assistant;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TechnicalShot(Player previousPlayer, Team attackingTeam, Team defendingTeam, boolean samePlayer, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at, Player assistant) {
        double d;
        double d2;
        double d3;
        Player player;
        double d4;
        double d5;
        double d6;
        int i;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.team = attackingTeam;
        this.context = context;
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
        Random random = new Random();
        int nextInt = random.nextInt(100);
        if (this.player.getTechnique() > 95) {
            d = 3;
            d2 = 2.75d;
            Double.isNaN(d);
        } else if (this.player.getTechnique() > 90) {
            d = 3;
            d2 = 2.4d;
            Double.isNaN(d);
        } else if (this.player.getTechnique() > 80) {
            d = 3;
            d2 = 2.0d;
            Double.isNaN(d);
        } else if (this.player.getTechnique() > 70) {
            d = 3;
            d2 = 1.7d;
            Double.isNaN(d);
        } else if (this.player.getTechnique() > 60) {
            d = 3;
            d2 = 1.4d;
            Double.isNaN(d);
        } else if (this.player.getTechnique() > 45) {
            d = 3;
            d2 = 1.0d;
            Double.isNaN(d);
        } else {
            if (this.player.getTechnique() > 30) {
                double d7 = 3;
                Double.isNaN(d7);
                d3 = d7 * 0.75d;
            } else if (this.player.getTechnique() > 20) {
                double d8 = 3;
                Double.isNaN(d8);
                d3 = d8 * 0.5d;
            } else if (this.player.getTechnique() > 10) {
                d = 3;
                d2 = 0.2d;
                Double.isNaN(d);
            } else {
                d = 3;
                d2 = 0.05d;
                Double.isNaN(d);
            }
            int i2 = (int) d3;
            player = defendingTeam.getStartingLineup().get(0);
            if (player.getSkill(Position.GK) <= 80) {
                d4 = i2;
                Double.isNaN(d4);
                d5 = 0.5d;
            } else {
                if (player.getSkill(Position.GK) > 60) {
                    double d9 = i2;
                    Double.isNaN(d9);
                    d6 = d9 * 0.75d;
                    i = (int) d6;
                    if (nextInt < (i <= 90 ? i : 90)) {
                        matchActivity.getEvents().add(new Goal(this.player, this.assistant, this.team, defendingTeam, context, false, true));
                        return;
                    }
                    int nextInt2 = random.nextInt(100);
                    if (nextInt2 < 3) {
                        matchActivity.getEvents().add(new OffTheBar(this.team, defendingTeam, context, sobl, dipa, at));
                        return;
                    }
                    if (nextInt2 < 20) {
                        matchActivity.getEvents().add(new KeeperSave(defendingTeam, this.team, context, sobl, dipa, at));
                        return;
                    } else if (nextInt2 < 30) {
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
                if (player.getSkill(Position.GK) > 40) {
                    d4 = i2;
                    d5 = 1.25d;
                    Double.isNaN(d4);
                } else if (player.getSkill(Position.GK) > 20) {
                    d4 = i2;
                    d5 = 1.5d;
                    Double.isNaN(d4);
                } else if (player.getSkill(Position.GK) > 10) {
                    d4 = i2;
                    d5 = 2.5d;
                    Double.isNaN(d4);
                } else {
                    d4 = i2;
                    d5 = 6.0d;
                    Double.isNaN(d4);
                }
            }
            d6 = d4 * d5;
            i = (int) d6;
            if (nextInt < (i <= 90 ? i : 90)) {
            }
        }
        d3 = d * d2;
        int i22 = (int) d3;
        player = defendingTeam.getStartingLineup().get(0);
        if (player.getSkill(Position.GK) <= 80) {
        }
        d6 = d4 * d5;
        i = (int) d6;
        if (nextInt < (i <= 90 ? i : 90)) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{String.format(this.context.getResources().getString(R.string.technicalShotAction1), this.player.getName()), String.format(this.context.getResources().getString(R.string.technicalShotAction2), this.player.getName()), String.format(this.context.getResources().getString(R.string.technicalShotAction3), this.player.getName()), String.format(this.context.getResources().getString(R.string.technicalShotAction4), this.player.getName())}[new Random().nextInt(4)]);
    }
}
