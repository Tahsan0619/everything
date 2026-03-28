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
import pl.mkrstudio.truefootballnm.objects.Zone;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes.dex */
public class EastAsiaCupQ2021 extends Competition {
    List<Group> groupPhase1 = new ArrayList();
    List<Group> groupPhase2 = new ArrayList();
    List<Team> qualifiedTeams = new ArrayList();
    List<Team> secondGroupPhaseTeams = new ArrayList();

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public int getCurrentGroupOrWeek(Country chosenCountry) {
        return 0;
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

    public EastAsiaCupQ2021(int year) {
        this.type = CompetitionType.REGIONAL_CUP_QUALIFICATION;
        this.id = "EAST_ASIA_CUP_QUALIFICATION";
        this.year = year;
    }

    public void draw(UserData ud, int year) {
        ArrayList arrayList = new ArrayList();
        Iterator<Country> it = Zone.getZoneWithId(14, ud.getZones()).getCountries().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.EastAsiaCupQ2021.1
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Country country = (Country) o1;
                Country country2 = (Country) o2;
                if (country.getRankingPoints() > country2.getRankingPoints()) {
                    return 1;
                }
                return country.getRankingPoints() < country2.getRankingPoints() ? -1 : 0;
            }
        });
        Team[] teamArr = new Team[4];
        for (int i = 0; i < arrayList.size(); i++) {
            if (i < 4) {
                teamArr[i] = ((Country) arrayList.get(i)).getNationalTeam();
            } else if (i < 7) {
                this.secondGroupPhaseTeams.add(((Country) arrayList.get(i)).getNationalTeam());
            } else {
                this.qualifiedTeams.add(((Country) arrayList.get(i)).getNationalTeam());
            }
        }
        initFirstSchedule(teamArr);
    }

    public void initSecondGroupPhase() {
        this.secondGroupPhaseTeams.add(this.groupPhase1.get(0).getOrder(null).get(0).getTeam());
        Team[] teamArr = new Team[4];
        for (int i = 0; i < 4; i++) {
            teamArr[i] = this.secondGroupPhaseTeams.get(i);
        }
        initSecondSchedule(teamArr);
    }

    public void initFirstSchedule(Team[] teams) {
        For4Teams1Round for4Teams1Round = new For4Teams1Round();
        this.groupPhase1.add(new Group("A", Arrays.asList(teams), getWeeksForFirstGroup("A", for4Teams1Round, teams), new int[]{1, 1, -1, -1, -1, -1, -1, -1}));
    }

    public void initSecondSchedule(Team[] teams) {
        For4Teams1Round for4Teams1Round = new For4Teams1Round();
        this.groupPhase2.add(new Group("A (2)", Arrays.asList(teams), getWeeksForSecondGroup("A (2)", for4Teams1Round, teams), new int[]{1, 1, -1, -1, -1, -1, -1, -1}));
    }

    List<Week> getWeeksForFirstGroup(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        Stadium nationalStadium = teams[0].getCountry().getNationalStadium();
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
        iArr[0] = new int[]{5, 29};
        iArr[1] = new int[]{5, 29};
        iArr[2] = new int[]{7, 29};
        iArr[3] = new int[]{7, 29};
        iArr[4] = new int[]{2, 30};
        iArr[5] = new int[]{2, 30};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(nationalStadium);
            }
        }
        return arrayList;
    }

    List<Week> getWeeksForSecondGroup(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        Stadium nationalStadium = teams[0].getCountry().getNationalStadium();
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
        iArr[0] = new int[]{1, 30};
        iArr[1] = new int[]{1, 30};
        iArr[2] = new int[]{4, 31};
        iArr[3] = new int[]{4, 31};
        iArr[4] = new int[]{7, 31};
        iArr[5] = new int[]{7, 31};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(nationalStadium);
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

    public void qualifyTeams(UserData ud) {
        this.qualifiedTeams.add(this.groupPhase2.get(0).getOrder(null).get(0).getTeam());
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase1() {
        return this.groupPhase1;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase2() {
        return this.groupPhase2;
    }

    public List<Team> getQualifiedTeams() {
        return this.qualifiedTeams;
    }

    public void setQualifiedTeams(List<Team> qualifiedTeams) {
        this.qualifiedTeams = qualifiedTeams;
    }
}
