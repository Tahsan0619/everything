package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import pl.mkrstudio.truefootballnm.enums.Gameplay;
import pl.mkrstudio.truefootballnm.enums.OffsideTraps;
import pl.mkrstudio.truefootballnm.enums.Pressing;
import pl.mkrstudio.truefootballnm.enums.TimeWasting;

/* loaded from: classes.dex */
public class TeamAnalysis implements Serializable {
    private static final long serialVersionUID = -4287283263615732193L;
    private Team analyzedTeam;
    private String dateStarted;
    private List<AnalysisResult> analysisResults = new ArrayList();
    private int daysLeftToResults = 30;
    private int daysLeftToExpire = 90;
    private boolean finished = false;

    public TeamAnalysis(Team analyzedTeam, String dateStarted) {
        this.analyzedTeam = analyzedTeam;
        this.dateStarted = dateStarted;
    }

    public void generateResults() {
        Random random = new Random();
        this.analyzedTeam.setTactics(new Tactics(Formation.OFFENSIVE_442));
        this.analyzedTeam.getTactics().setFormation(Formation.getAllFormations().get(random.nextInt(Formation.getAllFormations().size())));
        if (this.analyzedTeam.getCountry().getSkill() >= 8.5d) {
            this.analyzedTeam.getTactics().setGameplay(Gameplay.values()[random.nextInt(2) + 3]);
        } else if (this.analyzedTeam.getCountry().getSkill() >= 7.5d) {
            this.analyzedTeam.getTactics().setGameplay(Gameplay.values()[random.nextInt(3) + 2]);
        } else if (this.analyzedTeam.getCountry().getSkill() >= 6.5d) {
            this.analyzedTeam.getTactics().setGameplay(Gameplay.values()[random.nextInt(4) + 1]);
        } else if (this.analyzedTeam.getCountry().getSkill() <= 2.5d) {
            this.analyzedTeam.getTactics().setGameplay(Gameplay.values()[random.nextInt(2) + 0]);
        } else {
            this.analyzedTeam.getTactics().setGameplay(Gameplay.values()[random.nextInt(Gameplay.values().length)]);
        }
        AnalysisResult analysisResult = new AnalysisResult();
        analysisResult.setFormation(Formation.getAllFormations().get(random.nextInt(Formation.getAllFormations().size())));
        if (this.analyzedTeam.getTactics().getGameplay() == Gameplay.ULTRA_DEFENSIVE) {
            analysisResult.setGameplay(Gameplay.ULTRA_OFFENSIVE);
        } else {
            analysisResult.setGameplay(Gameplay.values()[random.nextInt(Gameplay.values().length)]);
        }
        analysisResult.setOffsideTraps(OffsideTraps.values()[random.nextInt(OffsideTraps.values().length)]);
        analysisResult.setPressing(Pressing.values()[random.nextInt(Pressing.values().length)]);
        analysisResult.setTimeWasting(TimeWasting.values()[random.nextInt(TimeWasting.values().length)]);
        analysisResult.setRecommended(true);
        AnalysisResult analysisResult2 = new AnalysisResult();
        while (true) {
            if (analysisResult2.getFormation() != null && !analysisResult2.getFormation().equals(analysisResult.getFormation())) {
                break;
            } else {
                analysisResult2.setFormation(Formation.getAllFormations().get(random.nextInt(Formation.getAllFormations().size())));
            }
        }
        while (true) {
            if (analysisResult2.getGameplay() != null && !analysisResult2.getGameplay().equals(analysisResult.getGameplay())) {
                break;
            } else {
                analysisResult2.setGameplay(Gameplay.values()[random.nextInt(Gameplay.values().length)]);
            }
        }
        while (true) {
            if (analysisResult2.getOffsideTraps() != null && !analysisResult2.getOffsideTraps().equals(analysisResult.getOffsideTraps())) {
                break;
            } else {
                analysisResult2.setOffsideTraps(OffsideTraps.values()[random.nextInt(OffsideTraps.values().length)]);
            }
        }
        while (true) {
            if (analysisResult2.getPressing() != null && !analysisResult2.getPressing().equals(analysisResult.getPressing())) {
                break;
            } else {
                analysisResult2.setPressing(Pressing.values()[random.nextInt(Pressing.values().length)]);
            }
        }
        while (true) {
            if (analysisResult2.getTimeWasting() == null || analysisResult2.getTimeWasting().equals(analysisResult.getTimeWasting())) {
                analysisResult2.setTimeWasting(TimeWasting.values()[random.nextInt(TimeWasting.values().length)]);
            } else {
                analysisResult2.setRecommended(false);
                this.analysisResults.add(analysisResult);
                this.analysisResults.add(analysisResult2);
                return;
            }
        }
    }

    public Team getAnalyzedTeam() {
        return this.analyzedTeam;
    }

    public void setAnalyzedTeam(Team analyzedTeam) {
        this.analyzedTeam = analyzedTeam;
    }

    public String getDateStarted() {
        return this.dateStarted;
    }

    public void setDateStarted(String dateStarted) {
        this.dateStarted = dateStarted;
    }

    public int getDaysLeftToResults() {
        return this.daysLeftToResults;
    }

    public void setDaysLeftToResults(int daysLeftToResults) {
        this.daysLeftToResults = daysLeftToResults;
    }

    public int getDaysLeftToExpire() {
        return this.daysLeftToExpire;
    }

    public void setDaysLeftToExpire(int daysLeftToExpire) {
        this.daysLeftToExpire = daysLeftToExpire;
    }

    public List<AnalysisResult> getAnalysisResults() {
        return this.analysisResults;
    }

    public void setAnalysisResults(List<AnalysisResult> analysisResults) {
        this.analysisResults = analysisResults;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }
}
