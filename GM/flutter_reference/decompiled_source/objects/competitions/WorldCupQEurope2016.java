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
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsA2016;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsC2016;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsD2016;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsG2016;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsI2016;
import pl.mkrstudio.truefootballnm.objects.schedules.For7Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class WorldCupQEurope2016 extends Competition {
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

    public WorldCupQEurope2016(int year) {
        this.type = CompetitionType.WORLD_CUP_QUALIFICATION;
        this.id = "WC_QUALIFICATION_EUROPE";
        this.year = year;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public int getNumberOfWeeks() {
        return this.knockoutPhase.size() + 7;
    }

    Team getTeam(String code, List<Country> countries) {
        for (Country country : countries) {
            if (country.getCode().equals(code)) {
                return country.getNationalTeam();
            }
        }
        return null;
    }

    public Draw draw(List<Country> countries, Country host) {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        Team[][] teamArr = new Team[9][];
        if (this.year == 2016) {
            teamArr[0] = new Team[6];
            teamArr[0][0] = getTeam("NED", countries);
            teamArr[0][1] = getTeam("FRA", countries);
            teamArr[0][2] = getTeam("SWE", countries);
            teamArr[0][3] = getTeam("BUL", countries);
            teamArr[0][4] = getTeam("BLR", countries);
            teamArr[0][5] = getTeam("LUX", countries);
            teamArr[1] = new Team[6];
            teamArr[1][0] = getTeam("LVA", countries);
            teamArr[1][1] = getTeam("HUN", countries);
            teamArr[1][2] = getTeam("AND", countries);
            teamArr[1][3] = getTeam("SUI", countries);
            teamArr[1][4] = getTeam("FRO", countries);
            teamArr[1][5] = getTeam("POR", countries);
            teamArr[2] = new Team[6];
            teamArr[2][0] = getTeam("GER", countries);
            teamArr[2][1] = getTeam("NIR", countries);
            teamArr[2][2] = getTeam("NOR", countries);
            teamArr[2][3] = getTeam("SMR", countries);
            teamArr[2][4] = getTeam("CZE", countries);
            teamArr[2][5] = getTeam("AZE", countries);
            teamArr[3] = new Team[6];
            teamArr[3][0] = getTeam("MDA", countries);
            teamArr[3][1] = getTeam("IRL", countries);
            teamArr[3][2] = getTeam("WAL", countries);
            teamArr[3][3] = getTeam("GEO", countries);
            teamArr[3][4] = getTeam("SRB", countries);
            teamArr[3][5] = getTeam("AUT", countries);
            teamArr[4] = new Team[6];
            teamArr[4][0] = getTeam("POL", countries);
            teamArr[4][1] = getTeam("ARM", countries);
            teamArr[4][2] = getTeam("KAZ", countries);
            teamArr[4][3] = getTeam("ROM", countries);
            teamArr[4][4] = getTeam("DEN", countries);
            teamArr[4][5] = getTeam("MNE", countries);
            teamArr[5] = new Team[6];
            teamArr[5][0] = getTeam("SVN", countries);
            teamArr[5][1] = getTeam("ENG", countries);
            teamArr[5][2] = getTeam("LTU", countries);
            teamArr[5][3] = getTeam("MLT", countries);
            teamArr[5][4] = getTeam("SVK", countries);
            teamArr[5][5] = getTeam("SCO", countries);
            teamArr[6] = new Team[6];
            teamArr[6][0] = getTeam("MKD", countries);
            teamArr[6][1] = getTeam("ITA", countries);
            teamArr[6][2] = getTeam("ALB", countries);
            teamArr[6][3] = getTeam("ESP", countries);
            teamArr[6][4] = getTeam("ISR", countries);
            teamArr[6][5] = getTeam("LIE", countries);
            teamArr[7] = new Team[6];
            teamArr[7][0] = getTeam("EST", countries);
            teamArr[7][1] = getTeam("GRE", countries);
            teamArr[7][2] = getTeam("BIH", countries);
            teamArr[7][3] = getTeam("CYP", countries);
            teamArr[7][4] = getTeam("GIB", countries);
            teamArr[7][5] = getTeam("BEL", countries);
            teamArr[8] = new Team[6];
            teamArr[8][0] = getTeam("ISL", countries);
            teamArr[8][1] = getTeam("TUR", countries);
            teamArr[8][2] = getTeam("UKR", countries);
            teamArr[8][3] = getTeam("CRO", countries);
            teamArr[8][4] = getTeam("FIN", countries);
            teamArr[8][5] = getTeam("KOS", countries);
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(countries);
            boolean remove = arrayList2.remove(host);
            Collections.sort(arrayList2, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQEurope2016.1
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
            int i = 0;
            while (true) {
                if (i >= (remove ? 6 : 7)) {
                    break;
                }
                arrayList.add(new ArrayList());
                int size = arrayList2.size();
                for (int i2 = 0; i2 < Math.min(9, size); i2++) {
                    arrayList.get(i).add((Country) arrayList2.get(0));
                    arrayList2.remove(0);
                }
                Collections.shuffle(arrayList.get(i));
                i++;
            }
            draw.setCompetitionId("WC_QUALIFICATION_EUROPE");
            draw.setYear(this.year);
            draw.setHost(host);
            draw.setPots(arrayList);
            int i3 = 0;
            while (i3 < 9) {
                int i4 = (remove || i3 != 8) ? 6 : 7;
                teamArr[i3] = new Team[i4];
                for (int i5 = 0; i5 < i4; i5++) {
                    if (!arrayList.get(i5).isEmpty()) {
                        teamArr[i3][i5] = arrayList.get(i5).get(0).getNationalTeam();
                        arrayList.get(i5).remove(0);
                    }
                }
                i3++;
            }
        }
        initSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        For6Teams2RoundsA2016 for6Teams2RoundsA2016 = new For6Teams2RoundsA2016();
        For6Teams2RoundsC2016 for6Teams2RoundsC2016 = new For6Teams2RoundsC2016();
        For6Teams2RoundsD2016 for6Teams2RoundsD2016 = new For6Teams2RoundsD2016();
        For6Teams2RoundsG2016 for6Teams2RoundsG2016 = new For6Teams2RoundsG2016();
        For6Teams2RoundsI2016 for6Teams2RoundsI2016 = new For6Teams2RoundsI2016();
        For7Teams2Rounds for7Teams2Rounds = new For7Teams2Rounds();
        int[] iArr = {1, 1, 2, 2, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", for6Teams2RoundsA2016, teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroup("B", for6Teams2RoundsA2016, teams[1]), iArr));
        this.groupPhase.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroup("C", for6Teams2RoundsC2016, teams[2]), iArr));
        this.groupPhase.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroup("D", for6Teams2RoundsD2016, teams[3]), iArr));
        this.groupPhase.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroup("E", for6Teams2RoundsC2016, teams[4]), iArr));
        this.groupPhase.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroup("F", for6Teams2RoundsC2016, teams[5]), iArr));
        this.groupPhase.add(new Group(RequestConfiguration.MAX_AD_CONTENT_RATING_G, Arrays.asList(teams[6]), getWeeksForGroup(RequestConfiguration.MAX_AD_CONTENT_RATING_G, for6Teams2RoundsG2016, teams[6]), iArr));
        this.groupPhase.add(new Group("H", Arrays.asList(teams[7]), getWeeksForGroup("H", for6Teams2RoundsA2016, teams[7]), iArr));
        if (teams[8].length == 6) {
            this.groupPhase.add(new Group("I", Arrays.asList(teams[8]), getWeeksForGroup("I", for6Teams2RoundsI2016, teams[8]), iArr));
        } else if (teams[8].length == 7) {
            this.groupPhase.add(new Group("I", Arrays.asList(teams[8]), getWeeksForGroup("I", for7Teams2Rounds, teams[8]), iArr));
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
        if (teams.length == 6) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 30, 2);
            iArr[0] = new int[]{3, 36};
            iArr[1] = new int[]{3, 36};
            iArr[2] = new int[]{3, 36};
            iArr[3] = new int[]{6, 40};
            iArr[4] = new int[]{6, 40};
            iArr[5] = new int[]{6, 40};
            iArr[6] = new int[]{2, 41};
            iArr[7] = new int[]{2, 41};
            iArr[8] = new int[]{2, 41};
            iArr[9] = new int[]{6, 45};
            iArr[10] = new int[]{6, 45};
            iArr[11] = new int[]{6, 45};
            iArr[12] = new int[]{7, 64};
            iArr[13] = new int[]{7, 64};
            iArr[14] = new int[]{7, 64};
            iArr[15] = new int[]{6, 75};
            iArr[16] = new int[]{6, 75};
            iArr[17] = new int[]{6, 75};
            iArr[18] = new int[]{5, 87};
            iArr[19] = new int[]{5, 87};
            iArr[20] = new int[]{5, 87};
            iArr[21] = new int[]{1, 87};
            iArr[22] = new int[]{1, 87};
            iArr[23] = new int[]{1, 87};
            iArr[24] = new int[]{7, 92};
            iArr[25] = new int[]{7, 92};
            iArr[26] = new int[]{7, 92};
            iArr[27] = new int[]{3, 93};
            iArr[28] = new int[]{3, 93};
            iArr[29] = new int[]{3, 93};
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                    int i5 = (i3 * 3) + i4;
                    ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                    ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
                }
            }
        } else if (teams.length == 7) {
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 42, 2);
            iArr2[0] = new int[]{3, 36};
            iArr2[1] = new int[]{3, 36};
            iArr2[2] = new int[]{3, 36};
            iArr2[3] = new int[]{6, 36};
            iArr2[4] = new int[]{6, 36};
            iArr2[5] = new int[]{6, 36};
            iArr2[6] = new int[]{6, 40};
            iArr2[7] = new int[]{6, 40};
            iArr2[8] = new int[]{6, 40};
            iArr2[9] = new int[]{2, 41};
            iArr2[10] = new int[]{2, 41};
            iArr2[11] = new int[]{2, 41};
            iArr2[12] = new int[]{6, 45};
            iArr2[13] = new int[]{6, 45};
            iArr2[14] = new int[]{6, 45};
            iArr2[15] = new int[]{2, 46};
            iArr2[16] = new int[]{2, 46};
            iArr2[17] = new int[]{2, 46};
            iArr2[18] = new int[]{7, 64};
            iArr2[19] = new int[]{7, 64};
            iArr2[20] = new int[]{7, 64};
            iArr2[21] = new int[]{3, 65};
            iArr2[22] = new int[]{3, 65};
            iArr2[23] = new int[]{3, 65};
            iArr2[24] = new int[]{6, 75};
            iArr2[25] = new int[]{6, 75};
            iArr2[26] = new int[]{6, 75};
            iArr2[27] = new int[]{2, 76};
            iArr2[28] = new int[]{2, 76};
            iArr2[29] = new int[]{2, 76};
            iArr2[30] = new int[]{5, 87};
            iArr2[31] = new int[]{5, 87};
            iArr2[32] = new int[]{5, 87};
            iArr2[33] = new int[]{1, 87};
            iArr2[34] = new int[]{1, 87};
            iArr2[35] = new int[]{1, 87};
            iArr2[36] = new int[]{7, 92};
            iArr2[37] = new int[]{7, 92};
            iArr2[38] = new int[]{7, 92};
            iArr2[39] = new int[]{3, 93};
            iArr2[40] = new int[]{3, 93};
            iArr2[41] = new int[]{3, 93};
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                for (int i7 = 0; i7 < ((Week) arrayList.get(i6)).getMatches().size(); i7++) {
                    int i8 = (i6 * 3) + i7;
                    ((Week) arrayList.get(i6)).getMatches().get(i7).setDayWeekAndYear(iArr2[i8][0], (byte) iArr2[i8][1], this.year);
                    ((Week) arrayList.get(i6)).getMatches().get(i7).setVenue(((Week) arrayList.get(i6)).getMatches().get(i7).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i6)).getMatches().get(i7).getAwayTeam()));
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

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public int getCurrentGroupOrWeek(Country chosenCountry) {
        if (this.currentWeek > 8) {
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

    public void initPlayOffs() {
        ArrayList arrayList = new ArrayList();
        for (Group group : this.groupPhase) {
            if (group.getTeams().size() == 6) {
                arrayList.add(group.getOrder(null).get(1));
            } else if (group.getTeams().size() == 7) {
                arrayList.add(group.getTeamForWCQEPlayoff());
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQEurope2016.2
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
        arrayList.remove(arrayList.size() - 1);
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQEurope2016.3
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Country country = ((CompetitionRecord) o1).getTeam().getCountry();
                Country country2 = ((CompetitionRecord) o2).getTeam().getCountry();
                if (country.getRankingPoints() > country2.getRankingPoints()) {
                    return -1;
                }
                return country.getRankingPoints() < country2.getRankingPoints() ? 1 : 0;
            }
        });
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (i < 4) {
                arrayList2.add(((CompetitionRecord) arrayList.get(i)).getTeam());
            } else {
                arrayList3.add(((CompetitionRecord) arrayList.get(i)).getTeam());
            }
        }
        Collections.shuffle(arrayList2);
        Collections.shuffle(arrayList3);
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 8, 2);
        iArr[0] = new int[]{5, 98};
        iArr[1] = new int[]{5, 98};
        iArr[2] = new int[]{5, 98};
        iArr[3] = new int[]{5, 98};
        iArr[4] = new int[]{2, 99};
        iArr[5] = new int[]{2, 99};
        iArr[6] = new int[]{2, 99};
        iArr[7] = new int[]{2, 99};
        Week week = new Week("playOff1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match((Team) arrayList3.get(0), (Team) arrayList2.get(0), this));
        week.getMatches().add(new Match((Team) arrayList3.get(1), (Team) arrayList2.get(1), this));
        week.getMatches().add(new Match((Team) arrayList3.get(2), (Team) arrayList2.get(2), this));
        week.getMatches().add(new Match((Team) arrayList3.get(3), (Team) arrayList2.get(3), this));
        for (int i2 = 0; i2 < week.getMatches().size(); i2++) {
            week.getMatches().get(i2).setDayWeekAndYear(iArr[i2][0], (byte) iArr[i2][1], this.year);
            week.getMatches().get(i2).setVenue(week.getMatches().get(i2).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i2).getAwayTeam()));
        }
        this.knockoutPhase.add(week);
        Week week2 = new Week("playOff2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        week2.getMatches().add(new Match((Team) arrayList2.get(0), (Team) arrayList3.get(0), this));
        week2.getMatches().add(new Match((Team) arrayList2.get(1), (Team) arrayList3.get(1), this));
        week2.getMatches().add(new Match((Team) arrayList2.get(2), (Team) arrayList3.get(2), this));
        week2.getMatches().add(new Match((Team) arrayList2.get(3), (Team) arrayList3.get(3), this));
        for (int i3 = 0; i3 < week2.getMatches().size(); i3++) {
            int i4 = i3 + 4;
            week2.getMatches().get(i3).setDayWeekAndYear(iArr[i4][0], (byte) iArr[i4][1], this.year);
            week2.getMatches().get(i3).setVenue(week2.getMatches().get(i3).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i3).getAwayTeam()));
        }
        this.knockoutPhase.add(week2);
    }

    public void qualifyTeams(UserData ud) {
        int i;
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else {
                arrayList.add(it.next().getOrder(null).get(0).getTeam());
            }
        }
        for (i = 0; i < 4; i++) {
            arrayList.add(this.knockoutPhase.get(1).getMatches().get(i).getAdvancedTeam(this.knockoutPhase.get(1).getRule()));
        }
        ud.setEuropeWCQualifiedTeams(arrayList);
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
