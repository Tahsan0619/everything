package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.List;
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
public class CloseFreeKick extends MatchEvent {
    public CloseFreeKick(Team attackingTeam, Team defendingTeam, Context context) {
        double d;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed() * 3;
        this.team = attackingTeam;
        this.player = attackingTeam.getTactics().getCloseFreeKickTaker(attackingTeam.getStartingLineup());
        if (this.player == null || this.player.isInjured() || this.player.isUnavailable() || this.player.getSelection() > 10 || !attackingTeam.getPlayers().contains(this.player)) {
            this.player = getRandomPlayer(attackingTeam);
        }
        this.context = context;
        Random random = new Random();
        double shooting = (this.player.getShooting() + this.player.getTechnique()) / 5.0f;
        double setPieces = attackingTeam.getTraining().getSetPieces();
        Double.isNaN(setPieces);
        double d2 = 0.5d;
        Double.isNaN(shooting);
        float f = (float) (shooting * ((setPieces * 0.1d) + 0.5d));
        Player player = defendingTeam.getStartingLineup().get(0);
        if (player.getSkill(Position.GK) > 90) {
            d = f;
            Double.isNaN(d);
        } else if (player.getSkill(Position.GK) > 85) {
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
            d2 = 2.5d;
            Double.isNaN(d);
        } else {
            d = f;
            d2 = 3.0d;
            Double.isNaN(d);
        }
        float f2 = (float) (d * d2);
        f2 = f2 > 90.0f ? 90.0f : f2;
        List<Object> parametersAfterCloseFreeKick = attackingTeam.getTactics().getParametersAfterCloseFreeKick(attackingTeam.getStartingLineup(), this.player);
        SeverityOfBallLoss severityOfBallLoss = (SeverityOfBallLoss) parametersAfterCloseFreeKick.get(0);
        DensityInPenaltyArea densityInPenaltyArea = (DensityInPenaltyArea) parametersAfterCloseFreeKick.get(1);
        if (random.nextInt(120) < ((int) f2)) {
            matchActivity.getEvents().add(new Goal(this.player, null, this.team, defendingTeam, context, false, false));
            return;
        }
        int nextInt = random.nextInt(100);
        if (nextInt < 5) {
            matchActivity.getEvents().add(new OffTheBar(this.team, defendingTeam, context, severityOfBallLoss, densityInPenaltyArea, ActionType.CLOSE_FREE_KICK));
            return;
        }
        if (nextInt < 25) {
            matchActivity.getEvents().add(new KeeperSave(defendingTeam, this.team, context, severityOfBallLoss, densityInPenaltyArea, ActionType.CLOSE_FREE_KICK));
        } else if (nextInt < 60) {
            matchActivity.getEvents().add(new KeeperReflect(defendingTeam, this.team, context, severityOfBallLoss, densityInPenaltyArea, ActionType.CLOSE_FREE_KICK));
        } else if (nextInt < 100) {
            matchActivity.getEvents().add(new ShotMissed(context));
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(String.format(this.context.getResources().getString(R.string.freeKick), this.team.getName(this.context)));
        final int nextInt = new Random().nextInt(7) + 18;
        ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.CloseFreeKick.1
            @Override // java.lang.Runnable
            public void run() {
                ((MatchActivity) CloseFreeKick.this.context).getCommentaryTV().setText(new String[]{String.format(CloseFreeKick.this.context.getResources().getString(R.string.freeKickLength), nextInt + "")}[new Random().nextInt(1)]);
            }
        }, ((MatchActivity) this.context).getCommentarySpeed());
        ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.CloseFreeKick.2
            @Override // java.lang.Runnable
            public void run() {
                ((MatchActivity) CloseFreeKick.this.context).getCommentaryTV().setText(new String[]{String.format(CloseFreeKick.this.context.getResources().getString(R.string.freeKickAction1), CloseFreeKick.this.player.getName())}[new Random().nextInt(1)]);
            }
        }, ((MatchActivity) this.context).getCommentarySpeed() * 2);
    }
}
