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
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class AsianCupQ2016 extends Competition {
    List<Team> playoffTeams;
    List<Team> thirdRoundTeams;
    List<Group> groupPhase = new ArrayList();
    List<Week> knockoutPhase0 = new ArrayList();
    List<Week> knockoutPhase1 = new ArrayList();
    List<Team> asianChallengeCupQualifiedTeams = new ArrayList();
    boolean hostHere = false;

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
        return true;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase1() {
        return true;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase2() {
        return false;
    }

    public AsianCupQ2016(int year, List<Team> playoffTeams, List<Team> thirdRoundTeams) {
        this.playoffTeams = new ArrayList();
        this.thirdRoundTeams = new ArrayList();
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION;
        this.id = "ASIAN_CUP_QUALIFICATION";
        this.year = year;
        this.playoffTeams = playoffTeams;
        this.thirdRoundTeams = thirdRoundTeams;
    }

    public void draw(UserData ud, int year) {
        boolean z;
        Country host = ud.getHost("ASIAN_CUP", year + 3);
        if (this.thirdRoundTeams.contains(host.getNationalTeam())) {
            this.hostHere = true;
            this.thirdRoundTeams.remove(host.getNationalTeam());
            this.thirdRoundTeams.add(this.playoffTeams.get(0));
            this.playoffTeams.remove(0);
            z = true;
        } else {
            if (this.playoffTeams.contains(host.getNationalTeam())) {
                this.hostHere = true;
                this.playoffTeams.remove(host.getNationalTeam());
            }
            z = false;
        }
        if (year == 2016 && !z) {
            Team team = null;
            for (Team team2 : this.playoffTeams) {
                if (team2.getCountry().getCode().equals("IDN")) {
                    team = team2;
                }
            }
            if (team != null) {
                this.playoffTeams.remove(team);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.playoffTeams.size(); i++) {
            arrayList.add(this.playoffTeams.get(i).getCountry());
        }
        Collections.shuffle(arrayList);
        int i2 = (year != 2016 ? this.hostHere ? 10 : 8 : 10) / 2;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, i2, 2);
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = new int[]{5, 22};
        }
        Week week = new Week("firstRound1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        for (int i4 = 0; i4 < i2; i4++) {
            week.getMatches().add(new Match(((Country) arrayList.get(i4)).getNationalTeam(), ((Country) arrayList.get(i4 + i2)).getNationalTeam(), this));
        }
        for (int i5 = 0; i5 < week.getMatches().size(); i5++) {
            week.getMatches().get(i5).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
            week.getMatches().get(i5).setVenue(week.getMatches().get(i5).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i5).getAwayTeam()));
        }
        this.knockoutPhase0.add(week);
        for (int i6 = 0; i6 < i2; i6++) {
            iArr[i6] = new int[]{3, 23};
        }
        Week week2 = new Week("firstRound2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        for (int i7 = 0; i7 < i2; i7++) {
            week2.getMatches().add(new Match(((Country) arrayList.get(i7 + i2)).getNationalTeam(), ((Country) arrayList.get(i7)).getNationalTeam(), this));
        }
        for (int i8 = 0; i8 < week2.getMatches().size(); i8++) {
            week2.getMatches().get(i8).setDayWeekAndYear(iArr[i8][0], (byte) iArr[i8][1], this.year);
            week2.getMatches().get(i8).setVenue(week2.getMatches().get(i8).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i8).getAwayTeam()));
        }
        this.knockoutPhase0.add(week2);
    }

    public void initSecondKnockout(UserData ud, Context context) {
        for (int i = 0; i < this.knockoutPhase0.get(1).getMatches().size(); i++) {
            Team advancedTeam = this.knockoutPhase0.get(1).getMatches().get(i).getAdvancedTeam(this.knockoutPhase0.get(1).getRule());
            this.playoffTeams.remove(advancedTeam);
            this.thirdRoundTeams.add(advancedTeam);
        }
        Collections.shuffle(this.playoffTeams);
        int i2 = (this.year != 2016 ? this.hostHere ? 6 : 8 : 6) / 2;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, i2, 2);
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = new int[]{3, 36};
        }
        Week week = new Week("secondRound1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        for (int i4 = 0; i4 < i2; i4++) {
            week.getMatches().add(new Match(this.playoffTeams.get(i4), this.playoffTeams.get(i4 + i2), this));
        }
        for (int i5 = 0; i5 < week.getMatches().size(); i5++) {
            week.getMatches().get(i5).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
            week.getMatches().get(i5).setVenue(week.getMatches().get(i5).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i5).getAwayTeam()));
        }
        this.knockoutPhase1.add(week);
        for (int i6 = 0; i6 < i2; i6++) {
            iArr[i6] = new int[]{2, 41};
        }
        Week week2 = new Week("secondRound2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        for (int i7 = 0; i7 < i2; i7++) {
            week2.getMatches().add(new Match(this.playoffTeams.get(i7 + i2), this.playoffTeams.get(i7), this));
        }
        for (int i8 = 0; i8 < week2.getMatches().size(); i8++) {
            week2.getMatches().get(i8).setDayWeekAndYear(iArr[i8][0], (byte) iArr[i8][1], this.year);
            week2.getMatches().get(i8).setVenue(week2.getMatches().get(i8).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i8).getAwayTeam()));
        }
        this.knockoutPhase1.add(week2);
    }

    public Draw initGroupPhase(UserData ud, Context context) {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.thirdRoundTeams.size(); i++) {
            arrayList.add(this.thirdRoundTeams.get(i).getCountry());
        }
        for (int i2 = 0; i2 < this.knockoutPhase1.get(1).getMatches().size(); i2++) {
            arrayList.add(this.knockoutPhase1.get(1).getMatches().get(i2).getAdvancedTeam(this.knockoutPhase1.get(1).getRule()).getCountry());
            ud.getAsianChallengeCupQualifiedTeams().add(this.knockoutPhase1.get(1).getMatches().get(i2).getLostTeam(this.knockoutPhase1.get(1).getRule()));
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AsianCupQ2016.1
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Country country = (Country) o1;
                Country country2 = (Country) o2;
                if (country.getRankingPoints() > country2.getRankingPoints()) {
                    return -1;
                }
                return country.getRankingPoints() < country2.getRankingPoints() ? 1 : 0;
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < 4; i3++) {
            arrayList2.add(new ArrayList());
            int size = arrayList.size();
            for (int i4 = 0; i4 < Math.min(6, size); i4++) {
                arrayList2.get(i3).add((Country) arrayList.get(0));
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i3));
        }
        draw.setCompetitionId("ASIAN_CUP_QUALIFICATION");
        draw.setYear(this.year + 3);
        draw.setHost(ud.getHost("ASIAN_CUP", this.year + 3));
        draw.setPots(arrayList2);
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 6, 4);
        for (int i5 = 0; i5 < 6; i5++) {
            for (int i6 = 0; i6 < 4; i6++) {
                if (!arrayList2.get(i6).isEmpty()) {
                    teamArr[i5][i6] = arrayList2.get(i6).get(0).getNationalTeam();
                    arrayList2.get(i6).remove(0);
                }
            }
        }
        initSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        For4Teams2Rounds for4Teams2Rounds = new For4Teams2Rounds();
        int[] iArr = {1, 2, -1, -1, -1, -1, -1, -1};
        if (this.hostHere) {
            iArr = new int[]{1, 1, 2, 2, -1, -1, -1, -1};
        }
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", for4Teams2Rounds, teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroup("B", for4Teams2Rounds, teams[1]), iArr));
        this.groupPhase.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroup("C", for4Teams2Rounds, teams[2]), iArr));
        this.groupPhase.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroup("D", for4Teams2Rounds, teams[3]), iArr));
        this.groupPhase.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroup("E", for4Teams2Rounds, teams[4]), iArr));
        this.groupPhase.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroup("F", for4Teams2Rounds, teams[5]), iArr));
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
        Iterator<Week> it2 = this.knockoutPhase0.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().getTodayMatches(time));
        }
        Iterator<Week> it3 = this.knockoutPhase1.iterator();
        while (it3.hasNext()) {
            arrayList.addAll(it3.next().getTodayMatches(time));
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
        Iterator<Week> it2 = this.knockoutPhase0.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().getMatches(dates, team));
        }
        Iterator<Week> it3 = this.knockoutPhase1.iterator();
        while (it3.hasNext()) {
            arrayList.addAll(it3.next().getMatches(dates, team));
        }
        return arrayList;
    }

    public void qualifyTeams(UserData ud, Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase.iterator();
        while (it.hasNext()) {
            List<CompetitionRecord> order = it.next().getOrder(null);
            ud.getAsianCupQualifiedTeams().add(order.get(0).getTeam());
            if (!this.hostHere) {
                ud.getAsianCupQualifiedTeams().add(order.get(1).getTeam());
            } else {
                arrayList.add(order.get(1));
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AsianCupQ2016.2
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
        if (this.hostHere) {
            for (int i = 0; i < 5; i++) {
                Team team = ((CompetitionRecord) arrayList.get(0)).getTeam();
                arrayList.remove(0);
                ud.getAsianCupQualifiedTeams().add(team);
            }
        }
        Iterator<Team> it2 = ud.getAsianCupQualifiedTeams().iterator();
        while (it2.hasNext()) {
            possiblyRaiseReputation(it2.next(), ud, context);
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
    public List<Week> getKnockoutPhase0() {
        return this.knockoutPhase0;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase1() {
        return this.groupPhase;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase1() {
        return this.knockoutPhase1;
    }
}
