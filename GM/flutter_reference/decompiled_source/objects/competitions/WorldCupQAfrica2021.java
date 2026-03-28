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
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.Draw;
import pl.mkrstudio.truefootballnm.objects.Group;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.Time;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Week;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsWCQAfrica2021;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class WorldCupQAfrica2021 extends Competition {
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

    public WorldCupQAfrica2021(int year) {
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
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i;
        String str7;
        this.worldCupHost = host;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(countries);
        this.allCountries.addAll(countries);
        this.africanHost = false;
        if (arrayList.contains(host)) {
            this.africanHost = true;
            arrayList.remove(host);
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica2021.1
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
        int i2 = this.africanHost ? 26 : 28;
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList2.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
        Collections.shuffle(arrayList2);
        int i4 = i2 / 2;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, i4, 2);
        for (int i5 = 0; i5 < i4; i5++) {
            iArr[i5] = new int[]{4, 36};
        }
        Week week = new Week("firstRound1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        String str8 = "SWZ";
        ArrayList arrayList3 = arrayList2;
        String str9 = "BDI";
        if (this.year == 2019) {
            str = "BOT";
            str2 = "ETH";
            week.getMatches().add(new Match(getNationalTeam("ETH", countries), getNationalTeam("LES", countries), this));
            week.getMatches().add(new Match(getNationalTeam("SOM", countries), getNationalTeam("ZIM", countries), this));
            week.getMatches().add(new Match(getNationalTeam("ERI", countries), getNationalTeam("NAM", countries), this));
            week.getMatches().add(new Match(getNationalTeam("BDI", countries), getNationalTeam("TAN", countries), this));
            week.getMatches().add(new Match(getNationalTeam("DJI", countries), getNationalTeam("SWZ", countries), this));
            str6 = "DJI";
            week.getMatches().add(new Match(getNationalTeam(str, countries), getNationalTeam("MWI", countries), this));
            str5 = "MWI";
            week.getMatches().add(new Match(getNationalTeam("GAM", countries), getNationalTeam("ANG", countries), this));
            str3 = "SLE";
            str4 = "ANG";
            week.getMatches().add(new Match(getNationalTeam("LBR", countries), getNationalTeam(str3, countries), this));
            week.getMatches().add(new Match(getNationalTeam("MRI", countries), getNationalTeam("MOZ", countries), this));
            week.getMatches().add(new Match(getNationalTeam("STP", countries), getNationalTeam("GNB", countries), this));
            week.getMatches().add(new Match(getNationalTeam("SSD", countries), getNationalTeam("EQG", countries), this));
            week.getMatches().add(new Match(getNationalTeam("COM", countries), getNationalTeam("TOG", countries), this));
            week.getMatches().add(new Match(getNationalTeam("CHA", countries), getNationalTeam("SDN", countries), this));
            week.getMatches().add(new Match(getNationalTeam("SEY", countries), getNationalTeam("RWA", countries), this));
            str7 = "SWZ";
            i = i4;
        } else {
            str = "BOT";
            str2 = "ETH";
            str3 = "SLE";
            str4 = "ANG";
            str5 = "MWI";
            str6 = "DJI";
            i = i4;
            int i6 = 0;
            while (i6 < i) {
                String str10 = str3;
                ArrayList arrayList4 = arrayList3;
                week.getMatches().add(new Match(((Country) arrayList4.get(i6)).getNationalTeam(), ((Country) arrayList4.get(i6 + i)).getNationalTeam(), this));
                i6++;
                str9 = str9;
                str8 = str8;
                arrayList3 = arrayList4;
                str3 = str10;
            }
            str7 = str8;
        }
        String str11 = str3;
        ArrayList arrayList5 = arrayList3;
        String str12 = str9;
        for (int i7 = 0; i7 < week.getMatches().size(); i7++) {
            System.out.println(i7);
            week.getMatches().get(i7).setDayWeekAndYear(iArr[i7][0], (byte) iArr[i7][1], this.year);
            week.getMatches().get(i7).setVenue(week.getMatches().get(i7).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i7).getAwayTeam()));
        }
        this.knockoutPhase0.add(week);
        for (int i8 = 0; i8 < i; i8++) {
            iArr[i8] = new int[]{1, 36};
        }
        Week week2 = new Week("firstRound2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        if (this.year == 2019) {
            week2.getMatches().add(new Match(getNationalTeam("LES", countries), getNationalTeam(str2, countries), this));
            week2.getMatches().add(new Match(getNationalTeam("ZIM", countries), getNationalTeam("SOM", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("NAM", countries), getNationalTeam("ERI", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("TAN", countries), getNationalTeam(str12, countries), this));
            week2.getMatches().add(new Match(getNationalTeam(str7, countries), getNationalTeam(str6, countries), this));
            week2.getMatches().add(new Match(getNationalTeam(str5, countries), getNationalTeam(str, countries), this));
            week2.getMatches().add(new Match(getNationalTeam(str4, countries), getNationalTeam("GAM", countries), this));
            week2.getMatches().add(new Match(getNationalTeam(str11, countries), getNationalTeam("LBR", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("MOZ", countries), getNationalTeam("MRI", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("GNB", countries), getNationalTeam("STP", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("EQG", countries), getNationalTeam("SSD", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("TOG", countries), getNationalTeam("COM", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("SDN", countries), getNationalTeam("CHA", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("RWA", countries), getNationalTeam("SEY", countries), this));
        } else {
            for (int i9 = 0; i9 < i; i9++) {
                week2.getMatches().add(new Match(((Country) arrayList5.get(i9 + i)).getNationalTeam(), ((Country) arrayList5.get(i9)).getNationalTeam(), this));
            }
        }
        for (int i10 = 0; i10 < week2.getMatches().size(); i10++) {
            week2.getMatches().get(i10).setDayWeekAndYear(iArr[i10][0], (byte) iArr[i10][1], this.year);
            week2.getMatches().get(i10).setVenue(week2.getMatches().get(i10).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i10).getAwayTeam()));
        }
        this.knockoutPhase0.add(week2);
        int i11 = this.africanHost ? 27 : 26;
        for (int i12 = 0; i12 < i11; i12++) {
            this.pot1.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
    }

    public void playFirstRound2021() {
        this.knockoutPhase0.get(0).getMatches().get(0).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(0).setAwayResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(1).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(1).setAwayResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(2).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(2).setAwayResult((byte) 2);
        this.knockoutPhase0.get(0).getMatches().get(3).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(3).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(4).setHomeResult((byte) 2);
        this.knockoutPhase0.get(0).getMatches().get(4).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(5).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(5).setAwayResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(6).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(6).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(7).setHomeResult((byte) 3);
        this.knockoutPhase0.get(0).getMatches().get(7).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(8).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(8).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(9).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(9).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(10).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(10).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(11).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(11).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(12).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(12).setAwayResult((byte) 3);
        this.knockoutPhase0.get(0).getMatches().get(13).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(13).setAwayResult((byte) 3);
        this.knockoutPhase0.get(1).getMatches().get(0).setHomeResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(0).setAwayResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(1).setHomeResult((byte) 3);
        this.knockoutPhase0.get(1).getMatches().get(1).setAwayResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(2).setHomeResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(2).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(3).setHomeResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(3).setAwayResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(4).setHomeResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(4).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(5).setHomeResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(5).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(6).setHomeResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(6).setAwayResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(7).setHomeResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(7).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(8).setHomeResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(8).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(9).setHomeResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(9).setAwayResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(10).setHomeResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(10).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(11).setHomeResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(11).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(12).setHomeResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(12).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(13).setHomeResult((byte) 7);
        this.knockoutPhase0.get(1).getMatches().get(13).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(3).setHomeTeamWonByPenalties(true);
        this.knockoutPhase0.get(1).getMatches().get(3).setAwayTeamWonByPenalties(false);
    }

    public Draw initGroupPhase() {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.pot1);
        for (int i = 0; i < this.knockoutPhase0.get(1).getMatches().size(); i++) {
            arrayList.add(this.knockoutPhase0.get(1).getMatches().get(i).getAdvancedTeam(this.knockoutPhase0.get(1).getRule()).getCountry());
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica2021.2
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
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList2.add(new ArrayList());
            int size = arrayList.size();
            for (int i3 = 0; i3 < Math.min(10, size); i3++) {
                arrayList2.get(i2).add((Country) arrayList.get(0));
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i2));
        }
        draw.setCompetitionId("WC_QUALIFICATION_AFRICA");
        draw.setYear(this.year + 3);
        draw.setHost(this.worldCupHost);
        draw.setPots(arrayList2);
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 10, 4);
        if (this.year == 2019) {
            teamArr[0][0] = getNationalTeam("ALG", this.allCountries);
            teamArr[0][1] = getNationalTeam("BFA", this.allCountries);
            teamArr[0][2] = getNationalTeam("NIG", this.allCountries);
            teamArr[0][3] = getNationalTeam("DJI", this.allCountries);
            teamArr[1][0] = getNationalTeam("TUN", this.allCountries);
            teamArr[1][1] = getNationalTeam("ZAM", this.allCountries);
            teamArr[1][2] = getNationalTeam("MTN", this.allCountries);
            teamArr[1][3] = getNationalTeam("EQG", this.allCountries);
            teamArr[2][0] = getNationalTeam("NGA", this.allCountries);
            teamArr[2][1] = getNationalTeam("CPV", this.allCountries);
            teamArr[2][2] = getNationalTeam("CTA", this.allCountries);
            teamArr[2][3] = getNationalTeam("LBR", this.allCountries);
            teamArr[3][0] = getNationalTeam("CMR", this.allCountries);
            teamArr[3][1] = getNationalTeam("CIV", this.allCountries);
            teamArr[3][2] = getNationalTeam("MOZ", this.allCountries);
            teamArr[3][3] = getNationalTeam("MWI", this.allCountries);
            teamArr[4][0] = getNationalTeam("MLI", this.allCountries);
            teamArr[4][1] = getNationalTeam("UGA", this.allCountries);
            teamArr[4][2] = getNationalTeam("KEN", this.allCountries);
            teamArr[4][3] = getNationalTeam("RWA", this.allCountries);
            teamArr[5][0] = getNationalTeam("EGY", this.allCountries);
            teamArr[5][1] = getNationalTeam("GAB", this.allCountries);
            teamArr[5][2] = getNationalTeam("LBY", this.allCountries);
            teamArr[5][3] = getNationalTeam("ANG", this.allCountries);
            teamArr[6][0] = getNationalTeam("GHA", this.allCountries);
            teamArr[6][1] = getNationalTeam("RSA", this.allCountries);
            teamArr[6][2] = getNationalTeam("ZIM", this.allCountries);
            teamArr[6][3] = getNationalTeam("ETH", this.allCountries);
            teamArr[7][0] = getNationalTeam("SEN", this.allCountries);
            teamArr[7][1] = getNationalTeam("CGO", this.allCountries);
            teamArr[7][2] = getNationalTeam("NAM", this.allCountries);
            teamArr[7][3] = getNationalTeam("TOG", this.allCountries);
            teamArr[8][0] = getNationalTeam("MAR", this.allCountries);
            teamArr[8][1] = getNationalTeam("GUI", this.allCountries);
            teamArr[8][2] = getNationalTeam("GNB", this.allCountries);
            teamArr[8][3] = getNationalTeam("SDN", this.allCountries);
            teamArr[9][0] = getNationalTeam("COD", this.allCountries);
            teamArr[9][1] = getNationalTeam("BEN", this.allCountries);
            teamArr[9][2] = getNationalTeam("MAD", this.allCountries);
            teamArr[9][3] = getNationalTeam("TAN", this.allCountries);
        } else {
            for (int i4 = 0; i4 < 10; i4++) {
                for (int i5 = 0; i5 < 4; i5++) {
                    if (!arrayList2.get(i5).isEmpty()) {
                        teamArr[i4][i5] = arrayList2.get(i5).get(0).getNationalTeam();
                        arrayList2.get(i5).remove(0);
                    }
                }
            }
        }
        initSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        For4Teams2RoundsWCQAfrica2021 for4Teams2RoundsWCQAfrica2021 = new For4Teams2RoundsWCQAfrica2021();
        int[] iArr = {1, 1, -1, -1, -1, -1, -1, -1};
        this.groupPhase1.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroupPhase("A", for4Teams2RoundsWCQAfrica2021, teams[0]), iArr));
        this.groupPhase1.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroupPhase("B", for4Teams2RoundsWCQAfrica2021, teams[1]), iArr));
        this.groupPhase1.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroupPhase("C", for4Teams2RoundsWCQAfrica2021, teams[2]), iArr));
        this.groupPhase1.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroupPhase("D", for4Teams2RoundsWCQAfrica2021, teams[3]), iArr));
        this.groupPhase1.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroupPhase("E", for4Teams2RoundsWCQAfrica2021, teams[4]), iArr));
        this.groupPhase1.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroupPhase("F", for4Teams2RoundsWCQAfrica2021, teams[5]), iArr));
        this.groupPhase1.add(new Group(RequestConfiguration.MAX_AD_CONTENT_RATING_G, Arrays.asList(teams[6]), getWeeksForGroupPhase(RequestConfiguration.MAX_AD_CONTENT_RATING_G, for4Teams2RoundsWCQAfrica2021, teams[6]), iArr));
        this.groupPhase1.add(new Group("H", Arrays.asList(teams[7]), getWeeksForGroupPhase("H", for4Teams2RoundsWCQAfrica2021, teams[7]), iArr));
        this.groupPhase1.add(new Group("I", Arrays.asList(teams[8]), getWeeksForGroupPhase("I", for4Teams2RoundsWCQAfrica2021, teams[8]), iArr));
        this.groupPhase1.add(new Group("J", Arrays.asList(teams[9]), getWeeksForGroupPhase("J", for4Teams2RoundsWCQAfrica2021, teams[9]), iArr));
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
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 12, 2);
        iArr[0] = new int[]{4, 35};
        iArr[1] = new int[]{5, 35};
        iArr[2] = new int[]{4, 36};
        iArr[3] = new int[]{5, 36};
        iArr[4] = new int[]{4, 38};
        iArr[5] = new int[]{5, 38};
        iArr[6] = new int[]{4, 39};
        iArr[7] = new int[]{5, 39};
        iArr[8] = new int[]{4, 41};
        iArr[9] = new int[]{5, 41};
        iArr[10] = new int[]{4, 42};
        iArr[11] = new int[]{5, 42};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year + 2);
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

    public void initKnockoutPhase() {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getOrder(null).get(0).getTeam());
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica2021.3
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
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < 10; i++) {
            if (i < 5) {
                arrayList2.add((Team) arrayList.get(i));
            } else {
                arrayList3.add((Team) arrayList.get(i));
            }
        }
        Collections.shuffle(arrayList2);
        Collections.shuffle(arrayList3);
        Week week = new Week("playOff1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 5, 2);
        iArr[0] = new int[]{4, 9};
        iArr[1] = new int[]{4, 9};
        iArr[2] = new int[]{4, 9};
        iArr[3] = new int[]{5, 9};
        iArr[4] = new int[]{5, 9};
        for (int i2 = 0; i2 < 5; i2++) {
            week.getMatches().add(new Match((Team) arrayList3.get(i2), (Team) arrayList2.get(i2), this));
        }
        for (int i3 = 0; i3 < week.getMatches().size(); i3++) {
            week.getMatches().get(i3).setDayWeekAndYear(iArr[i3][0], (byte) iArr[i3][1], this.year + 3);
            week.getMatches().get(i3).setVenue(week.getMatches().get(i3).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i3).getAwayTeam()));
        }
        this.knockoutPhase1.add(week);
        Week week2 = new Week("playOff2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        iArr[0] = new int[]{4, 10};
        iArr[1] = new int[]{4, 10};
        iArr[2] = new int[]{4, 10};
        iArr[3] = new int[]{5, 10};
        iArr[4] = new int[]{5, 10};
        for (int i4 = 0; i4 < 5; i4++) {
            week2.getMatches().add(new Match((Team) arrayList2.get(i4), (Team) arrayList3.get(i4), this));
        }
        for (int i5 = 0; i5 < week2.getMatches().size(); i5++) {
            week2.getMatches().get(i5).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year + 3);
            week2.getMatches().get(i5).setVenue(week2.getMatches().get(i5).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i5).getAwayTeam()));
        }
        this.knockoutPhase1.add(week2);
    }

    public void qualifyTeams(UserData ud) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 5; i++) {
            arrayList.add(this.knockoutPhase1.get(1).getMatches().get(i).getAdvancedTeam(this.knockoutPhase0.get(1).getRule()));
        }
        ud.setAfricaWCQualifiedTeams(arrayList);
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

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase1() {
        return this.knockoutPhase1;
    }
}
