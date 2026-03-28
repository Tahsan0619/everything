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
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes.dex */
public class AsianCup extends Competition {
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

    public AsianCup(int year, Country host) {
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP;
        this.id = "ASIAN_CUP";
        this.year = year;
        this.host = host;
    }

    public Draw draw(UserData ud, int year) {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        if (year == 2015) {
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("JPN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("KOR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("PRK").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("BHR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("UAE").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("KSA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("OMA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("UZB").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("QAT").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("IRN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("KUW").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("JOR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("CHN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("IRQ").getNationalTeam());
            arrayList.add(ud.getAsianCupQualifiedTeams().get(0));
            ud.getAsianCupQualifiedTeams().remove(0);
            Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AsianCup.1
                @Override // java.util.Comparator
                public int compare(Object o1, Object o2) {
                    Team team = (Team) o1;
                    Team team2 = (Team) o2;
                    if (team.getCountry().getRankingPoints() > team2.getCountry().getRankingPoints()) {
                        return -1;
                    }
                    return team.getCountry().getRankingPoints() < team2.getCountry().getRankingPoints() ? 1 : 0;
                }
            });
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            while (i < 4) {
                arrayList2.add(new ArrayList());
                int i2 = i == 0 ? 3 : 4;
                for (int i3 = 0; i3 < i2; i3++) {
                    arrayList2.get(i).add(((Team) arrayList.get(0)).getCountry());
                    arrayList.remove(0);
                }
                Collections.shuffle(arrayList2.get(i));
                if (i == 0) {
                    arrayList2.get(i).add(0, ud.getHost("ASIAN_CUP", year));
                }
                i++;
            }
            arrayList.clear();
            draw.setCompetitionId("ASIAN_CUP");
            draw.setYear(year);
            draw.setHost(ud.getHost("ASIAN_CUP", year));
            draw.setPots(arrayList2);
            for (int i4 = 0; i4 < 4; i4++) {
                for (int i5 = 0; i5 < 4; i5++) {
                    if (!arrayList2.get(i5).isEmpty()) {
                        arrayList.add(arrayList2.get(i5).get(0).getNationalTeam());
                        arrayList2.get(i5).remove(0);
                    }
                }
            }
        } else {
            Collections.sort(ud.getAsianCupQualifiedTeams(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AsianCup.2
                @Override // java.util.Comparator
                public int compare(Object o1, Object o2) {
                    Team team = (Team) o1;
                    Team team2 = (Team) o2;
                    if (team.getCountry().getRankingPoints() > team2.getCountry().getRankingPoints()) {
                        return -1;
                    }
                    return team.getCountry().getRankingPoints() < team2.getCountry().getRankingPoints() ? 1 : 0;
                }
            });
            ArrayList arrayList3 = new ArrayList();
            int i6 = 0;
            while (i6 < 4) {
                arrayList3.add(new ArrayList());
                int i7 = i6 == 0 ? 3 : 4;
                for (int i8 = 0; i8 < i7; i8++) {
                    arrayList3.get(i6).add(ud.getAsianCupQualifiedTeams().get(0).getCountry());
                    ud.getAsianCupQualifiedTeams().remove(0);
                }
                Collections.shuffle(arrayList3.get(i6));
                if (i6 == 0) {
                    arrayList3.get(i6).add(0, ud.getHost("ASIAN_CUP", year));
                }
                i6++;
            }
            ud.getAsianCupQualifiedTeams().clear();
            draw.setCompetitionId("ASIAN_CUP");
            draw.setYear(year);
            draw.setHost(ud.getHost("ASIAN_CUP", year));
            draw.setPots(arrayList3);
            for (int i9 = 0; i9 < 4; i9++) {
                for (int i10 = 0; i10 < 4; i10++) {
                    if (!arrayList3.get(i10).isEmpty()) {
                        arrayList.add(arrayList3.get(i10).get(0).getNationalTeam());
                        arrayList3.get(i10).remove(0);
                    }
                }
            }
        }
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 4, 4);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            teamArr[i11 / 4][i11 % 4] = (Team) arrayList.get(i11);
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
        this.groupPhase.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroup("C", for4Teams1Round, teams[2]), iArr));
        this.groupPhase.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroup("D", for4Teams1Round, teams[3]), iArr));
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
            iArr[0] = new int[]{6, 2};
            iArr[1] = new int[]{7, 2};
            iArr[2] = new int[]{3, 3};
            iArr[3] = new int[]{3, 3};
            iArr[4] = new int[]{7, 3};
            iArr[5] = new int[]{7, 3};
            iArr2[0] = 5;
            iArr2[1] = 4;
            iArr2[2] = 4;
            iArr2[3] = 1;
            iArr2[4] = 3;
            iArr2[5] = 2;
        } else if (group.equals("B")) {
            iArr[0] = new int[]{7, 2};
            iArr[1] = new int[]{7, 2};
            iArr[2] = new int[]{4, 3};
            iArr[3] = new int[]{4, 3};
            iArr[4] = new int[]{1, 3};
            iArr[5] = new int[]{1, 3};
            iArr2[0] = 1;
            iArr2[1] = 3;
            iArr2[2] = 5;
            iArr2[3] = 3;
            iArr2[4] = 5;
            iArr2[5] = 4;
        } else if (group.equals("C")) {
            iArr[0] = new int[]{1, 2};
            iArr[1] = new int[]{1, 2};
            iArr[2] = new int[]{5, 3};
            iArr[3] = new int[]{5, 3};
            iArr[4] = new int[]{2, 4};
            iArr[5] = new int[]{2, 4};
            iArr2[0] = 5;
            iArr2[1] = 4;
            iArr2[2] = 4;
            iArr2[3] = 1;
            iArr2[4] = 3;
            iArr2[5] = 1;
        } else if (group.equals("D")) {
            iArr[0] = new int[]{2, 3};
            iArr[1] = new int[]{2, 3};
            iArr[2] = new int[]{6, 3};
            iArr[3] = new int[]{6, 3};
            iArr[4] = new int[]{3, 4};
            iArr[5] = new int[]{3, 4};
            iArr2[0] = 2;
            iArr2[1] = 3;
            iArr2[2] = 5;
            iArr2[3] = 3;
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

    public void initQuarterFinals() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int[] iArr = {5, 3, 1, 4};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 4, 2);
        iArr2[0] = new int[]{5, 4};
        iArr2[1] = new int[]{5, 4};
        iArr2[2] = new int[]{6, 4};
        iArr2[3] = new int[]{6, 4};
        Week week = new Week("quarterfinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.groupPhase.get(0).getOrder(null).get(0).getTeam(), this.groupPhase.get(1).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(1).getOrder(null).get(0).getTeam(), this.groupPhase.get(0).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(2).getOrder(null).get(0).getTeam(), this.groupPhase.get(3).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(3).getOrder(null).get(0).getTeam(), this.groupPhase.get(2).getOrder(null).get(1).getTeam(), this));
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
        iArr2[0] = new int[]{2, 5};
        iArr2[1] = new int[]{2, 5};
        Week week = new Week("semifinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(2).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(3).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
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
        week.getMatches().get(0).setDayWeekAndYear(5, 5, this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(1));
        this.knockoutPhase.add(week);
    }

    public void initFinalMatch() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        Week week = new Week("finalMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(1).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this.knockoutPhase.get(1).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(6, 5, this.year);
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
