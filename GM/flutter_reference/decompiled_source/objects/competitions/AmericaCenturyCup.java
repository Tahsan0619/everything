package pl.mkrstudio.truefootballnm.objects.competitions;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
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

/* loaded from: classes2.dex */
public class AmericaCenturyCup extends Competition {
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

    public AmericaCenturyCup(int year, Country host) {
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP;
        this.id = "AMERICA_CENTURY_CUP";
        this.year = year;
        this.host = host;
    }

    public Draw draw(UserData ud, int year) {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 4, 4);
        draw.setCompetitionId("AMERICA_CENTURY_CUP");
        draw.setYear(year);
        draw.setHost(this.host);
        arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("USA").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("COL").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("CRC").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("PAR").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("HAI").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("PER").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("BRA").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("ECU").getNationalTeam());
        String str = "JAM";
        arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("JAM").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("VEN").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("MEX").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("URU").getNationalTeam());
        String str2 = "PAN";
        arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("PAN").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("BOL").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("ARG").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("CHI").getNationalTeam());
        int i = 0;
        while (i < 4) {
            teamArr[i] = new Team[4];
            String str3 = str2;
            int i2 = 0;
            while (i2 < teamArr[i].length) {
                teamArr[i][i2] = (Team) arrayList.get(0);
                arrayList.remove(0);
                i2++;
                str = str;
            }
            i++;
            str2 = str3;
        }
        String str4 = str2;
        draw.setGroups(teamArr);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new ArrayList());
        arrayList2.get(0).add(Zone.getZoneWithId(3, ud.getZones()).getCountry("USA"));
        arrayList2.get(0).add(Zone.getZoneWithId(2, ud.getZones()).getCountry("ARG"));
        arrayList2.get(0).add(Zone.getZoneWithId(2, ud.getZones()).getCountry("BRA"));
        arrayList2.get(0).add(Zone.getZoneWithId(3, ud.getZones()).getCountry("MEX"));
        arrayList2.add(new ArrayList());
        arrayList2.get(1).add(Zone.getZoneWithId(2, ud.getZones()).getCountry("CHI"));
        arrayList2.get(1).add(Zone.getZoneWithId(2, ud.getZones()).getCountry("COL"));
        arrayList2.get(1).add(Zone.getZoneWithId(2, ud.getZones()).getCountry("URU"));
        arrayList2.get(1).add(Zone.getZoneWithId(2, ud.getZones()).getCountry("ECU"));
        arrayList2.add(new ArrayList());
        arrayList2.get(2).add(Zone.getZoneWithId(3, ud.getZones()).getCountry("CRC"));
        arrayList2.get(2).add(Zone.getZoneWithId(3, ud.getZones()).getCountry(str));
        arrayList2.get(2).add(Zone.getZoneWithId(3, ud.getZones()).getCountry(str4));
        arrayList2.get(2).add(Zone.getZoneWithId(3, ud.getZones()).getCountry("HAI"));
        arrayList2.add(new ArrayList());
        arrayList2.get(3).add(Zone.getZoneWithId(2, ud.getZones()).getCountry("PAR"));
        arrayList2.get(3).add(Zone.getZoneWithId(2, ud.getZones()).getCountry("PER"));
        arrayList2.get(3).add(Zone.getZoneWithId(2, ud.getZones()).getCountry("BOL"));
        arrayList2.get(3).add(Zone.getZoneWithId(2, ud.getZones()).getCountry("VEN"));
        draw.setPotsDontSort(arrayList2);
        draw.setGroups(teamArr);
        initSchedule(teamArr);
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
            iArr[0] = new int[]{6, 22};
            iArr[1] = new int[]{7, 22};
            iArr[2] = new int[]{3, 23};
            iArr[3] = new int[]{3, 23};
            iArr[4] = new int[]{7, 23};
            iArr[5] = new int[]{1, 23};
            iArr2[0] = 3;
            iArr2[1] = 7;
            iArr2[2] = 6;
            iArr2[3] = 4;
            iArr2[4] = 2;
            iArr2[5] = 8;
        } else if (group.equals("B")) {
            iArr[0] = new int[]{7, 22};
            iArr[1] = new int[]{7, 22};
            iArr[2] = new int[]{4, 23};
            iArr[3] = new int[]{4, 23};
            iArr[4] = new int[]{1, 23};
            iArr[5] = new int[]{1, 23};
            iArr2[0] = 7;
            iArr2[1] = 2;
            iArr2[2] = 1;
            iArr2[3] = 5;
            iArr2[4] = 4;
            iArr2[5] = 3;
        } else if (group.equals("C")) {
            iArr[0] = new int[]{1, 22};
            iArr[1] = new int[]{1, 22};
            iArr[2] = new int[]{5, 23};
            iArr[3] = new int[]{5, 23};
            iArr[4] = new int[]{2, 24};
            iArr[5] = new int[]{2, 24};
            iArr2[0] = 4;
            iArr2[1] = 8;
            iArr2[2] = 2;
            iArr2[3] = 7;
            iArr2[4] = 1;
            iArr2[5] = 6;
        } else if (group.equals("D")) {
            iArr[0] = new int[]{2, 23};
            iArr[1] = new int[]{2, 23};
            iArr[2] = new int[]{6, 23};
            iArr[3] = new int[]{6, 23};
            iArr[4] = new int[]{3, 24};
            iArr[5] = new int[]{3, 24};
            iArr2[0] = 4;
            iArr2[1] = 8;
            iArr2[2] = 2;
            iArr2[3] = 7;
            iArr2[4] = 1;
            iArr2[5] = 6;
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
        int[] iArr = {4, 1, 6, 2};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 4, 2);
        iArr2[0] = new int[]{5, 24};
        iArr2[1] = new int[]{6, 24};
        iArr2[2] = new int[]{7, 24};
        iArr2[3] = new int[]{7, 24};
        Week week = new Week("quarterfinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.groupPhase.get(0).getOrder(null).get(0).getTeam(), this.groupPhase.get(1).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(1).getOrder(null).get(0).getTeam(), this.groupPhase.get(0).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(3).getOrder(null).get(0).getTeam(), this.groupPhase.get(2).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(2).getOrder(null).get(0).getTeam(), this.groupPhase.get(3).getOrder(null).get(1).getTeam(), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr2[i][0], (byte) iArr2[i][1], this.year);
            week.getMatches().get(i).setVenue(sortedStadiums.get(iArr[i] - 1));
        }
        this.knockoutPhase.add(week);
    }

    public void initSemiFinals() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int[] iArr = {4, 3};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 2, 2);
        iArr2[0] = new int[]{3, 25};
        iArr2[1] = new int[]{4, 25};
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
        week.getMatches().get(0).setDayWeekAndYear(7, 25, this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(1));
        this.knockoutPhase.add(week);
    }

    public void initFinalMatch() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        Week week = new Week("finalMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(1).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this.knockoutPhase.get(1).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(1, 25, this.year);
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
