package pl.mkrstudio.truefootballnm.objects.competitions;

import com.google.android.gms.ads.RequestConfiguration;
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
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class WorldCupQAfrica2026 extends Competition {
    boolean africanHost;
    Country worldCupHost;
    List<Week> knockoutPhase0 = new ArrayList();
    List<Group> groupPhase1 = new ArrayList();
    List<Week> knockoutPhase1 = new ArrayList();
    List<Country> pot1 = new ArrayList();
    List<Country> allCountries = new ArrayList();

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase2() {
        return null;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase3() {
        return null;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase1() {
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
        return false;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase2() {
        return false;
    }

    public WorldCupQAfrica2026(int year) {
        this.type = CompetitionType.WORLD_CUP_QUALIFICATION;
        this.id = "WC_QUALIFICATION_AFRICA";
        this.year = year;
    }

    Team getNationalTeam(String code, List<Country> countries) {
        for (Country country : countries) {
            if (country.getCode().equals(code)) {
                return country.getNationalTeam();
            }
        }
        return null;
    }

    Team getNationalTeam(String code, Team[] teams) {
        for (Team team : teams) {
            if (team.getCountry().getCode().equals(code)) {
                return team;
            }
        }
        return null;
    }

    public void draw(List<Country> countries, Country host) {
        this.worldCupHost = host;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(countries);
        this.allCountries.addAll(countries);
        this.africanHost = false;
        if (arrayList.contains(host)) {
            this.africanHost = true;
            arrayList.remove(host);
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica2026.1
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
        int i = this.africanHost ? 26 : 18;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList2.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
        Collections.shuffle(arrayList2);
        int i3 = i / 2;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, i3, 2);
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = new int[]{4, 41};
        }
        Week week = new Week("firstRound1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        for (int i5 = 0; i5 < i3; i5++) {
            week.getMatches().add(new Match(((Country) arrayList2.get(i5)).getNationalTeam(), ((Country) arrayList2.get(i5 + i3)).getNationalTeam(), this));
        }
        for (int i6 = 0; i6 < week.getMatches().size(); i6++) {
            System.out.println(i6);
            week.getMatches().get(i6).setDayWeekAndYear(iArr[i6][0], (byte) iArr[i6][1], this.year);
            week.getMatches().get(i6).setVenue(week.getMatches().get(i6).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i6).getAwayTeam()));
        }
        this.knockoutPhase0.add(week);
        for (int i7 = 0; i7 < i3; i7++) {
            iArr[i7] = new int[]{1, 41};
        }
        Week week2 = new Week("firstRound2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        for (int i8 = 0; i8 < i3; i8++) {
            week2.getMatches().add(new Match(((Country) arrayList2.get(i8 + i3)).getNationalTeam(), ((Country) arrayList2.get(i8)).getNationalTeam(), this));
        }
        for (int i9 = 0; i9 < week2.getMatches().size(); i9++) {
            week2.getMatches().get(i9).setDayWeekAndYear(iArr[i9][0], (byte) iArr[i9][1], this.year);
            week2.getMatches().get(i9).setVenue(week2.getMatches().get(i9).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i9).getAwayTeam()));
        }
        this.knockoutPhase0.add(week2);
        int i10 = this.africanHost ? 27 : 36;
        for (int i11 = 0; i11 < i10; i11++) {
            this.pot1.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
    }

    public Draw initGroupPhase() {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.pot1);
        for (int i = 0; i < this.knockoutPhase0.get(1).getMatches().size(); i++) {
            arrayList.add(this.knockoutPhase0.get(1).getMatches().get(i).getAdvancedTeam(this.knockoutPhase0.get(1).getRule()).getCountry());
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica2026.2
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
        int i2 = this.africanHost ? 8 : 9;
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < 5; i3++) {
            arrayList2.add(new ArrayList());
            int size = arrayList.size();
            for (int i4 = 0; i4 < Math.min(i2, size); i4++) {
                arrayList2.get(i3).add((Country) arrayList.get(0));
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i3));
        }
        draw.setCompetitionId("WC_QUALIFICATION_AFRICA");
        draw.setYear(this.year + 2);
        draw.setHost(this.worldCupHost);
        draw.setPots(arrayList2);
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, i2, 5);
        for (int i5 = 0; i5 < i2; i5++) {
            for (int i6 = 0; i6 < 5; i6++) {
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
        For5Teams2Rounds for5Teams2Rounds = new For5Teams2Rounds();
        int[] iArr = {1, 1, -1, -1, -1, -1, -1, -1};
        this.groupPhase1.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroupPhase("A", for5Teams2Rounds, teams[0]), iArr));
        this.groupPhase1.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroupPhase("B", for5Teams2Rounds, teams[1]), iArr));
        this.groupPhase1.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroupPhase("C", for5Teams2Rounds, teams[2]), iArr));
        this.groupPhase1.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroupPhase("D", for5Teams2Rounds, teams[3]), iArr));
        this.groupPhase1.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroupPhase("E", for5Teams2Rounds, teams[4]), iArr));
        this.groupPhase1.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroupPhase("F", for5Teams2Rounds, teams[5]), iArr));
        this.groupPhase1.add(new Group(RequestConfiguration.MAX_AD_CONTENT_RATING_G, Arrays.asList(teams[6]), getWeeksForGroupPhase(RequestConfiguration.MAX_AD_CONTENT_RATING_G, for5Teams2Rounds, teams[6]), iArr));
        this.groupPhase1.add(new Group("H", Arrays.asList(teams[7]), getWeeksForGroupPhase("H", for5Teams2Rounds, teams[7]), iArr));
        if (teams.length == 9) {
            this.groupPhase1.add(new Group("I", Arrays.asList(teams[8]), getWeeksForGroupPhase("I", for5Teams2Rounds, teams[8]), iArr));
        }
    }

    List<Week> getWeeksForGroupPhase(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 20, 2);
        iArr[0] = new int[]{6, 8};
        iArr[1] = new int[]{6, 8};
        iArr[2] = new int[]{3, 9};
        iArr[3] = new int[]{3, 9};
        iArr[4] = new int[]{6, 14};
        iArr[5] = new int[]{6, 14};
        iArr[6] = new int[]{3, 15};
        iArr[7] = new int[]{3, 15};
        iArr[8] = new int[]{6, 23};
        iArr[9] = new int[]{6, 23};
        iArr[10] = new int[]{3, 24};
        iArr[11] = new int[]{3, 24};
        iArr[12] = new int[]{6, 36};
        iArr[13] = new int[]{6, 36};
        iArr[14] = new int[]{3, 37};
        iArr[15] = new int[]{3, 37};
        iArr[16] = new int[]{6, 41};
        iArr[17] = new int[]{6, 41};
        iArr[18] = new int[]{3, 42};
        iArr[19] = new int[]{3, 42};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year + 1);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Match> getTodayMatches(Time time) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getTodayMatches(time));
        }
        Iterator<Week> it2 = this.knockoutPhase0.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().getTodayMatches(time));
        }
        return arrayList;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Match> getMatches(List<String> dates, Team team) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getMatches(dates, team));
        }
        Iterator<Week> it2 = this.knockoutPhase0.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().getMatches(dates, team));
        }
        return arrayList;
    }

    public void qualifyTeams(UserData ud) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.groupPhase1.size(); i++) {
            arrayList.add(this.groupPhase1.get(i).getOrder(null).get(0).getTeam());
        }
        ud.setAfricaWCQualifiedTeams(arrayList);
    }

    public List<Team> getTeamsForPlayoff() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getOrder(null).get(1));
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica2026.3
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
        arrayList2.add(((CompetitionRecord) arrayList.get(0)).getTeam());
        if (this.worldCupHost.getContinent().getId() == 5) {
            arrayList2.add(((CompetitionRecord) arrayList.get(1)).getTeam());
        }
        return arrayList2;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public int getCurrentGroupOrWeek(Country chosenCountry) {
        if (this.currentWeek < 6) {
            return this.currentWeek;
        }
        return 0;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase0() {
        return this.knockoutPhase0;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase1() {
        return this.groupPhase1;
    }
}
