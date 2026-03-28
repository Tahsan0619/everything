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
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1RoundA;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1RoundB;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1RoundC;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1RoundD;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1RoundE;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1RoundF;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class EuropaCup2020 extends Competition {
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

    public EuropaCup2020(int year, Country host) {
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP;
        this.id = "EUROPA_CUP";
        this.year = year;
        this.host = host;
    }

    public Draw draw(UserData ud, int year) {
        this.host = ud.getHost("EUROPA_CUP", year);
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        if (year == 2021) {
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ITA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("SUI").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("TUR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("WAL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("BEL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("DEN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("FIN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("RUS").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("AUT").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("NED").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("MKD").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("UKR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("CRO").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("CZE").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ENG").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("SCO").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("POL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("SVK").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ESP").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("SWE").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("FRA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("GER").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("HUN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("POR").getNationalTeam());
        } else {
            Collections.sort(ud.getECQualifiedTeams(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.EuropaCup2020.1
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
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                }
                arrayList2.add(new ArrayList());
                int i2 = i == 0 ? 5 : 6;
                for (int i3 = 0; i3 < i2; i3++) {
                    arrayList2.get(i).add(ud.getECQualifiedTeams().get(0).getCountry());
                    ud.getECQualifiedTeams().remove(0);
                }
                Collections.shuffle(arrayList2.get(i));
                if (i == 0) {
                    arrayList2.get(i).add(0, this.host);
                }
                i++;
            }
            draw.setCompetitionId("EUROPA_CUP");
            draw.setYear(year);
            draw.setHost(ud.getHost("EUROPA_CUP", year));
            draw.setPots(arrayList2);
            for (int i4 = 0; i4 < 6; i4++) {
                for (int i5 = 0; i5 < 4; i5++) {
                    if (!arrayList2.get(i5).isEmpty()) {
                        arrayList.add(arrayList2.get(i5).get(0).getNationalTeam());
                        arrayList2.get(i5).remove(0);
                    }
                }
            }
        }
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 6, 4);
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            teamArr[i6 / 4][i6 % 4] = (Team) arrayList.get(i6);
        }
        initSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        int[] iArr = {1, 2, 3, 3, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", new For4Teams1RoundA(), teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroup("B", new For4Teams1RoundB(), teams[1]), iArr));
        this.groupPhase.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroup("C", new For4Teams1RoundC(), teams[2]), iArr));
        this.groupPhase.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroup("D", new For4Teams1RoundD(), teams[3]), iArr));
        this.groupPhase.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroup("E", new For4Teams1RoundE(), teams[4]), iArr));
        this.groupPhase.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroup("F", new For4Teams1RoundF(), teams[5]), iArr));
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
            iArr2[0] = 6;
            iArr2[1] = 1;
            iArr2[2] = 1;
            iArr2[3] = 6;
            iArr2[4] = 1;
            iArr2[5] = 6;
        } else if (group.equals("B")) {
            iArr[0] = new int[]{7, 23};
            iArr[1] = new int[]{7, 23};
            iArr[2] = new int[]{4, 24};
            iArr[3] = new int[]{5, 24};
            iArr[4] = new int[]{2, 25};
            iArr[5] = new int[]{2, 25};
            iArr2[0] = 2;
            iArr2[1] = 9;
            iArr2[2] = 9;
            iArr2[3] = 2;
            iArr2[4] = 2;
            iArr2[5] = 9;
        } else if (group.equals("C")) {
            iArr[0] = new int[]{1, 23};
            iArr[1] = new int[]{1, 23};
            iArr[2] = new int[]{5, 24};
            iArr[3] = new int[]{5, 24};
            iArr[4] = new int[]{3, 25};
            iArr[5] = new int[]{3, 25};
            iArr2[0] = 8;
            iArr2[1] = 7;
            iArr2[2] = 8;
            iArr2[3] = 7;
            iArr2[4] = 7;
            iArr2[5] = 8;
        } else if (group.equals("D")) {
            iArr[0] = new int[]{1, 23};
            iArr[1] = new int[]{2, 24};
            iArr[2] = new int[]{6, 24};
            iArr[3] = new int[]{6, 24};
            iArr[4] = new int[]{3, 25};
            iArr[5] = new int[]{3, 25};
            iArr2[0] = 3;
            iArr2[1] = 10;
            iArr2[2] = 10;
            iArr2[3] = 3;
            iArr2[4] = 10;
            iArr2[5] = 3;
        } else if (group.equals("E")) {
            iArr[0] = new int[]{2, 24};
            iArr[1] = new int[]{2, 24};
            iArr[2] = new int[]{6, 24};
            iArr[3] = new int[]{7, 24};
            iArr[4] = new int[]{4, 25};
            iArr[5] = new int[]{4, 25};
            iArr2[0] = 9;
            iArr2[1] = 11;
            iArr2[2] = 9;
            iArr2[3] = 11;
            iArr2[4] = 11;
            iArr2[5] = 9;
        } else if (group.equals("F")) {
            iArr[0] = new int[]{3, 24};
            iArr[1] = new int[]{3, 24};
            iArr[2] = new int[]{7, 24};
            iArr[3] = new int[]{7, 24};
            iArr[4] = new int[]{4, 25};
            iArr[5] = new int[]{4, 25};
            iArr2[0] = 5;
            iArr2[1] = 4;
            iArr2[2] = 5;
            iArr2[3] = 4;
            iArr2[4] = 5;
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
        int[] iArr = {8, 2, 11, 3, 10, 3, 5, 7};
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
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.EuropaCup2020.2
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
        int[] iArr = {9, 4, 6, 1};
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
        int[] iArr = {3, 3};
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
        week.getMatches().get(0).setVenue(sortedStadiums.get(2));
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
