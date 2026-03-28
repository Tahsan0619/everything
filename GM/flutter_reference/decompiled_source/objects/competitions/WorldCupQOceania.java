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
import pl.mkrstudio.truefootballnm.objects.Stadium;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.Time;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Week;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class WorldCupQOceania extends Competition {
    List<Group> groupPhase1 = new ArrayList();
    List<Group> groupPhase2 = new ArrayList();
    List<Team> teamsQualifiedToOceaniaCup = new ArrayList();
    List<Team> secondRoundTeams = new ArrayList();

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase3() {
        return null;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase0() {
        return null;
    }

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
        return false;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase0() {
        return false;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase1() {
        return false;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase2() {
        return false;
    }

    public WorldCupQOceania(int year) {
        this.type = CompetitionType.WORLD_CUP_QUALIFICATION;
        this.id = "WC_QUALIFICATION_OCEANIA";
        this.year = year;
    }

    public void draw(List<Country> countries) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(countries);
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQOceania.1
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
            arrayList2.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
        for (int i2 = 0; i2 < 7; i2++) {
            this.teamsQualifiedToOceaniaCup.add(((Country) arrayList.get(arrayList.size() - 1)).getNationalTeam());
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
        Team[] teamArr = new Team[4];
        for (int i3 = 0; i3 < 4; i3++) {
            teamArr[i3] = ((Country) arrayList2.get(i3)).getNationalTeam();
        }
        initFirstSchedule(teamArr);
    }

    public void initFirstSchedule(Team[] teams) {
        this.groupPhase1.add(new Group("A", Arrays.asList(teams[0]), getWeeksForFirstGroupPhase("A", new For4Teams1Round(), teams), new int[]{1, 1, -1, -1, -1, -1, -1, -1}));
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
        Stadium stadium = ((Week) arrayList.get(0)).getMatches().get(0).getHomeTeam().getCountry().getStadiums().get(0);
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
        iArr[0] = new int[]{3, 47};
        iArr[1] = new int[]{3, 47};
        iArr[2] = new int[]{5, 47};
        iArr[3] = new int[]{5, 47};
        iArr[4] = new int[]{7, 47};
        iArr[5] = new int[]{7, 47};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(stadium);
            }
        }
        return arrayList;
    }

    public void initSecondGroupPhase(UserData ud) {
        ArrayList arrayList = new ArrayList();
        Iterator<Team> it = ud.getOceaniaWCQQualifiedTeams().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getCountry());
        }
        Team[] teamArr = new Team[4];
        for (int i = 0; i < 4; i++) {
            teamArr[i] = ((Country) arrayList.get(i)).getNationalTeam();
        }
        initSecondSchedule(teamArr);
    }

    public void initSecondSchedule(Team[] teams) {
        For4Teams2Rounds for4Teams2Rounds = new For4Teams2Rounds();
        this.groupPhase2.add(new Group("A (2)", Arrays.asList(teams), getWeeksForSecondGroupPhase("A (2)", for4Teams2Rounds, teams), new int[]{1, 1, -1, -1, -1, -1, -1, -1}));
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
        iArr[0] = new int[]{6, 36};
        iArr[1] = new int[]{6, 36};
        iArr[2] = new int[]{3, 37};
        iArr[3] = new int[]{3, 37};
        iArr[4] = new int[]{6, 41};
        iArr[5] = new int[]{6, 41};
        iArr[6] = new int[]{3, 42};
        iArr[7] = new int[]{3, 42};
        iArr[8] = new int[]{6, 64};
        iArr[9] = new int[]{6, 64};
        iArr[10] = new int[]{3, 65};
        iArr[11] = new int[]{3, 65};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year + 1);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    public Team getTeamForOceaniaCup() {
        return this.groupPhase1.get(0).getOrder(null).get(0).getTeam();
    }

    public Team getTeamForPlayoff() {
        return this.groupPhase2.get(0).getOrder(null).get(0).getTeam();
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
        return arrayList;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public int getCurrentGroupOrWeek(Country chosenCountry) {
        if (this.currentWeek < 6) {
            return this.currentWeek;
        }
        return 0;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase1() {
        return this.groupPhase1;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase2() {
        return this.groupPhase2;
    }

    public List<Team> getSecondRoundTeams() {
        return this.secondRoundTeams;
    }

    public void setSecondRoundTeams(List<Team> secondRoundTeams) {
        this.secondRoundTeams = secondRoundTeams;
    }

    public List<Team> getTeamsQualifiedToOceaniaCup() {
        return this.teamsQualifiedToOceaniaCup;
    }

    public void setTeamsQualifiedToOceaniaCup(List<Team> teamsQualifiedToOceaniaCup) {
        this.teamsQualifiedToOceaniaCup = teamsQualifiedToOceaniaCup;
    }
}
