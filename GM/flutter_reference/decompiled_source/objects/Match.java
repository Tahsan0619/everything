package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Random;
import org.shaded.apache.http.HttpStatus;
import pl.mkrstudio.truefootballnm.enums.MatchEventType;
import pl.mkrstudio.truefootballnm.enums.Rule;
import pl.mkrstudio.truefootballnm.helpers.MatchHelper;
import pl.mkrstudio.truefootballnm.objects.competitions.Competition;

/* loaded from: classes.dex */
public class Match implements Serializable {
    Team awayTeam;
    boolean awayTeamWonByPenalties;
    boolean awayTeamWonInExtraTime;
    Competition competition;
    int day;
    Team homeTeam;
    boolean homeTeamWonByPenalties;
    boolean homeTeamWonInExtraTime;
    Stadium venue;
    byte week;
    int year;
    byte homeResult = -1;
    byte awayResult = -1;

    public boolean isImportant(Country chosenCountry) {
        return true;
    }

    public Match(Team homeTeam, Team awayTeam, Competition competition) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.competition = competition;
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void simulateMatch(UserData ud) {
        double d;
        int i;
        Match match;
        Random random;
        int i2;
        int i3;
        this.homeResult = (byte) 0;
        this.awayResult = (byte) 0;
        Team team = this.homeTeam;
        float matchSkill = MatchHelper.getMatchSkill(team, team.getTactics());
        Team team2 = this.awayTeam;
        float matchSkill2 = MatchHelper.getMatchSkill(team2, team2.getTactics());
        if (this.awayTeam.getCountry() == this.venue.getCountry()) {
            double d2 = matchSkill;
            Double.isNaN(d2);
            matchSkill = (float) (d2 * 0.965d);
            double d3 = matchSkill2;
            Double.isNaN(d3);
            d = d3 * 1.035d;
        } else {
            if (this.homeTeam.getCountry() == this.venue.getCountry()) {
                double d4 = matchSkill;
                Double.isNaN(d4);
                matchSkill = (float) (d4 * 1.035d);
                double d5 = matchSkill2;
                Double.isNaN(d5);
                d = d5 * 0.965d;
            }
            Random random2 = new Random();
            int[] iArr = {80, 50, 40, 30, 20, 10, 0};
            int[][] iArr2 = {new int[]{8, 22, 15, 5, 0, 0, 0, 0, 0}, new int[]{2, 11, 28, 7, 1, 1, 0, 0, 0}, new int[]{0, 6, 29, 12, 2, 1, 0, 0, 0}, new int[]{0, 4, 18, 21, 5, 2, 0, 0, 0}, new int[]{0, 2, 10, 26, 9, 3, 0, 0, 0}, new int[]{0, 0, 4, 27, 12, 7, 0, 0, 0}, new int[]{0, 0, 4, 13, 16, 13, 4, 0, 0}};
            int[] iArr3 = {59, 20, 7, 6, 2, 3, 1, 2};
            int[] iArr4 = {9, 10, 10, 9, 12, 11, 13, 11};
            int[] iArr5 = {0, 0, 1, 1, 0, 0, 0, 1};
            int[] iArr6 = {59, 20, 7, 6, 2, 3, 1, 2};
            int[] iArr7 = {5, 6, 6, 7, 7, 8, 8, 9};
            int[] iArr8 = {0, 0, 1, 0, 1, 0, 1, 0};
            int[] iArr9 = {47, 30, 14, 5, 3, 1};
            int[] iArr10 = {3, 4, 4, 5, 5, 6};
            int[] iArr11 = {0, 0, 1, 1, 2, 2};
            int[] iArr12 = {32, 27, 21, 8, 6, 4, 1, 1};
            int[] iArr13 = {1, 2, 2, 3, 3, 4, 4, 5};
            int[] iArr14 = {0, 0, 1, 1, 2, 2, 3, 3};
            float f = matchSkill2;
            float f2 = matchSkill;
            int[][] iArr15 = {iArr3, iArr6, iArr9, iArr12, new int[]{41, 35, 17, 6, 1}, iArr12, iArr9, iArr6, iArr3};
            int[][] iArr16 = {iArr4, iArr7, iArr10, iArr13, new int[]{1, 0, 2, 3, 4}, iArr14, iArr11, iArr8, iArr5};
            int[][] iArr17 = {iArr5, iArr8, iArr11, iArr14, new int[]{1, 0, 2, 3, 4}, iArr13, iArr10, iArr7, iArr4};
            int abs = Math.abs(((int) f2) - ((int) f));
            i = 0;
            while (true) {
                if (i < 7) {
                    match = this;
                    random = random2;
                    break;
                }
                if (abs >= iArr[i]) {
                    random = random2;
                    int nextInt = random.nextInt(50);
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= 9) {
                            break;
                        }
                        i5 += iArr2[i][i4];
                        if (i5 > nextInt) {
                            int nextInt2 = random.nextInt(100);
                            int i6 = 0;
                            for (int i7 = 0; i7 < iArr15[i4].length; i7++) {
                                i6 += iArr15[i4][i7];
                                if (i6 > nextInt2) {
                                    if (f2 > f) {
                                        match = this;
                                        match.homeResult = (byte) iArr16[i4][i7];
                                        match.awayResult = (byte) iArr17[i4][i7];
                                    } else {
                                        match = this;
                                        match.homeResult = (byte) iArr17[i4][i7];
                                        match.awayResult = (byte) iArr16[i4][i7];
                                    }
                                }
                            }
                        } else {
                            i4++;
                        }
                    }
                    match = this;
                } else {
                    i++;
                }
            }
            if (match.isImportant(ud.getChosenCountry())) {
                for (int i8 = 0; i8 < match.homeResult; i8++) {
                    Team team3 = match.homeTeam;
                    Player goalScorer = team3.getGoalScorer(team3.getTactics());
                    Team team4 = match.homeTeam;
                    Player assistant = team4.getAssistant(team4.getTactics(), goalScorer);
                    if (getCompetition() != null) {
                        i3 = 1;
                        getCompetition().addToStats(goalScorer, MatchEventType.GOAL, 1, ud);
                        if (assistant != null) {
                            getCompetition().addToStats(assistant, MatchEventType.ASSIST, 1, ud);
                        }
                    } else {
                        i3 = 1;
                    }
                    goalScorer.setGoals(goalScorer.getGoals() + i3);
                }
                for (int i9 = 0; i9 < match.awayResult; i9++) {
                    Team team5 = match.awayTeam;
                    Player goalScorer2 = team5.getGoalScorer(team5.getTactics());
                    Team team6 = match.awayTeam;
                    Player assistant2 = team6.getAssistant(team6.getTactics(), goalScorer2);
                    if (getCompetition() != null) {
                        i2 = 1;
                        getCompetition().addToStats(goalScorer2, MatchEventType.GOAL, 1, ud);
                        if (assistant2 != null) {
                            getCompetition().addToStats(assistant2, MatchEventType.ASSIST, 1, ud);
                        }
                    } else {
                        i2 = 1;
                    }
                    goalScorer2.setGoals(goalScorer2.getGoals() + i2);
                }
                ArrayList<Player> arrayList = new ArrayList();
                for (int i10 = 0; i10 < 6; i10++) {
                    if (random.nextInt(HttpStatus.SC_BAD_REQUEST) + 1 < 90) {
                        Player randomPlayer = match.homeTeam.getRandomPlayer();
                        if (!arrayList.contains(randomPlayer)) {
                            arrayList.add(randomPlayer);
                        }
                    }
                }
                for (int i11 = 0; i11 < 6; i11++) {
                    if (random.nextInt(HttpStatus.SC_BAD_REQUEST) + 1 < 90) {
                        Player randomPlayer2 = match.awayTeam.getRandomPlayer();
                        if (!arrayList.contains(randomPlayer2)) {
                            arrayList.add(randomPlayer2);
                        }
                    }
                }
                if (match.competition != null) {
                    for (Player player : arrayList) {
                        int nextInt3 = random.nextInt(100);
                        if (nextInt3 == 0) {
                            match.competition.addToStats(player, MatchEventType.RED_CARD, 1, ud);
                        } else if (nextInt3 < 5) {
                            match.competition.addToStats(player, MatchEventType.RED_CARD, 1, ud);
                            match.competition.addToStats(player, MatchEventType.YELLOW_CARD, 2, ud);
                        } else {
                            match.competition.addToStats(player, MatchEventType.YELLOW_CARD, 1, ud);
                        }
                    }
                }
                for (Player player2 : match.homeTeam.getStartingLineup()) {
                    Competition competition = match.competition;
                    if (competition != null) {
                        competition.addToStats(player2, null, 1, ud);
                    }
                    player2.setCaps(player2.getCaps() + 1);
                }
                for (Player player3 : match.awayTeam.getStartingLineup()) {
                    Competition competition2 = match.competition;
                    if (competition2 != null) {
                        competition2.addToStats(player3, null, 1, ud);
                    }
                    player3.setCaps(player3.getCaps() + 1);
                }
                ArrayList<Player> bench = match.homeTeam.getBench();
                Collections.sort(bench, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.Match.1
                    @Override // java.util.Comparator
                    public int compare(Object o1, Object o2) {
                        Player player4 = (Player) o1;
                        Player player5 = (Player) o2;
                        if (player4.getSkill() > player5.getSkill()) {
                            return -1;
                        }
                        return player4.getSkill() < player5.getSkill() ? 1 : 0;
                    }
                });
                for (int i12 = 0; i12 < Math.min(5, bench.size()); i12++) {
                    Player player4 = bench.get(i12);
                    Competition competition3 = match.competition;
                    if (competition3 != null) {
                        competition3.addToStats(player4, null, 1, ud);
                    }
                    player4.setCaps(player4.getCaps() + 1);
                }
                ArrayList<Player> bench2 = match.awayTeam.getBench();
                Collections.sort(bench2, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.Match.2
                    @Override // java.util.Comparator
                    public int compare(Object o1, Object o2) {
                        Player player5 = (Player) o1;
                        Player player6 = (Player) o2;
                        if (player5.getSkill() > player6.getSkill()) {
                            return -1;
                        }
                        return player5.getSkill() < player6.getSkill() ? 1 : 0;
                    }
                });
                for (int i13 = 0; i13 < Math.min(5, bench2.size()); i13++) {
                    Player player5 = bench2.get(i13);
                    Competition competition4 = match.competition;
                    if (competition4 != null) {
                        competition4.addToStats(player5, null, 1, ud);
                    }
                    player5.setCaps(player5.getCaps() + 1);
                }
            }
            if (match.arePenalties(getRule())) {
                return;
            }
            if (random.nextBoolean()) {
                match.homeTeamWonByPenalties = true;
                return;
            } else {
                match.awayTeamWonByPenalties = true;
                return;
            }
        }
        matchSkill2 = (float) d;
        Random random22 = new Random();
        int[] iArr18 = {80, 50, 40, 30, 20, 10, 0};
        int[][] iArr22 = {new int[]{8, 22, 15, 5, 0, 0, 0, 0, 0}, new int[]{2, 11, 28, 7, 1, 1, 0, 0, 0}, new int[]{0, 6, 29, 12, 2, 1, 0, 0, 0}, new int[]{0, 4, 18, 21, 5, 2, 0, 0, 0}, new int[]{0, 2, 10, 26, 9, 3, 0, 0, 0}, new int[]{0, 0, 4, 27, 12, 7, 0, 0, 0}, new int[]{0, 0, 4, 13, 16, 13, 4, 0, 0}};
        int[] iArr32 = {59, 20, 7, 6, 2, 3, 1, 2};
        int[] iArr42 = {9, 10, 10, 9, 12, 11, 13, 11};
        int[] iArr52 = {0, 0, 1, 1, 0, 0, 0, 1};
        int[] iArr62 = {59, 20, 7, 6, 2, 3, 1, 2};
        int[] iArr72 = {5, 6, 6, 7, 7, 8, 8, 9};
        int[] iArr82 = {0, 0, 1, 0, 1, 0, 1, 0};
        int[] iArr92 = {47, 30, 14, 5, 3, 1};
        int[] iArr102 = {3, 4, 4, 5, 5, 6};
        int[] iArr112 = {0, 0, 1, 1, 2, 2};
        int[] iArr122 = {32, 27, 21, 8, 6, 4, 1, 1};
        int[] iArr132 = {1, 2, 2, 3, 3, 4, 4, 5};
        int[] iArr142 = {0, 0, 1, 1, 2, 2, 3, 3};
        float f3 = matchSkill2;
        float f22 = matchSkill;
        int[][] iArr152 = {iArr32, iArr62, iArr92, iArr122, new int[]{41, 35, 17, 6, 1}, iArr122, iArr92, iArr62, iArr32};
        int[][] iArr162 = {iArr42, iArr72, iArr102, iArr132, new int[]{1, 0, 2, 3, 4}, iArr142, iArr112, iArr82, iArr52};
        int[][] iArr172 = {iArr52, iArr82, iArr112, iArr142, new int[]{1, 0, 2, 3, 4}, iArr132, iArr102, iArr72, iArr42};
        int abs2 = Math.abs(((int) f22) - ((int) f3));
        i = 0;
        while (true) {
            if (i < 7) {
            }
            i++;
        }
        if (match.isImportant(ud.getChosenCountry())) {
        }
        if (match.arePenalties(getRule())) {
        }
    }

    public String getDate() {
        return Time.getDate(this.day, this.week, this.year);
    }

    public void setDayWeekAndYear(int day, int week, int year) {
        this.day = day;
        if (week > 125) {
            this.week = (byte) (week - 52);
            this.year = year + 1;
        } else {
            this.week = (byte) week;
            this.year = year;
        }
    }

    public Team getHomeTeam() {
        return this.homeTeam;
    }

    public void setHomeTeam(Team homeTeam) {
        this.homeTeam = homeTeam;
    }

    public Team getAwayTeam() {
        return this.awayTeam;
    }

    public void setAwayTeam(Team awayTeam) {
        this.awayTeam = awayTeam;
    }

    public byte getHomeResult() {
        return this.homeResult;
    }

    public void setHomeResult(byte homeResult) {
        this.homeResult = homeResult;
    }

    public byte getAwayResult() {
        return this.awayResult;
    }

    public void setAwayResult(byte awayResult) {
        this.awayResult = awayResult;
    }

    public Competition getCompetition() {
        return this.competition;
    }

    public void setCompetition(Competition competition) {
        this.competition = competition;
    }

    public int getDay() {
        return this.day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public byte getWeek() {
        return this.week;
    }

    public void setWeek(byte week) {
        this.week = week;
    }

    public int getYear() {
        return this.year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isHomeTeamWonByPenalties() {
        return this.homeTeamWonByPenalties;
    }

    public void setHomeTeamWonByPenalties(boolean homeTeamWonByPenalties) {
        this.homeTeamWonByPenalties = homeTeamWonByPenalties;
    }

    public boolean isAwayTeamWonByPenalties() {
        return this.awayTeamWonByPenalties;
    }

    public void setAwayTeamWonByPenalties(boolean awayTeamWonByPenalties) {
        this.awayTeamWonByPenalties = awayTeamWonByPenalties;
    }

    public boolean isHomeTeamWonInExtraTime() {
        return this.homeTeamWonInExtraTime;
    }

    public void setHomeTeamWonInExtraTime(boolean homeTeamWonInExtraTime) {
        this.homeTeamWonInExtraTime = homeTeamWonInExtraTime;
    }

    public boolean isAwayTeamWonInExtraTime() {
        return this.awayTeamWonInExtraTime;
    }

    public void setAwayTeamWonInExtraTime(boolean awayTeamWonInExtraTime) {
        this.awayTeamWonInExtraTime = awayTeamWonInExtraTime;
    }

    public Stadium getVenue() {
        return this.venue;
    }

    public void setVenue(Stadium venue) {
        this.venue = venue;
    }

    public boolean arePenalties(Rule rule) {
        return isExtraTime(rule);
    }

    public boolean isExtraTime(Rule rule) {
        if (rule == Rule.DRAW_EXTRA_TIME_PENALTIES && this.homeResult == this.awayResult) {
            return true;
        }
        if (rule != Rule.SECOND_LEG_EXTRA_TIME_PENALTIES) {
            return false;
        }
        Match firstLeg = getFirstLeg();
        return firstLeg.getHomeResult() + this.awayResult == firstLeg.getAwayResult() + this.homeResult && firstLeg.getAwayResult() == this.awayResult;
    }

    Match getFirstLeg() {
        if (this.competition.hasKnockoutPhase0()) {
            for (int i = 0; i < this.competition.getKnockoutPhase0().size(); i++) {
                for (int i2 = 0; i2 < this.competition.getKnockoutPhase0().get(i).getMatches().size(); i2++) {
                    if (this.competition.getKnockoutPhase0().get(i).getMatches().get(i2) == this) {
                        return this.competition.getKnockoutPhase0().get(i - 1).getMatches().get(i2);
                    }
                }
            }
        }
        if (this.competition.hasKnockoutPhase1()) {
            for (int i3 = 0; i3 < this.competition.getKnockoutPhase1().size(); i3++) {
                for (int i4 = 0; i4 < this.competition.getKnockoutPhase1().get(i3).getMatches().size(); i4++) {
                    if (this.competition.getKnockoutPhase1().get(i3).getMatches().get(i4) == this) {
                        return this.competition.getKnockoutPhase1().get(i3 - 1).getMatches().get(i4);
                    }
                }
            }
        }
        if (!this.competition.hasKnockoutPhase2()) {
            return null;
        }
        for (int i5 = 0; i5 < this.competition.getKnockoutPhase2().size(); i5++) {
            for (int i6 = 0; i6 < this.competition.getKnockoutPhase2().get(i5).getMatches().size(); i6++) {
                if (this.competition.getKnockoutPhase2().get(i5).getMatches().get(i6) == this) {
                    return this.competition.getKnockoutPhase2().get(i5 - 1).getMatches().get(i6);
                }
            }
        }
        return null;
    }

    public Group isLastGroupGame() {
        if (this.competition.hasGroupPhase1()) {
            for (Group group : this.competition.getGroupPhase1()) {
                Iterator<Match> it = group.getWeeks().get(group.getWeeks().size() - 1).getMatches().iterator();
                while (it.hasNext()) {
                    if (it.next() == this) {
                        return group;
                    }
                }
            }
        }
        if (this.competition.hasGroupPhase2()) {
            for (Group group2 : this.competition.getGroupPhase2()) {
                Iterator<Match> it2 = group2.getWeeks().get(group2.getWeeks().size() - 1).getMatches().iterator();
                while (it2.hasNext()) {
                    if (it2.next() == this) {
                        return group2;
                    }
                }
            }
        }
        if (!this.competition.hasGroupPhase3()) {
            return null;
        }
        for (Group group3 : this.competition.getGroupPhase3()) {
            Iterator<Match> it3 = group3.getWeeks().get(group3.getWeeks().size() - 1).getMatches().iterator();
            while (it3.hasNext()) {
                if (it3.next() == this) {
                    return group3;
                }
            }
        }
        return null;
    }

    public boolean isFinalGame() {
        if (this.competition.hasKnockoutPhase1()) {
            for (int i = 0; i < this.competition.getKnockoutPhase1().get(this.competition.getKnockoutPhase1().size() - 1).getMatches().size(); i++) {
                if (this.competition.getKnockoutPhase1().get(this.competition.getKnockoutPhase1().size() - 1).getMatches().get(i) == this && this.competition.getKnockoutPhase1().get(this.competition.getKnockoutPhase1().size() - 1).getMatches().size() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public int getNumberOfTeamsInThisPhase() {
        for (Week week : this.competition.getKnockoutPhase1()) {
            Iterator<Match> it = week.getMatches().iterator();
            while (it.hasNext()) {
                if (it.next() == this) {
                    return week.getMatches().size() * 2;
                }
            }
        }
        return 0;
    }

    public Rule getRule() {
        Competition competition = this.competition;
        if (competition == null) {
            return null;
        }
        if (competition.hasGroupPhase1()) {
            Iterator<Group> it = this.competition.getGroupPhase1().iterator();
            while (it.hasNext()) {
                for (Week week : it.next().getWeeks()) {
                    Iterator<Match> it2 = week.getMatches().iterator();
                    while (it2.hasNext()) {
                        if (it2.next() == this) {
                            return week.getRule();
                        }
                    }
                }
            }
        }
        if (this.competition.hasGroupPhase2()) {
            Iterator<Group> it3 = this.competition.getGroupPhase2().iterator();
            while (it3.hasNext()) {
                for (Week week2 : it3.next().getWeeks()) {
                    Iterator<Match> it4 = week2.getMatches().iterator();
                    while (it4.hasNext()) {
                        if (it4.next() == this) {
                            return week2.getRule();
                        }
                    }
                }
            }
        }
        if (this.competition.hasGroupPhase3()) {
            Iterator<Group> it5 = this.competition.getGroupPhase3().iterator();
            while (it5.hasNext()) {
                for (Week week3 : it5.next().getWeeks()) {
                    Iterator<Match> it6 = week3.getMatches().iterator();
                    while (it6.hasNext()) {
                        if (it6.next() == this) {
                            return week3.getRule();
                        }
                    }
                }
            }
        }
        if (this.competition.hasKnockoutPhase0()) {
            for (Week week4 : this.competition.getKnockoutPhase0()) {
                Iterator<Match> it7 = week4.getMatches().iterator();
                while (it7.hasNext()) {
                    if (it7.next() == this) {
                        return week4.getRule();
                    }
                }
            }
        }
        if (this.competition.hasKnockoutPhase1()) {
            for (Week week5 : this.competition.getKnockoutPhase1()) {
                Iterator<Match> it8 = week5.getMatches().iterator();
                while (it8.hasNext()) {
                    if (it8.next() == this) {
                        return week5.getRule();
                    }
                }
            }
        }
        if (this.competition.hasKnockoutPhase2()) {
            for (Week week6 : this.competition.getKnockoutPhase2()) {
                Iterator<Match> it9 = week6.getMatches().iterator();
                while (it9.hasNext()) {
                    if (it9.next() == this) {
                        return week6.getRule();
                    }
                }
            }
        }
        return null;
    }

    public boolean homeTeamAdvanced(Rule rule) {
        return this.homeTeam == getAdvancedTeam(rule);
    }

    public boolean awayTeamAdvanced(Rule rule) {
        return this.awayTeam == getAdvancedTeam(rule);
    }

    public Team getAdvancedTeam(Rule rule) {
        if (getHomeResult() == -1) {
            return null;
        }
        if (rule == Rule.DRAW_EXTRA_TIME_PENALTIES) {
            byte b = this.homeResult;
            byte b2 = this.awayResult;
            if (b > b2) {
                return this.homeTeam;
            }
            if (b2 > b) {
                return this.awayTeam;
            }
            return isHomeTeamWonByPenalties() ? this.homeTeam : isAwayTeamWonByPenalties() ? this.awayTeam : this.homeTeam;
        }
        if (rule != Rule.SECOND_LEG_EXTRA_TIME_PENALTIES) {
            return null;
        }
        Match firstLeg = getFirstLeg();
        if (this.homeResult + firstLeg.getAwayResult() > this.awayResult + firstLeg.getHomeResult()) {
            return this.homeTeam;
        }
        if (this.awayResult + firstLeg.getHomeResult() <= this.homeResult + firstLeg.getAwayResult() && this.awayResult <= firstLeg.getAwayResult()) {
            if (this.awayResult >= firstLeg.getAwayResult() && !isHomeTeamWonByPenalties()) {
                return isAwayTeamWonByPenalties() ? this.awayTeam : this.homeTeam;
            }
            return this.homeTeam;
        }
        return this.awayTeam;
    }

    public Team getLostTeam(Rule rule) {
        if (rule == Rule.DRAW_EXTRA_TIME_PENALTIES) {
            byte b = this.homeResult;
            byte b2 = this.awayResult;
            if (b > b2) {
                return this.awayTeam;
            }
            if (b2 > b) {
                return this.homeTeam;
            }
            return isHomeTeamWonByPenalties() ? this.awayTeam : isAwayTeamWonByPenalties() ? this.homeTeam : this.awayTeam;
        }
        if (rule != Rule.SECOND_LEG_EXTRA_TIME_PENALTIES) {
            return null;
        }
        Match firstLeg = getFirstLeg();
        if (this.homeResult + firstLeg.getAwayResult() > this.awayResult + firstLeg.getHomeResult()) {
            return this.awayTeam;
        }
        if (this.awayResult + firstLeg.getHomeResult() <= this.homeResult + firstLeg.getAwayResult() && this.awayResult <= firstLeg.getAwayResult()) {
            if (this.awayResult >= firstLeg.getAwayResult() && !isHomeTeamWonByPenalties()) {
                return isAwayTeamWonByPenalties() ? this.homeTeam : this.awayTeam;
            }
            return this.awayTeam;
        }
        return this.homeTeam;
    }
}
