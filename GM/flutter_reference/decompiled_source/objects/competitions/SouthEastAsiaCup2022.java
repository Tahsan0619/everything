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
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.Draw;
import pl.mkrstudio.truefootballnm.objects.Group;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Stadium;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.Time;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Week;
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class SouthEastAsiaCup2022 extends Competition {
    Country host;
    List<Group> groupPhase = new ArrayList();
    List<Week> knockoutPhase = new ArrayList();

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public int getCurrentGroupOrWeek(Country chosenCountry) {
        return 0;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase2() {
        return null;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase3() {
        return null;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase0() {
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
        return false;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasGroupPhase3() {
        return false;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase0() {
        return false;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase1() {
        return true;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase2() {
        return false;
    }

    public SouthEastAsiaCup2022(int year, Country host) {
        this.type = CompetitionType.REGIONAL_CUP;
        this.id = "SOUTH_EAST_ASIA_CUP";
        this.year = year;
        this.host = host;
    }

    public Draw draw(UserData ud, int year, List<Team> teams) {
        Draw draw = new Draw();
        Collections.sort(teams, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCup2022.1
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
        ArrayList arrayList = new ArrayList();
        if (year > 2022) {
            teams.remove(this.host.getNationalTeam());
            int i = 0;
            while (i < 5) {
                arrayList.add(new ArrayList());
                int i2 = i == 0 ? 1 : 2;
                for (int i3 = 0; i3 < i2; i3++) {
                    arrayList.get(i).add(teams.get(0).getCountry());
                    teams.remove(0);
                }
                Collections.shuffle(arrayList.get(i));
                if (i == 0) {
                    arrayList.get(i).add(0, this.host);
                }
                i++;
            }
        } else {
            for (int i4 = 0; i4 < 5; i4++) {
                arrayList.add(new ArrayList());
                for (int i5 = 0; i5 < 2; i5++) {
                    arrayList.get(i4).add(teams.get(0).getCountry());
                    teams.remove(0);
                }
                Collections.shuffle(arrayList.get(i4));
            }
        }
        draw.setCompetitionId("SOUTH_EAST_ASIA_CUP");
        draw.setYear(year);
        draw.setHost(ud.getHost("SOUTH_EAST_ASIA_CUP", year));
        draw.setPots(arrayList);
        teams.clear();
        for (int i6 = 0; i6 < 2; i6++) {
            for (int i7 = 0; i7 < 5; i7++) {
                if (!arrayList.get(i7).isEmpty()) {
                    teams.add(arrayList.get(i7).get(0).getNationalTeam());
                    arrayList.get(i7).remove(0);
                }
            }
        }
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 2, 5);
        for (int i8 = 0; i8 < teams.size(); i8++) {
            teamArr[i8 / 5][i8 % 5] = teams.get(i8);
        }
        initSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        For5Teams1Round for5Teams1Round = new For5Teams1Round();
        int[] iArr = {1, 2, -1, -1, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", for5Teams1Round, teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroup("B", for5Teams1Round, teams[1]), iArr));
    }

    List<Week> getWeeksForGroup(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        List<Stadium> arrayList2 = new ArrayList<>();
        if (this.year > 2022) {
            arrayList2 = this.host.getSortedStadiums();
        }
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 10, 2);
        int[] iArr2 = new int[10];
        if (group.equals("A")) {
            iArr[0] = new int[]{5, 51, this.year};
            iArr[1] = new int[]{5, 51, this.year};
            iArr[2] = new int[]{2, 52, this.year};
            iArr[3] = new int[]{2, 52, this.year};
            iArr[4] = new int[]{6, 52, this.year};
            iArr[5] = new int[]{6, 52, this.year};
            iArr[6] = new int[]{3, 1, this.year + 1};
            iArr[7] = new int[]{3, 1, this.year + 1};
            iArr[8] = new int[]{7, 1, this.year + 1};
            iArr[9] = new int[]{7, 1, this.year + 1};
            iArr2[0] = 1;
            iArr2[1] = 1;
            iArr2[2] = 1;
            iArr2[3] = 1;
            iArr2[4] = 1;
            iArr2[5] = 1;
            iArr2[6] = 1;
            iArr2[7] = 1;
            iArr2[8] = 1;
            iArr2[9] = 1;
        } else if (group.equals("B")) {
            iArr[0] = new int[]{6, 51, this.year};
            iArr[1] = new int[]{6, 51, this.year};
            iArr[2] = new int[]{3, 52, this.year};
            iArr[3] = new int[]{3, 52, this.year};
            iArr[4] = new int[]{7, 52, this.year};
            iArr[5] = new int[]{7, 52, this.year};
            iArr[6] = new int[]{4, 1, this.year + 1};
            iArr[7] = new int[]{4, 1, this.year + 1};
            iArr[8] = new int[]{1, 1, this.year + 1};
            iArr[9] = new int[]{1, 1, this.year + 1};
            iArr2[0] = 2;
            iArr2[1] = 2;
            iArr2[2] = 2;
            iArr2[3] = 2;
            iArr2[4] = 2;
            iArr2[5] = 2;
            iArr2[6] = 2;
            iArr2[7] = 2;
            iArr2[8] = 2;
            iArr2[9] = 2;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], iArr[i5][2]);
                if (this.year > 2022) {
                    ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(arrayList2.get(iArr2[i5] - 1));
                } else {
                    ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getNationalStadium());
                }
            }
        }
        return arrayList;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Match> getTodayMatches(Time time) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getTodayMatches(time));
        }
        Iterator<Week> it2 = this.knockoutPhase.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().getTodayMatches(time));
        }
        return arrayList;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Match> getMatches(List<String> dates, Team team) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getMatches(dates, team));
        }
        Iterator<Week> it2 = this.knockoutPhase.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().getMatches(dates, team));
        }
        return arrayList;
    }

    public void initSemiFinals() {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 4, 2);
        iArr[0] = new int[]{4, 2};
        iArr[1] = new int[]{5, 2};
        iArr[2] = new int[]{1, 2};
        iArr[3] = new int[]{2, 3};
        Week week = new Week("semifinals");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.groupPhase.get(0).getOrder(null).get(1).getTeam(), this.groupPhase.get(1).getOrder(null).get(0).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(1).getOrder(null).get(1).getTeam(), this.groupPhase.get(0).getOrder(null).get(0).getTeam(), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr[i][0], (byte) iArr[i][1], this.year + 1);
            week.getMatches().get(i).setVenue(week.getMatches().get(i).getHomeTeam().getCountry().getNationalStadium());
        }
        this.knockoutPhase.add(week);
        Week week2 = new Week("semifinals");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        week2.getMatches().add(new Match(this.groupPhase.get(1).getOrder(null).get(0).getTeam(), this.groupPhase.get(0).getOrder(null).get(1).getTeam(), this));
        week2.getMatches().add(new Match(this.groupPhase.get(0).getOrder(null).get(0).getTeam(), this.groupPhase.get(1).getOrder(null).get(1).getTeam(), this));
        for (int i2 = 0; i2 < week2.getMatches().size(); i2++) {
            int i3 = i2 + 2;
            week2.getMatches().get(i2).setDayWeekAndYear(iArr[i3][0], (byte) iArr[i3][1], this.year + 1);
            week2.getMatches().get(i2).setVenue(week2.getMatches().get(i2).getHomeTeam().getCountry().getNationalStadium());
        }
        this.knockoutPhase.add(week2);
    }

    public void initFinalMatches() {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 2, 2);
        iArr[0] = new int[]{5, 3};
        iArr[1] = new int[]{1, 3};
        Week week = new Week("final1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(1).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this.knockoutPhase.get(1).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr[i][0], (byte) iArr[i][1], this.year + 1);
            week.getMatches().get(i).setVenue(week.getMatches().get(i).getHomeTeam().getCountry().getNationalStadium());
        }
        this.knockoutPhase.add(week);
        Week week2 = new Week("final2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        week2.getMatches().add(new Match(this.knockoutPhase.get(1).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this.knockoutPhase.get(1).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this));
        int i2 = 0;
        while (i2 < week2.getMatches().size()) {
            int i3 = i2 + 1;
            week2.getMatches().get(i2).setDayWeekAndYear(iArr[i3][0], (byte) iArr[i3][1], this.year + 1);
            week2.getMatches().get(i2).setVenue(week2.getMatches().get(i2).getHomeTeam().getCountry().getNationalStadium());
            i2 = i3;
        }
        this.knockoutPhase.add(week2);
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase1() {
        return this.groupPhase;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase1() {
        return this.knockoutPhase;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public Country getHost() {
        return this.host;
    }
}
