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
import pl.mkrstudio.truefootballnm.objects.Stadium;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.Time;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Week;
import pl.mkrstudio.truefootballnm.objects.Zone;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class AfricaCup2021 extends Competition {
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

    public AfricaCup2021(int year, Country host) {
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP;
        this.id = "AFRICA_CUP";
        this.year = year;
        this.host = host;
    }

    public Draw draw(UserData ud, int year) {
        this.host = ud.getHost("AFRICA_CUP", year);
        Draw draw = new Draw();
        if (year == 2022) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("CMR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("SEN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("ALG").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("MLI").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("TUN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("BFA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("GUI").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("COM").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("GAB").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("GAM").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("EGY").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("GHA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("EQG").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("ZIM").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("CIV").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("MAR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("NGA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("BEN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("SDN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("MWI").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("ETH").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("MTN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("GNB").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("CPV").getNationalTeam());
            ud.setACQualifiedTeams(arrayList);
        }
        Collections.sort(ud.getACQualifiedTeams(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AfricaCup2021.1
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
            for (int i2 = 0; i2 < 6; i2++) {
                arrayList2.get(i).add(ud.getACQualifiedTeams().get(0).getCountry());
                ud.getACQualifiedTeams().remove(0);
            }
            Collections.shuffle(arrayList2.get(i));
        }
        draw.setCompetitionId("AFRICA_CUP");
        draw.setYear(year);
        draw.setHost(ud.getHost("AFRICA_CUP", year));
        draw.setPots(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (int i3 = 0; i3 < 6; i3++) {
            for (int i4 = 0; i4 < 4; i4++) {
                if (!arrayList2.get(i4).isEmpty()) {
                    arrayList3.add(arrayList2.get(i4).get(0).getNationalTeam());
                    arrayList2.get(i4).remove(0);
                }
            }
        }
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 6, 4);
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            teamArr[i5 / 4][i5 % 4] = (Team) arrayList3.get(i5);
        }
        initSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        For4Teams1Round for4Teams1Round = new For4Teams1Round();
        int[] iArr = {1, 2, 3, 3, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", for4Teams1Round, teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroup("B", for4Teams1Round, teams[1]), iArr));
        this.groupPhase.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroup("C", for4Teams1Round, teams[2]), iArr));
        this.groupPhase.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroup("D", for4Teams1Round, teams[3]), iArr));
        this.groupPhase.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroup("E", for4Teams1Round, teams[4]), iArr));
        this.groupPhase.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroup("F", for4Teams1Round, teams[5]), iArr));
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
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
        int[] iArr2 = new int[6];
        if (group.equals("A")) {
            iArr[0] = new int[]{6, 3};
            iArr[1] = new int[]{6, 3};
            iArr[2] = new int[]{2, 4};
            iArr[3] = new int[]{2, 4};
            iArr[4] = new int[]{5, 4};
            iArr[5] = new int[]{5, 4};
            iArr2[0] = 1;
            iArr2[1] = 2;
            iArr2[2] = 1;
            iArr2[3] = 2;
            iArr2[4] = 1;
            iArr2[5] = 2;
        } else if (group.equals("B")) {
            iArr[0] = new int[]{6, 3};
            iArr[1] = new int[]{6, 3};
            iArr[2] = new int[]{2, 4};
            iArr[3] = new int[]{2, 4};
            iArr[4] = new int[]{5, 4};
            iArr[5] = new int[]{5, 4};
            iArr2[0] = 3;
            iArr2[1] = 4;
            iArr2[2] = 3;
            iArr2[3] = 4;
            iArr2[4] = 3;
            iArr2[5] = 4;
        } else if (group.equals("C")) {
            iArr[0] = new int[]{7, 3};
            iArr[1] = new int[]{7, 3};
            iArr[2] = new int[]{3, 4};
            iArr[3] = new int[]{3, 4};
            iArr[4] = new int[]{6, 4};
            iArr[5] = new int[]{6, 4};
            iArr2[0] = 1;
            iArr2[1] = 2;
            iArr2[2] = 1;
            iArr2[3] = 2;
            iArr2[4] = 1;
            iArr2[5] = 2;
        } else if (group.equals("D")) {
            iArr[0] = new int[]{7, 3};
            iArr[1] = new int[]{7, 3};
            iArr[2] = new int[]{3, 4};
            iArr[3] = new int[]{3, 4};
            iArr[4] = new int[]{6, 4};
            iArr[5] = new int[]{6, 4};
            iArr2[0] = 3;
            iArr2[1] = 4;
            iArr2[2] = 3;
            iArr2[3] = 4;
            iArr2[4] = 3;
            iArr2[5] = 4;
        } else if (group.equals("E")) {
            iArr[0] = new int[]{1, 3};
            iArr[1] = new int[]{1, 3};
            iArr[2] = new int[]{4, 4};
            iArr[3] = new int[]{4, 4};
            iArr[4] = new int[]{7, 4};
            iArr[5] = new int[]{6, 4};
            iArr2[0] = 1;
            iArr2[1] = 2;
            iArr2[2] = 1;
            iArr2[3] = 2;
            iArr2[4] = 1;
            iArr2[5] = 2;
        } else if (group.equals("F")) {
            iArr[0] = new int[]{1, 3};
            iArr[1] = new int[]{1, 3};
            iArr[2] = new int[]{4, 4};
            iArr[3] = new int[]{4, 4};
            iArr[4] = new int[]{7, 4};
            iArr[5] = new int[]{6, 4};
            iArr2[0] = 3;
            iArr2[1] = 4;
            iArr2[2] = 3;
            iArr2[3] = 4;
            iArr2[4] = 3;
            iArr2[5] = 4;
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

    public void initRoundOf16() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int[] iArr = {1, 2, 3, 4, 1, 2, 3, 4};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 8, 2);
        iArr2[0] = new int[]{3, 5};
        iArr2[1] = new int[]{3, 5};
        iArr2[2] = new int[]{3, 5};
        iArr2[3] = new int[]{3, 5};
        iArr2[4] = new int[]{4, 5};
        iArr2[5] = new int[]{4, 5};
        iArr2[6] = new int[]{4, 5};
        iArr2[7] = new int[]{4, 5};
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getOrder(null).get(2));
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AfricaCup2021.2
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
        Week week = new Week("roundOf16");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.groupPhase.get(0).getOrder(null).get(1).getTeam(), this.groupPhase.get(2).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(3).getOrder(null).get(0).getTeam(), ((CompetitionRecord) arrayList.get(2)).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(1).getOrder(null).get(0).getTeam(), ((CompetitionRecord) arrayList.get(3)).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(5).getOrder(null).get(0).getTeam(), this.groupPhase.get(4).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(2).getOrder(null).get(0).getTeam(), ((CompetitionRecord) arrayList.get(0)).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(4).getOrder(null).get(0).getTeam(), this.groupPhase.get(3).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(0).getOrder(null).get(0).getTeam(), ((CompetitionRecord) arrayList.get(1)).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(1).getOrder(null).get(1).getTeam(), this.groupPhase.get(5).getOrder(null).get(1).getTeam(), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr2[i][0], (byte) iArr2[i][1], this.year);
            week.getMatches().get(i).setVenue(sortedStadiums.get(iArr[i] - 1));
        }
        this.knockoutPhase.add(week);
    }

    public void initQuarterFinals() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int[] iArr = {1, 2, 3, 4};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 4, 2);
        iArr2[0] = new int[]{7, 5};
        iArr2[1] = new int[]{7, 5};
        iArr2[2] = new int[]{1, 5};
        iArr2[3] = new int[]{1, 5};
        Week week = new Week("quarterfinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(4).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(5).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(2).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(6).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(3).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(7).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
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
        iArr2[0] = new int[]{4, 6};
        iArr2[1] = new int[]{5, 6};
        Week week = new Week("semifinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(1).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(1).getMatches().get(2).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(1).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(1).getMatches().get(3).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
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
        week.getMatches().add(new Match(this.knockoutPhase.get(2).getMatches().get(0).getLostTeam(this.knockoutPhase.get(1).getRule()), this.knockoutPhase.get(2).getMatches().get(1).getLostTeam(this.knockoutPhase.get(1).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(7, 6, this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(1));
        this.knockoutPhase.add(week);
    }

    public void initFinalMatch() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        Week week = new Week("finalMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(2).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this.knockoutPhase.get(2).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(1, 6, this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(0));
        this.knockoutPhase.add(week);
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public Country getHost() {
        return this.host;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase1() {
        return this.groupPhase;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase1() {
        return this.knockoutPhase;
    }
}
