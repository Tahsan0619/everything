package pl.mkrstudio.truefootballnm.objects.competitions;

import com.google.android.gms.ads.RequestConfiguration;
import com.shaded.fasterxml.jackson.core.util.MinimalPrettyPrinter;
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

/* loaded from: classes2.dex */
public class WorldCup extends Competition {
    Country host;
    List<Group> groupPhase = new ArrayList();
    List<Week> knockoutPhase = new ArrayList();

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

    public boolean hasGroupPhase() {
        return true;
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

    public boolean hasKnockoutPhase() {
        return true;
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

    public WorldCup(int year, Country host) {
        this.type = CompetitionType.WORLD_CUP;
        this.id = "WORLD_CUP";
        this.year = year;
        this.host = host;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x06ae A[LOOP:0: B:6:0x06a8->B:8:0x06ae, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Draw draw(UserData ud, int year) {
        WorldCup worldCup;
        Draw draw;
        int i;
        int i2;
        Draw draw2 = new Draw();
        ArrayList arrayList = new ArrayList();
        if (year == 2014) {
            arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("BRA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("CRO").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("MEX").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("CMR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ESP").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("NED").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("CHI").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("AUS").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("COL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("GRE").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("CIV").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("JPN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("URU").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("CRC").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ENG").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ITA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("SUI").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("ECU").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("FRA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("HON").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("ARG").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("BIH").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("IRN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("NGA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("GER").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("POR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("GHA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("USA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("BEL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("ALG").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("RUS").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("KOR").getNationalTeam());
        } else if (year == 2018) {
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("RUS").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("KSA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("EGY").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("URU").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("MAR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("IRN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("POR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ESP").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("FRA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("AUS").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("PER").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("DEN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("ARG").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ISL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("CRO").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("NGA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("CRC").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("SRB").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("BRA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("SUI").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("GER").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("MEX").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("SWE").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("KOR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("BEL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(3, ud.getZones()).getCountry("PAN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("TUN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("ENG").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(2, ud.getZones()).getCountry("COL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("JPN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(1, ud.getZones()).getCountry("POL").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(5, ud.getZones()).getCountry("SEN").getNationalTeam());
        } else {
            arrayList.addAll(ud.getEuropeWCQualifiedTeams());
            arrayList.addAll(ud.getAfricaWCQualifiedTeams());
            arrayList.addAll(ud.getAsiaWCQualifiedTeams());
            arrayList.addAll(ud.getSouthAmericaWCQualifiedTeams());
            arrayList.addAll(ud.getNorthAmericaWCQualifiedTeams());
            arrayList.addAll(ud.getPlayoffsWCQualifiedTeams());
            ud.getEuropeWCQualifiedTeams().clear();
            ud.getAfricaWCQualifiedTeams().clear();
            ud.getAsiaWCQualifiedTeams().clear();
            ud.getSouthAmericaWCQualifiedTeams().clear();
            ud.getNorthAmericaWCQualifiedTeams().clear();
            ud.getPlayoffsWCQualifiedTeams().clear();
            worldCup = this;
            Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCup.1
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
            int i3 = 0;
            while (i3 < 4) {
                arrayList2.add(new ArrayList());
                int i4 = i3 == 0 ? 7 : 8;
                for (int i5 = 0; i5 < i4; i5++) {
                    arrayList2.get(i3).add(((Team) arrayList.get(0)).getCountry());
                    arrayList.remove(0);
                }
                Collections.shuffle(arrayList2.get(i3));
                if (i3 == 0) {
                    arrayList2.get(i3).add(0, ud.getHost("WORLD_CUP", year));
                }
                i3++;
            }
            draw = draw2;
            draw.setCompetitionId("WORLD_CUP");
            draw.setYear(year);
            draw.setHost(ud.getHost("WORLD_CUP", year));
            draw.setPots(arrayList2);
            arrayList = new ArrayList();
            for (int i6 = 0; i6 < 8; i6++) {
                for (int i7 = 0; i7 < 4; i7++) {
                    if (!arrayList2.get(i7).isEmpty()) {
                        arrayList.add(arrayList2.get(i7).get(0).getNationalTeam());
                        arrayList2.get(i7).remove(0);
                    }
                }
            }
            i = 2;
            int[] iArr = new int[i];
            // fill-array-data instruction
            iArr[0] = 8;
            iArr[1] = 4;
            Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, iArr);
            for (i2 = 0; i2 < arrayList.size(); i2++) {
                teamArr[i2 / 4][i2 % 4] = (Team) arrayList.get(i2);
            }
            worldCup.initSchedule(teamArr);
            draw.setGroups(teamArr);
            return draw;
        }
        worldCup = this;
        draw = draw2;
        i = 2;
        int[] iArr2 = new int[i];
        // fill-array-data instruction
        iArr2[0] = 8;
        iArr2[1] = 4;
        Team[][] teamArr2 = (Team[][]) Array.newInstance((Class<?>) Team.class, iArr2);
        while (i2 < arrayList.size()) {
        }
        worldCup.initSchedule(teamArr2);
        draw.setGroups(teamArr2);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        For4Teams1Round for4Teams1Round = new For4Teams1Round();
        int[] iArr = {1, 2, -1, -1, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", for4Teams1Round, teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroup("B", for4Teams1Round, teams[1]), iArr));
        this.groupPhase.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroup("C", for4Teams1Round, teams[2]), iArr));
        this.groupPhase.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroup("D", for4Teams1Round, teams[3]), iArr));
        this.groupPhase.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroup("E", for4Teams1Round, teams[4]), iArr));
        this.groupPhase.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroup("F", for4Teams1Round, teams[5]), iArr));
        this.groupPhase.add(new Group(RequestConfiguration.MAX_AD_CONTENT_RATING_G, Arrays.asList(teams[6]), getWeeksForGroup(RequestConfiguration.MAX_AD_CONTENT_RATING_G, for4Teams1Round, teams[6]), iArr));
        this.groupPhase.add(new Group("H", Arrays.asList(teams[7]), getWeeksForGroup("H", for4Teams1Round, teams[7]), iArr));
    }

    List<Week> getWeeksForGroup(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int i = 0;
        for (Stadium stadium : sortedStadiums) {
            System.out.print("" + i + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            System.out.println(stadium.getCity());
            i++;
        }
        for (int i2 = 0; i2 < schedule.getSchedule().length; i2++) {
            Week week = new Week("group_phase_" + i2);
            week.setRule(Rule.GROUP_MATCH);
            for (int i3 = 0; i3 < schedule.getSchedule()[i2].length; i3++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i2][i3][0]], teams[schedule.getSchedule()[i2][i3][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
        int[] iArr2 = new int[6];
        if (group.equals("A")) {
            iArr[0] = new int[]{5, 24};
            iArr[1] = new int[]{6, 24};
            iArr[2] = new int[]{3, 25};
            iArr[3] = new int[]{4, 25};
            iArr[4] = new int[]{2, 26};
            iArr[5] = new int[]{2, 26};
            iArr2[0] = 1;
            iArr2[1] = 12;
            iArr2[2] = 2;
            iArr2[3] = 6;
            iArr2[4] = 11;
            iArr2[5] = 8;
        } else if (group.equals("B")) {
            iArr[0] = new int[]{6, 24};
            iArr[1] = new int[]{6, 24};
            iArr[2] = new int[]{4, 25};
            iArr[3] = new int[]{4, 25};
            iArr[4] = new int[]{2, 26};
            iArr[5] = new int[]{2, 26};
            iArr2[0] = 2;
            iArr2[1] = 5;
            iArr2[2] = 1;
            iArr2[3] = 4;
            iArr2[4] = 9;
            iArr2[5] = 7;
        } else if (group.equals("C")) {
            iArr[0] = new int[]{7, 24};
            iArr[1] = new int[]{7, 24};
            iArr[2] = new int[]{5, 25};
            iArr[3] = new int[]{5, 25};
            iArr[4] = new int[]{3, 26};
            iArr[5] = new int[]{3, 26};
            iArr2[0] = 4;
            iArr2[1] = 9;
            iArr2[2] = 12;
            iArr2[3] = 11;
            iArr2[4] = 1;
            iArr2[5] = 5;
        } else if (group.equals("D")) {
            iArr[0] = new int[]{7, 24};
            iArr[1] = new int[]{7, 24};
            iArr[2] = new int[]{5, 25};
            iArr[3] = new int[]{6, 25};
            iArr[4] = new int[]{3, 26};
            iArr[5] = new int[]{3, 26};
            iArr2[0] = 3;
            iArr2[1] = 7;
            iArr2[2] = 10;
            iArr2[3] = 8;
            iArr2[4] = 2;
            iArr2[5] = 6;
        } else if (group.equals("E")) {
            iArr[0] = new int[]{1, 24};
            iArr[1] = new int[]{1, 24};
            iArr[2] = new int[]{6, 25};
            iArr[3] = new int[]{6, 25};
            iArr[4] = new int[]{4, 26};
            iArr[5] = new int[]{4, 26};
            iArr2[0] = 6;
            iArr2[1] = 11;
            iArr2[2] = 2;
            iArr2[3] = 7;
            iArr2[4] = 3;
            iArr2[5] = 10;
        } else if (group.equals("F")) {
            iArr[0] = new int[]{1, 24};
            iArr[1] = new int[]{2, 25};
            iArr[2] = new int[]{7, 25};
            iArr[3] = new int[]{7, 25};
            iArr[4] = new int[]{4, 26};
            iArr[5] = new int[]{4, 26};
            iArr2[0] = 1;
            iArr2[1] = 10;
            iArr2[2] = 5;
            iArr2[3] = 6;
            iArr2[4] = 4;
            iArr2[5] = 12;
        } else if (group.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
            iArr[0] = new int[]{2, 25};
            iArr[1] = new int[]{2, 25};
            iArr[2] = new int[]{7, 25};
            iArr[3] = new int[]{1, 25};
            iArr[4] = new int[]{5, 26};
            iArr[5] = new int[]{5, 26};
            iArr2[0] = 5;
            iArr2[1] = 8;
            iArr2[2] = 3;
            iArr2[3] = 10;
            iArr2[4] = 7;
            iArr2[5] = 9;
        } else if (group.equals("H")) {
            iArr[0] = new int[]{3, 25};
            iArr[1] = new int[]{3, 25};
            iArr[2] = new int[]{1, 25};
            iArr[3] = new int[]{1, 25};
            iArr[4] = new int[]{5, 26};
            iArr[5] = new int[]{5, 26};
            iArr2[0] = 9;
            iArr2[1] = 3;
            iArr2[2] = 4;
            iArr2[3] = 12;
            iArr2[4] = 11;
            iArr2[5] = 8;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            for (int i5 = 0; i5 < ((Week) arrayList.get(i4)).getMatches().size(); i5++) {
                int i6 = (i4 * 2) + i5;
                ((Week) arrayList.get(i4)).getMatches().get(i5).setDayWeekAndYear(iArr[i6][0], (byte) iArr[i6][1], this.year);
                ((Week) arrayList.get(i4)).getMatches().get(i5).setVenue(sortedStadiums.get(iArr2[i6] - 1));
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
        int[] iArr = {5, 4, 1, 10, 11, 6, 2, 3};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 8, 2);
        iArr2[0] = new int[]{7, 26};
        iArr2[1] = new int[]{7, 26};
        iArr2[2] = new int[]{1, 26};
        iArr2[3] = new int[]{1, 26};
        iArr2[4] = new int[]{2, 27};
        iArr2[5] = new int[]{2, 27};
        iArr2[6] = new int[]{3, 27};
        iArr2[7] = new int[]{3, 27};
        Week week = new Week("roundOf16");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.groupPhase.get(0).getOrder(null).get(0).getTeam(), this.groupPhase.get(1).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(2).getOrder(null).get(0).getTeam(), this.groupPhase.get(3).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(1).getOrder(null).get(0).getTeam(), this.groupPhase.get(0).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(3).getOrder(null).get(0).getTeam(), this.groupPhase.get(2).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(4).getOrder(null).get(0).getTeam(), this.groupPhase.get(5).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(6).getOrder(null).get(0).getTeam(), this.groupPhase.get(7).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(5).getOrder(null).get(0).getTeam(), this.groupPhase.get(4).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(7).getOrder(null).get(0).getTeam(), this.groupPhase.get(6).getOrder(null).get(1).getTeam(), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr2[i][0], (byte) iArr2[i][1], this.year);
            week.getMatches().get(i).setVenue(sortedStadiums.get(iArr[i] - 1));
        }
        this.knockoutPhase.add(week);
    }

    public void initQuarterFinals() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int[] iArr = {10, 4, 5, 11};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 4, 2);
        iArr2[0] = new int[]{6, 27};
        iArr2[1] = new int[]{6, 27};
        iArr2[2] = new int[]{7, 27};
        iArr2[3] = new int[]{7, 27};
        Week week = new Week("quarterfinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(4).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(5).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(2).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(3).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(6).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(7).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr2[i][0], (byte) iArr2[i][1], this.year);
            week.getMatches().get(i).setVenue(sortedStadiums.get(iArr[i] - 1));
        }
        this.knockoutPhase.add(week);
    }

    public void initSemiFinals() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int[] iArr = {2, 1};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 2, 2);
        iArr2[0] = new int[]{3, 28};
        iArr2[1] = new int[]{4, 28};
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

    public void init3rdPlaceMatch() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        Week week = new Week("thirdPlaceMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(2).getMatches().get(0).getLostTeam(this.knockoutPhase.get(2).getRule()), this.knockoutPhase.get(2).getMatches().get(1).getLostTeam(this.knockoutPhase.get(2).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(7, 28, this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(1));
        this.knockoutPhase.add(week);
    }

    public void initFinalMatch() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        Week week = new Week("finalMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(2).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(2).getRule()), this.knockoutPhase.get(2).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(2).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(1, 28, this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(0));
        this.knockoutPhase.add(week);
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public int getCurrentGroupOrWeek(Country chosenCountry) {
        if (this.currentWeek > 7) {
            return this.currentWeek;
        }
        for (Group group : this.groupPhase) {
            Iterator<Team> it = group.getTeams().iterator();
            while (it.hasNext()) {
                if (it.next().getCountry() == chosenCountry) {
                    return this.groupPhase.indexOf(group);
                }
            }
        }
        return 0;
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
