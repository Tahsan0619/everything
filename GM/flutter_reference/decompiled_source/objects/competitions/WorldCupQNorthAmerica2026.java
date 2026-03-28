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
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.Time;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Week;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams1Round;
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class WorldCupQNorthAmerica2026 extends Competition {
    Country host;
    List<Group> groupPhase1 = new ArrayList();
    List<Week> knockoutPhase1 = new ArrayList();
    List<Group> groupPhase2 = new ArrayList();
    List<Country> groupPhase1Countries = new ArrayList();
    List<Country> groupPhase2Countries = new ArrayList();
    List<Country> allTeams = new ArrayList();

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase3() {
        return null;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase0() {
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
        return true;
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
        return false;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase2() {
        return false;
    }

    public WorldCupQNorthAmerica2026(int year) {
        this.type = CompetitionType.WORLD_CUP_QUALIFICATION;
        this.id = "WC_QUALIFICATION_NORTH_AMERICA";
        this.year = year;
    }

    public Draw drawFirstGroupPhase(List<Country> countries, Country host) {
        ArrayList arrayList = new ArrayList();
        this.host = host;
        arrayList.addAll(countries);
        this.allTeams.addAll(countries);
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica2026.1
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
        for (int i = 0; i < 25; i++) {
            this.groupPhase1Countries.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
        Collections.shuffle(this.groupPhase1Countries);
        for (int i2 = 0; i2 < 10; i2++) {
            this.groupPhase2Countries.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
        if (host.getContinent().getId() == 3) {
            this.groupPhase2Countries.remove(host);
        } else if (host.getCode().equals("MUC")) {
            List<Country> list = this.groupPhase2Countries;
            list.remove(getCountry("USA", list));
            List<Country> list2 = this.groupPhase2Countries;
            list2.remove(getCountry("MEX", list2));
            List<Country> list3 = this.groupPhase2Countries;
            list3.remove(getCountry("CAN", list3));
        }
        Draw draw = new Draw();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(this.groupPhase1Countries);
        Collections.sort(arrayList2, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica2026.2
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
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 5, 5);
        ArrayList arrayList3 = new ArrayList();
        for (int i3 = 0; i3 < 5; i3++) {
            arrayList3.add(new ArrayList());
            int size = arrayList2.size();
            for (int i4 = 0; i4 < Math.min(5, size); i4++) {
                arrayList3.get(i3).add((Country) arrayList2.get(0));
                arrayList2.remove(0);
            }
            Collections.shuffle(arrayList3.get(i3));
        }
        draw.setCompetitionId("WC_QUALIFICATION_NORTH_AMERICA");
        draw.setYear(this.year + 2);
        draw.setHost(host);
        draw.setPots(arrayList3);
        for (int i5 = 0; i5 < 5; i5++) {
            for (int i6 = 0; i6 < 5; i6++) {
                if (!arrayList3.get(i6).isEmpty()) {
                    teamArr[i5][i6] = arrayList3.get(i6).get(0).getNationalTeam();
                    arrayList3.get(i6).remove(0);
                }
            }
        }
        initFirstSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    Country getCountry(String code, List<Country> countries) {
        for (Country country : countries) {
            if (country.getCode().equals(code)) {
                return country;
            }
        }
        return null;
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

    public void initSecondGroupPhase() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.groupPhase2Countries);
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getOrder(null).get(0).getTeam().getCountry());
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica2026.3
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
        Team[][] teamArr = new Team[3][];
        if (this.host.getContinent().getId() == 3) {
            teamArr[0] = new Team[5];
            teamArr[1] = new Team[5];
            teamArr[2] = new Team[4];
        } else if (this.host.getCode().equals("MUC")) {
            teamArr[0] = new Team[4];
            teamArr[1] = new Team[4];
            teamArr[2] = new Team[4];
        } else {
            teamArr[0] = new Team[5];
            teamArr[1] = new Team[5];
            teamArr[2] = new Team[5];
        }
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            if (i >= (this.host.getCode().equals("MUC") ? 4 : 5)) {
                break;
            }
            arrayList2.add(new ArrayList());
            int size = arrayList.size();
            if (this.host.getContinent().getId() == 3 && i == 0) {
                size = 2;
            }
            for (int i2 = 0; i2 < Math.min(3, size); i2++) {
                ((List) arrayList2.get(i)).add((Country) arrayList.get(0));
                arrayList.remove(0);
            }
            Collections.shuffle((List) arrayList2.get(i));
            i++;
        }
        int i3 = 0;
        while (i3 < 3) {
            int i4 = 0;
            while (true) {
                if (i4 < (this.host.getCode().equals("MUC") ? 4 : 5)) {
                    if (!((List) arrayList2.get(i4)).isEmpty()) {
                        teamArr[i3][(i3 == 2 && this.host.getContinent().getId() == 3) ? i4 - 1 : i4] = ((Country) ((List) arrayList2.get(i4)).get(0)).getNationalTeam();
                        ((List) arrayList2.get(i4)).remove(0);
                    }
                    i4++;
                }
            }
            i3++;
        }
        initSecondSchedule(teamArr);
    }

    public void initFirstSchedule(Team[][] teams) {
        For5Teams1Round for5Teams1Round = new For5Teams1Round();
        int[] iArr = {1, 1, -1, -1, -1, -1, -1, -1};
        this.groupPhase1.add(new Group("A", Arrays.asList(teams[0]), getWeeksForFirstGroupPhase("A", for5Teams1Round, teams[0]), iArr));
        this.groupPhase1.add(new Group("B", Arrays.asList(teams[1]), getWeeksForFirstGroupPhase("B", for5Teams1Round, teams[1]), iArr));
        this.groupPhase1.add(new Group("C", Arrays.asList(teams[2]), getWeeksForFirstGroupPhase("C", for5Teams1Round, teams[2]), iArr));
        this.groupPhase1.add(new Group("D", Arrays.asList(teams[3]), getWeeksForFirstGroupPhase("D", for5Teams1Round, teams[3]), iArr));
        this.groupPhase1.add(new Group("E", Arrays.asList(teams[4]), getWeeksForFirstGroupPhase("E", for5Teams1Round, teams[4]), iArr));
    }

    public void initSecondSchedule(Team[][] teams) {
        For4Teams2Rounds for4Teams2Rounds = new For4Teams2Rounds();
        For5Teams2Rounds for5Teams2Rounds = new For5Teams2Rounds();
        int[] iArr = {1, 2, -1, -1, -1, -1, -1, -1};
        int[] iArr2 = {1, 1, -1, -1, -1, -1, -1, -1};
        if (this.host.getContinent().getId() == 3) {
            this.groupPhase2.add(new Group("A (2)", Arrays.asList(teams[0]), getWeeksForGroupFor5Teams("A (2)", for5Teams2Rounds, teams[0]), iArr));
            this.groupPhase2.add(new Group("B (2)", Arrays.asList(teams[1]), getWeeksForGroupFor5Teams("B (2)", for5Teams2Rounds, teams[1]), iArr));
            this.groupPhase2.add(new Group("C (2)", Arrays.asList(teams[2]), getWeeksForGroupFor4Teams("C (2)", for4Teams2Rounds, teams[2]), iArr2));
        } else if (this.host.getCode().equals("MUC")) {
            this.groupPhase2.add(new Group("A (2)", Arrays.asList(teams[0]), getWeeksForGroupFor4Teams("A (2)", for4Teams2Rounds, teams[0]), iArr2));
            this.groupPhase2.add(new Group("B (2)", Arrays.asList(teams[1]), getWeeksForGroupFor4Teams("B (2)", for4Teams2Rounds, teams[1]), iArr2));
            this.groupPhase2.add(new Group("C (2)", Arrays.asList(teams[2]), getWeeksForGroupFor4Teams("C (2)", for4Teams2Rounds, teams[2]), iArr2));
        } else {
            this.groupPhase2.add(new Group("A (2)", Arrays.asList(teams[0]), getWeeksForGroupFor5Teams("A (2)", for5Teams2Rounds, teams[0]), iArr));
            this.groupPhase2.add(new Group("B (2)", Arrays.asList(teams[1]), getWeeksForGroupFor5Teams("B (2)", for5Teams2Rounds, teams[1]), iArr));
            this.groupPhase2.add(new Group("C (2)", Arrays.asList(teams[2]), getWeeksForGroupFor5Teams("C (2)", for5Teams2Rounds, teams[2]), iArr));
        }
    }

    List<Week> getWeeksForFirstGroupPhase(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 10, 2);
        iArr[0] = new int[]{4, 36};
        iArr[1] = new int[]{5, 36};
        iArr[2] = new int[]{7, 36};
        iArr[3] = new int[]{1, 36};
        iArr[4] = new int[]{3, 37};
        iArr[5] = new int[]{4, 41};
        iArr[6] = new int[]{6, 41};
        iArr[7] = new int[]{7, 41};
        iArr[8] = new int[]{3, 42};
        iArr[9] = new int[]{3, 42};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    List<Week> getWeeksForGroupFor4Teams(String group, Schedule schedule, Team[] teams) {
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
        iArr[0] = new int[]{6, 6};
        iArr[1] = new int[]{6, 6};
        iArr[2] = new int[]{6, 11};
        iArr[3] = new int[]{6, 11};
        iArr[4] = new int[]{6, 21};
        iArr[5] = new int[]{6, 21};
        iArr[6] = new int[]{6, 36};
        iArr[7] = new int[]{6, 36};
        iArr[8] = new int[]{3, 37};
        iArr[9] = new int[]{3, 37};
        iArr[10] = new int[]{3, 42};
        iArr[11] = new int[]{3, 42};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year + 1);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    List<Week> getWeeksForGroupFor5Teams(String group, Schedule schedule, Team[] teams) {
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
        iArr[0] = new int[]{6, 6};
        iArr[1] = new int[]{6, 6};
        iArr[2] = new int[]{3, 7};
        iArr[3] = new int[]{3, 7};
        iArr[4] = new int[]{6, 11};
        iArr[5] = new int[]{6, 11};
        iArr[6] = new int[]{3, 12};
        iArr[7] = new int[]{3, 12};
        iArr[8] = new int[]{6, 21};
        iArr[9] = new int[]{6, 21};
        iArr[10] = new int[]{3, 22};
        iArr[11] = new int[]{3, 22};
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
        Iterator<Group> it2 = this.groupPhase2.iterator();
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
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getMatches(dates, team));
        }
        Iterator<Group> it2 = this.groupPhase2.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().getMatches(dates, team));
        }
        Iterator<Week> it3 = this.knockoutPhase1.iterator();
        while (it3.hasNext()) {
            arrayList.addAll(it3.next().getMatches(dates, team));
        }
        return arrayList;
    }

    public void qualifyTeams(UserData ud) {
        ArrayList arrayList = new ArrayList();
        if (this.host.getContinent().getId() == 3) {
            for (int i = 0; i < 2; i++) {
                for (int i2 = 0; i2 < 2; i2++) {
                    arrayList.add(this.groupPhase2.get(i).getOrder(null).get(i2).getTeam());
                }
            }
            arrayList.add(this.groupPhase2.get(2).getOrder(null).get(0).getTeam());
        } else if (this.host.getCode().equals("MUC")) {
            for (int i3 = 0; i3 < 3; i3++) {
                arrayList.add(this.groupPhase2.get(i3).getOrder(null).get(0).getTeam());
            }
        } else {
            for (int i4 = 0; i4 < 3; i4++) {
                for (int i5 = 0; i5 < 2; i5++) {
                    arrayList.add(this.groupPhase2.get(i4).getOrder(null).get(i5).getTeam());
                }
            }
        }
        ud.setNorthAmericaWCQualifiedTeams(arrayList);
    }

    public List<Team> getTeamsForPlayoff() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Group> it = this.groupPhase2.iterator();
        while (it.hasNext()) {
            List<CompetitionRecord> order = it.next().getOrder(null);
            arrayList.add(order.get(1));
            arrayList2.add(order.get(2));
        }
        if (this.host.getContinent().getId() == 3) {
            arrayList3.add(this.groupPhase2.get(2).getOrder(null).get(1).getTeam());
            Collections.sort(arrayList2, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica2026.4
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
            arrayList3.add(((CompetitionRecord) arrayList2.get(0)).getTeam());
        } else if (this.host.getCode().equals("MUC")) {
            Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica2026.5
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
            arrayList3.add(((CompetitionRecord) arrayList.get(0)).getTeam());
            arrayList3.add(((CompetitionRecord) arrayList.get(1)).getTeam());
        } else {
            Collections.sort(arrayList2, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica2026.6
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
            arrayList3.add(((CompetitionRecord) arrayList2.get(0)).getTeam());
        }
        return arrayList3;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public int getCurrentGroupOrWeek(Country chosenCountry) {
        if (this.currentWeek < 6) {
            return this.currentWeek;
        }
        return 0;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase1() {
        return this.groupPhase1;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase2() {
        return this.groupPhase2;
    }
}
