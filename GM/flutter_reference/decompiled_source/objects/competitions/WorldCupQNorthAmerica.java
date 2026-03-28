package pl.mkrstudio.truefootballnm.objects.competitions;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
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
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class WorldCupQNorthAmerica extends Competition {
    Country worldCupHost;
    List<Week> knockoutPhase0 = new ArrayList();
    List<Group> groupPhase1 = new ArrayList();
    List<Group> groupPhase2 = new ArrayList();
    List<Group> groupPhase3 = new ArrayList();
    List<Country> pot1 = new ArrayList();
    List<Country> pot2 = new ArrayList();

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase1() {
        return null;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase2() {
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
        return true;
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
        return false;
    }

    public WorldCupQNorthAmerica(int year) {
        this.type = CompetitionType.WORLD_CUP_QUALIFICATION;
        this.id = "WC_QUALIFICATION_NORTH_AMERICA";
        this.year = year;
    }

    public void draw(List<Country> countries, Country host) {
        boolean z;
        this.worldCupHost = host;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(countries);
        if (arrayList.contains(host)) {
            arrayList.remove(host);
            z = true;
        } else {
            z = false;
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica.1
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
        int i = z ? 8 : 10;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList2.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
        Collections.shuffle(arrayList2);
        int i3 = i / 2;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, i3, 2);
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = new int[]{1, 26};
        }
        Week week = new Week("firstRound1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        for (int i5 = 0; i5 < i3; i5++) {
            week.getMatches().add(new Match(((Country) arrayList2.get(i5)).getNationalTeam(), ((Country) arrayList2.get(i5 + i3)).getNationalTeam(), this));
        }
        for (int i6 = 0; i6 < week.getMatches().size(); i6++) {
            week.getMatches().get(i6).setDayWeekAndYear(iArr[i6][0], (byte) iArr[i6][1], this.year);
            week.getMatches().get(i6).setVenue(week.getMatches().get(i6).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i6).getAwayTeam()));
        }
        this.knockoutPhase0.add(week);
        for (int i7 = 0; i7 < i3; i7++) {
            iArr[i7] = new int[]{1, 27};
        }
        Week week2 = new Week("firstRound2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        for (int i8 = 0; i8 < i3; i8++) {
            week2.getMatches().add(new Match(((Country) arrayList2.get(i8 + i3)).getNationalTeam(), ((Country) arrayList2.get(i8)).getNationalTeam(), this));
        }
        for (int i9 = 0; i9 < week2.getMatches().size(); i9++) {
            week2.getMatches().get(i9).setDayWeekAndYear(iArr[i9][0], (byte) iArr[i9][1], this.year);
            week2.getMatches().get(i9).setVenue(week2.getMatches().get(i9).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i9).getAwayTeam()));
        }
        this.knockoutPhase0.add(week2);
        int i10 = z ? 20 : 19;
        for (int i11 = 0; i11 < i10; i11++) {
            this.pot2.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
        for (int i12 = 0; i12 < 6; i12++) {
            this.pot1.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
    }

    public Draw initFirstGroupPhase() {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.pot2);
        for (int i = 0; i < this.knockoutPhase0.get(1).getMatches().size(); i++) {
            arrayList.add(this.knockoutPhase0.get(1).getMatches().get(i).getAdvancedTeam(this.knockoutPhase0.get(1).getRule()).getCountry());
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica.2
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
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList2.add(new ArrayList());
            int size = arrayList.size();
            for (int i3 = 0; i3 < Math.min(6, size); i3++) {
                arrayList2.get(i2).add((Country) arrayList.get(0));
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i2));
        }
        draw.setCompetitionId("WC_QUALIFICATION_NORTH_AMERICA");
        draw.setYear(this.year + 3);
        draw.setHost(this.worldCupHost);
        draw.setPots(arrayList2);
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 6, 4);
        for (int i4 = 0; i4 < 6; i4++) {
            for (int i5 = 0; i5 < 4; i5++) {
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

    public Draw initSecondGroupPhase() {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.pot1);
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getOrder(null).get(0).getTeam().getCountry());
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica.3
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
        for (int i = 0; i < 4; i++) {
            arrayList2.add(new ArrayList());
            int size = arrayList.size();
            for (int i2 = 0; i2 < Math.min(3, size); i2++) {
                arrayList2.get(i).add((Country) arrayList.get(0));
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i));
        }
        draw.setCompetitionId("WC_QUALIFICATION_NORTH_AMERICA");
        draw.setYear(this.year + 3);
        draw.setHost(this.worldCupHost);
        draw.setPots(arrayList2);
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 3, 4);
        for (int i3 = 0; i3 < 3; i3++) {
            for (int i4 = 0; i4 < 4; i4++) {
                if (!arrayList2.get(i4).isEmpty()) {
                    teamArr[i3][i4] = arrayList2.get(i4).get(0).getNationalTeam();
                    arrayList2.get(i4).remove(0);
                }
            }
        }
        initSecondSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initThirdGroupPhase() {
        int i;
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase2.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            List<CompetitionRecord> order = it.next().getOrder(null);
            while (i < 2) {
                arrayList.add(order.get(i).getTeam().getCountry());
                i++;
            }
        }
        Team[] teamArr = new Team[6];
        while (i < 6) {
            teamArr[i] = ((Country) arrayList.get(i)).getNationalTeam();
            i++;
        }
        initThirdSchedule(teamArr);
    }

    public void initFirstSchedule(Team[][] teams) {
        For4Teams2Rounds for4Teams2Rounds = new For4Teams2Rounds();
        int[] iArr = {1, 1, -1, -1, -1, -1, -1, -1};
        this.groupPhase1.add(new Group("A", Arrays.asList(teams[0]), getWeeksForFirstGroupPhase("A", for4Teams2Rounds, teams[0]), iArr));
        this.groupPhase1.add(new Group("B", Arrays.asList(teams[1]), getWeeksForFirstGroupPhase("B", for4Teams2Rounds, teams[1]), iArr));
        this.groupPhase1.add(new Group("C", Arrays.asList(teams[2]), getWeeksForFirstGroupPhase("C", for4Teams2Rounds, teams[2]), iArr));
        this.groupPhase1.add(new Group("D", Arrays.asList(teams[3]), getWeeksForFirstGroupPhase("D", for4Teams2Rounds, teams[3]), iArr));
        this.groupPhase1.add(new Group("E", Arrays.asList(teams[4]), getWeeksForFirstGroupPhase("E", for4Teams2Rounds, teams[4]), iArr));
        this.groupPhase1.add(new Group("F", Arrays.asList(teams[5]), getWeeksForFirstGroupPhase("F", for4Teams2Rounds, teams[5]), iArr));
    }

    public void initSecondSchedule(Team[][] teams) {
        For4Teams2Rounds for4Teams2Rounds = new For4Teams2Rounds();
        int[] iArr = {1, 2, -1, -1, -1, -1, -1, -1};
        this.groupPhase2.add(new Group("A", Arrays.asList(teams[0]), getWeeksForSecondGroupPhase("A", for4Teams2Rounds, teams[0]), iArr));
        this.groupPhase2.add(new Group("B", Arrays.asList(teams[1]), getWeeksForSecondGroupPhase("B", for4Teams2Rounds, teams[1]), iArr));
        this.groupPhase2.add(new Group("C", Arrays.asList(teams[2]), getWeeksForSecondGroupPhase("C", for4Teams2Rounds, teams[2]), iArr));
    }

    public void initThirdSchedule(Team[] teams) {
        this.groupPhase3.add(new Group("A", Arrays.asList(teams[0]), getWeeksForThirdGroupPhase("A", new For6Teams2Rounds(), teams), new int[]{1, 3, 4, 4, -1, -1, -1, -1}));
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
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 12, 2);
        iArr[0] = new int[]{6, 35};
        iArr[1] = new int[]{6, 35};
        iArr[2] = new int[]{3, 36};
        iArr[3] = new int[]{3, 36};
        iArr[4] = new int[]{6, 40};
        iArr[5] = new int[]{6, 40};
        iArr[6] = new int[]{3, 41};
        iArr[7] = new int[]{3, 41};
        iArr[8] = new int[]{6, 45};
        iArr[9] = new int[]{6, 45};
        iArr[10] = new int[]{2, 46};
        iArr[11] = new int[]{3, 46};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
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
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 12, 2);
        iArr[0] = new int[]{6, 23};
        iArr[1] = new int[]{6, 23};
        iArr[2] = new int[]{3, 24};
        iArr[3] = new int[]{3, 24};
        iArr[4] = new int[]{6, 36};
        iArr[5] = new int[]{6, 36};
        iArr[6] = new int[]{3, 37};
        iArr[7] = new int[]{3, 37};
        iArr[8] = new int[]{6, 41};
        iArr[9] = new int[]{6, 41};
        iArr[10] = new int[]{2, 42};
        iArr[11] = new int[]{3, 42};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year + 1);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    List<Week> getWeeksForThirdGroupPhase(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 30, 2);
        iArr[0] = new int[]{4, 6};
        iArr[1] = new int[]{4, 6};
        iArr[2] = new int[]{4, 6};
        iArr[3] = new int[]{6, 12};
        iArr[4] = new int[]{6, 12};
        iArr[5] = new int[]{6, 12};
        iArr[6] = new int[]{3, 13};
        iArr[7] = new int[]{3, 13};
        iArr[8] = new int[]{3, 13};
        iArr[9] = new int[]{6, 23};
        iArr[10] = new int[]{6, 23};
        iArr[11] = new int[]{6, 23};
        iArr[12] = new int[]{3, 24};
        iArr[13] = new int[]{3, 24};
        iArr[14] = new int[]{3, 24};
        iArr[15] = new int[]{3, 25};
        iArr[16] = new int[]{3, 25};
        iArr[17] = new int[]{3, 25};
        iArr[18] = new int[]{6, 36};
        iArr[19] = new int[]{6, 36};
        iArr[20] = new int[]{6, 36};
        iArr[21] = new int[]{3, 37};
        iArr[22] = new int[]{3, 37};
        iArr[23] = new int[]{3, 37};
        iArr[24] = new int[]{6, 41};
        iArr[25] = new int[]{6, 41};
        iArr[26] = new int[]{6, 41};
        iArr[27] = new int[]{3, 42};
        iArr[28] = new int[]{3, 42};
        iArr[29] = new int[]{3, 42};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 3) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year + 2);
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
        Iterator<Group> it3 = this.groupPhase3.iterator();
        while (it3.hasNext()) {
            arrayList.addAll(it3.next().getTodayMatches(time));
        }
        Iterator<Week> it4 = this.knockoutPhase0.iterator();
        while (it4.hasNext()) {
            arrayList.addAll(it4.next().getTodayMatches(time));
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
        Iterator<Group> it3 = this.groupPhase3.iterator();
        while (it3.hasNext()) {
            arrayList.addAll(it3.next().getMatches(dates, team));
        }
        Iterator<Week> it4 = this.knockoutPhase0.iterator();
        while (it4.hasNext()) {
            arrayList.addAll(it4.next().getMatches(dates, team));
        }
        return arrayList;
    }

    public void qualifyTeams(UserData ud) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 3; i++) {
            arrayList.add(this.groupPhase3.get(0).getOrder(null).get(i).getTeam());
        }
        ud.setNorthAmericaWCQualifiedTeams(arrayList);
    }

    public Team getTeamForPlayoff() {
        return this.groupPhase3.get(0).getOrder(null).get(3).getTeam();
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
    public List<Group> getGroupPhase3() {
        return this.groupPhase3;
    }
}
