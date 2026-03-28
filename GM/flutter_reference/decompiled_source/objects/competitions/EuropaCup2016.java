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
public class EuropaCup2016 extends Competition {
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

    public EuropaCup2016(int year, Country host) {
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP;
        this.id = "EUROPA_CUP";
        this.year = year;
        this.host = host;
    }

    public Draw draw(UserData ud, int year) {
        this.host = ud.getHost("EUROPA_CUP", year);
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        if (year == 2016) {
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("FRA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ROM").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ALB").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("SUI").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("WAL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("SVK").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ENG").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("RUS").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("POL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("NIR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("GER").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("UKR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("TUR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("CRO").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ESP").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("CZE").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("IRL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("SWE").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("BEL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ITA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("AUT").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("HUN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("POR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ISL").getNationalTeam());
        } else {
            System.out.println("EC QUALIFIED TEAMS!!!!");
            for (int i = 0; i < ud.getECQualifiedTeams().size(); i++) {
                System.out.println(ud.getECQualifiedTeams().get(i).getCountry().getCode());
            }
            Collections.sort(ud.getECQualifiedTeams(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.EuropaCup2016.1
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
            int i2 = 0;
            while (true) {
                if (i2 >= 4) {
                    break;
                }
                arrayList2.add(new ArrayList());
                int i3 = i2 == 0 ? 5 : 6;
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList2.get(i2).add(ud.getECQualifiedTeams().get(0).getCountry());
                    ud.getECQualifiedTeams().remove(0);
                }
                Collections.shuffle(arrayList2.get(i2));
                if (i2 == 0) {
                    arrayList2.get(i2).add(0, this.host);
                }
                i2++;
            }
            draw.setCompetitionId("EUROPA_CUP");
            draw.setYear(year);
            draw.setHost(ud.getHost("EUROPA_CUP", year));
            draw.setPots(arrayList2);
            for (int i5 = 0; i5 < 6; i5++) {
                for (int i6 = 0; i6 < 4; i6++) {
                    if (!arrayList2.get(i6).isEmpty()) {
                        arrayList.add(arrayList2.get(i6).get(0).getNationalTeam());
                        arrayList2.get(i6).remove(0);
                    }
                }
            }
        }
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 6, 4);
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            teamArr[i7 / 4][i7 % 4] = (Team) arrayList.get(i7);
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
            iArr[0] = new int[]{6, 23};
            iArr[1] = new int[]{7, 23};
            iArr[2] = new int[]{4, 24};
            iArr[3] = new int[]{4, 24};
            iArr[4] = new int[]{1, 24};
            iArr[5] = new int[]{1, 24};
            iArr2[0] = 1;
            iArr2[1] = 9;
            iArr2[2] = 4;
            iArr2[3] = 2;
            iArr2[4] = 5;
            iArr2[5] = 3;
        } else if (group.equals("B")) {
            iArr[0] = new int[]{7, 23};
            iArr[1] = new int[]{7, 23};
            iArr[2] = new int[]{4, 24};
            iArr[3] = new int[]{5, 24};
            iArr[4] = new int[]{2, 25};
            iArr[5] = new int[]{2, 25};
            iArr2[0] = 6;
            iArr2[1] = 2;
            iArr2[2] = 3;
            iArr2[3] = 9;
            iArr2[4] = 10;
            iArr2[5] = 7;
        } else if (group.equals("C")) {
            iArr[0] = new int[]{1, 23};
            iArr[1] = new int[]{1, 23};
            iArr[2] = new int[]{5, 24};
            iArr[3] = new int[]{5, 24};
            iArr[4] = new int[]{3, 25};
            iArr[5] = new int[]{3, 25};
            iArr2[0] = 8;
            iArr2[1] = 3;
            iArr2[2] = 5;
            iArr2[3] = 1;
            iArr2[4] = 2;
            iArr2[5] = 4;
        } else if (group.equals("D")) {
            iArr[0] = new int[]{1, 23};
            iArr[1] = new int[]{2, 24};
            iArr[2] = new int[]{6, 24};
            iArr[3] = new int[]{6, 24};
            iArr[4] = new int[]{3, 25};
            iArr[5] = new int[]{3, 25};
            iArr2[0] = 4;
            iArr2[1] = 10;
            iArr2[2] = 7;
            iArr2[3] = 8;
            iArr2[4] = 9;
            iArr2[5] = 6;
        } else if (group.equals("E")) {
            iArr[0] = new int[]{2, 24};
            iArr[1] = new int[]{2, 24};
            iArr[2] = new int[]{6, 24};
            iArr[3] = new int[]{7, 24};
            iArr[4] = new int[]{4, 25};
            iArr[5] = new int[]{4, 25};
            iArr2[0] = 1;
            iArr2[1] = 5;
            iArr2[2] = 10;
            iArr2[3] = 6;
            iArr2[4] = 3;
            iArr2[5] = 8;
        } else if (group.equals("F")) {
            iArr[0] = new int[]{3, 24};
            iArr[1] = new int[]{3, 24};
            iArr[2] = new int[]{7, 24};
            iArr[3] = new int[]{7, 24};
            iArr[4] = new int[]{4, 25};
            iArr[5] = new int[]{4, 25};
            iArr2[0] = 6;
            iArr2[1] = 7;
            iArr2[2] = 2;
            iArr2[3] = 4;
            iArr2[4] = 1;
            iArr2[5] = 5;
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
        int[] iArr = {7, 9, 4, 10, 3, 1, 5, 8};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 8, 2);
        iArr2[0] = new int[]{7, 25};
        iArr2[1] = new int[]{7, 25};
        iArr2[2] = new int[]{7, 25};
        iArr2[3] = new int[]{1, 25};
        iArr2[4] = new int[]{1, 25};
        iArr2[5] = new int[]{2, 26};
        iArr2[6] = new int[]{1, 25};
        iArr2[7] = new int[]{2, 26};
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getOrder(null).get(2));
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.EuropaCup2016.2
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
        int[] iArr = {2, 3, 6, 1};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 4, 2);
        iArr2[0] = new int[]{5, 26};
        iArr2[1] = new int[]{6, 26};
        iArr2[2] = new int[]{7, 26};
        iArr2[3] = new int[]{1, 26};
        Week week = new Week("quarterfinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(2).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(3).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(4).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(5).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(6).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(7).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr2[i][0], (byte) iArr2[i][1], this.year);
            week.getMatches().get(i).setVenue(sortedStadiums.get(iArr[i] - 1));
        }
        this.knockoutPhase.add(week);
    }

    public void initSemiFinals() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int[] iArr = {5, 2};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 2, 2);
        iArr2[0] = new int[]{4, 27};
        iArr2[1] = new int[]{5, 27};
        Week week = new Week("semifinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(1).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this.knockoutPhase.get(1).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(1).getMatches().get(2).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this.knockoutPhase.get(1).getMatches().get(3).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr2[i][0], (byte) iArr2[i][1], this.year);
            week.getMatches().get(i).setVenue(sortedStadiums.get(iArr[i] - 1));
        }
        this.knockoutPhase.add(week);
    }

    public void initFinalMatch() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        Week week = new Week("finalMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(2).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(2).getRule()), this.knockoutPhase.get(2).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(2).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(1, 27, this.year);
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
