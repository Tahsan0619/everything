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
import pl.mkrstudio.truefootballnm.objects.schedules.For3Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class AsianChallengeCupQ extends Competition {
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

    public AsianChallengeCupQ(int year) {
        this.type = CompetitionType.REGIONAL_CUP_QUALIFICATION;
        this.id = "ASIAN_CHALLENGE_CUP_QUALIFICATION";
        this.year = year;
    }

    public Draw draw(UserData ud, int year) {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        Iterator<Team> it = ud.getAsianEmergingCountries().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        int i = year + 1;
        arrayList.remove(ud.getHost("ASIAN_CHALLENGE_CUP", i).getNationalTeam());
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AsianChallengeCupQ.1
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
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList2.add(new ArrayList());
            int min = Math.min(6, arrayList.size());
            for (int i3 = 0; i3 < min; i3++) {
                arrayList2.get(i2).add(((Team) arrayList.get(0)).getCountry());
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i2));
        }
        draw.setCompetitionId("ASIAN_CHALLENGE_CUP_QUALIFICATION");
        draw.setYear(year);
        draw.setHost(ud.getHost("ASIAN_CHALLENGE_CUP", i));
        draw.setPots(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < 6; i4++) {
            for (int i5 = 0; i5 < 4; i5++) {
                if (!arrayList2.get(i5).isEmpty()) {
                    arrayList3.add(arrayList2.get(i5).get(0).getNationalTeam());
                    arrayList2.get(i5).remove(0);
                }
            }
        }
        Team[][] teamArr = new Team[6][];
        for (int i6 = 0; i6 < 6; i6++) {
            if (i6 < 4) {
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
        For4Teams1Round for4Teams1Round = new For4Teams1Round();
        For3Teams1Round for3Teams1Round = new For3Teams1Round();
        int[] iArr = {1, 1, 2, 2, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", for4Teams1Round, teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroup("B", for4Teams1Round, teams[1]), iArr));
        this.groupPhase.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroup("C", for4Teams1Round, teams[2]), iArr));
        this.groupPhase.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroup("D", for4Teams1Round, teams[3]), iArr));
        this.groupPhase.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroup("E", for3Teams1Round, teams[4]), iArr));
        this.groupPhase.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroup("F", for3Teams1Round, teams[5]), iArr));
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
        Stadium stadium = ((Week) arrayList.get(0)).getMatches().get(0).getHomeTeam().getCountry().getStadiums().get(0);
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
        if (group.equals("A") || group.equals("B") || group.equals("C") || group.equals("D")) {
            iArr[0] = new int[]{7, 9};
            iArr[1] = new int[]{7, 9};
            iArr[2] = new int[]{2, 10};
            iArr[3] = new int[]{2, 10};
            iArr[4] = new int[]{4, 10};
            iArr[5] = new int[]{4, 10};
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                    int i5 = (i3 * 2) + i4;
                    ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                    ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(stadium);
                }
            }
        } else if (group.equals("E") || group.equals("F")) {
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 3, 2);
            iArr2[0] = new int[]{7, 9};
            iArr2[1] = new int[]{2, 10};
            iArr2[2] = new int[]{4, 10};
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                for (int i7 = 0; i7 < ((Week) arrayList.get(i6)).getMatches().size(); i7++) {
                    int i8 = i6 + i7;
                    ((Week) arrayList.get(i6)).getMatches().get(i7).setDayWeekAndYear(iArr2[i8][0], (byte) iArr2[i8][1], this.year);
                    ((Week) arrayList.get(i6)).getMatches().get(i7).setVenue(stadium);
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

    public void qualifyTeams(UserData ud) {
        ArrayList arrayList = new ArrayList();
        for (Group group : this.groupPhase) {
            List<CompetitionRecord> order = group.getOrder(null);
            ud.getAsianChallengeCupQualifiedTeams().add(order.get(0).getTeam());
            if (group.getTeams().size() == 3) {
                arrayList.add(order.get(1));
            } else if (group.getTeams().size() == 4) {
                CompetitionRecord competitionRecord = order.get(1);
                for (CompetitionRecord competitionRecord2 : group.getOrder(order.get(order.size() - 1).getTeam())) {
                    if (competitionRecord2.getTeam() == competitionRecord.getTeam()) {
                        arrayList.add(competitionRecord2);
                    }
                }
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AsianChallengeCupQ.2
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                CompetitionRecord competitionRecord3 = (CompetitionRecord) o1;
                CompetitionRecord competitionRecord4 = (CompetitionRecord) o2;
                if ((competitionRecord3.getWins() * 3) + competitionRecord3.getDraws() > (competitionRecord4.getWins() * 3) + competitionRecord4.getDraws()) {
                    return -1;
                }
                if ((competitionRecord3.getWins() * 3) + competitionRecord3.getDraws() < (competitionRecord4.getWins() * 3) + competitionRecord4.getDraws()) {
                    return 1;
                }
                if (competitionRecord3.getGoalsScored() - competitionRecord3.getGoalsLost() > competitionRecord4.getGoalsScored() - competitionRecord4.getGoalsLost()) {
                    return -1;
                }
                return competitionRecord3.getGoalsScored() - competitionRecord3.getGoalsLost() < competitionRecord4.getGoalsScored() - competitionRecord4.getGoalsLost() ? 1 : 0;
            }
        });
        Team team = ((CompetitionRecord) arrayList.get(0)).getTeam();
        arrayList.remove(0);
        ud.getAsianChallengeCupQualifiedTeams().add(team);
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
