package pl.mkrstudio.truefootballnm.objects.competitions;

import com.google.android.gms.ads.RequestConfiguration;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import pl.mkrstudio.truefootballnm.enums.CompetitionType;
import pl.mkrstudio.truefootballnm.enums.Rule;
import pl.mkrstudio.truefootballnm.objects.CompetitionRecord;
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.Draw;
import pl.mkrstudio.truefootballnm.objects.Group;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.Time;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Week;
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class WorldCupQAsia2026 extends Competition {
    boolean asianHost;
    Country worldCupHost;
    List<Week> knockoutPhase0 = new ArrayList();
    List<Group> groupPhase1 = new ArrayList();
    List<Group> groupPhase2 = new ArrayList();
    List<Week> knockoutPhase2 = new ArrayList();
    List<Country> pot1 = new ArrayList();
    List<Team> asianCupQualifiersThirdRoundTeams = new ArrayList();
    List<Team> asianCupQualifiersPlayoffRoundTeams = new ArrayList();

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase3() {
        return null;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase1() {
        return null;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasGroupPhase1() {
        return true;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasGroupPhase2() {
        return true;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasGroupPhase3() {
        return false;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase0() {
        return true;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase1() {
        return false;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase2() {
        return true;
    }

    public WorldCupQAsia2026(int year) {
        this.type = CompetitionType.WORLD_CUP_QUALIFICATION;
        this.id = "WC_QUALIFICATION_ASIA";
        this.year = year;
    }

    public void draw(List<Country> countries, Country host) {
        this.worldCupHost = host;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(countries);
        this.asianHost = false;
        if (arrayList.contains(host)) {
            this.asianHost = true;
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2026.1
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Country country = (Country) o1;
                Country country2 = (Country) o2;
                if (country.getRankingPoints() > country2.getRankingPoints()) {
                    return -1;
                }
                return country.getRankingPoints() < country2.getRankingPoints() ? 1 : 0;
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < 12; i++) {
            arrayList2.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
        Collections.shuffle(arrayList2);
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
        for (int i2 = 0; i2 < 6; i2++) {
            iArr[i2] = new int[]{5, 23};
        }
        Week week = new Week("firstRound1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        for (int i3 = 0; i3 < 6; i3++) {
            week.getMatches().add(new Match(((Country) arrayList2.get(i3)).getNationalTeam(), ((Country) arrayList2.get(i3 + 6)).getNationalTeam(), this));
        }
        for (int i4 = 0; i4 < week.getMatches().size(); i4++) {
            week.getMatches().get(i4).setDayWeekAndYear(iArr[i4][0], (byte) iArr[i4][1], this.year);
            week.getMatches().get(i4).setVenue(week.getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i4).getAwayTeam()));
        }
        this.knockoutPhase0.add(week);
        for (int i5 = 0; i5 < 6; i5++) {
            iArr[i5] = new int[]{3, 24};
        }
        Week week2 = new Week("firstRound2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        for (int i6 = 0; i6 < 6; i6++) {
            week2.getMatches().add(new Match(((Country) arrayList2.get(i6 + 6)).getNationalTeam(), ((Country) arrayList2.get(i6)).getNationalTeam(), this));
        }
        for (int i7 = 0; i7 < week2.getMatches().size(); i7++) {
            week2.getMatches().get(i7).setDayWeekAndYear(iArr[i7][0], (byte) iArr[i7][1], this.year);
            week2.getMatches().get(i7).setVenue(week2.getMatches().get(i7).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i7).getAwayTeam()));
        }
        this.knockoutPhase0.add(week2);
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.pot1.add((Country) arrayList.get(0));
            arrayList.remove(arrayList.get(0));
        }
    }

    Team getNationalTeam(String code, List<Country> countries) {
        for (Country country : countries) {
            if (country.getCode().equals(code)) {
                return country.getNationalTeam();
            }
        }
        return null;
    }

    Team getNationalTeam(String code, Team[] teams) {
        for (Team team : teams) {
            if (team.getCountry().getCode().equals(code)) {
                return team;
            }
        }
        return null;
    }

    public Draw initFirstGroupPhase(UserData ud) {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.pot1);
        for (int i = 0; i < this.knockoutPhase0.get(1).getMatches().size(); i++) {
            arrayList.add(this.knockoutPhase0.get(1).getMatches().get(i).getAdvancedTeam(this.knockoutPhase0.get(1).getRule()).getCountry());
            ud.getAsianChallengeCupQualifiedTeams().add(this.knockoutPhase0.get(1).getMatches().get(i).getLostTeam(this.knockoutPhase0.get(1).getRule()));
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2026.2
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Country country = (Country) o1;
                Country country2 = (Country) o2;
                if (country.getRankingPoints() > country2.getRankingPoints()) {
                    return -1;
                }
                return country.getRankingPoints() < country2.getRankingPoints() ? 1 : 0;
            }
        });
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 8, 5);
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < 5; i2++) {
            arrayList2.add(new ArrayList());
            int size = arrayList.size();
            for (int i3 = 0; i3 < Math.min(8, size); i3++) {
                arrayList2.get(i2).add((Country) arrayList.get(0));
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i2));
        }
        draw.setCompetitionId("WC_QUALIFICATION_ASIA");
        draw.setYear(this.year + 3);
        draw.setHost(this.worldCupHost);
        draw.setPots(arrayList2);
        for (int i4 = 0; i4 < 8; i4++) {
            for (int i5 = 0; i5 < 5; i5++) {
                if (!arrayList2.get(i5).isEmpty()) {
                    teamArr[i4][i5] = arrayList2.get(i5).get(0).getNationalTeam();
                    arrayList2.get(i5).remove(0);
                }
            }
        }
        initFirstSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public Draw initSecondGroupPhase(UserData ud) {
        Team lostTeam;
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Country host = ud.getHost("ASIAN_CUP", getYear() + 4);
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            List<CompetitionRecord> order = it.next().getOrder(null);
            if (!order.get(0).getTeam().getCountry().getCode().equals(this.worldCupHost.getCode())) {
                arrayList.add(order.get(0).getTeam());
            }
            if (!order.get(0).getTeam().getCountry().getCode().equals(host.getCode())) {
                arrayList2.add(order.get(0).getTeam());
            }
            arrayList3.add(order.get(1));
            arrayList4.add(order.get(2));
            arrayList5.add(order.get(3));
            arrayList6.add(order.get(4));
        }
        Collections.sort(arrayList3, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2026.3
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                CompetitionRecord competitionRecord = (CompetitionRecord) o1;
                CompetitionRecord competitionRecord2 = (CompetitionRecord) o2;
                if ((competitionRecord.getWins() * 3) + competitionRecord.getDraws() > (competitionRecord2.getWins() * 3) + competitionRecord2.getDraws()) {
                    return -1;
                }
                if ((competitionRecord.getWins() * 3) + competitionRecord.getDraws() < (competitionRecord2.getWins() * 3) + competitionRecord2.getDraws()) {
                    return 1;
                }
                if (competitionRecord.getGoalsScored() - competitionRecord.getGoalsLost() > competitionRecord2.getGoalsScored() - competitionRecord2.getGoalsLost()) {
                    return -1;
                }
                return competitionRecord.getGoalsScored() - competitionRecord.getGoalsLost() < competitionRecord2.getGoalsScored() - competitionRecord2.getGoalsLost() ? 1 : 0;
            }
        });
        Collections.sort(arrayList4, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2026.4
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                CompetitionRecord competitionRecord = (CompetitionRecord) o1;
                CompetitionRecord competitionRecord2 = (CompetitionRecord) o2;
                if ((competitionRecord.getWins() * 3) + competitionRecord.getDraws() > (competitionRecord2.getWins() * 3) + competitionRecord2.getDraws()) {
                    return -1;
                }
                if ((competitionRecord.getWins() * 3) + competitionRecord.getDraws() < (competitionRecord2.getWins() * 3) + competitionRecord2.getDraws()) {
                    return 1;
                }
                if (competitionRecord.getGoalsScored() - competitionRecord.getGoalsLost() > competitionRecord2.getGoalsScored() - competitionRecord2.getGoalsLost()) {
                    return -1;
                }
                return competitionRecord.getGoalsScored() - competitionRecord.getGoalsLost() < competitionRecord2.getGoalsScored() - competitionRecord2.getGoalsLost() ? 1 : 0;
            }
        });
        Collections.sort(arrayList5, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2026.5
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                CompetitionRecord competitionRecord = (CompetitionRecord) o1;
                CompetitionRecord competitionRecord2 = (CompetitionRecord) o2;
                if ((competitionRecord.getWins() * 3) + competitionRecord.getDraws() > (competitionRecord2.getWins() * 3) + competitionRecord2.getDraws()) {
                    return -1;
                }
                if ((competitionRecord.getWins() * 3) + competitionRecord.getDraws() < (competitionRecord2.getWins() * 3) + competitionRecord2.getDraws()) {
                    return 1;
                }
                if (competitionRecord.getGoalsScored() - competitionRecord.getGoalsLost() > competitionRecord2.getGoalsScored() - competitionRecord2.getGoalsLost()) {
                    return -1;
                }
                return competitionRecord.getGoalsScored() - competitionRecord.getGoalsLost() < competitionRecord2.getGoalsScored() - competitionRecord2.getGoalsLost() ? 1 : 0;
            }
        });
        Collections.sort(arrayList6, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2026.6
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                CompetitionRecord competitionRecord = (CompetitionRecord) o1;
                CompetitionRecord competitionRecord2 = (CompetitionRecord) o2;
                if ((competitionRecord.getWins() * 3) + competitionRecord.getDraws() > (competitionRecord2.getWins() * 3) + competitionRecord2.getDraws()) {
                    return -1;
                }
                if ((competitionRecord.getWins() * 3) + competitionRecord.getDraws() < (competitionRecord2.getWins() * 3) + competitionRecord2.getDraws()) {
                    return 1;
                }
                if (competitionRecord.getGoalsScored() - competitionRecord.getGoalsLost() > competitionRecord2.getGoalsScored() - competitionRecord2.getGoalsLost()) {
                    return -1;
                }
                return competitionRecord.getGoalsScored() - competitionRecord.getGoalsLost() < competitionRecord2.getGoalsScored() - competitionRecord2.getGoalsLost() ? 1 : 0;
            }
        });
        for (int i = 0; i < 8; i++) {
            if (arrayList.size() < 15 && !((CompetitionRecord) arrayList3.get(0)).getTeam().getCountry().getCode().equals(this.worldCupHost.getCode())) {
                arrayList.add(((CompetitionRecord) arrayList3.get(0)).getTeam());
            }
            if (arrayList2.size() < 12 && !((CompetitionRecord) arrayList3.get(0)).getTeam().getCountry().getCode().equals(host.getCode())) {
                arrayList2.add(((CompetitionRecord) arrayList3.get(0)).getTeam());
            } else if (arrayList2.size() == 12) {
                this.asianCupQualifiersThirdRoundTeams.add(((CompetitionRecord) arrayList3.get(0)).getTeam());
            }
            arrayList3.remove(0);
        }
        for (int i2 = 0; i2 < 8; i2++) {
            if (this.asianCupQualifiersThirdRoundTeams.size() < 16 && !((CompetitionRecord) arrayList4.get(0)).getTeam().getCountry().getCode().equals(host.getCode())) {
                this.asianCupQualifiersThirdRoundTeams.add(((CompetitionRecord) arrayList4.get(0)).getTeam());
            }
            arrayList4.remove(0);
        }
        for (int i3 = 0; i3 < 8; i3++) {
            if (this.asianCupQualifiersThirdRoundTeams.size() < 16 && !((CompetitionRecord) arrayList5.get(0)).getTeam().getCountry().getCode().equals(host.getCode())) {
                this.asianCupQualifiersThirdRoundTeams.add(((CompetitionRecord) arrayList5.get(0)).getTeam());
            } else if (this.asianCupQualifiersThirdRoundTeams.size() == 16) {
                this.asianCupQualifiersPlayoffRoundTeams.add(((CompetitionRecord) arrayList5.get(0)).getTeam());
            }
            arrayList5.remove(0);
        }
        for (int i4 = 0; i4 < 8; i4++) {
            if (this.asianCupQualifiersPlayoffRoundTeams.size() < 12 && !((CompetitionRecord) arrayList6.get(0)).getTeam().getCountry().getCode().equals(host.getCode())) {
                this.asianCupQualifiersPlayoffRoundTeams.add(((CompetitionRecord) arrayList6.get(0)).getTeam());
            }
            arrayList6.remove(0);
        }
        Random random = new Random();
        while (this.asianCupQualifiersPlayoffRoundTeams.size() < 12) {
            while (true) {
                lostTeam = (lostTeam == null || this.asianCupQualifiersPlayoffRoundTeams.contains(lostTeam) || this.asianCupQualifiersThirdRoundTeams.contains(lostTeam) || arrayList.contains(lostTeam) || arrayList2.contains(lostTeam)) ? this.knockoutPhase0.get(1).getMatches().get(random.nextInt(this.knockoutPhase0.get(1).getMatches().size())).getLostTeam(this.knockoutPhase0.get(1).getRule()) : null;
            }
            this.asianCupQualifiersPlayoffRoundTeams.add(lostTeam);
        }
        ud.getAsianCupQualifiedTeams().addAll(arrayList2);
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2026.7
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Country country = ((Team) o1).getCountry();
                Country country2 = ((Team) o2).getCountry();
                if (country.getRankingPoints() > country2.getRankingPoints()) {
                    return -1;
                }
                return country.getRankingPoints() < country2.getRankingPoints() ? 1 : 0;
            }
        });
        ArrayList arrayList7 = new ArrayList();
        for (int i5 = 0; i5 < 5; i5++) {
            arrayList7.add(new ArrayList());
            int size = arrayList.size();
            for (int i6 = 0; i6 < Math.min(3, size); i6++) {
                arrayList7.get(i5).add(((Team) arrayList.get(0)).getCountry());
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList7.get(i5));
        }
        draw.setCompetitionId("WC_QUALIFICATION_ASIA");
        draw.setYear(this.year + 3);
        draw.setHost(this.worldCupHost);
        draw.setPots(arrayList7);
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 3, 5);
        for (int i7 = 0; i7 < 3; i7++) {
            for (int i8 = 0; i8 < 5; i8++) {
                if (!arrayList7.get(i8).isEmpty()) {
                    teamArr[i7][i8] = arrayList7.get(i8).get(0).getNationalTeam();
                    arrayList7.get(i8).remove(0);
                }
            }
        }
        initSecondSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initFirstSchedule(Team[][] teams) {
        For5Teams2Rounds for5Teams2Rounds = new For5Teams2Rounds();
        int[] iArr = {1, 1, 2, 2, -1, -1, -1, -1};
        this.groupPhase1.add(new Group("A", Arrays.asList(teams[0]), getWeeksForFirstGroupPhase("A", for5Teams2Rounds, teams[0]), iArr));
        this.groupPhase1.add(new Group("B", Arrays.asList(teams[1]), getWeeksForFirstGroupPhase("B", for5Teams2Rounds, teams[1]), iArr));
        this.groupPhase1.add(new Group("C", Arrays.asList(teams[2]), getWeeksForFirstGroupPhase("C", for5Teams2Rounds, teams[2]), iArr));
        this.groupPhase1.add(new Group("D", Arrays.asList(teams[3]), getWeeksForFirstGroupPhase("D", for5Teams2Rounds, teams[3]), iArr));
        this.groupPhase1.add(new Group("E", Arrays.asList(teams[4]), getWeeksForFirstGroupPhase("E", for5Teams2Rounds, teams[4]), iArr));
        this.groupPhase1.add(new Group("F", Arrays.asList(teams[5]), getWeeksForFirstGroupPhase("F", for5Teams2Rounds, teams[5]), iArr));
        this.groupPhase1.add(new Group(RequestConfiguration.MAX_AD_CONTENT_RATING_G, Arrays.asList(teams[6]), getWeeksForFirstGroupPhase(RequestConfiguration.MAX_AD_CONTENT_RATING_G, for5Teams2Rounds, teams[6]), iArr));
        this.groupPhase1.add(new Group("H", Arrays.asList(teams[7]), getWeeksForFirstGroupPhase("H", for5Teams2Rounds, teams[7]), iArr));
    }

    public void initSecondSchedule(Team[][] teams) {
        For5Teams2Rounds for5Teams2Rounds = new For5Teams2Rounds();
        int[] iArr = {1, 2, 3, 3, -1, -1, -1, -1};
        this.groupPhase2.add(new Group("A (2)", Arrays.asList(teams[0]), getWeeksForSecondGroupPhase("A", for5Teams2Rounds, teams[0]), iArr));
        this.groupPhase2.add(new Group("B (2)", Arrays.asList(teams[1]), getWeeksForSecondGroupPhase("B", for5Teams2Rounds, teams[1]), iArr));
        this.groupPhase2.add(new Group("C (2)", Arrays.asList(teams[2]), getWeeksForSecondGroupPhase("C", for5Teams2Rounds, teams[2]), iArr));
    }

    List<Week> getWeeksForFirstGroupPhase(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 20, 2);
        iArr[0] = new int[]{5, 36};
        iArr[1] = new int[]{5, 36};
        iArr[2] = new int[]{3, 37};
        iArr[3] = new int[]{3, 37};
        iArr[4] = new int[]{5, 41};
        iArr[5] = new int[]{5, 41};
        iArr[6] = new int[]{3, 42};
        iArr[7] = new int[]{3, 42};
        iArr[8] = new int[]{5, 46};
        iArr[9] = new int[]{5, 46};
        iArr[10] = new int[]{3, 47};
        iArr[11] = new int[]{3, 47};
        if (group.equals("A")) {
            iArr[12] = new int[]{1, 21};
            iArr[13] = new int[]{2, 23};
            iArr[14] = new int[]{5, 22};
            iArr[15] = new int[]{5, 22};
            iArr[16] = new int[]{4, 23};
            iArr[17] = new int[]{6, 23};
            iArr[18] = new int[]{3, 24};
            iArr[19] = new int[]{3, 24};
        } else if (group.equals("B") || group.equals("C") || group.equals("E") || group.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
            iArr[12] = new int[]{5, 22};
            iArr[13] = new int[]{5, 22};
            iArr[14] = new int[]{2, 23};
            iArr[15] = new int[]{2, 23};
            iArr[16] = new int[]{6, 23};
            iArr[17] = new int[]{6, 23};
            iArr[18] = new int[]{3, 24};
            iArr[19] = new int[]{3, 24};
        } else if (group.equals("D")) {
            iArr[12] = new int[]{5, 22};
            iArr[13] = new int[]{7, 22};
            iArr[14] = new int[]{2, 23};
            iArr[15] = new int[]{2, 23};
            iArr[16] = new int[]{6, 23};
            iArr[17] = new int[]{6, 23};
            iArr[18] = new int[]{3, 24};
            iArr[19] = new int[]{3, 24};
        } else if (group.equals("F")) {
            iArr[12] = new int[]{5, 12};
            iArr[13] = new int[]{3, 13};
            iArr[14] = new int[]{6, 21};
            iArr[15] = new int[]{6, 23};
            iArr[16] = new int[]{2, 23};
            iArr[17] = new int[]{2, 23};
            iArr[18] = new int[]{3, 24};
            iArr[19] = new int[]{3, 24};
        } else if (group.equals("H")) {
            iArr[12] = new int[]{5, 22};
            iArr[13] = new int[]{2, 23};
            iArr[14] = new int[]{7, 22};
            iArr[15] = new int[]{7, 22};
            iArr[16] = new int[]{4, 23};
            iArr[17] = new int[]{4, 23};
            iArr[18] = new int[]{1, 23};
            iArr[19] = new int[]{3, 24};
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                Match match = ((Week) arrayList.get(i3)).getMatches().get(i4);
                int i5 = (i3 * 2) + i4;
                int i6 = iArr[i5][0];
                byte b = (byte) iArr[i5][1];
                int i7 = this.year;
                if (i3 >= 6) {
                    i7++;
                }
                match.setDayWeekAndYear(i6, b, i7);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    List<Week> getWeeksForSecondGroupPhase(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 20, 2);
        iArr[0] = new int[]{5, 40};
        iArr[1] = new int[]{5, 40};
        iArr[2] = new int[]{3, 41};
        iArr[3] = new int[]{3, 41};
        iArr[4] = new int[]{5, 45};
        iArr[5] = new int[]{5, 45};
        iArr[6] = new int[]{3, 46};
        iArr[7] = new int[]{3, 46};
        iArr[8] = new int[]{5, 64};
        iArr[9] = new int[]{5, 64};
        iArr[10] = new int[]{3, 65};
        iArr[11] = new int[]{3, 65};
        iArr[12] = new int[]{5, 88};
        iArr[13] = new int[]{5, 88};
        iArr[14] = new int[]{3, 89};
        iArr[15] = new int[]{3, 89};
        iArr[16] = new int[]{5, 93};
        iArr[17] = new int[]{5, 93};
        iArr[18] = new int[]{3, 94};
        iArr[19] = new int[]{3, 94};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year + 1);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Match> getTodayMatches(Time time) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getTodayMatches(time));
        }
        Iterator<Group> it2 = this.groupPhase2.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().getTodayMatches(time));
        }
        Iterator<Week> it3 = this.knockoutPhase0.iterator();
        while (it3.hasNext()) {
            arrayList.addAll(it3.next().getTodayMatches(time));
        }
        return arrayList;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Match> getMatches(List<String> dates, Team team) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getMatches(dates, team));
        }
        Iterator<Group> it2 = this.groupPhase2.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().getMatches(dates, team));
        }
        Iterator<Week> it3 = this.knockoutPhase0.iterator();
        while (it3.hasNext()) {
            arrayList.addAll(it3.next().getMatches(dates, team));
        }
        return arrayList;
    }

    public List<Team> getTeamsForPlayoff() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Group> it = this.groupPhase2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getOrder(null).get(2));
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2026.8
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                CompetitionRecord competitionRecord = (CompetitionRecord) o1;
                CompetitionRecord competitionRecord2 = (CompetitionRecord) o2;
                if ((competitionRecord.getWins() * 3) + competitionRecord.getDraws() > (competitionRecord2.getWins() * 3) + competitionRecord2.getDraws()) {
                    return -1;
                }
                if ((competitionRecord.getWins() * 3) + competitionRecord.getDraws() < (competitionRecord2.getWins() * 3) + competitionRecord2.getDraws()) {
                    return 1;
                }
                if (competitionRecord.getGoalsScored() - competitionRecord.getGoalsLost() > competitionRecord2.getGoalsScored() - competitionRecord2.getGoalsLost()) {
                    return -1;
                }
                return competitionRecord.getGoalsScored() - competitionRecord.getGoalsLost() < competitionRecord2.getGoalsScored() - competitionRecord2.getGoalsLost() ? 1 : 0;
            }
        });
        arrayList2.add(((CompetitionRecord) arrayList.get(2)).getTeam());
        if (this.worldCupHost.getContinent().getId() == 4) {
            arrayList2.add(((CompetitionRecord) arrayList.get(1)).getTeam());
        }
        return arrayList2;
    }

    public void qualifyTeams(UserData ud) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Group> it = this.groupPhase2.iterator();
        while (it.hasNext()) {
            List<CompetitionRecord> order = it.next().getOrder(null);
            arrayList2.add(order.get(0).getTeam());
            arrayList2.add(order.get(1).getTeam());
            arrayList.add(order.get(2));
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2026.9
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                CompetitionRecord competitionRecord = (CompetitionRecord) o1;
                CompetitionRecord competitionRecord2 = (CompetitionRecord) o2;
                if ((competitionRecord.getWins() * 3) + competitionRecord.getDraws() > (competitionRecord2.getWins() * 3) + competitionRecord2.getDraws()) {
                    return -1;
                }
                if ((competitionRecord.getWins() * 3) + competitionRecord.getDraws() < (competitionRecord2.getWins() * 3) + competitionRecord2.getDraws()) {
                    return 1;
                }
                if (competitionRecord.getGoalsScored() - competitionRecord.getGoalsLost() > competitionRecord2.getGoalsScored() - competitionRecord2.getGoalsLost()) {
                    return -1;
                }
                return competitionRecord.getGoalsScored() - competitionRecord.getGoalsLost() < competitionRecord2.getGoalsScored() - competitionRecord2.getGoalsLost() ? 1 : 0;
            }
        });
        if (this.worldCupHost.getContinent().getId() == 4) {
            arrayList2.add(((CompetitionRecord) arrayList.get(0)).getTeam());
        } else {
            arrayList2.add(((CompetitionRecord) arrayList.get(0)).getTeam());
            arrayList2.add(((CompetitionRecord) arrayList.get(1)).getTeam());
        }
        ud.setAsiaWCQualifiedTeams(arrayList2);
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public int getCurrentGroupOrWeek(Country chosenCountry) {
        if (this.currentWeek < 6) {
            return this.currentWeek;
        }
        return 0;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase0() {
        return this.knockoutPhase0;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase1() {
        return this.groupPhase1;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase2() {
        return this.groupPhase2;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase2() {
        return this.knockoutPhase2;
    }

    public List<Team> getAsianCupQualifiersThirdRoundTeams() {
        return this.asianCupQualifiersThirdRoundTeams;
    }

    public void setAsianCupQualifiersThirdRoundTeams(List<Team> asianCupQualifiersThirdRoundTeams) {
        this.asianCupQualifiersThirdRoundTeams = asianCupQualifiersThirdRoundTeams;
    }

    public List<Team> getAsianCupQualifiersPlayoffRoundTeams() {
        return this.asianCupQualifiersPlayoffRoundTeams;
    }

    public void setAsianCupQualifiersPlayoffRoundTeams(List<Team> asianCupQualifiersPlayoffRoundTeams) {
        this.asianCupQualifiersPlayoffRoundTeams = asianCupQualifiersPlayoffRoundTeams;
    }
}
