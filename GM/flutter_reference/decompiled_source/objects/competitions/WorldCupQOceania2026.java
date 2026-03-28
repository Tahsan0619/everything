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
import pl.mkrstudio.truefootballnm.objects.Group;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.Time;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Week;
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class WorldCupQOceania2026 extends Competition {
    List<Group> groupPhase1 = new ArrayList();
    List<Team> teamsQualifiedToOceaniaCup = new ArrayList();
    List<Week> knockoutPhase1 = new ArrayList();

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

    public WorldCupQOceania2026(int year) {
        this.type = CompetitionType.WORLD_CUP_QUALIFICATION;
        this.id = "WC_QUALIFICATION_OCEANIA";
        this.year = year;
    }

    public void draw(List<Country> countries) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(countries);
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQOceania2026.1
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
        Team[][] teamArr = {new Team[5], new Team[6]};
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < 6; i++) {
            arrayList2.add(new ArrayList());
            int size = arrayList.size();
            for (int i2 = 0; i2 < Math.min(2, size); i2++) {
                ((List) arrayList2.get(i)).add((Country) arrayList.get(0));
                arrayList.remove(0);
            }
            Collections.shuffle((List) arrayList2.get(i));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            for (int i4 = 0; i4 < 5; i4++) {
                if (!((List) arrayList2.get(i4)).isEmpty()) {
                    teamArr[i3][i4] = ((Country) ((List) arrayList2.get(i4)).get(0)).getNationalTeam();
                    ((List) arrayList2.get(i4)).remove(0);
                }
            }
        }
        teamArr[1][5] = ((Country) ((List) arrayList2.get(5)).get(0)).getNationalTeam();
        initGroupSchedule(teamArr);
    }

    Team getNationalTeam(String code, List<Country> countries) {
        for (Country country : countries) {
            if (country.getCode().equals(code)) {
                return country.getNationalTeam();
            }
        }
        return null;
    }

    public void initGroupSchedule(Team[][] teams) {
        For5Teams1Round for5Teams1Round = new For5Teams1Round();
        For6Teams1Round for6Teams1Round = new For6Teams1Round();
        int[] iArr = {1, 2, -1, -1, -1, -1, -1, -1};
        this.groupPhase1.add(new Group("A", Arrays.asList(teams[0]), getWeeksForFirstGroupPhase("A", for5Teams1Round, teams[0]), iArr));
        this.groupPhase1.add(new Group("B", Arrays.asList(teams[1]), getWeeksForFirstGroupPhase("B", for6Teams1Round, teams[1]), iArr));
    }

    Team getNationalTeam(String code, Team[] teams) {
        for (Team team : teams) {
            if (team.getCountry().getCode().equals(code)) {
                return team;
            }
        }
        return null;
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
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 15, 2);
        if (teams.length == 5) {
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 10, 2);
            iArr2[0] = new int[]{3, 47};
            iArr2[1] = new int[]{3, 47};
            iArr2[2] = new int[]{6, 55};
            iArr2[3] = new int[]{6, 55};
            iArr2[4] = new int[]{3, 63};
            iArr2[5] = new int[]{3, 63};
            iArr2[6] = new int[]{6, 74};
            iArr2[7] = new int[]{6, 74};
            iArr2[8] = new int[]{3, 89};
            iArr2[9] = new int[]{3, 89};
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                    int i5 = (i3 * 2) + i4;
                    ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr2[i5][0], (byte) iArr2[i5][1], this.year);
                    ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getNationalStadium());
                }
            }
        } else if (teams.length == 6) {
            iArr[0] = new int[]{3, 47};
            iArr[1] = new int[]{3, 47};
            iArr[2] = new int[]{3, 47};
            iArr[3] = new int[]{6, 55};
            iArr[4] = new int[]{6, 55};
            iArr[5] = new int[]{6, 55};
            iArr[6] = new int[]{3, 63};
            iArr[7] = new int[]{3, 63};
            iArr[8] = new int[]{3, 63};
            iArr[9] = new int[]{6, 74};
            iArr[10] = new int[]{6, 74};
            iArr[11] = new int[]{6, 74};
            iArr[12] = new int[]{3, 89};
            iArr[13] = new int[]{3, 89};
            iArr[14] = new int[]{3, 89};
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                for (int i7 = 0; i7 < ((Week) arrayList.get(i6)).getMatches().size(); i7++) {
                    int i8 = (i6 * 3) + i7;
                    ((Week) arrayList.get(i6)).getMatches().get(i7).setDayWeekAndYear(iArr[i8][0], (byte) iArr[i8][1], this.year);
                    ((Week) arrayList.get(i6)).getMatches().get(i7).setVenue(((Week) arrayList.get(i6)).getMatches().get(i7).getHomeTeam().getCountry().getNationalStadium());
                }
            }
        }
        return arrayList;
    }

    public Team getTeamForOceaniaCup() {
        return this.groupPhase1.get(0).getOrder(null).get(0).getTeam();
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Match> getTodayMatches(Time time) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getTodayMatches(time));
        }
        Iterator<Week> it2 = this.knockoutPhase1.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().getTodayMatches(time));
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
        Iterator<Week> it2 = this.knockoutPhase1.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().getMatches(dates, team));
        }
        return arrayList;
    }

    public void initKnockoutPhase() {
        Team team = this.groupPhase1.get(0).getOrder(null).get(0).getTeam();
        Team team2 = this.groupPhase1.get(0).getOrder(null).get(1).getTeam();
        Team team3 = this.groupPhase1.get(1).getOrder(null).get(0).getTeam();
        Team team4 = this.groupPhase1.get(1).getOrder(null).get(1).getTeam();
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 2, 2);
        iArr[0] = new int[]{6, 41};
        iArr[1] = new int[]{6, 41};
        Week week = new Week("playOff1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(team2, team3, this));
        week.getMatches().add(new Match(team4, team, this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr[i][0], (byte) iArr[i][1], this.year + 1);
            week.getMatches().get(i).setVenue(week.getMatches().get(i).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i).getAwayTeam()));
        }
        this.knockoutPhase1.add(week);
        iArr[0] = new int[]{3, 42};
        iArr[1] = new int[]{3, 42};
        Week week2 = new Week("playOff2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        week2.getMatches().add(new Match(team3, team2, this));
        week2.getMatches().add(new Match(team, team4, this));
        for (int i2 = 0; i2 < week2.getMatches().size(); i2++) {
            week2.getMatches().get(i2).setDayWeekAndYear(iArr[i2][0], (byte) iArr[i2][1], this.year + 1);
            week2.getMatches().get(i2).setVenue(week2.getMatches().get(i2).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i2).getAwayTeam()));
        }
        this.knockoutPhase1.add(week2);
    }

    public void initFinalGame() {
        Team advancedTeam = this.knockoutPhase1.get(1).getMatches().get(0).getAdvancedTeam(this.knockoutPhase1.get(1).getRule());
        Team advancedTeam2 = this.knockoutPhase1.get(1).getMatches().get(1).getAdvancedTeam(this.knockoutPhase1.get(1).getRule());
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 1, 2);
        iArr[0] = new int[]{3, 43};
        Week week = new Week("playOff1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(advancedTeam2, advancedTeam, this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr[i][0], (byte) iArr[i][1], this.year + 1);
            week.getMatches().get(i).setVenue(week.getMatches().get(i).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i).getAwayTeam()));
        }
        this.knockoutPhase1.add(week);
        iArr[0] = new int[]{6, 43};
        Week week2 = new Week("playOff2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        week2.getMatches().add(new Match(advancedTeam, advancedTeam2, this));
        for (int i2 = 0; i2 < week2.getMatches().size(); i2++) {
            week2.getMatches().get(i2).setDayWeekAndYear(iArr[i2][0], (byte) iArr[i2][1], this.year + 1);
            week2.getMatches().get(i2).setVenue(week2.getMatches().get(i2).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i2).getAwayTeam()));
        }
        this.knockoutPhase1.add(week2);
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public int getCurrentGroupOrWeek(Country chosenCountry) {
        if (this.currentWeek < 6) {
            return this.currentWeek;
        }
        return 0;
    }

    public Team getTeamForPlayoff() {
        return this.knockoutPhase1.get(3).getMatches().get(0).getLostTeam(this.knockoutPhase1.get(3).getRule());
    }

    public void qualifyTeams(UserData ud) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.knockoutPhase1.get(3).getMatches().get(0).getAdvancedTeam(this.knockoutPhase1.get(3).getRule()));
        ud.setOceaniaWCQQualifiedTeams(arrayList);
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase1() {
        return this.groupPhase1;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase1() {
        return this.knockoutPhase1;
    }

    public List<Team> getTeamsQualifiedToOceaniaCup() {
        return this.teamsQualifiedToOceaniaCup;
    }

    public void setTeamsQualifiedToOceaniaCup(List<Team> teamsQualifiedToOceaniaCup) {
        this.teamsQualifiedToOceaniaCup = teamsQualifiedToOceaniaCup;
    }
}
