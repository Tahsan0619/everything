package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.List;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.enums.ActionType;
import pl.mkrstudio.truefootballnm.enums.DensityInPenaltyArea;
import pl.mkrstudio.truefootballnm.enums.SeverityOfBallLoss;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class CornerKick extends MatchEvent {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0223  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CornerKick(Team attackingTeam, Team defendingTeam, Context context) {
        double d;
        int i;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed() * 2;
        this.team = attackingTeam;
        this.player = attackingTeam.getTactics().getCornerKickTaker(attackingTeam.getStartingLineup());
        if (this.player == null || this.player.isInjured() || this.player.isUnavailable() || this.player.getSelection() > 10 || !attackingTeam.getPlayers().contains(this.player)) {
            this.player = getRandomPlayer(attackingTeam);
        }
        this.context = context;
        Random random = new Random();
        int nextInt = random.nextInt(100);
        double crossing = this.player.getCrossing();
        double setPieces = attackingTeam.getTraining().getSetPieces();
        Double.isNaN(setPieces);
        Double.isNaN(crossing);
        double d2 = (int) (crossing * ((setPieces * 0.05d) + 0.75d));
        double setPieces2 = defendingTeam.getTraining().getSetPieces();
        Double.isNaN(setPieces2);
        double d3 = 1.25d;
        Double.isNaN(d2);
        int i2 = (int) (d2 * ((setPieces2 * (-0.05d)) + 1.25d));
        List<Object> parametersAfterCornerKick = attackingTeam.getTactics().getParametersAfterCornerKick(attackingTeam.getStartingLineup(), this.player);
        SeverityOfBallLoss severityOfBallLoss = (SeverityOfBallLoss) parametersAfterCornerKick.get(0);
        DensityInPenaltyArea densityInPenaltyArea = (DensityInPenaltyArea) parametersAfterCornerKick.get(1);
        if (densityInPenaltyArea == DensityInPenaltyArea.INCREDIBLY_HIGH) {
            d = i2;
            d3 = 2.0d;
            Double.isNaN(d);
        } else if (densityInPenaltyArea == DensityInPenaltyArea.VERY_HIGH) {
            d = i2;
            d3 = 1.75d;
            Double.isNaN(d);
        } else if (densityInPenaltyArea == DensityInPenaltyArea.HIGH) {
            d = i2;
            d3 = 1.5d;
            Double.isNaN(d);
        } else {
            if (densityInPenaltyArea != DensityInPenaltyArea.QUITE_HIGH) {
                if (densityInPenaltyArea == DensityInPenaltyArea.NOT_VERY_HIGH) {
                    double d4 = i2;
                    Double.isNaN(d4);
                    i2 = (int) (d4 * 0.75d);
                } else if (densityInPenaltyArea == DensityInPenaltyArea.NOT_HIGH) {
                    d = i2;
                    d3 = 0.4d;
                    Double.isNaN(d);
                } else if (densityInPenaltyArea == DensityInPenaltyArea.NONE) {
                    d = i2;
                    d3 = 0.0d;
                    Double.isNaN(d);
                }
                double d5 = i2;
                double strengthAverageOfPlayersInPenaltyArea = getStrengthAverageOfPlayersInPenaltyArea(attackingTeam, ActionType.CORNER_KICK);
                Double.isNaN(strengthAverageOfPlayersInPenaltyArea);
                Double.isNaN(d5);
                i = (int) (d5 * (strengthAverageOfPlayersInPenaltyArea / 50.0d));
                if (nextInt >= (i > 90 ? 90 : i)) {
                    int nextInt2 = random.nextInt(200);
                    if (nextInt2 < 90) {
                        matchActivity.getEvents().add(new HeaderShot(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.CORNER_KICK, this.player));
                        return;
                    }
                    if (nextInt2 < 105) {
                        matchActivity.getEvents().add(new LowShot(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.CORNER_KICK, this.player));
                        return;
                    }
                    if (nextInt2 < 120) {
                        matchActivity.getEvents().add(new HighShot(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.CORNER_KICK, this.player));
                        return;
                    }
                    if (nextInt2 < 126) {
                        matchActivity.getEvents().add(new TechnicalShot(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.CORNER_KICK, this.player));
                        return;
                    }
                    if (nextInt2 < 132) {
                        matchActivity.getEvents().add(new HeelShot(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.CORNER_KICK, this.player));
                        return;
                    }
                    if (nextInt2 < 160) {
                        matchActivity.getEvents().add(new PassInPenaltyArea(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.CORNER_KICK));
                        return;
                    } else if (nextInt2 < 199) {
                        matchActivity.getEvents().add(new ChaosInPenaltyArea(this.team, defendingTeam, context, severityOfBallLoss, densityInPenaltyArea, ActionType.CORNER_KICK));
                        return;
                    } else {
                        if (nextInt2 < 200) {
                            matchActivity.getEvents().add(new OwnGoal(this.team, defendingTeam, context));
                            return;
                        }
                        return;
                    }
                }
                int nextInt3 = random.nextInt(100);
                if (nextInt3 < 80) {
                    matchActivity.getEvents().add(new InterceptionOfPass(this.player, this.team, defendingTeam, false, context, severityOfBallLoss));
                    return;
                } else if (nextInt3 < 85) {
                    matchActivity.getEvents().add(new PassInPenaltyArea(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.CORNER_KICK));
                    return;
                } else {
                    if (nextInt3 < 100) {
                        matchActivity.getEvents().add(new ChaosInPenaltyArea(this.team, defendingTeam, context, severityOfBallLoss, densityInPenaltyArea, ActionType.CORNER_KICK));
                        return;
                    }
                    return;
                }
            }
            d = i2;
            Double.isNaN(d);
        }
        i2 = (int) (d * d3);
        double d52 = i2;
        double strengthAverageOfPlayersInPenaltyArea2 = getStrengthAverageOfPlayersInPenaltyArea(attackingTeam, ActionType.CORNER_KICK);
        Double.isNaN(strengthAverageOfPlayersInPenaltyArea2);
        Double.isNaN(d52);
        i = (int) (d52 * (strengthAverageOfPlayersInPenaltyArea2 / 50.0d));
        if (nextInt >= (i > 90 ? 90 : i)) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(String.format(this.context.getResources().getString(R.string.cornerKick), this.team.getName(this.context)));
        ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.CornerKick.1
            @Override // java.lang.Runnable
            public void run() {
                ((MatchActivity) CornerKick.this.context).getCommentaryTV().setText(new String[]{String.format(CornerKick.this.context.getResources().getString(R.string.longCornerKickAction1), CornerKick.this.player.getName())}[new Random().nextInt(1)]);
            }
        }, ((MatchActivity) this.context).getCommentarySpeed());
    }
}
