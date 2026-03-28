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
public class FarFreeKick extends MatchEvent {
    /* JADX WARN: Removed duplicated region for block: B:18:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FarFreeKick(Team attackingTeam, Team defendingTeam, Context context) {
        double d;
        double d2;
        double d3;
        int i;
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed() * 3;
        this.team = attackingTeam;
        this.player = attackingTeam.getTactics().getFarFreeKickTaker(attackingTeam.getStartingLineup());
        if (this.player == null || this.player.isInjured() || this.player.isUnavailable() || this.player.getSelection() > 10 || !attackingTeam.getPlayers().contains(this.player)) {
            this.player = getRandomPlayer(attackingTeam);
        }
        this.context = context;
        Random random = new Random();
        List<Object> parametersAfterFarFreeKick = attackingTeam.getTactics().getParametersAfterFarFreeKick(attackingTeam.getStartingLineup(), this.player);
        SeverityOfBallLoss severityOfBallLoss = (SeverityOfBallLoss) parametersAfterFarFreeKick.get(0);
        DensityInPenaltyArea densityInPenaltyArea = (DensityInPenaltyArea) parametersAfterFarFreeKick.get(1);
        int nextInt = random.nextInt(100);
        double crossing = this.player.getCrossing();
        double setPieces = attackingTeam.getTraining().getSetPieces();
        Double.isNaN(setPieces);
        Double.isNaN(crossing);
        double d4 = (int) (crossing * ((setPieces * 0.05d) + 0.75d));
        double setPieces2 = defendingTeam.getTraining().getSetPieces();
        Double.isNaN(setPieces2);
        Double.isNaN(d4);
        int i2 = (int) (d4 * ((setPieces2 * (-0.05d)) + 1.25d));
        if (densityInPenaltyArea == DensityInPenaltyArea.INCREDIBLY_HIGH) {
            d = i2;
            d2 = 2.0d;
            Double.isNaN(d);
        } else if (densityInPenaltyArea == DensityInPenaltyArea.VERY_HIGH) {
            d = i2;
            d2 = 1.75d;
            Double.isNaN(d);
        } else if (densityInPenaltyArea == DensityInPenaltyArea.HIGH) {
            d = i2;
            d2 = 1.5d;
            Double.isNaN(d);
        } else {
            if (densityInPenaltyArea == DensityInPenaltyArea.QUITE_HIGH) {
                double d5 = i2;
                Double.isNaN(d5);
                d3 = d5 * 1.25d;
            } else if (densityInPenaltyArea == DensityInPenaltyArea.NOT_VERY_HIGH) {
                double d6 = i2;
                Double.isNaN(d6);
                d3 = d6 * 0.75d;
            } else {
                if (densityInPenaltyArea != DensityInPenaltyArea.NOT_HIGH) {
                    if (densityInPenaltyArea == DensityInPenaltyArea.NONE) {
                        d = i2;
                        d2 = 0.0d;
                        Double.isNaN(d);
                    }
                    double d7 = i2;
                    double strengthAverageOfPlayersInPenaltyArea = getStrengthAverageOfPlayersInPenaltyArea(attackingTeam, ActionType.FAR_FREE_KICK);
                    Double.isNaN(strengthAverageOfPlayersInPenaltyArea);
                    Double.isNaN(d7);
                    i = (int) (d7 * (strengthAverageOfPlayersInPenaltyArea / 50.0d));
                    if (nextInt < (i > 90 ? 90 : i)) {
                        int nextInt2 = random.nextInt(200);
                        if (nextInt2 < 50) {
                            matchActivity.getEvents().add(new HeaderShot(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.FAR_FREE_KICK, this.player));
                            return;
                        }
                        if (nextInt2 < 90) {
                            matchActivity.getEvents().add(new LowShot(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.FAR_FREE_KICK, this.player));
                            return;
                        }
                        if (nextInt2 < 130) {
                            matchActivity.getEvents().add(new HighShot(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.FAR_FREE_KICK, this.player));
                            return;
                        }
                        if (nextInt2 < 136) {
                            matchActivity.getEvents().add(new TechnicalShot(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.FAR_FREE_KICK, this.player));
                            return;
                        }
                        if (nextInt2 < 142) {
                            matchActivity.getEvents().add(new HeelShot(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.FAR_FREE_KICK, this.player));
                            return;
                        }
                        if (nextInt2 < 170) {
                            matchActivity.getEvents().add(new PassInPenaltyArea(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.FAR_FREE_KICK));
                            return;
                        } else if (nextInt2 < 199) {
                            matchActivity.getEvents().add(new ChaosInPenaltyArea(this.team, defendingTeam, context, severityOfBallLoss, densityInPenaltyArea, ActionType.FAR_FREE_KICK));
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
                    if (nextInt3 < 70) {
                        matchActivity.getEvents().add(new InterceptionOfPass(this.player, this.team, defendingTeam, false, context, severityOfBallLoss));
                        return;
                    } else if (nextInt3 < 85) {
                        matchActivity.getEvents().add(new PassInPenaltyArea(this.player, this.team, defendingTeam, false, context, severityOfBallLoss, densityInPenaltyArea, ActionType.FAR_FREE_KICK));
                        return;
                    } else {
                        if (nextInt3 < 100) {
                            matchActivity.getEvents().add(new ChaosInPenaltyArea(this.team, defendingTeam, context, severityOfBallLoss, densityInPenaltyArea, ActionType.FAR_FREE_KICK));
                            return;
                        }
                        return;
                    }
                }
                d = i2;
                d2 = 0.4d;
                Double.isNaN(d);
            }
            i2 = (int) d3;
            double d72 = i2;
            double strengthAverageOfPlayersInPenaltyArea2 = getStrengthAverageOfPlayersInPenaltyArea(attackingTeam, ActionType.FAR_FREE_KICK);
            Double.isNaN(strengthAverageOfPlayersInPenaltyArea2);
            Double.isNaN(d72);
            i = (int) (d72 * (strengthAverageOfPlayersInPenaltyArea2 / 50.0d));
            if (nextInt < (i > 90 ? 90 : i)) {
            }
        }
        d3 = d * d2;
        i2 = (int) d3;
        double d722 = i2;
        double strengthAverageOfPlayersInPenaltyArea22 = getStrengthAverageOfPlayersInPenaltyArea(attackingTeam, ActionType.FAR_FREE_KICK);
        Double.isNaN(strengthAverageOfPlayersInPenaltyArea22);
        Double.isNaN(d722);
        i = (int) (d722 * (strengthAverageOfPlayersInPenaltyArea22 / 50.0d));
        if (nextInt < (i > 90 ? 90 : i)) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(String.format(this.context.getResources().getString(R.string.freeKick), this.team.getName(this.context)));
        final int nextInt = new Random().nextInt(7) + 26;
        ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.FarFreeKick.1
            @Override // java.lang.Runnable
            public void run() {
                ((MatchActivity) FarFreeKick.this.context).getCommentaryTV().setText(new String[]{String.format(FarFreeKick.this.context.getResources().getString(R.string.freeKickLength), nextInt + "")}[new Random().nextInt(1)]);
            }
        }, ((MatchActivity) this.context).getCommentarySpeed());
        ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.FarFreeKick.2
            @Override // java.lang.Runnable
            public void run() {
                ((MatchActivity) FarFreeKick.this.context).getCommentaryTV().setText(new String[]{String.format(FarFreeKick.this.context.getResources().getString(R.string.crossAction3), FarFreeKick.this.player.getName())}[new Random().nextInt(1)]);
            }
        }, ((MatchActivity) this.context).getCommentarySpeed() * 2);
    }
}
