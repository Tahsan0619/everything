package pl.mkrstudio.truefootballnm.objects.competitions;

import android.content.Context;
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
import pl.mkrstudio.truefootballnm.objects.Zone;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsA;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsB;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsC;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsD;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsE;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsF;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsG;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsH;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class EuropaCupQ2016 extends Competition {
    List<Group> groupPhase = new ArrayList();
    List<Week> knockoutPhase = new ArrayList();
    List<Team> qualifiedTeams = new ArrayList();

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

    public EuropaCupQ2016(int year) {
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION;
        this.id = "EC_QUALIFICATION";
        this.year = year;
    }

    public Draw draw(UserData ud, int year) {
        Draw draw = new Draw();
        new ArrayList();
        Team[][] teamArr = new Team[9][];
        int i = year + 2;
        Country host = ud.getHost("EUROPA_CUP", i);
        draw.setCompetitionId("EC_QUALIFICATION");
        draw.setYear(i);
        draw.setHost(ud.getHost("EUROPA_CUP", i));
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Zone.getZoneWithId(1, ud.getZones()).getCountries());
        arrayList.remove(host);
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.EuropaCupQ2016.1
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
        for (int i2 = 0; i2 < 6; i2++) {
            arrayList2.add(new ArrayList());
            int size = arrayList.size();
            for (int i3 = 0; i3 < Math.min(9, size); i3++) {
                arrayList2.get(i2).add((Country) arrayList.get(0));
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i2));
        }
        draw.setPots(arrayList2);
        for (int i4 = 0; i4 < 9; i4++) {
            teamArr[i4] = new Team[6];
            for (int i5 = 0; i5 < 6; i5++) {
                if (!arrayList2.get(i5).isEmpty()) {
                    teamArr[i4][i5] = arrayList2.get(i5).get(0).getNationalTeam();
                    arrayList2.get(i5).remove(0);
                }
            }
        }
        draw.setGroups(teamArr);
        initSchedule(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        int[] iArr = {1, 2, 3, 3, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroupsABH("A", new For6Teams2RoundsA(), teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroupsABH("B", new For6Teams2RoundsB(), teams[1]), iArr));
        this.groupPhase.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroupsCEG("C", new For6Teams2RoundsC(), teams[2]), iArr));
        this.groupPhase.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroupsDF("D", new For6Teams2RoundsD(), teams[3]), iArr));
        this.groupPhase.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroupsCEG("E", new For6Teams2RoundsE(), teams[4]), iArr));
        this.groupPhase.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroupsDF("F", new For6Teams2RoundsF(), teams[5]), iArr));
        this.groupPhase.add(new Group(RequestConfiguration.MAX_AD_CONTENT_RATING_G, Arrays.asList(teams[6]), getWeeksForGroupsCEG(RequestConfiguration.MAX_AD_CONTENT_RATING_G, new For6Teams2RoundsG(), teams[6]), iArr));
        this.groupPhase.add(new Group("H", Arrays.asList(teams[7]), getWeeksForGroupsABH("H", new For6Teams2RoundsH(), teams[7]), iArr));
        this.groupPhase.add(new Group("I", Arrays.asList(teams[8]), getWeeksForGroupsDF("I", new For6Teams2RoundsD(), teams[8]), iArr));
    }

    List<Week> getWeeksForGroupsABH(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 30, 2);
        iArr[0] = new int[]{3, 37};
        iArr[1] = new int[]{3, 37};
        iArr[2] = new int[]{3, 37};
        iArr[3] = new int[]{6, 41};
        iArr[4] = new int[]{6, 41};
        iArr[5] = new int[]{6, 41};
        iArr[6] = new int[]{2, 42};
        iArr[7] = new int[]{2, 42};
        iArr[8] = new int[]{2, 42};
        iArr[9] = new int[]{1, 46};
        iArr[10] = new int[]{1, 46};
        iArr[11] = new int[]{1, 46};
        iArr[12] = new int[]{7, 65};
        iArr[13] = new int[]{7, 65};
        iArr[14] = new int[]{7, 65};
        iArr[15] = new int[]{6, 76};
        iArr[16] = new int[]{6, 76};
        iArr[17] = new int[]{6, 76};
        iArr[18] = new int[]{5, 88};
        iArr[19] = new int[]{5, 88};
        iArr[20] = new int[]{5, 88};
        iArr[21] = new int[]{1, 88};
        iArr[22] = new int[]{1, 88};
        iArr[23] = new int[]{1, 88};
        iArr[24] = new int[]{7, 93};
        iArr[25] = new int[]{7, 93};
        iArr[26] = new int[]{7, 93};
        iArr[27] = new int[]{3, 94};
        iArr[28] = new int[]{3, 94};
        iArr[29] = new int[]{3, 94};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 3) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    List<Week> getWeeksForGroupsCEG(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 30, 2);
        iArr[0] = new int[]{2, 37};
        iArr[1] = new int[]{2, 37};
        iArr[2] = new int[]{2, 37};
        iArr[3] = new int[]{5, 41};
        iArr[4] = new int[]{5, 41};
        iArr[5] = new int[]{5, 41};
        iArr[6] = new int[]{1, 41};
        iArr[7] = new int[]{1, 41};
        iArr[8] = new int[]{1, 41};
        iArr[9] = new int[]{7, 46};
        iArr[10] = new int[]{7, 46};
        iArr[11] = new int[]{7, 46};
        iArr[12] = new int[]{6, 65};
        iArr[13] = new int[]{6, 65};
        iArr[14] = new int[]{6, 65};
        iArr[15] = new int[]{1, 76};
        iArr[16] = new int[]{1, 76};
        iArr[17] = new int[]{1, 76};
        iArr[18] = new int[]{7, 88};
        iArr[19] = new int[]{7, 88};
        iArr[20] = new int[]{7, 88};
        iArr[21] = new int[]{3, 89};
        iArr[22] = new int[]{3, 89};
        iArr[23] = new int[]{3, 89};
        iArr[24] = new int[]{6, 93};
        iArr[25] = new int[]{6, 93};
        iArr[26] = new int[]{6, 93};
        iArr[27] = new int[]{2, 94};
        iArr[28] = new int[]{2, 94};
        iArr[29] = new int[]{2, 94};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 3) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    List<Week> getWeeksForGroupsDF(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 30, 2);
        iArr[0] = new int[]{1, 36};
        iArr[1] = new int[]{1, 36};
        iArr[2] = new int[]{1, 36};
        iArr[3] = new int[]{7, 41};
        iArr[4] = new int[]{7, 41};
        iArr[5] = new int[]{7, 41};
        iArr[6] = new int[]{3, 42};
        iArr[7] = new int[]{3, 42};
        iArr[8] = new int[]{3, 42};
        iArr[9] = new int[]{6, 46};
        iArr[10] = new int[]{6, 46};
        iArr[11] = new int[]{6, 46};
        iArr[12] = new int[]{1, 65};
        iArr[13] = new int[]{1, 65};
        iArr[14] = new int[]{1, 65};
        iArr[15] = new int[]{7, 76};
        iArr[16] = new int[]{7, 76};
        iArr[17] = new int[]{7, 76};
        iArr[18] = new int[]{6, 88};
        iArr[19] = new int[]{6, 88};
        iArr[20] = new int[]{6, 88};
        iArr[21] = new int[]{2, 89};
        iArr[22] = new int[]{2, 89};
        iArr[23] = new int[]{2, 89};
        iArr[24] = new int[]{5, 93};
        iArr[25] = new int[]{5, 93};
        iArr[26] = new int[]{5, 93};
        iArr[27] = new int[]{1, 93};
        iArr[28] = new int[]{1, 93};
        iArr[29] = new int[]{1, 93};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 3) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    List<Week> getWeeksForGroupI(String group, Schedule schedule, Team[] teams) {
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
        iArr[0] = new int[]{1, 36};
        iArr[1] = new int[]{1, 36};
        iArr[2] = new int[]{7, 41};
        iArr[3] = new int[]{7, 41};
        iArr[4] = new int[]{3, 42};
        iArr[5] = new int[]{3, 42};
        iArr[6] = new int[]{6, 46};
        iArr[7] = new int[]{6, 46};
        iArr[8] = new int[]{1, 65};
        iArr[9] = new int[]{1, 65};
        iArr[10] = new int[]{7, 76};
        iArr[11] = new int[]{7, 76};
        iArr[12] = new int[]{6, 88};
        iArr[13] = new int[]{6, 88};
        iArr[14] = new int[]{2, 89};
        iArr[15] = new int[]{2, 89};
        iArr[16] = new int[]{5, 93};
        iArr[17] = new int[]{5, 93};
        iArr[18] = new int[]{1, 93};
        iArr[19] = new int[]{1, 93};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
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

    public void initPlayOffs() {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase.iterator();
        while (it.hasNext()) {
            List<CompetitionRecord> order = it.next().getOrder(null);
            this.qualifiedTeams.add(order.get(0).getTeam());
            this.qualifiedTeams.add(order.get(1).getTeam());
            arrayList.add(order.get(2));
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.EuropaCupQ2016.2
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
        Team team = ((CompetitionRecord) arrayList.get(0)).getTeam();
        arrayList.remove(0);
        this.qualifiedTeams.add(team);
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.EuropaCupQ2016.3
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
        iArr[1] = new int[]{6, 98};
        iArr[2] = new int[]{7, 98};
        iArr[3] = new int[]{7, 98};
        iArr[4] = new int[]{1, 98};
        iArr[5] = new int[]{2, 99};
        iArr[6] = new int[]{3, 99};
        iArr[7] = new int[]{3, 99};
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

    void possiblyRaiseReputation(Team t, UserData ud, Context context) {
        if (t.getCountry().getSkill() <= 6.5d && t.getCountry().getSkill() >= 4.0d) {
            ud.raiseReputation(t.getCountry(), 10.0f, context);
        } else if (t.getCountry().getSkill() <= 3.5d) {
            ud.raiseReputation(t.getCountry(), 10.0f, context);
            ud.raiseReputation(t.getCountry(), 10.0f, context);
        }
    }

    void possiblyLowerReputation(Country c, UserData ud) {
        if (c.getSkill() >= 8.0d) {
            ud.lowerReputation(c);
        }
    }

    public void qualifyTeamsFromPlayOffs(UserData ud, Context context) {
        for (int i = 0; i < 4; i++) {
            this.qualifiedTeams.add(this.knockoutPhase.get(1).getMatches().get(i).getAdvancedTeam(this.knockoutPhase.get(1).getRule()));
        }
        Iterator<Team> it = this.qualifiedTeams.iterator();
        while (it.hasNext()) {
            possiblyRaiseReputation(it.next(), ud, context);
        }
        for (Country country : Zone.getZoneWithId(1, ud.getZones()).getCountries()) {
            if (!this.qualifiedTeams.contains(country.getNationalTeam())) {
                possiblyLowerReputation(country, ud);
            }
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

    public List<Team> getQualifiedTeams() {
        return this.qualifiedTeams;
    }

    public void setQualifiedTeams(List<Team> qualifiedTeams) {
        this.qualifiedTeams = qualifiedTeams;
    }
}
