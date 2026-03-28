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

/* loaded from: classes2.dex */
public class AsianChallengeCup extends Competition {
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

    public AsianChallengeCup(int year, Country host) {
        this.type = CompetitionType.REGIONAL_CUP;
        this.id = "ASIAN_CHALLENGE_CUP";
        this.year = year;
        this.host = host;
    }

    public Draw draw(UserData ud, int year) {
        AsianChallengeCup asianChallengeCup;
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        Draw draw = new Draw();
        ArrayList arrayList3 = new ArrayList();
        if (year == 2014) {
            arrayList3.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("MDV").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("PLE").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("KGZ").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("MYA").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("TKM").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("PHI").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("AFG").getNationalTeam());
            arrayList3.add(Zone.getZoneWithId(4, ud.getZones()).getCountry("LAO").getNationalTeam());
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(new ArrayList());
            arrayList4.add(new ArrayList());
            arrayList4.add(new ArrayList());
            arrayList4.add(new ArrayList());
            arrayList4.get(0).add(Zone.getZoneWithId(4, ud.getZones()).getCountry("MDV"));
            arrayList4.get(0).add(Zone.getZoneWithId(4, ud.getZones()).getCountry("TKM"));
            arrayList4.get(1).add(Zone.getZoneWithId(4, ud.getZones()).getCountry("AFG"));
            arrayList4.get(1).add(Zone.getZoneWithId(4, ud.getZones()).getCountry("PHI"));
            arrayList4.get(2).add(Zone.getZoneWithId(4, ud.getZones()).getCountry("PLE"));
            arrayList4.get(2).add(Zone.getZoneWithId(4, ud.getZones()).getCountry("MYA"));
            arrayList4.get(3).add(Zone.getZoneWithId(4, ud.getZones()).getCountry("KGZ"));
            arrayList4.get(3).add(Zone.getZoneWithId(4, ud.getZones()).getCountry("LAO"));
            draw.setCompetitionId("ASIAN_CHALLENGE_CUP");
            draw.setYear(year);
            draw.setHost(ud.getHost("ASIAN_CHALLENGE_CUP", year));
            draw.setPotsDontSort(arrayList4);
            i = 2;
            asianChallengeCup = this;
            arrayList = arrayList3;
        } else {
            ArrayList arrayList5 = arrayList3;
            asianChallengeCup = this;
            Collections.sort(ud.getAsianChallengeCupQualifiedTeams(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AsianChallengeCup.1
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
            ArrayList arrayList6 = new ArrayList();
            int i2 = 0;
            for (int i3 = 4; i2 < i3; i3 = 4) {
                arrayList6.add(new ArrayList());
                int i4 = i2 == 0 ? 1 : 2;
                for (int i5 = 0; i5 < i4; i5++) {
                    arrayList6.get(i2).add(ud.getAsianChallengeCupQualifiedTeams().get(0).getCountry());
                    ud.getAsianChallengeCupQualifiedTeams().remove(0);
                }
                Collections.shuffle(arrayList6.get(i2));
                if (i2 == 0) {
                    arrayList6.get(i2).add(0, ud.getHost("ASIAN_CHALLENGE_CUP", year));
                }
                i2++;
            }
            draw.setCompetitionId("ASIAN_CHALLENGE_CUP");
            draw.setYear(year);
            draw.setHost(ud.getHost("ASIAN_CHALLENGE_CUP", year));
            draw.setPots(arrayList6);
            ud.getAsianChallengeCupQualifiedTeams().clear();
            int i6 = 0;
            for (int i7 = 2; i6 < i7; i7 = 2) {
                int i8 = 0;
                while (i8 < 4) {
                    if (arrayList6.get(i8).isEmpty()) {
                        arrayList2 = arrayList5;
                    } else {
                        arrayList2 = arrayList5;
                        arrayList2.add(arrayList6.get(i8).get(0).getNationalTeam());
                        arrayList6.get(i8).remove(0);
                    }
                    i8++;
                    arrayList5 = arrayList2;
                }
                i6++;
            }
            arrayList = arrayList5;
            i = 2;
        }
        int[] iArr = new int[i];
        // fill-array-data instruction
        iArr[0] = 2;
        iArr[1] = 4;
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, iArr);
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            teamArr[i9 / 4][i9 % 4] = (Team) arrayList.get(i9);
        }
        asianChallengeCup.initSchedule(teamArr);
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
            iArr[0] = new int[]{2, 21};
            iArr[1] = new int[]{2, 21};
            iArr[2] = new int[]{4, 21};
            iArr[3] = new int[]{4, 21};
            iArr[4] = new int[]{6, 21};
            iArr[5] = new int[]{6, 21};
            iArr2[0] = 1;
            iArr2[1] = 1;
            iArr2[2] = 1;
            iArr2[3] = 1;
            iArr2[4] = 1;
            iArr2[5] = 2;
        } else if (group.equals("B")) {
            iArr[0] = new int[]{3, 21};
            iArr[1] = new int[]{3, 21};
            iArr[2] = new int[]{5, 21};
            iArr[3] = new int[]{5, 21};
            iArr[4] = new int[]{7, 21};
            iArr[5] = new int[]{7, 21};
            iArr2[0] = 2;
            iArr2[1] = 2;
            iArr2[2] = 2;
            iArr2[3] = 2;
            iArr2[4] = 2;
            iArr2[5] = 1;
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

    public void initSemiFinals() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int[] iArr = {1, 1};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 2, 2);
        iArr2[0] = new int[]{3, 22};
        iArr2[1] = new int[]{3, 22};
        Week week = new Week("semifinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.groupPhase.get(0).getOrder(null).get(0).getTeam(), this.groupPhase.get(1).getOrder(null).get(1).getTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(1).getOrder(null).get(0).getTeam(), this.groupPhase.get(0).getOrder(null).get(1).getTeam(), this));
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
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getLostTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(1).getLostTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(5, 22, this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(1));
        this.knockoutPhase.add(week);
    }

    public void initFinalMatch() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        Week week = new Week("finalMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(6, 22, this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(0));
        this.knockoutPhase.add(week);
    }

    public void qualifyTeams(UserData ud) {
        Team advancedTeam = this.knockoutPhase.get(2).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(2).getRule());
        Team lostTeam = this.knockoutPhase.get(2).getMatches().get(0).getLostTeam(this.knockoutPhase.get(2).getRule());
        if (ud.getAsianCupQualifiedTeams().contains(advancedTeam)) {
            ud.getAsianCupQualifiedTeams().add(lostTeam);
        } else {
            ud.getAsianCupQualifiedTeams().add(advancedTeam);
        }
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
