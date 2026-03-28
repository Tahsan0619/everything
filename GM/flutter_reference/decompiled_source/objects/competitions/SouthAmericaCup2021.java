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
import pl.mkrstudio.truefootballnm.objects.Zone;
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class SouthAmericaCup2021 extends Competition {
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

    public SouthAmericaCup2021(int year, Country host) {
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP;
        this.id = "SOUTH_AMERICA_CUP";
        this.year = year;
        this.host = host;
    }

    public Draw draw(UserData ud, int year) {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        Iterator<Country> it = Zone.getZoneWithId(2, ud.getZones()).getCountries().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.SouthAmericaCup2021.1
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
        for (int i = 0; i < 5; i++) {
            arrayList2.add(new ArrayList());
            for (int i2 = 0; i2 < 2; i2++) {
                arrayList2.get(i).add((Country) arrayList.get(0));
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i));
        }
        draw.setCompetitionId("SOUTH_AMERICA_CUP");
        draw.setYear(year);
        draw.setHost(ud.getHost("SOUTH_AMERICA_CUP", year));
        draw.setPots(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        if (year == 2021) {
            arrayList3.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("ARG").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("BOL").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("URU").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("CHI").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("PAR").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("BRA").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("COL").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("VEN").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("ECU").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("PER").getNationalTeam());
        } else {
            for (int i3 = 0; i3 < 2; i3++) {
                for (int i4 = 0; i4 < 5; i4++) {
                    if (!arrayList2.get(i4).isEmpty()) {
                        arrayList3.add(arrayList2.get(i4).get(0).getNationalTeam());
                        arrayList2.get(i4).remove(0);
                    }
                }
            }
        }
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 2, 5);
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            teamArr[i5 / 5][i5 % 5] = (Team) arrayList3.get(i5);
        }
        initSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        For5Teams1Round for5Teams1Round = new For5Teams1Round();
        int[] iArr = {1, 4, -1, -1, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", for5Teams1Round, teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroup("B", for5Teams1Round, teams[1]), iArr));
    }

    List<Week> getWeeksForGroup(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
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
            iArr[0] = new int[]{1, 23};
            iArr[1] = new int[]{1, 23};
            iArr[2] = new int[]{5, 24};
            iArr[3] = new int[]{5, 24};
            iArr[4] = new int[]{1, 24};
            iArr[5] = new int[]{1, 24};
            iArr[6] = new int[]{4, 25};
            iArr[7] = new int[]{4, 25};
            iArr[8] = new int[]{1, 25};
            iArr[9] = new int[]{1, 25};
            iArr2[0] = 1;
            iArr2[1] = 3;
            iArr2[2] = 3;
            iArr2[3] = 2;
            iArr2[4] = 3;
            iArr2[5] = 1;
            iArr2[6] = 2;
            iArr2[7] = 4;
            iArr2[8] = 1;
            iArr2[9] = 4;
        } else if (group.equals("B")) {
            iArr[0] = new int[]{2, 24};
            iArr[1] = new int[]{2, 24};
            iArr[2] = new int[]{6, 24};
            iArr[3] = new int[]{6, 24};
            iArr[4] = new int[]{2, 25};
            iArr[5] = new int[]{2, 25};
            iArr[6] = new int[]{5, 26};
            iArr[7] = new int[]{5, 26};
            iArr[8] = new int[]{2, 26};
            iArr[9] = new int[]{2, 26};
            iArr2[0] = 2;
            iArr2[1] = 4;
            iArr2[2] = 1;
            iArr2[3] = 4;
            iArr2[4] = 2;
            iArr2[5] = 4;
            iArr2[6] = 1;
            iArr2[7] = 3;
            iArr2[8] = 2;
            iArr2[9] = 3;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(sortedStadiums.get(iArr2[i5] - 1));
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

    public void initQuarterFinals() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int[] iArr = {1, 2, 3, 4};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 4, 2);
        iArr2[0] = new int[]{6, 26};
        iArr2[1] = new int[]{6, 26};
        iArr2[2] = new int[]{7, 26};
        iArr2[3] = new int[]{7, 26};
        Week week = new Week("quarterfinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.groupPhase.get(0).getOrder(null).get(0).getTeam(), this.groupPhase.get(1).getOrder(null).get(3).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(0).getOrder(null).get(1).getTeam(), this.groupPhase.get(1).getOrder(null).get(2).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(1).getOrder(null).get(1).getTeam(), this.groupPhase.get(0).getOrder(null).get(2).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(1).getOrder(null).get(0).getTeam(), this.groupPhase.get(0).getOrder(null).get(3).getTeam(), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr2[i][0], (byte) iArr2[i][1], this.year);
            week.getMatches().get(i).setVenue(sortedStadiums.get(iArr[i] - 1));
        }
        this.knockoutPhase.add(week);
    }

    public void initSemiFinals() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int[] iArr = {1, 2};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 2, 2);
        iArr2[0] = new int[]{2, 27};
        iArr2[1] = new int[]{3, 27};
        Week week = new Week("semifinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(2).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(3).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr2[i][0], (byte) iArr2[i][1], this.year);
            week.getMatches().get(i).setVenue(sortedStadiums.get(iArr[i] - 1));
        }
        this.knockoutPhase.add(week);
    }

    public void init3rdPlaceMatch() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        Week week = new Week("thirdPlaceMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(1).getMatches().get(0).getLostTeam(this.knockoutPhase.get(1).getRule()), this.knockoutPhase.get(1).getMatches().get(1).getLostTeam(this.knockoutPhase.get(1).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(6, 27, this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(1));
        this.knockoutPhase.add(week);
    }

    public void initFinalMatch() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        Week week = new Week("finalMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(1).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this.knockoutPhase.get(1).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(7, 27, this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(0));
        this.knockoutPhase.add(week);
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
