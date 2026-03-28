package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.ActionType;
import pl.mkrstudio.truefootballnm.enums.DensityInPenaltyArea;
import pl.mkrstudio.truefootballnm.enums.SeverityOfBallLoss;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class PenaltyKick extends MatchEvent {
    Player attackingPlayer;
    Player defendingPlayer;
    Team defendingTeam;
    boolean goal;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PenaltyKick(Team attackingTeam, Team defendingTeam, Context context, SeverityOfBallLoss sobl, DensityInPenaltyArea dipa, ActionType at) {
        double d;
        double d2;
        double d3;
        Player player;
        double d4;
        int i;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed() * 5;
        this.team = attackingTeam;
        this.attackingPlayer = getGoalScorer(attackingTeam);
        this.player = attackingTeam.getTactics().getPenaltyKickTaker(attackingTeam.getStartingLineup());
        if (this.player == null || this.player.isInjured() || this.player.isUnavailable() || this.player.getSelection() > 10 || !attackingTeam.getPlayers().contains(this.player)) {
            this.player = getRandomPlayer(attackingTeam);
        }
        this.defendingPlayer = getPlayerForCard(defendingTeam);
        this.defendingTeam = defendingTeam;
        this.context = context;
        Random random = new Random();
        int nextInt = random.nextInt(100);
        double d5 = 1.2d;
        int i2 = 90;
        if ((this.player.getShooting() + this.player.getTechnique()) / 2 > 90) {
            double d6 = 90;
            Double.isNaN(d6);
            d3 = d6 * 1.2d;
        } else {
            if ((this.player.getShooting() + this.player.getTechnique()) / 2 > 75) {
                d = 90;
                d2 = 1.12d;
                Double.isNaN(d);
            } else {
                if ((this.player.getShooting() + this.player.getTechnique()) / 2 <= 60) {
                    if ((this.player.getShooting() + this.player.getTechnique()) / 2 <= 40) {
                        if ((this.player.getShooting() + this.player.getTechnique()) / 2 > 25) {
                            d = 90;
                            d2 = 0.93d;
                            Double.isNaN(d);
                        } else if ((this.player.getShooting() + this.player.getTechnique()) / 2 > 10) {
                            d = 90;
                            d2 = 0.82d;
                            Double.isNaN(d);
                        } else {
                            d = 90;
                            d2 = 0.75d;
                            Double.isNaN(d);
                        }
                    }
                    player = defendingTeam.getStartingLineup().get(0);
                    if (player.getGoalkeeping() <= 80) {
                        d4 = i2;
                        d5 = 0.85d;
                        Double.isNaN(d4);
                    } else if (player.getGoalkeeping() > 60) {
                        d4 = i2;
                        d5 = 0.95d;
                        Double.isNaN(d4);
                    } else if (player.getGoalkeeping() > 40) {
                        d4 = i2;
                        d5 = 1.1d;
                        Double.isNaN(d4);
                    } else if (player.getGoalkeeping() > 20) {
                        d4 = i2;
                        Double.isNaN(d4);
                    } else {
                        d4 = i2;
                        d5 = 1.3d;
                        Double.isNaN(d4);
                    }
                    i = (int) (d4 * d5);
                    if (nextInt >= (i > 98 ? 98 : i)) {
                        matchActivity.getEvents().add(new Goal(this.player, null, this.team, defendingTeam, context, true, false));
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
                    } else if (nextInt2 < 80) {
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
                d = 90;
                d2 = 1.07d;
                Double.isNaN(d);
            }
            d3 = d * d2;
        }
        i2 = (int) d3;
        player = defendingTeam.getStartingLineup().get(0);
        if (player.getGoalkeeping() <= 80) {
        }
        i = (int) (d4 * d5);
        if (nextInt >= (i > 98 ? 98 : i)) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(this.context.getResources().getString(R.string.penaltyKick));
        ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.PenaltyKick.1
            @Override // java.lang.Runnable
            public void run() {
                ((MatchActivity) PenaltyKick.this.context).getCommentaryTV().setText(new String[]{String.format(PenaltyKick.this.context.getResources().getString(R.string.penaltyKickReason1), PenaltyKick.this.attackingPlayer.getName(), PenaltyKick.this.team.getName(PenaltyKick.this.context)), String.format(PenaltyKick.this.context.getResources().getString(R.string.penaltyKickReason2), PenaltyKick.this.defendingPlayer.getName(), PenaltyKick.this.defendingTeam.getName(PenaltyKick.this.context))}[new Random().nextInt(2)]);
            }
        }, ((MatchActivity) this.context).getCommentarySpeed());
        ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.PenaltyKick.2
            @Override // java.lang.Runnable
            public void run() {
                ((MatchActivity) PenaltyKick.this.context).getCommentaryTV().setText(new String[]{PenaltyKick.this.context.getResources().getString(R.string.penaltyKickAction1), PenaltyKick.this.context.getResources().getString(R.string.penaltyKickAction2), PenaltyKick.this.context.getResources().getString(R.string.penaltyKickAction3), PenaltyKick.this.context.getResources().getString(R.string.penaltyKickAction4)}[new Random().nextInt(4)]);
            }
        }, ((MatchActivity) this.context).getCommentarySpeed() * 2);
        ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.PenaltyKick.3
            @Override // java.lang.Runnable
            public void run() {
                ((MatchActivity) PenaltyKick.this.context).getCommentaryTV().setText(new String[]{String.format(PenaltyKick.this.context.getResources().getString(R.string.penaltyKickAction5), PenaltyKick.this.player.getName()), String.format(PenaltyKick.this.context.getResources().getString(R.string.penaltyKickAction6), PenaltyKick.this.player.getName()), String.format(PenaltyKick.this.context.getResources().getString(R.string.penaltyKickAction7), PenaltyKick.this.player.getName())}[new Random().nextInt(3)]);
            }
        }, ((MatchActivity) this.context).getCommentarySpeed() * 3);
    }
}
