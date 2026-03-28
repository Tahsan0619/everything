package pl.mkrstudio.truefootballnm.objects.competitions;

import android.content.Context;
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
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.Time;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Week;
import pl.mkrstudio.truefootballnm.objects.Zone;
import pl.mkrstudio.truefootballnm.objects.schedules.For3Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class AsianCupQ extends Competition {
    List<Group> groupPhase = new ArrayList();
    List<Week> knockoutPhase = new ArrayList();
    List<Team> asianChallengeCupQualifiedTeams = new ArrayList();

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

    public AsianCupQ(int year) {
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION;
        this.id = "ASIAN_CUP_QUALIFICATION";
        this.year = year;
    }

    public Draw draw(UserData ud, int year) {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        for (Country country : Zone.getZoneWithId(4, ud.getZones()).getCountries()) {
            if (!ud.getAsianEmergingCountries().contains(country.getNationalTeam()) && !ud.getAsianCupQualifiedTeams().contains(country.getNationalTeam()) && ud.getHost("ASIAN_CUP", year + 3) != country) {
                arrayList.add(country.getNationalTeam());
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AsianCupQ.1
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Country country2 = ((Team) o1).getCountry();
                Country country3 = ((Team) o2).getCountry();
                if (country2.getRankingPoints() > country3.getRankingPoints()) {
                    return -1;
                }
                return country2.getRankingPoints() < country3.getRankingPoints() ? 1 : 0;
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < 4; i++) {
            arrayList2.add(new ArrayList());
            int min = Math.min(5, arrayList.size());
            for (int i2 = 0; i2 < min; i2++) {
                arrayList2.get(i).add(((Team) arrayList.get(0)).getCountry());
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i));
        }
        draw.setCompetitionId("ASIAN_CUP_QUALIFICATION");
        int i3 = year + 3;
        draw.setYear(i3);
        draw.setHost(ud.getHost("ASIAN_CUP", i3));
        draw.setPots(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < 5; i4++) {
            for (int i5 = 0; i5 < 4; i5++) {
                if (!arrayList2.get(i5).isEmpty()) {
                    arrayList3.add(arrayList2.get(i5).get(0).getNationalTeam());
                    arrayList2.get(i5).remove(0);
                }
            }
        }
        Team[][] teamArr = new Team[5][];
        boolean z = arrayList3.size() == 20;
        for (int i6 = 0; i6 < 5; i6++) {
            if (i6 < 4) {
                teamArr[i6] = new Team[4];
            } else if (z) {
                teamArr[i6] = new Team[4];
            } else {
                teamArr[i6] = new Team[3];
            }
            for (int i7 = 0; i7 < teamArr[i6].length; i7++) {
                teamArr[i6][i7] = (Team) arrayList3.get(0);
                arrayList3.remove(0);
            }
        }
        initSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        For4Teams2Rounds for4Teams2Rounds = new For4Teams2Rounds();
        For3Teams2Rounds for3Teams2Rounds = new For3Teams2Rounds();
        int[] iArr = {1, 2, 3, 3, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", for4Teams2Rounds, teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroup("B", for4Teams2Rounds, teams[1]), iArr));
        this.groupPhase.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroup("C", for4Teams2Rounds, teams[2]), iArr));
        this.groupPhase.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroup("D", for4Teams2Rounds, teams[3]), iArr));
        if (teams[4].length == 3) {
            this.groupPhase.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroup("E", for3Teams2Rounds, teams[4]), iArr));
        } else {
            this.groupPhase.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroup("E", for4Teams2Rounds, teams[4]), iArr));
        }
    }

    List<Week> getWeeksForGroup(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 12, 2);
        if (teams.length == 4) {
            iArr[0] = new int[]{4, 6};
            iArr[1] = new int[]{4, 6};
            iArr[2] = new int[]{6, 12};
            iArr[3] = new int[]{7, 12};
            iArr[4] = new int[]{3, 42};
            iArr[5] = new int[]{3, 42};
            iArr[6] = new int[]{6, 46};
            iArr[7] = new int[]{6, 46};
            iArr[8] = new int[]{3, 47};
            iArr[9] = new int[]{3, 47};
            iArr[10] = new int[]{4, 57};
            iArr[11] = new int[]{4, 57};
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                    int i5 = (i3 * 2) + i4;
                    ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year + 1);
                    ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiums().get(0));
                }
            }
        } else if (teams.length == 3) {
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
            iArr2[0] = new int[]{4, 6};
            iArr2[1] = new int[]{6, 12};
            iArr2[2] = new int[]{3, 42};
            iArr2[3] = new int[]{6, 46};
            iArr2[4] = new int[]{3, 47};
            iArr2[5] = new int[]{4, 57};
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                for (int i7 = 0; i7 < ((Week) arrayList.get(i6)).getMatches().size(); i7++) {
                    int i8 = i6 + i7;
                    ((Week) arrayList.get(i6)).getMatches().get(i7).setDayWeekAndYear(iArr2[i8][0], (byte) iArr2[i8][1], this.year + 1);
                    ((Week) arrayList.get(i6)).getMatches().get(i7).setVenue(((Week) arrayList.get(i6)).getMatches().get(i7).getHomeTeam().getCountry().getStadiums().get(0));
                }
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

    public void qualifyTeams(UserData ud, Context context) {
        boolean z = this.groupPhase.get(4).getTeams().size() == 4;
        ArrayList arrayList = new ArrayList();
        for (Group group : this.groupPhase) {
            List<CompetitionRecord> order = group.getOrder(null);
            ud.getAsianCupQualifiedTeams().add(order.get(0).getTeam());
            ud.getAsianCupQualifiedTeams().add(order.get(1).getTeam());
            if (z && group.getTeams().size() == 4) {
                arrayList.add(order.get(2));
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AsianCupQ.2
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
        if (z) {
            Team team = ((CompetitionRecord) arrayList.get(0)).getTeam();
            arrayList.remove(0);
            ud.getAsianCupQualifiedTeams().add(team);
        }
        Iterator<Team> it = ud.getAsianCupQualifiedTeams().iterator();
        while (it.hasNext()) {
            possiblyRaiseReputation(it.next(), ud, context);
        }
        for (Country country : Zone.getZoneWithId(4, ud.getZones()).getCountries()) {
            if (!ud.getAsianCupQualifiedTeams().contains(country.getNationalTeam())) {
                possiblyLowerReputation(country, ud);
            }
        }
    }

    void possiblyRaiseReputation(Team t, UserData ud, Context context) {
        if (t.getCountry().getSkill() <= 5.0d && t.getCountry().getSkill() >= 2.5d) {
            ud.raiseReputation(t.getCountry(), 10.0f, context);
        } else if (t.getCountry().getSkill() <= 2.0d) {
            ud.raiseReputation(t.getCountry(), 10.0f, context);
            ud.raiseReputation(t.getCountry(), 10.0f, context);
        }
    }

    void possiblyLowerReputation(Country c, UserData ud) {
        if (c.getSkill() >= 6.0d) {
            ud.lowerReputation(c);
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
}
