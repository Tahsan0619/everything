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
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams2RoundsA2021;
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams2RoundsB2021;
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams2RoundsC2021;
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams2RoundsD2021;
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams2RoundsE2021;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsF2021;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsG2021;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsH2021;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsI2021;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2RoundsJ2021;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class WorldCupQEurope2021 extends Competition {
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

    public WorldCupQEurope2021(int year) {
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
        this.host = host;
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        Team[][] teamArr = new Team[10][];
        if (this.year == 2021) {
            teamArr[0] = new Team[5];
            teamArr[0][0] = getTeam("POR", countries);
            teamArr[0][1] = getTeam("SRB", countries);
            teamArr[0][2] = getTeam("LUX", countries);
            teamArr[0][3] = getTeam("IRL", countries);
            teamArr[0][4] = getTeam("AZE", countries);
            teamArr[1] = new Team[5];
            teamArr[1][0] = getTeam("ESP", countries);
            teamArr[1][1] = getTeam("SWE", countries);
            teamArr[1][2] = getTeam("GRE", countries);
            teamArr[1][3] = getTeam("GEO", countries);
            teamArr[1][4] = getTeam("KOS", countries);
            teamArr[2] = new Team[5];
            teamArr[2][0] = getTeam("ITA", countries);
            teamArr[2][1] = getTeam("SUI", countries);
            teamArr[2][2] = getTeam("NIR", countries);
            teamArr[2][3] = getTeam("BUL", countries);
            teamArr[2][4] = getTeam("LTU", countries);
            teamArr[3] = new Team[5];
            teamArr[3][0] = getTeam("FRA", countries);
            teamArr[3][1] = getTeam("UKR", countries);
            teamArr[3][2] = getTeam("FIN", countries);
            teamArr[3][3] = getTeam("BIH", countries);
            teamArr[3][4] = getTeam("KAZ", countries);
            teamArr[4] = new Team[5];
            teamArr[4][0] = getTeam("BEL", countries);
            teamArr[4][1] = getTeam("CZE", countries);
            teamArr[4][2] = getTeam("WAL", countries);
            teamArr[4][3] = getTeam("BLR", countries);
            teamArr[4][4] = getTeam("EST", countries);
            teamArr[5] = new Team[6];
            teamArr[5][0] = getTeam("DEN", countries);
            teamArr[5][1] = getTeam("SCO", countries);
            teamArr[5][2] = getTeam("ISR", countries);
            teamArr[5][3] = getTeam("AUT", countries);
            teamArr[5][4] = getTeam("FRO", countries);
            teamArr[5][5] = getTeam("MDA", countries);
            teamArr[6] = new Team[6];
            teamArr[6][0] = getTeam("LVA", countries);
            teamArr[6][1] = getTeam("NED", countries);
            teamArr[6][2] = getTeam("NOR", countries);
            teamArr[6][3] = getTeam("GIB", countries);
            teamArr[6][4] = getTeam("MNE", countries);
            teamArr[6][5] = getTeam("TUR", countries);
            teamArr[7] = new Team[6];
            teamArr[7][0] = getTeam("SVN", countries);
            teamArr[7][1] = getTeam("RUS", countries);
            teamArr[7][2] = getTeam("CYP", countries);
            teamArr[7][3] = getTeam("MLT", countries);
            teamArr[7][4] = getTeam("SVK", countries);
            teamArr[7][5] = getTeam("CRO", countries);
            teamArr[8] = new Team[6];
            teamArr[8][0] = getTeam("ENG", countries);
            teamArr[8][1] = getTeam("HUN", countries);
            teamArr[8][2] = getTeam("ALB", countries);
            teamArr[8][3] = getTeam("POL", countries);
            teamArr[8][4] = getTeam("AND", countries);
            teamArr[8][5] = getTeam("SMR", countries);
            teamArr[9] = new Team[6];
            teamArr[9][0] = getTeam("ARM", countries);
            teamArr[9][1] = getTeam("MKD", countries);
            teamArr[9][2] = getTeam("GER", countries);
            teamArr[9][3] = getTeam("ROM", countries);
            teamArr[9][4] = getTeam("ISL", countries);
            teamArr[9][5] = getTeam("LIE", countries);
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(countries);
            boolean remove = arrayList2.remove(host);
            Collections.sort(arrayList2, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQEurope2021.1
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
            for (int i = 0; i < 6; i++) {
                arrayList.add(new ArrayList());
                int size = arrayList2.size();
                for (int i2 = 0; i2 < Math.min(10, size); i2++) {
                    arrayList.get(i).add((Country) arrayList2.get(0));
                    arrayList2.remove(0);
                }
                Collections.shuffle(arrayList.get(i));
            }
            draw.setCompetitionId("WC_QUALIFICATION_EUROPE");
            draw.setYear(this.year);
            draw.setHost(host);
            draw.setPots(arrayList);
            int i3 = 0;
            while (i3 < 10) {
                int i4 = (!remove || i3 < 6) ? 5 : 6;
                if (!remove && i3 >= 5) {
                    i4 = 6;
                }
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
        For5Teams2RoundsA2021 for5Teams2RoundsA2021 = new For5Teams2RoundsA2021();
        For5Teams2RoundsB2021 for5Teams2RoundsB2021 = new For5Teams2RoundsB2021();
        For5Teams2RoundsC2021 for5Teams2RoundsC2021 = new For5Teams2RoundsC2021();
        For5Teams2RoundsD2021 for5Teams2RoundsD2021 = new For5Teams2RoundsD2021();
        For5Teams2RoundsE2021 for5Teams2RoundsE2021 = new For5Teams2RoundsE2021();
        For6Teams2RoundsF2021 for6Teams2RoundsF2021 = new For6Teams2RoundsF2021();
        For6Teams2RoundsG2021 for6Teams2RoundsG2021 = new For6Teams2RoundsG2021();
        For6Teams2RoundsH2021 for6Teams2RoundsH2021 = new For6Teams2RoundsH2021();
        For6Teams2RoundsI2021 for6Teams2RoundsI2021 = new For6Teams2RoundsI2021();
        For6Teams2RoundsJ2021 for6Teams2RoundsJ2021 = new For6Teams2RoundsJ2021();
        int[] iArr = {1, 1, 2, 2, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", for5Teams2RoundsA2021, teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroup("B", for5Teams2RoundsB2021, teams[1]), iArr));
        this.groupPhase.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroup("C", for5Teams2RoundsC2021, teams[2]), iArr));
        this.groupPhase.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroup("D", for5Teams2RoundsD2021, teams[3]), iArr));
        this.groupPhase.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroup("E", for5Teams2RoundsE2021, teams[4]), iArr));
        if (teams[5].length == 5) {
            this.groupPhase.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroup("F", for5Teams2RoundsE2021, teams[5]), iArr));
        } else {
            this.groupPhase.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroup("F", for6Teams2RoundsF2021, teams[5]), iArr));
        }
        this.groupPhase.add(new Group(RequestConfiguration.MAX_AD_CONTENT_RATING_G, Arrays.asList(teams[6]), getWeeksForGroup(RequestConfiguration.MAX_AD_CONTENT_RATING_G, for6Teams2RoundsG2021, teams[6]), iArr));
        this.groupPhase.add(new Group("H", Arrays.asList(teams[7]), getWeeksForGroup("H", for6Teams2RoundsH2021, teams[7]), iArr));
        this.groupPhase.add(new Group("I", Arrays.asList(teams[8]), getWeeksForGroup("I", for6Teams2RoundsI2021, teams[8]), iArr));
        this.groupPhase.add(new Group("J", Arrays.asList(teams[9]), getWeeksForGroup("J", for6Teams2RoundsJ2021, teams[9]), iArr));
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
        if (teams.length == 5) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 20, 2);
            if (group.equals("A") || group.equals("F")) {
                iArr[0] = new int[]{4, 12};
                iArr[1] = new int[]{4, 12};
                iArr[2] = new int[]{7, 12};
                iArr[3] = new int[]{7, 12};
                iArr[4] = new int[]{3, 13};
                iArr[5] = new int[]{3, 13};
                iArr[6] = new int[]{4, 35};
                iArr[7] = new int[]{4, 35};
                iArr[8] = new int[]{7, 35};
                iArr[9] = new int[]{7, 35};
                iArr[10] = new int[]{3, 36};
                iArr[11] = new int[]{3, 36};
                iArr[12] = new int[]{7, 40};
                iArr[13] = new int[]{7, 40};
                iArr[14] = new int[]{3, 41};
                iArr[15] = new int[]{3, 41};
                iArr[16] = new int[]{5, 45};
                iArr[17] = new int[]{5, 45};
                iArr[18] = new int[]{1, 45};
                iArr[19] = new int[]{1, 45};
            } else if (group.equals("B")) {
                iArr[0] = new int[]{5, 12};
                iArr[1] = new int[]{5, 12};
                iArr[2] = new int[]{1, 12};
                iArr[3] = new int[]{1, 12};
                iArr[4] = new int[]{4, 13};
                iArr[5] = new int[]{4, 13};
                iArr[6] = new int[]{5, 35};
                iArr[7] = new int[]{5, 35};
                iArr[8] = new int[]{1, 35};
                iArr[9] = new int[]{1, 35};
                iArr[10] = new int[]{4, 36};
                iArr[11] = new int[]{4, 36};
                iArr[12] = new int[]{7, 40};
                iArr[13] = new int[]{7, 40};
                iArr[14] = new int[]{3, 41};
                iArr[15] = new int[]{3, 41};
                iArr[16] = new int[]{5, 45};
                iArr[17] = new int[]{5, 45};
                iArr[18] = new int[]{1, 45};
                iArr[19] = new int[]{1, 45};
            } else if (group.equals("C")) {
                iArr[0] = new int[]{5, 12};
                iArr[1] = new int[]{5, 12};
                iArr[2] = new int[]{1, 12};
                iArr[3] = new int[]{1, 12};
                iArr[4] = new int[]{4, 13};
                iArr[5] = new int[]{4, 13};
                iArr[6] = new int[]{5, 35};
                iArr[7] = new int[]{5, 35};
                iArr[8] = new int[]{1, 35};
                iArr[9] = new int[]{1, 35};
                iArr[10] = new int[]{4, 36};
                iArr[11] = new int[]{4, 36};
                iArr[12] = new int[]{7, 40};
                iArr[13] = new int[]{7, 40};
                iArr[14] = new int[]{3, 41};
                iArr[15] = new int[]{3, 41};
                iArr[16] = new int[]{6, 45};
                iArr[17] = new int[]{6, 45};
                iArr[18] = new int[]{2, 46};
                iArr[19] = new int[]{2, 46};
            } else if (group.equals("D")) {
                iArr[0] = new int[]{4, 12};
                iArr[1] = new int[]{4, 12};
                iArr[2] = new int[]{1, 12};
                iArr[3] = new int[]{1, 12};
                iArr[4] = new int[]{4, 13};
                iArr[5] = new int[]{4, 13};
                iArr[6] = new int[]{4, 35};
                iArr[7] = new int[]{4, 35};
                iArr[8] = new int[]{7, 35};
                iArr[9] = new int[]{7, 35};
                iArr[10] = new int[]{3, 36};
                iArr[11] = new int[]{3, 36};
                iArr[12] = new int[]{7, 40};
                iArr[13] = new int[]{7, 40};
                iArr[14] = new int[]{3, 41};
                iArr[15] = new int[]{3, 41};
                iArr[16] = new int[]{7, 45};
                iArr[17] = new int[]{7, 45};
                iArr[18] = new int[]{3, 46};
                iArr[19] = new int[]{3, 46};
            } else if (group.equals("E")) {
                iArr[0] = new int[]{4, 12};
                iArr[1] = new int[]{4, 12};
                iArr[2] = new int[]{7, 12};
                iArr[3] = new int[]{7, 12};
                iArr[4] = new int[]{3, 13};
                iArr[5] = new int[]{3, 13};
                iArr[6] = new int[]{5, 35};
                iArr[7] = new int[]{5, 35};
                iArr[8] = new int[]{1, 35};
                iArr[9] = new int[]{1, 35};
                iArr[10] = new int[]{4, 36};
                iArr[11] = new int[]{4, 36};
                iArr[12] = new int[]{6, 40};
                iArr[13] = new int[]{6, 40};
                iArr[14] = new int[]{2, 41};
                iArr[15] = new int[]{2, 41};
                iArr[16] = new int[]{7, 45};
                iArr[17] = new int[]{7, 45};
                iArr[18] = new int[]{3, 46};
                iArr[19] = new int[]{3, 46};
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                    int i5 = (i3 * 2) + i4;
                    ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                    ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
                }
            }
        } else if (teams.length == 6) {
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 30, 2);
            if (group.equals("F")) {
                iArr2[0] = new int[]{5, 12};
                iArr2[1] = new int[]{5, 12};
                iArr2[2] = new int[]{5, 12};
                iArr2[3] = new int[]{1, 12};
                iArr2[4] = new int[]{1, 12};
                iArr2[5] = new int[]{1, 12};
                iArr2[6] = new int[]{4, 13};
                iArr2[7] = new int[]{4, 13};
                iArr2[8] = new int[]{4, 13};
                iArr2[9] = new int[]{4, 35};
                iArr2[10] = new int[]{4, 35};
                iArr2[11] = new int[]{4, 35};
                iArr2[12] = new int[]{7, 35};
                iArr2[13] = new int[]{7, 35};
                iArr2[14] = new int[]{7, 35};
                iArr2[15] = new int[]{3, 36};
                iArr2[16] = new int[]{3, 36};
                iArr2[17] = new int[]{3, 36};
                iArr2[18] = new int[]{7, 40};
                iArr2[19] = new int[]{7, 40};
                iArr2[20] = new int[]{7, 40};
                iArr2[21] = new int[]{3, 41};
                iArr2[22] = new int[]{3, 41};
                iArr2[23] = new int[]{3, 41};
                iArr2[24] = new int[]{6, 45};
                iArr2[25] = new int[]{6, 45};
                iArr2[26] = new int[]{6, 45};
                iArr2[27] = new int[]{2, 46};
                iArr2[28] = new int[]{2, 46};
                iArr2[29] = new int[]{2, 46};
            } else if (group.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                iArr2[0] = new int[]{4, 12};
                iArr2[1] = new int[]{4, 12};
                iArr2[2] = new int[]{4, 12};
                iArr2[3] = new int[]{7, 12};
                iArr2[4] = new int[]{7, 12};
                iArr2[5] = new int[]{7, 12};
                iArr2[6] = new int[]{3, 13};
                iArr2[7] = new int[]{3, 13};
                iArr2[8] = new int[]{3, 13};
                iArr2[9] = new int[]{4, 35};
                iArr2[10] = new int[]{4, 35};
                iArr2[11] = new int[]{4, 35};
                iArr2[12] = new int[]{7, 35};
                iArr2[13] = new int[]{7, 35};
                iArr2[14] = new int[]{7, 35};
                iArr2[15] = new int[]{3, 36};
                iArr2[16] = new int[]{3, 36};
                iArr2[17] = new int[]{3, 36};
                iArr2[18] = new int[]{6, 40};
                iArr2[19] = new int[]{6, 40};
                iArr2[20] = new int[]{6, 40};
                iArr2[21] = new int[]{2, 41};
                iArr2[22] = new int[]{2, 41};
                iArr2[23] = new int[]{2, 41};
                iArr2[24] = new int[]{7, 45};
                iArr2[25] = new int[]{7, 45};
                iArr2[26] = new int[]{7, 45};
                iArr2[27] = new int[]{3, 46};
                iArr2[28] = new int[]{3, 46};
                iArr2[29] = new int[]{3, 46};
            } else if (group.equals("H")) {
                iArr2[0] = new int[]{4, 12};
                iArr2[1] = new int[]{4, 12};
                iArr2[2] = new int[]{4, 12};
                iArr2[3] = new int[]{7, 12};
                iArr2[4] = new int[]{7, 12};
                iArr2[5] = new int[]{7, 12};
                iArr2[6] = new int[]{3, 13};
                iArr2[7] = new int[]{3, 13};
                iArr2[8] = new int[]{3, 13};
                iArr2[9] = new int[]{4, 35};
                iArr2[10] = new int[]{4, 35};
                iArr2[11] = new int[]{4, 35};
                iArr2[12] = new int[]{7, 35};
                iArr2[13] = new int[]{7, 35};
                iArr2[14] = new int[]{7, 35};
                iArr2[15] = new int[]{3, 36};
                iArr2[16] = new int[]{3, 36};
                iArr2[17] = new int[]{3, 36};
                iArr2[18] = new int[]{6, 40};
                iArr2[19] = new int[]{6, 40};
                iArr2[20] = new int[]{6, 40};
                iArr2[21] = new int[]{2, 41};
                iArr2[22] = new int[]{2, 41};
                iArr2[23] = new int[]{2, 41};
                iArr2[24] = new int[]{5, 45};
                iArr2[25] = new int[]{5, 45};
                iArr2[26] = new int[]{5, 45};
                iArr2[27] = new int[]{1, 45};
                iArr2[28] = new int[]{1, 45};
                iArr2[29] = new int[]{1, 45};
            } else if (group.equals("I")) {
                iArr2[0] = new int[]{5, 12};
                iArr2[1] = new int[]{5, 12};
                iArr2[2] = new int[]{5, 12};
                iArr2[3] = new int[]{1, 12};
                iArr2[4] = new int[]{1, 12};
                iArr2[5] = new int[]{1, 12};
                iArr2[6] = new int[]{4, 13};
                iArr2[7] = new int[]{4, 13};
                iArr2[8] = new int[]{4, 13};
                iArr2[9] = new int[]{5, 35};
                iArr2[10] = new int[]{5, 35};
                iArr2[11] = new int[]{5, 35};
                iArr2[12] = new int[]{1, 35};
                iArr2[13] = new int[]{1, 35};
                iArr2[14] = new int[]{1, 35};
                iArr2[15] = new int[]{4, 36};
                iArr2[16] = new int[]{4, 36};
                iArr2[17] = new int[]{4, 36};
                iArr2[18] = new int[]{7, 40};
                iArr2[19] = new int[]{7, 40};
                iArr2[20] = new int[]{7, 40};
                iArr2[21] = new int[]{3, 41};
                iArr2[22] = new int[]{3, 41};
                iArr2[23] = new int[]{3, 41};
                iArr2[24] = new int[]{6, 45};
                iArr2[25] = new int[]{6, 45};
                iArr2[26] = new int[]{6, 45};
                iArr2[27] = new int[]{2, 46};
                iArr2[28] = new int[]{2, 46};
                iArr2[29] = new int[]{2, 46};
            } else if (group.equals("J")) {
                iArr2[0] = new int[]{5, 12};
                iArr2[1] = new int[]{5, 12};
                iArr2[2] = new int[]{5, 12};
                iArr2[3] = new int[]{1, 12};
                iArr2[4] = new int[]{1, 12};
                iArr2[5] = new int[]{1, 12};
                iArr2[6] = new int[]{4, 13};
                iArr2[7] = new int[]{4, 13};
                iArr2[8] = new int[]{4, 13};
                iArr2[9] = new int[]{5, 35};
                iArr2[10] = new int[]{5, 35};
                iArr2[11] = new int[]{5, 35};
                iArr2[12] = new int[]{1, 35};
                iArr2[13] = new int[]{1, 35};
                iArr2[14] = new int[]{1, 35};
                iArr2[15] = new int[]{4, 36};
                iArr2[16] = new int[]{4, 36};
                iArr2[17] = new int[]{4, 36};
                iArr2[18] = new int[]{6, 40};
                iArr2[19] = new int[]{6, 40};
                iArr2[20] = new int[]{6, 40};
                iArr2[21] = new int[]{2, 41};
                iArr2[22] = new int[]{2, 41};
                iArr2[23] = new int[]{2, 41};
                iArr2[24] = new int[]{5, 45};
                iArr2[25] = new int[]{5, 45};
                iArr2[26] = new int[]{5, 45};
                iArr2[27] = new int[]{1, 45};
                iArr2[28] = new int[]{1, 45};
                iArr2[29] = new int[]{1, 45};
            }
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
        if (this.currentWeek > 9) {
            return this.currentWeek;
        }
        for (Group group : this.groupPhase) {
            Iterator<Team> it = group.getTeams().iterator();
            while (it.hasNext()) {
                if (it.next().getCountry().getCode().equals(chosenCountry.getCode())) {
                    return this.groupPhase.indexOf(group);
                }
            }
        }
        return 0;
    }

    public void initPlayOffFirstRound(List<Country> nationsCupGroupWinners) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Group group : this.groupPhase) {
            List<CompetitionRecord> order = group.getOrder(null);
            arrayList2.add(order.get(0).getTeam());
            if (group.getTeams().size() == 5) {
                arrayList.add(order.get(1));
            } else if (group.getTeams().size() == 6) {
                arrayList.add(group.getTeamForWCQEPlayoff());
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQEurope2021.2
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
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(((CompetitionRecord) it.next()).getTeam());
        }
        for (int i = 0; i < nationsCupGroupWinners.size(); i++) {
            if (!this.host.equals(nationsCupGroupWinners.get(i)) && !arrayList3.contains(nationsCupGroupWinners.get(i).getNationalTeam()) && !arrayList2.contains(nationsCupGroupWinners.get(i).getNationalTeam())) {
                arrayList3.add(nationsCupGroupWinners.get(i).getNationalTeam());
            }
            if (arrayList3.size() == 12) {
                break;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (int i2 = 0; i2 < 12; i2++) {
            if (i2 < 6) {
                arrayList4.add((Team) arrayList3.get(i2));
            } else {
                arrayList5.add((Team) arrayList3.get(i2));
            }
        }
        Collections.shuffle(arrayList4);
        Collections.shuffle(arrayList5);
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 1);
        iArr[0] = new int[]{3, 10};
        iArr[1] = new int[]{3, 10};
        iArr[2] = new int[]{4, 10};
        iArr[3] = new int[]{4, 10};
        iArr[4] = new int[]{5, 10};
        iArr[5] = new int[]{5, 10};
        Week week = new Week("playOff1");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match((Team) arrayList4.get(0), (Team) arrayList5.get(0), this));
        week.getMatches().add(new Match((Team) arrayList4.get(1), (Team) arrayList5.get(1), this));
        week.getMatches().add(new Match((Team) arrayList4.get(2), (Team) arrayList5.get(2), this));
        week.getMatches().add(new Match((Team) arrayList4.get(3), (Team) arrayList5.get(3), this));
        week.getMatches().add(new Match((Team) arrayList4.get(4), (Team) arrayList5.get(4), this));
        week.getMatches().add(new Match((Team) arrayList4.get(5), (Team) arrayList5.get(5), this));
        for (int i3 = 0; i3 < week.getMatches().size(); i3++) {
            week.getMatches().get(i3).setDayWeekAndYear(iArr[i3][0], (byte) iArr[i3][1], this.year + 1);
            week.getMatches().get(i3).setVenue(week.getMatches().get(i3).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i3).getAwayTeam()));
        }
        this.knockoutPhase.add(week);
    }

    public void initFinalMatches() {
        Week week = new Week("playOff2");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(2).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(3).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(4).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(5).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        for (int i = 0; i < 3; i++) {
            week.getMatches().get(i).setDayWeekAndYear(1, 10, this.year + 1);
            week.getMatches().get(i).setVenue(week.getMatches().get(i).getHomeTeam().getCountry().getNationalStadium());
        }
        this.knockoutPhase.add(week);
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
        for (i = 0; i < 3; i++) {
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
