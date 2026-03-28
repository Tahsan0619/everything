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
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class OceaniaCup2021 extends Competition {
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

    public OceaniaCup2021(int year, Country host) {
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP;
        this.id = "OCEANIA_CUP";
        this.year = year;
        this.host = host;
    }

    public Draw draw(UserData ud, int year) {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        OceaniaCupQ2021 oceaniaCupQ2021 = (OceaniaCupQ2021) ud.getCurrentCompetitionById("OCEANIA_CUP_QUALIFICATION");
        arrayList.addAll(oceaniaCupQ2021.getTeamsQualifiedToOceaniaCup());
        arrayList.add(oceaniaCupQ2021.getTeamForOceaniaCup());
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.OceaniaCup2021.1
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
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < 4; i++) {
            arrayList2.add(new ArrayList());
            for (int i2 = 0; i2 < 2; i2++) {
                arrayList2.get(i).add(((Team) arrayList.get(0)).getCountry());
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i));
        }
        draw.setCompetitionId("OCEANIA_CUP");
        draw.setYear(year);
        draw.setHost(ud.getHost("OCEANIA_CUP", year));
        draw.setPots(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (int i3 = 0; i3 < 2; i3++) {
            for (int i4 = 0; i4 < 4; i4++) {
                if (!arrayList2.get(i4).isEmpty()) {
                    arrayList3.add(arrayList2.get(i4).get(0).getNationalTeam());
                    arrayList2.get(i4).remove(0);
                }
            }
        }
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 2, 4);
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            teamArr[i5 / 4][i5 % 4] = (Team) arrayList3.get(i5);
        }
        initSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        For4Teams1Round for4Teams1Round = new For4Teams1Round();
        int[] iArr = {1, 2, -1, -1, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", for4Teams1Round, teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroup("B", for4Teams1Round, teams[1]), iArr));
    }

    List<Week> getWeeksForGroup(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        Stadium stadium = this.host.getSortedStadiums().get(0);
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
        if (group.equals("A")) {
            iArr[0] = new int[]{6, 22};
            iArr[1] = new int[]{6, 22};
            iArr[2] = new int[]{1, 22};
            iArr[3] = new int[]{1, 22};
            iArr[4] = new int[]{3, 23};
            iArr[5] = new int[]{3, 23};
        } else if (group.equals("B")) {
            iArr[0] = new int[]{7, 22};
            iArr[1] = new int[]{7, 22};
            iArr[2] = new int[]{2, 23};
            iArr[3] = new int[]{2, 23};
            iArr[4] = new int[]{4, 23};
            iArr[5] = new int[]{4, 23};
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(stadium);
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
        Stadium stadium = this.host.getSortedStadiums().get(0);
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 2, 2);
        iArr[0] = new int[]{6, 23};
        iArr[1] = new int[]{6, 23};
        Week week = new Week("semifinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.groupPhase.get(0).getOrder(null).get(0).getTeam(), this.groupPhase.get(1).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(1).getOrder(null).get(0).getTeam(), this.groupPhase.get(0).getOrder(null).get(1).getTeam(), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr[i][0], (byte) iArr[i][1], this.year);
            week.getMatches().get(i).setVenue(stadium);
        }
        this.knockoutPhase.add(week);
    }

    public void init3rdPlaceMatch() {
        Stadium stadium = this.host.getSortedStadiums().get(0);
        Week week = new Week("thirdPlaceMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getLostTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(1).getLostTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(1, 23, this.year);
        week.getMatches().get(0).setVenue(stadium);
        this.knockoutPhase.add(week);
    }

    public void initFinalMatch() {
        Stadium stadium = this.host.getSortedStadiums().get(0);
        Week week = new Week("finalMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(1, 23, this.year);
        week.getMatches().get(0).setVenue(stadium);
        this.knockoutPhase.add(week);
    }

    public void qualifyTeams(UserData ud) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.knockoutPhase.get(0).getMatches().get(0).getHomeTeam());
        arrayList.add(this.knockoutPhase.get(0).getMatches().get(1).getHomeTeam());
        arrayList.add(this.knockoutPhase.get(0).getMatches().get(0).getAwayTeam());
        arrayList.add(this.knockoutPhase.get(0).getMatches().get(1).getAwayTeam());
        arrayList.add(this.groupPhase.get(0).getOrder(null).get(2).getTeam());
        arrayList.add(this.groupPhase.get(1).getOrder(null).get(2).getTeam());
        ud.setOceaniaWCQQualifiedTeams(arrayList);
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
