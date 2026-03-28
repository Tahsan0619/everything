package pl.mkrstudio.truefootballnm.helpers;

import java.util.Iterator;
import java.util.List;
import pl.mkrstudio.truefootballnm.enums.Captain;
import pl.mkrstudio.truefootballnm.enums.CloseFreeKicks;
import pl.mkrstudio.truefootballnm.enums.CornerKicks;
import pl.mkrstudio.truefootballnm.enums.Diving;
import pl.mkrstudio.truefootballnm.enums.Dribbling;
import pl.mkrstudio.truefootballnm.enums.FarFreeKicks;
import pl.mkrstudio.truefootballnm.enums.Gameplay;
import pl.mkrstudio.truefootballnm.enums.OffsideTraps;
import pl.mkrstudio.truefootballnm.enums.Passes;
import pl.mkrstudio.truefootballnm.enums.PenaltyKicks;
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.enums.Pressing;
import pl.mkrstudio.truefootballnm.enums.Shape;
import pl.mkrstudio.truefootballnm.enums.Shots;
import pl.mkrstudio.truefootballnm.enums.Tackling;
import pl.mkrstudio.truefootballnm.enums.TimeWasting;
import pl.mkrstudio.truefootballnm.objects.AnalysisResult;
import pl.mkrstudio.truefootballnm.objects.CompletePlayer;
import pl.mkrstudio.truefootballnm.objects.IndividualOrders;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Tactics;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.TeamAnalysis;

/* loaded from: classes2.dex */
public class MatchHelper {
    public static float getMatchSkill(Team team, Tactics tactics) {
        if (team.getPlayers().isEmpty() || team.getStartingLineup().isEmpty()) {
            return (team.getCountry().getSkill() * 10.0f) + 100.0f;
        }
        int i = 0;
        for (Player player : team.getStartingLineup()) {
            if (!player.isUnavailable() && !player.isInjured()) {
                i = (i + player.getSkill(tactics.getFormation().getPositions()[player.getSelection()])) - ((100 - player.getCondition()) / 3);
                if (player.getShape() == Shape.VERY_BAD) {
                    i -= 6;
                } else if (player.getShape() == Shape.BAD) {
                    i -= 3;
                } else if (player.getShape() == Shape.GOOD) {
                    i += 3;
                } else if (player.getShape() == Shape.VERY_GOOD) {
                    i += 6;
                }
                if (player instanceof CompletePlayer) {
                    i += (((CompletePlayer) player).getClubStatus() - 4) * 2;
                }
            }
        }
        return (i / team.getStartingLineup().size()) + 100;
    }

    public static byte isPositionOffensive(Position position) {
        if (position == Position.GK) {
            return (byte) 0;
        }
        if (position == Position.CB || position == Position.SW) {
            return (byte) 1;
        }
        if (position == Position.LB || position == Position.RB || position == Position.DM) {
            return (byte) 2;
        }
        return (position == Position.LWB || position == Position.RWB || position == Position.CM || position == Position.LM || position == Position.RM) ? (byte) 3 : (byte) 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float[] getPossibilities(Match match, Team homeTeam, Team awayTeam, Tactics homeTactics, Tactics awayTactics, boolean print, boolean home, int param1, int param2, boolean ending, List<TeamAnalysis> teamAnalyses) {
        byte b;
        double d;
        double d2;
        double d3;
        int i;
        double d4;
        float matchSkill = getMatchSkill(homeTeam, homeTactics);
        float matchSkill2 = getMatchSkill(awayTeam, awayTactics);
        Iterator<Player> it = homeTeam.getStartingLineup().iterator();
        while (it.hasNext()) {
            if (it.next().isUnavailable()) {
                matchSkill -= 30.0f;
                matchSkill2 += 30.0f;
            }
        }
        Iterator<Player> it2 = awayTeam.getStartingLineup().iterator();
        while (it2.hasNext()) {
            if (it2.next().isUnavailable()) {
                matchSkill2 -= 30.0f;
                matchSkill += 30.0f;
            }
        }
        if (home) {
            matchSkill = ((param2 * 0.006f) + 0.97f) * ((param1 * 0.006f) + 0.97f) * matchSkill;
        } else {
            matchSkill2 = ((param2 * 0.006f) + 0.97f) * ((param1 * 0.006f) + 0.97f) * matchSkill2;
        }
        if (matchSkill < 1.0f) {
            matchSkill = 1.0f;
        }
        if (matchSkill2 < 1.0f) {
            matchSkill2 = 1.0f;
        }
        if (match.getVenue().getCountry() == homeTeam.getCountry()) {
            double d5 = matchSkill;
            Double.isNaN(d5);
            matchSkill = (float) (d5 * 1.035d);
            double d6 = matchSkill2;
            Double.isNaN(d6);
            matchSkill2 = (float) (d6 * 0.965d);
        } else if (match.getVenue().getCountry() == awayTeam.getCountry()) {
            double d7 = matchSkill2;
            Double.isNaN(d7);
            matchSkill2 = (float) (d7 * 1.035d);
            double d8 = matchSkill;
            Double.isNaN(d8);
            matchSkill = (float) (d8 * 0.965d);
        }
        Iterator<Player> it3 = homeTeam.getStartingLineup().iterator();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            b = 90;
            if (!it3.hasNext()) {
                break;
            }
            Player next = it3.next();
            if (next.getMorale(homeTeam.getTraining().getMental()) > 90) {
                i2++;
            }
            if (next.getMorale(homeTeam.getTraining().getMental()) > 75) {
                i3++;
            }
            if (next.getMorale(homeTeam.getTraining().getMental()) < 25) {
                i5++;
            }
            if (next.getMorale(homeTeam.getTraining().getMental()) < 10) {
                i4++;
            }
        }
        if (i2 == 11) {
            double d9 = matchSkill;
            Double.isNaN(d9);
            d3 = d9 * 1.05d;
        } else {
            if (i3 == 11 && i2 > 6) {
                d = matchSkill;
                d2 = 1.025d;
                Double.isNaN(d);
            } else if (i4 == 11) {
                double d10 = matchSkill;
                Double.isNaN(d10);
                d3 = d10 * 0.95d;
            } else {
                if (i5 == 11 && i4 > 6) {
                    d = matchSkill;
                    d2 = 0.975d;
                    Double.isNaN(d);
                }
                i = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                for (Player player : awayTeam.getStartingLineup()) {
                    if (player.getMorale(awayTeam.getTraining().getMental()) > b) {
                        i++;
                    }
                    if (player.getMorale(awayTeam.getTraining().getMental()) > 50) {
                        i6++;
                    }
                    if (player.getMorale(awayTeam.getTraining().getMental()) < 50) {
                        i8++;
                    }
                    if (player.getMorale(awayTeam.getTraining().getMental()) < 10) {
                        i7++;
                    }
                    b = 90;
                }
                if (i != 11) {
                    double d11 = matchSkill2;
                    Double.isNaN(d11);
                    d4 = d11 * 1.05d;
                } else if (i6 == 11 && i > 7) {
                    double d12 = matchSkill2;
                    Double.isNaN(d12);
                    d4 = d12 * 1.025d;
                } else if (i7 == 11) {
                    double d13 = matchSkill2;
                    Double.isNaN(d13);
                    d4 = d13 * 0.95d;
                } else {
                    if (i8 == 11 && i7 > 7) {
                        double d14 = matchSkill2;
                        Double.isNaN(d14);
                        matchSkill2 = (float) (d14 * 0.975d);
                    }
                    float f = matchSkill;
                    float f2 = matchSkill2;
                    for (TeamAnalysis teamAnalysis : teamAnalyses) {
                        if (teamAnalysis.getDaysLeftToResults() == 0 && teamAnalysis.getAnalyzedTeam().getCountry().getCode().equals(awayTeam.getCountry().getCode())) {
                            for (AnalysisResult analysisResult : teamAnalysis.getAnalysisResults()) {
                                if (analysisResult.getTimeWasting() == homeTactics.getTimeWasting()) {
                                    double d15 = f;
                                    double d16 = analysisResult.isRecommended() ? 1.008d : 0.992d;
                                    Double.isNaN(d15);
                                    f = (float) (d15 * d16);
                                }
                                if (analysisResult.getPressing() == homeTactics.getPressing()) {
                                    double d17 = f;
                                    double d18 = analysisResult.isRecommended() ? 1.02d : 0.98d;
                                    Double.isNaN(d17);
                                    f = (float) (d17 * d18);
                                }
                                if (analysisResult.getOffsideTraps() == homeTactics.getOffsideTraps()) {
                                    double d19 = f;
                                    double d20 = analysisResult.isRecommended() ? 1.008d : 0.992d;
                                    Double.isNaN(d19);
                                    f = (float) (d19 * d20);
                                }
                                if (analysisResult.getGameplay() == homeTactics.getGameplay()) {
                                    double d21 = f;
                                    double d22 = analysisResult.isRecommended() ? 1.02d : 0.98d;
                                    Double.isNaN(d21);
                                    f = (float) (d21 * d22);
                                }
                                if (analysisResult.getFormation().getName().equals(homeTactics.getFormation().getName())) {
                                    double d23 = f;
                                    double d24 = analysisResult.isRecommended() ? 1.05d : 0.95d;
                                    Double.isNaN(d23);
                                    f = (float) (d23 * d24);
                                }
                            }
                        } else if (teamAnalysis.getDaysLeftToResults() == 0 && teamAnalysis.getAnalyzedTeam().getCountry().getCode().equals(homeTeam.getCountry().getCode())) {
                            for (AnalysisResult analysisResult2 : teamAnalysis.getAnalysisResults()) {
                                if (analysisResult2.getTimeWasting() == awayTactics.getTimeWasting()) {
                                    double d25 = f2;
                                    double d26 = analysisResult2.isRecommended() ? 1.008d : 0.992d;
                                    Double.isNaN(d25);
                                    f2 = (float) (d25 * d26);
                                }
                                if (analysisResult2.getPressing() == awayTactics.getPressing()) {
                                    double d27 = f2;
                                    double d28 = analysisResult2.isRecommended() ? 1.02d : 0.98d;
                                    Double.isNaN(d27);
                                    f2 = (float) (d27 * d28);
                                }
                                if (analysisResult2.getOffsideTraps() == awayTactics.getOffsideTraps()) {
                                    double d29 = f2;
                                    double d30 = analysisResult2.isRecommended() ? 1.008d : 0.992d;
                                    Double.isNaN(d29);
                                    f2 = (float) (d29 * d30);
                                }
                                if (analysisResult2.getGameplay() == awayTactics.getGameplay()) {
                                    double d31 = f2;
                                    double d32 = analysisResult2.isRecommended() ? 1.02d : 0.98d;
                                    Double.isNaN(d31);
                                    f2 = (float) (d31 * d32);
                                }
                                if (analysisResult2.getFormation().getName().equals(awayTactics.getFormation().getName())) {
                                    double d33 = f2;
                                    double d34 = analysisResult2.isRecommended() ? 1.05d : 0.95d;
                                    Double.isNaN(d33);
                                    f2 = (float) (d33 * d34);
                                }
                            }
                        }
                    }
                    boolean z = match.getHomeResult() > match.getAwayResult();
                    boolean z2 = match.getAwayResult() > match.getHomeResult();
                    float[] fArr = new float[16];
                    boolean z3 = z2;
                    boolean z4 = z;
                    fArr[0] = Math.min(0.08f, Math.max(1.0E-4f, getPossibilityForAction(z, z2, f, f2, homeTactics, awayTactics, homeTeam.getTraining().getBallPossession())));
                    fArr[1] = Math.min(0.08f, Math.max(1.0E-4f, getPossibilityForAction(z3, z4, f2, f, awayTactics, homeTactics, awayTeam.getTraining().getBallPossession())));
                    fArr[2] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForYellowCard(z4, f, f2, homeTeam.getStartingLineup(), homeTactics)));
                    fArr[3] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForYellowCard(z3, f2, f, awayTeam.getStartingLineup(), awayTactics)));
                    fArr[4] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForRedCard(f, f2, homeTeam.getStartingLineup(), homeTactics)));
                    fArr[5] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForRedCard(f2, f, awayTeam.getStartingLineup(), awayTactics)));
                    fArr[6] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForPenalty(f, f2, homeTeam.getStartingLineup(), awayTeam.getStartingLineup(), homeTactics, awayTactics)));
                    fArr[7] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForPenalty(f2, f, awayTeam.getStartingLineup(), homeTeam.getStartingLineup(), awayTactics, homeTactics)));
                    fArr[8] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForCloseFreeKick(f, f2, homeTeam.getStartingLineup(), awayTeam.getStartingLineup(), homeTactics, awayTactics, ending)));
                    fArr[9] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForCloseFreeKick(f2, f, awayTeam.getStartingLineup(), homeTeam.getStartingLineup(), awayTactics, homeTactics, ending)));
                    fArr[10] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForFarFreeKick(f, f2, homeTeam.getStartingLineup(), awayTeam.getStartingLineup(), homeTactics, awayTactics, ending)));
                    fArr[11] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForFarFreeKick(f2, f, awayTeam.getStartingLineup(), homeTeam.getStartingLineup(), awayTactics, homeTactics, ending)));
                    fArr[12] = Math.min(0.08f, Math.max(1.0E-4f, getPossibilityForCornerKick(fArr[0], homeTeam.getStartingLineup(), homeTactics, ending)));
                    fArr[13] = Math.min(0.08f, Math.max(1.0E-4f, getPossibilityForCornerKick(fArr[1], awayTeam.getStartingLineup(), awayTactics, ending)));
                    fArr[14] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForInjury(awayTeam.getStartingLineup(), awayTactics)));
                    fArr[15] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForInjury(homeTeam.getStartingLineup(), homeTactics)));
                    return fArr;
                }
                matchSkill2 = (float) d4;
                float f3 = matchSkill;
                float f22 = matchSkill2;
                while (r0.hasNext()) {
                }
                if (match.getHomeResult() > match.getAwayResult()) {
                }
                if (match.getAwayResult() > match.getHomeResult()) {
                }
                float[] fArr2 = new float[16];
                boolean z32 = z2;
                boolean z42 = z;
                fArr2[0] = Math.min(0.08f, Math.max(1.0E-4f, getPossibilityForAction(z, z2, f3, f22, homeTactics, awayTactics, homeTeam.getTraining().getBallPossession())));
                fArr2[1] = Math.min(0.08f, Math.max(1.0E-4f, getPossibilityForAction(z32, z42, f22, f3, awayTactics, homeTactics, awayTeam.getTraining().getBallPossession())));
                fArr2[2] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForYellowCard(z42, f3, f22, homeTeam.getStartingLineup(), homeTactics)));
                fArr2[3] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForYellowCard(z32, f22, f3, awayTeam.getStartingLineup(), awayTactics)));
                fArr2[4] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForRedCard(f3, f22, homeTeam.getStartingLineup(), homeTactics)));
                fArr2[5] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForRedCard(f22, f3, awayTeam.getStartingLineup(), awayTactics)));
                fArr2[6] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForPenalty(f3, f22, homeTeam.getStartingLineup(), awayTeam.getStartingLineup(), homeTactics, awayTactics)));
                fArr2[7] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForPenalty(f22, f3, awayTeam.getStartingLineup(), homeTeam.getStartingLineup(), awayTactics, homeTactics)));
                fArr2[8] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForCloseFreeKick(f3, f22, homeTeam.getStartingLineup(), awayTeam.getStartingLineup(), homeTactics, awayTactics, ending)));
                fArr2[9] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForCloseFreeKick(f22, f3, awayTeam.getStartingLineup(), homeTeam.getStartingLineup(), awayTactics, homeTactics, ending)));
                fArr2[10] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForFarFreeKick(f3, f22, homeTeam.getStartingLineup(), awayTeam.getStartingLineup(), homeTactics, awayTactics, ending)));
                fArr2[11] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForFarFreeKick(f22, f3, awayTeam.getStartingLineup(), homeTeam.getStartingLineup(), awayTactics, homeTactics, ending)));
                fArr2[12] = Math.min(0.08f, Math.max(1.0E-4f, getPossibilityForCornerKick(fArr2[0], homeTeam.getStartingLineup(), homeTactics, ending)));
                fArr2[13] = Math.min(0.08f, Math.max(1.0E-4f, getPossibilityForCornerKick(fArr2[1], awayTeam.getStartingLineup(), awayTactics, ending)));
                fArr2[14] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForInjury(awayTeam.getStartingLineup(), awayTactics)));
                fArr2[15] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForInjury(homeTeam.getStartingLineup(), homeTactics)));
                return fArr2;
            }
            d3 = d * d2;
        }
        matchSkill = (float) d3;
        i = 0;
        int i62 = 0;
        int i72 = 0;
        int i82 = 0;
        while (r0.hasNext()) {
        }
        if (i != 11) {
        }
        matchSkill2 = (float) d4;
        float f32 = matchSkill;
        float f222 = matchSkill2;
        while (r0.hasNext()) {
        }
        if (match.getHomeResult() > match.getAwayResult()) {
        }
        if (match.getAwayResult() > match.getHomeResult()) {
        }
        float[] fArr22 = new float[16];
        boolean z322 = z2;
        boolean z422 = z;
        fArr22[0] = Math.min(0.08f, Math.max(1.0E-4f, getPossibilityForAction(z, z2, f32, f222, homeTactics, awayTactics, homeTeam.getTraining().getBallPossession())));
        fArr22[1] = Math.min(0.08f, Math.max(1.0E-4f, getPossibilityForAction(z322, z422, f222, f32, awayTactics, homeTactics, awayTeam.getTraining().getBallPossession())));
        fArr22[2] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForYellowCard(z422, f32, f222, homeTeam.getStartingLineup(), homeTactics)));
        fArr22[3] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForYellowCard(z322, f222, f32, awayTeam.getStartingLineup(), awayTactics)));
        fArr22[4] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForRedCard(f32, f222, homeTeam.getStartingLineup(), homeTactics)));
        fArr22[5] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForRedCard(f222, f32, awayTeam.getStartingLineup(), awayTactics)));
        fArr22[6] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForPenalty(f32, f222, homeTeam.getStartingLineup(), awayTeam.getStartingLineup(), homeTactics, awayTactics)));
        fArr22[7] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForPenalty(f222, f32, awayTeam.getStartingLineup(), homeTeam.getStartingLineup(), awayTactics, homeTactics)));
        fArr22[8] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForCloseFreeKick(f32, f222, homeTeam.getStartingLineup(), awayTeam.getStartingLineup(), homeTactics, awayTactics, ending)));
        fArr22[9] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForCloseFreeKick(f222, f32, awayTeam.getStartingLineup(), homeTeam.getStartingLineup(), awayTactics, homeTactics, ending)));
        fArr22[10] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForFarFreeKick(f32, f222, homeTeam.getStartingLineup(), awayTeam.getStartingLineup(), homeTactics, awayTactics, ending)));
        fArr22[11] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForFarFreeKick(f222, f32, awayTeam.getStartingLineup(), homeTeam.getStartingLineup(), awayTactics, homeTactics, ending)));
        fArr22[12] = Math.min(0.08f, Math.max(1.0E-4f, getPossibilityForCornerKick(fArr22[0], homeTeam.getStartingLineup(), homeTactics, ending)));
        fArr22[13] = Math.min(0.08f, Math.max(1.0E-4f, getPossibilityForCornerKick(fArr22[1], awayTeam.getStartingLineup(), awayTactics, ending)));
        fArr22[14] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForInjury(awayTeam.getStartingLineup(), awayTactics)));
        fArr22[15] = Math.min(90.0f, Math.max(1.0E-4f, getPossibilityForInjury(homeTeam.getStartingLineup(), homeTactics)));
        return fArr22;
    }

    static float calculateAggression(List<Player> lineup, Tactics tactics) {
        double d;
        float f = 1.0f;
        for (int i = 0; i < lineup.size(); i++) {
            if (!lineup.get(i).isUnavailable() && !lineup.get(i).isInjured()) {
                if (tactics.getIndividualOrders()[i].getTackling() == Tackling.AGGRESIVE) {
                    double d2 = f;
                    Double.isNaN(d2);
                    d = d2 + 0.15d;
                } else if (tactics.getIndividualOrders()[i].getTackling() == Tackling.LIGHT) {
                    double d3 = f;
                    Double.isNaN(d3);
                    d = d3 - 0.08d;
                }
                f = (float) d;
            }
        }
        return f;
    }

    public static float getPossibilityForInjury(List<Player> lineup, Tactics tactics) {
        return 7.5E-4f * calculateAggression(lineup, tactics);
    }

    public static float getPossibilityForCornerKick(float possibilityForAction, List<Player> lineup, Tactics tactics, boolean ending) {
        float f = 1.0f;
        for (int i = 0; i < lineup.size(); i++) {
            if (!lineup.get(i).isUnavailable() && !lineup.get(i).isInjured() && (tactics.getFormation().getPositions()[i] == Position.LB || tactics.getFormation().getPositions()[i] == Position.LWB || tactics.getFormation().getPositions()[i] == Position.LM || tactics.getFormation().getPositions()[i] == Position.LW || tactics.getFormation().getPositions()[i] == Position.RB || tactics.getFormation().getPositions()[i] == Position.RWB || tactics.getFormation().getPositions()[i] == Position.RM || tactics.getFormation().getPositions()[i] == Position.RW)) {
                if (tactics.getIndividualOrders()[i].getDribbling() == Dribbling.OFTEN) {
                    double d = f;
                    Double.isNaN(d);
                    f = (float) (d + 0.1d);
                }
                if (tactics.getIndividualOrders()[i].getDribbling() == Dribbling.NEVER) {
                    double d2 = f;
                    Double.isNaN(d2);
                    f = (float) (d2 - 0.05d);
                }
            }
        }
        float f2 = ending ? 3.0f : 1.0f;
        double d3 = possibilityForAction;
        Double.isNaN(d3);
        double d4 = f2;
        Double.isNaN(d4);
        double d5 = d3 * 0.45d * d4;
        double d6 = f;
        Double.isNaN(d6);
        return (float) (d5 * d6);
    }

    public static float getPossibilityForFarFreeKick(float skill1, float skill2, List<Player> lineup1, List<Player> lineup2, Tactics tactics1, Tactics tactics2, boolean ending) {
        float f = 1.0f;
        for (int i = 0; i < lineup1.size(); i++) {
            if (!lineup1.get(i).isUnavailable() && !lineup1.get(i).isInjured() && (tactics1.getFormation().getPositions()[i] == Position.CM || tactics1.getFormation().getPositions()[i] == Position.DM || tactics1.getFormation().getPositions()[i] == Position.LM || tactics1.getFormation().getPositions()[i] == Position.RM || tactics1.getFormation().getPositions()[i] == Position.LWB || tactics1.getFormation().getPositions()[i] == Position.RWB)) {
                if (tactics1.getIndividualOrders()[i].getDiving() == Diving.OFTEN) {
                    double d = f;
                    Double.isNaN(d);
                    f = (float) (d + 0.2d);
                }
                if (tactics1.getIndividualOrders()[i].getDiving() == Diving.NEVER) {
                    double d2 = f;
                    Double.isNaN(d2);
                    f = (float) (d2 - 0.05d);
                }
            }
        }
        float f2 = 1.0f;
        for (int i2 = 0; i2 < lineup2.size(); i2++) {
            if (!lineup2.get(i2).isUnavailable() && !lineup2.get(i2).isInjured() && (tactics2.getFormation().getPositions()[i2] == Position.CM || tactics2.getFormation().getPositions()[i2] == Position.DM || tactics2.getFormation().getPositions()[i2] == Position.LM || tactics2.getFormation().getPositions()[i2] == Position.RM || tactics2.getFormation().getPositions()[i2] == Position.LWB || tactics2.getFormation().getPositions()[i2] == Position.RWB)) {
                if (tactics2.getIndividualOrders()[i2].getTackling() == Tackling.AGGRESIVE) {
                    double d3 = f2;
                    Double.isNaN(d3);
                    f2 = (float) (d3 + 0.15d);
                }
                if (tactics2.getIndividualOrders()[i2].getTackling() == Tackling.LIGHT) {
                    double d4 = f2;
                    Double.isNaN(d4);
                    f2 = (float) (d4 - 0.05d);
                }
            }
        }
        float max = Math.max(6.0f, skill1 + skill2);
        float f3 = ending ? 3.0f : 1.0f;
        double d5 = skill1 / max;
        Double.isNaN(d5);
        double d6 = f2;
        Double.isNaN(d6);
        double d7 = f;
        Double.isNaN(d7);
        double d8 = f3;
        Double.isNaN(d8);
        return (float) (d5 * 0.003d * 5.0d * d6 * d7 * d8);
    }

    public static float getPossibilityForCloseFreeKick(float skill1, float skill2, List<Player> lineup1, List<Player> lineup2, Tactics tactics1, Tactics tactics2, boolean ending) {
        float f = 1.0f;
        for (int i = 0; i < lineup1.size(); i++) {
            if (!lineup1.get(i).isUnavailable() && !lineup1.get(i).isInjured() && (tactics1.getFormation().getPositions()[i] == Position.AM || tactics1.getFormation().getPositions()[i] == Position.LW || tactics1.getFormation().getPositions()[i] == Position.RW || tactics1.getFormation().getPositions()[i] == Position.CF)) {
                if (tactics1.getIndividualOrders()[i].getDiving() == Diving.OFTEN) {
                    double d = f;
                    Double.isNaN(d);
                    f = (float) (d + 0.2d);
                }
                if (tactics1.getIndividualOrders()[i].getDiving() == Diving.NEVER) {
                    double d2 = f;
                    Double.isNaN(d2);
                    f = (float) (d2 - 0.05d);
                }
            }
        }
        float f2 = 1.0f;
        for (int i2 = 0; i2 < lineup2.size(); i2++) {
            if (!lineup2.get(i2).isUnavailable() && !lineup2.get(i2).isInjured() && (tactics2.getFormation().getPositions()[i2] == Position.SW || tactics2.getFormation().getPositions()[i2] == Position.CB || tactics2.getFormation().getPositions()[i2] == Position.LB || tactics2.getFormation().getPositions()[i2] == Position.RB)) {
                if (tactics2.getIndividualOrders()[i2].getTackling() == Tackling.AGGRESIVE) {
                    double d3 = f2;
                    Double.isNaN(d3);
                    f2 = (float) (d3 + 0.15d);
                }
                if (tactics2.getIndividualOrders()[i2].getTackling() == Tackling.LIGHT) {
                    double d4 = f2;
                    Double.isNaN(d4);
                    f2 = (float) (d4 - 0.05d);
                }
            }
        }
        float max = Math.max(6.0f, skill1 + skill2);
        float f3 = ending ? 3.0f : 1.0f;
        double d5 = skill1 / max;
        Double.isNaN(d5);
        double d6 = f2;
        Double.isNaN(d6);
        double d7 = f;
        Double.isNaN(d7);
        double d8 = f3;
        Double.isNaN(d8);
        return (float) (d5 * 0.003d * 3.5d * d6 * d7 * d8);
    }

    public static float getPossibilityForPenalty(float skill1, float skill2, List<Player> lineup1, List<Player> lineup2, Tactics tactics1, Tactics tactics2) {
        float f = 1.0f;
        float f2 = 1.0f;
        for (int i = 0; i < lineup1.size(); i++) {
            if (!lineup1.get(i).isUnavailable() && !lineup1.get(i).isInjured() && (tactics1.getFormation().getPositions()[i] == Position.AM || tactics1.getFormation().getPositions()[i] == Position.LW || tactics1.getFormation().getPositions()[i] == Position.RW || tactics1.getFormation().getPositions()[i] == Position.CF)) {
                if (tactics1.getIndividualOrders()[i].getDiving() == Diving.OFTEN) {
                    double d = f2;
                    Double.isNaN(d);
                    f2 = (float) (d + 0.15d);
                }
                if (tactics1.getIndividualOrders()[i].getDiving() == Diving.NEVER) {
                    double d2 = f2;
                    Double.isNaN(d2);
                    f2 = (float) (d2 - 0.05d);
                }
            }
        }
        for (int i2 = 0; i2 < lineup2.size(); i2++) {
            if (!lineup2.get(i2).isUnavailable() && !lineup2.get(i2).isInjured() && (tactics2.getFormation().getPositions()[i2] == Position.SW || tactics2.getFormation().getPositions()[i2] == Position.CB || tactics2.getFormation().getPositions()[i2] == Position.LB || tactics2.getFormation().getPositions()[i2] == Position.RB || tactics2.getFormation().getPositions()[i2] == Position.GK)) {
                if (tactics2.getIndividualOrders()[i2].getTackling() == Tackling.AGGRESIVE) {
                    double d3 = f;
                    Double.isNaN(d3);
                    f = (float) (d3 + 0.15d);
                }
                if (tactics2.getIndividualOrders()[i2].getTackling() == Tackling.LIGHT) {
                    double d4 = f;
                    Double.isNaN(d4);
                    f = (float) (d4 - 0.05d);
                }
            }
        }
        double max = skill1 / Math.max(6.0f, skill2 + skill1);
        Double.isNaN(max);
        double d5 = f;
        Double.isNaN(d5);
        double d6 = max * 0.003d * d5;
        double d7 = f2;
        Double.isNaN(d7);
        return (float) (d6 * d7);
    }

    public static float getPossibilityForRedCard(float skill1, float skill2, List<Player> lineup, Tactics tactics) {
        float f = 1.0f;
        float f2 = 1.0f;
        for (int i = 0; i < lineup.size(); i++) {
            if (!lineup.get(i).isUnavailable() && !lineup.get(i).isInjured()) {
                if (tactics.getIndividualOrders()[i].getDiving() == Diving.OFTEN) {
                    double d = f2;
                    Double.isNaN(d);
                    f2 = (float) (d + 0.15d);
                }
                if (tactics.getIndividualOrders()[i].getDiving() == Diving.NEVER) {
                    double d2 = f2;
                    Double.isNaN(d2);
                    f2 = (float) (d2 - 0.05d);
                }
            }
        }
        for (int i2 = 0; i2 < lineup.size(); i2++) {
            if (!lineup.get(i2).isUnavailable() && !lineup.get(i2).isInjured()) {
                if (tactics.getIndividualOrders()[i2].getTackling() == Tackling.AGGRESIVE) {
                    double d3 = f;
                    Double.isNaN(d3);
                    f = (float) (d3 + 0.15d);
                }
                if (tactics.getIndividualOrders()[i2].getTackling() == Tackling.LIGHT) {
                    double d4 = f;
                    Double.isNaN(d4);
                    f = (float) (d4 - 0.05d);
                }
            }
        }
        double max = skill2 / Math.max(6.0f, skill1 + skill2);
        Double.isNaN(max);
        double d5 = f;
        Double.isNaN(d5);
        double d6 = max * 0.003d * d5;
        double d7 = f2;
        Double.isNaN(d7);
        return (float) (d6 * d7);
    }

    public static float getPossibilityForYellowCard(boolean leading, float skill1, float skill2, List<Player> lineup, Tactics tactics) {
        if (tactics.getIndividualOrders()[0] == null) {
            tactics.setPressing(Pressing.NORMAL);
            tactics.setTimeWasting(TimeWasting.NEVER);
            tactics.setOffsideTraps(OffsideTraps.NEVER);
            tactics.setIndividualOrders(new IndividualOrders[]{new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.LONG_PASSES, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER), new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER), new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.YES, Diving.NEVER), new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER), new IndividualOrders(Shots.NEVER, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER), new IndividualOrders(Shots.OFTEN, Dribbling.SOMETIMES, Tackling.NORMAL, Passes.MIXED, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.STAY_AWAY, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER), new IndividualOrders(Shots.SOMETIMES, Dribbling.NEVER, Tackling.NORMAL, Passes.MIXED, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.PENALTY_AREA, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER), new IndividualOrders(Shots.OFTEN, Dribbling.SOMETIMES, Tackling.NORMAL, Passes.MIXED, CornerKicks.STAY_AWAY, FarFreeKicks.STAY_AWAY, CloseFreeKicks.PENALTY_AREA, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER), new IndividualOrders(Shots.SOMETIMES, Dribbling.OFTEN, Tackling.NORMAL, Passes.MIXED, CornerKicks.EXECUTE, FarFreeKicks.EXECUTE, CloseFreeKicks.EXECUTE, PenaltyKicks.EXECUTE, Captain.NO, Diving.NEVER), new IndividualOrders(Shots.OFTEN, Dribbling.SOMETIMES, Tackling.NORMAL, Passes.SHORT_PASSES, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.PENALTY_AREA, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER), new IndividualOrders(Shots.OFTEN, Dribbling.OFTEN, Tackling.NORMAL, Passes.SHORT_PASSES, CornerKicks.PENALTY_AREA, FarFreeKicks.PENALTY_AREA, CloseFreeKicks.PENALTY_AREA, PenaltyKicks.STAY_AWAY, Captain.NO, Diving.NEVER)});
        }
        float f = 1.0f;
        float f2 = 1.0f;
        for (int i = 0; i < lineup.size(); i++) {
            if (!lineup.get(i).isUnavailable() && !lineup.get(i).isInjured()) {
                if (tactics.getIndividualOrders()[i].getDiving() == Diving.OFTEN) {
                    double d = f2;
                    Double.isNaN(d);
                    f2 = (float) (d + 0.15d);
                }
                if (tactics.getIndividualOrders()[i].getDiving() == Diving.NEVER) {
                    double d2 = f2;
                    Double.isNaN(d2);
                    f2 = (float) (d2 - 0.05d);
                }
            }
        }
        float f3 = 1.0f;
        for (int i2 = 0; i2 < lineup.size(); i2++) {
            if (!lineup.get(i2).isUnavailable() && !lineup.get(i2).isInjured()) {
                if (tactics.getIndividualOrders()[i2].getTackling() == Tackling.AGGRESIVE) {
                    double d3 = f3;
                    Double.isNaN(d3);
                    f3 = (float) (d3 + 0.15d);
                }
                if (tactics.getIndividualOrders()[i2].getTackling() == Tackling.LIGHT) {
                    double d4 = f3;
                    Double.isNaN(d4);
                    f3 = (float) (d4 - 0.05d);
                }
            }
        }
        for (int i3 = 0; i3 < lineup.size(); i3++) {
            if (!lineup.get(i3).isUnavailable() && !lineup.get(i3).isInjured()) {
                if (tactics.getTimeWasting() == TimeWasting.ALWAYS) {
                    double d5 = f;
                    Double.isNaN(d5);
                    f = (float) (d5 + 0.05d);
                }
                if (tactics.getTimeWasting() == TimeWasting.WHILE_LEADING && leading) {
                    double d6 = f;
                    Double.isNaN(d6);
                    f = (float) (d6 + 0.05d);
                }
            }
        }
        double max = skill2 / Math.max(6.0f, skill1 + skill2);
        Double.isNaN(max);
        double d7 = f3;
        Double.isNaN(d7);
        double d8 = max * 0.04d * d7;
        double d9 = f2;
        Double.isNaN(d9);
        double d10 = f;
        Double.isNaN(d10);
        return (float) (d8 * d9 * d10);
    }

    public static float getPossibilityForAction(boolean leading1, boolean leading2, float skill1, float skill2, Tactics tactics1, Tactics tactics2, int possessionTraining) {
        float f;
        if ((tactics1.getTimeWasting() == TimeWasting.ALWAYS || (tactics1.getTimeWasting() == TimeWasting.WHILE_LEADING && leading1)) && (tactics2.getTimeWasting() == TimeWasting.ALWAYS || (tactics2.getTimeWasting() == TimeWasting.WHILE_LEADING && leading2))) {
            f = 0.5f;
        } else {
            f = (tactics1.getTimeWasting() == TimeWasting.ALWAYS || (tactics1.getTimeWasting() == TimeWasting.WHILE_LEADING && leading1) || tactics2.getTimeWasting() == TimeWasting.ALWAYS || (tactics2.getTimeWasting() == TimeWasting.WHILE_LEADING && leading2)) ? 0.75f : 1.0f;
        }
        float f2 = tactics1.getGameplay() == Gameplay.ULTRA_OFFENSIVE ? 1.3f : 1.0f;
        if (tactics1.getGameplay() == Gameplay.OFFENSIVE) {
            f2 = 1.15f;
        }
        if (tactics1.getGameplay() == Gameplay.DEFENSIVE) {
            f2 = 0.75f;
        }
        if (tactics1.getGameplay() == Gameplay.ULTRA_DEFENSIVE) {
            f2 = 0.5f;
        }
        float f3 = tactics2.getGameplay() != Gameplay.ULTRA_DEFENSIVE ? tactics2.getGameplay() != Gameplay.DEFENSIVE ? tactics2.getGameplay() != Gameplay.OFFENSIVE ? tactics2.getGameplay() == Gameplay.ULTRA_OFFENSIVE ? 1.3f : 1.0f : 1.15f : 0.75f : 0.5f;
        float f4 = skill1 - skill2;
        float max = Math.max(6.0f, skill2 + skill1);
        double d = f * f2 * f3;
        double d2 = possessionTraining;
        Double.isNaN(d2);
        Double.isNaN(d);
        float f5 = (float) (d * ((d2 * 0.05d) + 0.75d));
        if (f4 < 0.0f) {
            if (f4 > -25.0f) {
                f4 /= 2.0f;
            }
            skill1 += f4;
        }
        return (skill1 / max) * 0.125f * f5;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ec A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getPossibilityForPenaltyGoal(Player taker, Player goalkeeper) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        int i;
        int i2 = 90;
        if ((taker.getShooting() + taker.getTechnique()) / 2 > 90) {
            double d7 = 90;
            Double.isNaN(d7);
            d3 = d7 * 1.2d;
        } else {
            if ((taker.getShooting() + taker.getTechnique()) / 2 > 75) {
                d = 90;
                d2 = 1.12d;
                Double.isNaN(d);
            } else if ((taker.getShooting() + taker.getTechnique()) / 2 > 60) {
                d = 90;
                d2 = 1.07d;
                Double.isNaN(d);
            } else {
                if ((taker.getShooting() + taker.getTechnique()) / 2 <= 40) {
                    if ((taker.getShooting() + taker.getTechnique()) / 2 > 25) {
                        d = 90;
                        d2 = 0.93d;
                        Double.isNaN(d);
                    } else if ((taker.getShooting() + taker.getTechnique()) / 2 > 10) {
                        d = 90;
                        d2 = 0.82d;
                        Double.isNaN(d);
                    } else {
                        d = 90;
                        d2 = 0.75d;
                        Double.isNaN(d);
                    }
                }
                if (goalkeeper.getGoalkeeping() <= 80) {
                    d4 = i2;
                    d5 = 0.85d;
                    Double.isNaN(d4);
                } else if (goalkeeper.getGoalkeeping() > 60) {
                    d4 = i2;
                    d5 = 0.95d;
                    Double.isNaN(d4);
                } else if (goalkeeper.getGoalkeeping() > 40) {
                    d4 = i2;
                    d5 = 1.1d;
                    Double.isNaN(d4);
                } else {
                    if (goalkeeper.getGoalkeeping() > 20) {
                        double d8 = i2;
                        Double.isNaN(d8);
                        d6 = d8 * 1.2d;
                        i = (int) d6;
                        if (i > 95) {
                            return 95;
                        }
                        return i;
                    }
                    d4 = i2;
                    d5 = 1.3d;
                    Double.isNaN(d4);
                }
                d6 = d4 * d5;
                i = (int) d6;
                if (i > 95) {
                }
            }
            d3 = d * d2;
        }
        i2 = (int) d3;
        if (goalkeeper.getGoalkeeping() <= 80) {
        }
        d6 = d4 * d5;
        i = (int) d6;
        if (i > 95) {
        }
    }
}
