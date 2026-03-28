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
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class AsianCommunityCup extends Competition {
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

    public AsianCommunityCup(int year, Country host) {
        this.type = CompetitionType.REGIONAL_CUP;
        this.id = "ASIAN_COMMUNITY_CUP";
        this.year = year;
        this.host = host;
    }

    public Draw draw(UserData ud, int year) {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        ud.getAsianChallengeCupQualifiedTeams().remove(ud.getHost("ASIAN_COMMUNITY_CUP", year).getNationalTeam());
        Collections.sort(ud.getAsianChallengeCupQualifiedTeams(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AsianCommunityCup.1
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
        boolean z = ud.getAsianChallengeCupQualifiedTeams().size() == 9;
        boolean z2 = ud.getAsianChallengeCupQualifiedTeams().size() == 8;
        boolean z3 = ud.getAsianChallengeCupQualifiedTeams().size() == 7;
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            if (i >= (z3 ? 4 : 5)) {
                break;
            }
            arrayList2.add(new ArrayList());
            int i2 = i == 0 ? 1 : 2;
            if (i == 4 && z2) {
                i2 = 1;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList2.get(i).add(ud.getAsianChallengeCupQualifiedTeams().get(0).getCountry());
                ud.getAsianChallengeCupQualifiedTeams().remove(0);
            }
            Collections.shuffle(arrayList2.get(i));
            if (i == 0) {
                arrayList2.get(i).add(0, ud.getHost("ASIAN_COMMUNITY_CUP", year));
            }
            i++;
        }
        draw.setCompetitionId("ASIAN_COMMUNITY_CUP");
        draw.setYear(year);
        draw.setHost(ud.getHost("ASIAN_COMMUNITY_CUP", year));
        draw.setPots(arrayList2);
        ud.getAsianChallengeCupQualifiedTeams().clear();
        for (int i4 = 0; i4 < 2; i4++) {
            int i5 = 0;
            while (true) {
                if (i5 < (z3 ? 4 : 5)) {
                    if (!arrayList2.get(i5).isEmpty()) {
                        arrayList.add(arrayList2.get(i5).get(0).getNationalTeam());
                        arrayList2.get(i5).remove(0);
                    }
                    i5++;
                }
            }
        }
        Team[][] teamArr = new Team[2][];
        teamArr[0] = new Team[z3 ? 4 : 5];
        teamArr[1] = new Team[z ? 5 : 4];
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            teamArr[i6 / (z3 ? 4 : 5)][i6 % (z3 ? 4 : 5)] = (Team) arrayList.get(i6);
        }
        initSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        Schedule for5Teams1Round = new For5Teams1Round();
        For4Teams1Round for4Teams1Round = new For4Teams1Round();
        int[] iArr = {1, 2, -1, -1, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", teams[1].length == 5 ? for5Teams1Round : for4Teams1Round, teams[0]), iArr));
        List<Group> list = this.groupPhase;
        List asList = Arrays.asList(teams[1]);
        if (teams[1].length != 5) {
            for5Teams1Round = for4Teams1Round;
        }
        list.add(new Group("B", asList, getWeeksForGroup("B", for5Teams1Round, teams[1]), iArr));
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
        if (teams.length == 5) {
            iArr[0] = new int[]{4, 4};
            iArr[1] = new int[]{4, 4};
            iArr[2] = new int[]{7, 4};
            iArr[3] = new int[]{7, 4};
            iArr[4] = new int[]{3, 5};
            iArr[5] = new int[]{3, 5};
            iArr[6] = new int[]{6, 5};
            iArr[7] = new int[]{6, 5};
            iArr[8] = new int[]{2, 6};
            iArr[9] = new int[]{2, 6};
            iArr2[0] = 1;
            iArr2[1] = 2;
            iArr2[2] = 1;
            iArr2[3] = 2;
            iArr2[4] = 1;
            iArr2[5] = 2;
            iArr2[6] = 1;
            iArr2[7] = 2;
            iArr2[8] = 1;
            iArr2[9] = 2;
        } else if (teams.length == 4) {
            iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
            iArr2 = new int[]{1, 2, 1, 2, 1, 2};
            iArr[0] = new int[]{3, 5};
            iArr[1] = new int[]{3, 5};
            iArr[2] = new int[]{6, 5};
            iArr[3] = new int[]{6, 5};
            iArr[4] = new int[]{2, 6};
            iArr[5] = new int[]{2, 6};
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
        int[] iArr = {1, 2};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 2, 2);
        iArr2[0] = new int[]{5, 6};
        iArr2[1] = new int[]{5, 6};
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
        week.getMatches().get(0).setDayWeekAndYear(1, 6, this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(1));
        this.knockoutPhase.add(week);
    }

    public void initFinalMatch() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        Week week = new Week("finalMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(2, 7, this.year);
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
