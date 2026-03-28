package pl.mkrstudio.truefootballnm.objects.competitions;

import android.content.Context;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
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
import pl.mkrstudio.truefootballnm.objects.Zone;
import pl.mkrstudio.truefootballnm.objects.schedules.For3Teams2RoundsD2;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsA1;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsA2;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsA3;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsA4;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsB1;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsB2;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsB3;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsB4;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsC1;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsC2;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsC3;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsC4;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsD1;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes.dex */
public class NationsCup2022 extends Competition {
    Country finalFourHost;
    List<Group> groupPhase = new ArrayList();
    List<Week> knockoutPhase = new ArrayList();
    List<Country> orderedCountries = new ArrayList();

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

    public NationsCup2022(int year) {
        this.type = CompetitionType.REGIONAL_CUP;
        this.id = "NATIONS_CUP";
        this.year = year;
    }

    private Country getCountry(List<Country> countries, String code) {
        for (Country country : countries) {
            if (country.getCode().equals(code)) {
                return country;
            }
        }
        return null;
    }

    private void replaceTeams(List<Country> countries, int index1, int index2) {
        Country country = countries.get(index1);
        countries.set(index1, countries.get(index2));
        countries.set(index2, country);
    }

    public Draw draw(UserData ud, int year) {
        int i;
        int i2;
        int i3;
        Draw draw = new Draw();
        new ArrayList();
        Team[][] teamArr = new Team[14][];
        draw.setCompetitionId("NATIONS_CUP");
        draw.setYear(year);
        ArrayList arrayList = new ArrayList();
        if (ud.getOrderFromLastNationsCup() == null) {
            arrayList.addAll(Zone.getZoneWithId(1, ud.getZones()).getCountries());
            Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.NationsCup2022.1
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
        } else {
            arrayList.addAll(ud.getOrderFromLastNationsCup());
        }
        int i4 = 16;
        replaceTeams(arrayList, 12, 16);
        replaceTeams(arrayList, 13, 17);
        replaceTeams(arrayList, 14, 18);
        replaceTeams(arrayList, 15, 19);
        replaceTeams(arrayList, 28, 32);
        replaceTeams(arrayList, 29, 33);
        replaceTeams(arrayList, 30, 34);
        replaceTeams(arrayList, 31, 35);
        replaceTeams(arrayList, 46, 48);
        replaceTeams(arrayList, 47, 49);
        ArrayList arrayList2 = new ArrayList();
        for (int i5 = 0; i5 < 4; i5++) {
            arrayList2.add(new ArrayList());
        }
        if (year == 2022) {
            arrayList2.get(0).add(getCountry(arrayList, "FRA"));
            arrayList2.get(0).add(getCountry(arrayList, "ESP"));
            arrayList2.get(0).add(getCountry(arrayList, "ITA"));
            arrayList2.get(0).add(getCountry(arrayList, "BEL"));
            arrayList2.get(0).add(getCountry(arrayList, "UKR"));
            arrayList2.get(0).add(getCountry(arrayList, "ISL"));
            arrayList2.get(0).add(getCountry(arrayList, "BIH"));
            arrayList2.get(0).add(getCountry(arrayList, "SWE"));
            arrayList2.get(0).add(getCountry(arrayList, "TUR"));
            arrayList2.get(0).add(getCountry(arrayList, "NIR"));
            arrayList2.get(0).add(getCountry(arrayList, "SVK"));
            arrayList2.get(0).add(getCountry(arrayList, "BUL"));
            arrayList2.get(0).add(getCountry(arrayList, "MDA"));
            arrayList2.get(0).add(getCountry(arrayList, "EST"));
            arrayList2.get(1).add(getCountry(arrayList, "DEN"));
            arrayList2.get(1).add(getCountry(arrayList, "POR"));
            arrayList2.get(1).add(getCountry(arrayList, "GER"));
            arrayList2.get(1).add(getCountry(arrayList, "NED"));
            arrayList2.get(1).add(getCountry(arrayList, "SCO"));
            arrayList2.get(1).add(getCountry(arrayList, "RUS"));
            arrayList2.get(1).add(getCountry(arrayList, "FIN"));
            arrayList2.get(1).add(getCountry(arrayList, "NOR"));
            arrayList2.get(1).add(getCountry(arrayList, "LUX"));
            arrayList2.get(1).add(getCountry(arrayList, "GRE"));
            arrayList2.get(1).add(getCountry(arrayList, "BLR"));
            arrayList2.get(1).add(getCountry(arrayList, "MKD"));
            arrayList2.get(1).add(getCountry(arrayList, "LIE"));
            arrayList2.get(1).add(getCountry(arrayList, "MLT"));
            arrayList2.get(2).add(getCountry(arrayList, "CRO"));
            arrayList2.get(2).add(getCountry(arrayList, "SUI"));
            arrayList2.get(2).add(getCountry(arrayList, "ENG"));
            arrayList2.get(2).add(getCountry(arrayList, "POL"));
            arrayList2.get(2).add(getCountry(arrayList, "IRL"));
            arrayList2.get(2).add(getCountry(arrayList, "ISR"));
            arrayList2.get(2).add(getCountry(arrayList, "ROM"));
            arrayList2.get(2).add(getCountry(arrayList, "SRB"));
            arrayList2.get(2).add(getCountry(arrayList, "LTU"));
            arrayList2.get(2).add(getCountry(arrayList, "KOS"));
            arrayList2.get(2).add(getCountry(arrayList, "AZE"));
            arrayList2.get(2).add(getCountry(arrayList, "GEO"));
            arrayList2.get(2).add(getCountry(arrayList, "LVA"));
            arrayList2.get(2).add(getCountry(arrayList, "SMR"));
            arrayList2.get(3).add(getCountry(arrayList, "AUT"));
            arrayList2.get(3).add(getCountry(arrayList, "CZE"));
            arrayList2.get(3).add(getCountry(arrayList, "HUN"));
            arrayList2.get(3).add(getCountry(arrayList, "WAL"));
            arrayList2.get(3).add(getCountry(arrayList, "ARM"));
            arrayList2.get(3).add(getCountry(arrayList, "ALB"));
            arrayList2.get(3).add(getCountry(arrayList, "MNE"));
            arrayList2.get(3).add(getCountry(arrayList, "SVN"));
            arrayList2.get(3).add(getCountry(arrayList, "FRO"));
            arrayList2.get(3).add(getCountry(arrayList, "CYP"));
            arrayList2.get(3).add(getCountry(arrayList, "KAZ"));
            arrayList2.get(3).add(getCountry(arrayList, "GIB"));
            arrayList2.get(3).add(getCountry(arrayList, "AND"));
        } else {
            for (int i6 = 0; i6 < 4; i6++) {
                arrayList2.get(0).add(arrayList.get(i6));
            }
            shuffle(arrayList2.get(0), 0, 4);
            for (int i7 = 4; i7 < 8; i7++) {
                arrayList2.get(1).add(arrayList.get(i7));
            }
            shuffle(arrayList2.get(1), 0, 4);
            for (int i8 = 8; i8 < 12; i8++) {
                arrayList2.get(2).add(arrayList.get(i8));
            }
            shuffle(arrayList2.get(2), 0, 4);
            for (int i9 = 12; i9 < 16; i9++) {
                arrayList2.get(3).add(arrayList.get(i9));
            }
            shuffle(arrayList2.get(3), 0, 4);
            while (true) {
                i = 20;
                if (i4 >= 20) {
                    break;
                }
                arrayList2.get(0).add(arrayList.get(i4));
                i4++;
            }
            shuffle(arrayList2.get(0), 4, 8);
            while (true) {
                if (i >= 24) {
                    break;
                }
                arrayList2.get(1).add(arrayList.get(i));
                i++;
            }
            shuffle(arrayList2.get(1), 4, 8);
            for (i2 = 24; i2 < 28; i2++) {
                arrayList2.get(2).add(arrayList.get(i2));
            }
            shuffle(arrayList2.get(2), 4, 8);
            int i10 = 32;
            for (int i11 = 28; i11 < 32; i11++) {
                arrayList2.get(3).add(arrayList.get(i11));
            }
            shuffle(arrayList2.get(3), 4, 8);
            while (true) {
                if (i10 >= 36) {
                    break;
                }
                arrayList2.get(0).add(arrayList.get(i10));
                i10++;
            }
            shuffle(arrayList2.get(0), 8, 12);
            for (i3 = 36; i3 < 40; i3++) {
                arrayList2.get(1).add(arrayList.get(i3));
            }
            shuffle(arrayList2.get(1), 8, 12);
            for (int i12 = 40; i12 < 44; i12++) {
                arrayList2.get(2).add(arrayList.get(i12));
            }
            shuffle(arrayList2.get(2), 8, 12);
            for (int i13 = 44; i13 < 48; i13++) {
                arrayList2.get(3).add(arrayList.get(i13));
            }
            shuffle(arrayList2.get(3), 8, 12);
            for (int i14 = 48; i14 < 50; i14++) {
                arrayList2.get(0).add(arrayList.get(i14));
            }
            shuffle(arrayList2.get(0), 12, 14);
            for (int i15 = 50; i15 < 52; i15++) {
                arrayList2.get(1).add(arrayList.get(i15));
            }
            shuffle(arrayList2.get(1), 12, 14);
            for (int i16 = 52; i16 < 54; i16++) {
                arrayList2.get(2).add(arrayList.get(i16));
            }
            shuffle(arrayList2.get(2), 12, 14);
            for (int i17 = 54; i17 < 55; i17++) {
                arrayList2.get(3).add(arrayList.get(i17));
            }
            shuffle(arrayList2.get(3), 12, 13);
        }
        draw.setPots(arrayList2);
        teamArr[0] = new Team[4];
        teamArr[0][0] = arrayList2.get(0).get(0).getNationalTeam();
        teamArr[0][1] = arrayList2.get(1).get(0).getNationalTeam();
        teamArr[0][2] = arrayList2.get(2).get(0).getNationalTeam();
        teamArr[0][3] = arrayList2.get(3).get(0).getNationalTeam();
        teamArr[1] = new Team[4];
        teamArr[1][0] = arrayList2.get(0).get(1).getNationalTeam();
        teamArr[1][1] = arrayList2.get(1).get(1).getNationalTeam();
        teamArr[1][2] = arrayList2.get(2).get(1).getNationalTeam();
        teamArr[1][3] = arrayList2.get(3).get(1).getNationalTeam();
        teamArr[2] = new Team[4];
        teamArr[2][0] = arrayList2.get(0).get(2).getNationalTeam();
        teamArr[2][1] = arrayList2.get(1).get(2).getNationalTeam();
        teamArr[2][2] = arrayList2.get(2).get(2).getNationalTeam();
        teamArr[2][3] = arrayList2.get(3).get(2).getNationalTeam();
        teamArr[3] = new Team[4];
        teamArr[3][0] = arrayList2.get(0).get(3).getNationalTeam();
        teamArr[3][1] = arrayList2.get(1).get(3).getNationalTeam();
        teamArr[3][2] = arrayList2.get(2).get(3).getNationalTeam();
        teamArr[3][3] = arrayList2.get(3).get(3).getNationalTeam();
        teamArr[4] = new Team[4];
        teamArr[4][0] = arrayList2.get(0).get(4).getNationalTeam();
        teamArr[4][1] = arrayList2.get(1).get(4).getNationalTeam();
        teamArr[4][2] = arrayList2.get(2).get(4).getNationalTeam();
        teamArr[4][3] = arrayList2.get(3).get(4).getNationalTeam();
        teamArr[5] = new Team[4];
        teamArr[5][0] = arrayList2.get(0).get(5).getNationalTeam();
        teamArr[5][1] = arrayList2.get(1).get(5).getNationalTeam();
        teamArr[5][2] = arrayList2.get(2).get(5).getNationalTeam();
        teamArr[5][3] = arrayList2.get(3).get(5).getNationalTeam();
        teamArr[6] = new Team[4];
        teamArr[6][0] = arrayList2.get(0).get(6).getNationalTeam();
        teamArr[6][1] = arrayList2.get(1).get(6).getNationalTeam();
        teamArr[6][2] = arrayList2.get(2).get(6).getNationalTeam();
        teamArr[6][3] = arrayList2.get(3).get(6).getNationalTeam();
        teamArr[7] = new Team[4];
        teamArr[7][0] = arrayList2.get(0).get(7).getNationalTeam();
        teamArr[7][1] = arrayList2.get(1).get(7).getNationalTeam();
        teamArr[7][2] = arrayList2.get(2).get(7).getNationalTeam();
        teamArr[7][3] = arrayList2.get(3).get(7).getNationalTeam();
        teamArr[8] = new Team[4];
        teamArr[8][0] = arrayList2.get(0).get(8).getNationalTeam();
        teamArr[8][1] = arrayList2.get(1).get(8).getNationalTeam();
        teamArr[8][2] = arrayList2.get(2).get(8).getNationalTeam();
        teamArr[8][3] = arrayList2.get(3).get(8).getNationalTeam();
        teamArr[9] = new Team[4];
        teamArr[9][0] = arrayList2.get(0).get(9).getNationalTeam();
        teamArr[9][1] = arrayList2.get(1).get(9).getNationalTeam();
        teamArr[9][2] = arrayList2.get(2).get(9).getNationalTeam();
        teamArr[9][3] = arrayList2.get(3).get(9).getNationalTeam();
        teamArr[10] = new Team[4];
        teamArr[10][0] = arrayList2.get(0).get(10).getNationalTeam();
        teamArr[10][1] = arrayList2.get(1).get(10).getNationalTeam();
        teamArr[10][2] = arrayList2.get(2).get(10).getNationalTeam();
        teamArr[10][3] = arrayList2.get(3).get(10).getNationalTeam();
        teamArr[11] = new Team[4];
        teamArr[11][0] = arrayList2.get(0).get(11).getNationalTeam();
        teamArr[11][1] = arrayList2.get(1).get(11).getNationalTeam();
        teamArr[11][2] = arrayList2.get(2).get(11).getNationalTeam();
        teamArr[11][3] = arrayList2.get(3).get(11).getNationalTeam();
        teamArr[12] = new Team[4];
        teamArr[12][0] = arrayList2.get(0).get(12).getNationalTeam();
        teamArr[12][1] = arrayList2.get(1).get(12).getNationalTeam();
        teamArr[12][2] = arrayList2.get(2).get(12).getNationalTeam();
        teamArr[12][3] = arrayList2.get(3).get(12).getNationalTeam();
        teamArr[13] = new Team[3];
        teamArr[13][0] = arrayList2.get(0).get(13).getNationalTeam();
        teamArr[13][1] = arrayList2.get(1).get(13).getNationalTeam();
        teamArr[13][2] = arrayList2.get(2).get(13).getNationalTeam();
        draw.setGroups(teamArr);
        initSchedule(teamArr);
        return draw;
    }

    void shuffle(List list, int begin, int end) {
        ArrayList arrayList = new ArrayList();
        for (int i = begin; i < end; i++) {
            arrayList.add(list.get(i));
        }
        Collections.shuffle(arrayList);
        int i2 = 0;
        while (begin < end) {
            list.set(begin, arrayList.get(i2));
            begin++;
            i2++;
        }
    }

    public void initSchedule(Team[][] teams) {
        int[] iArr = {1, 1, -1, -1, -1, -1, 4, 4};
        int[] iArr2 = {1, 1, -1, -1, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A1", Arrays.asList(teams[0]), getWeeksForGroupWith4Teams("A1", new For4Teams2RoundsA1(), teams[0]), iArr));
        this.groupPhase.add(new Group("A2", Arrays.asList(teams[1]), getWeeksForGroupWith4Teams("A2", new For4Teams2RoundsA2(), teams[1]), iArr));
        this.groupPhase.add(new Group("A3", Arrays.asList(teams[2]), getWeeksForGroupWith4Teams("A3", new For4Teams2RoundsA3(), teams[2]), iArr));
        this.groupPhase.add(new Group("A4", Arrays.asList(teams[3]), getWeeksForGroupWith4Teams("A4", new For4Teams2RoundsA4(), teams[3]), iArr));
        this.groupPhase.add(new Group("B1", Arrays.asList(teams[4]), getWeeksForGroupWith4Teams("B1", new For4Teams2RoundsB1(), teams[4]), iArr));
        this.groupPhase.add(new Group("B2", Arrays.asList(teams[5]), getWeeksForGroupWith4Teams("B2", new For4Teams2RoundsB2(), teams[5]), iArr));
        this.groupPhase.add(new Group("B3", Arrays.asList(teams[6]), getWeeksForGroupWith4Teams("B3", new For4Teams2RoundsB3(), teams[6]), iArr));
        this.groupPhase.add(new Group("B4", Arrays.asList(teams[7]), getWeeksForGroupWith4Teams("B4", new For4Teams2RoundsB4(), teams[7]), iArr));
        this.groupPhase.add(new Group("C1", Arrays.asList(teams[8]), getWeeksForGroupWith4Teams("C1", new For4Teams2RoundsC1(), teams[8]), iArr));
        this.groupPhase.add(new Group("C2", Arrays.asList(teams[9]), getWeeksForGroupWith4Teams("C2", new For4Teams2RoundsC2(), teams[9]), iArr));
        this.groupPhase.add(new Group("C3", Arrays.asList(teams[10]), getWeeksForGroupWith4Teams("C3", new For4Teams2RoundsC3(), teams[10]), iArr));
        this.groupPhase.add(new Group("C4", Arrays.asList(teams[11]), getWeeksForGroupWith4Teams("C4", new For4Teams2RoundsC4(), teams[11]), iArr));
        this.groupPhase.add(new Group("D1", Arrays.asList(teams[12]), getWeeksForGroupWith4Teams("D1", new For4Teams2RoundsD1(), teams[12]), iArr2));
        this.groupPhase.add(new Group("D2", Arrays.asList(teams[13]), getWeeksForGroupWith3Teams("D2", new For3Teams2RoundsD2(), teams[13]), iArr2));
        if (this.year == 2022) {
            this.groupPhase.get(0).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(0).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 3);
            this.groupPhase.get(0).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(0).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase.get(0).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(0).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(0).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(0).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase.get(0).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(0).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(0).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(0).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(0).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(0).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(0).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(0).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(1).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(1).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(1).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(1).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(1).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(1).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(1).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 4);
            this.groupPhase.get(1).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(1).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(1).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(1).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(1).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(1).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(1).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(1).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(1).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(2).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(2).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(2).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(2).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(2).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(2).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(2).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase.get(2).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(2).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(2).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(2).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(2).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(2).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(2).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 4);
            this.groupPhase.get(2).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 5);
            this.groupPhase.get(2).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase.get(3).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(3).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(3).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(3).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 4);
            this.groupPhase.get(3).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 6);
            this.groupPhase.get(3).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(3).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(3).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase.get(3).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(3).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(3).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(3).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(3).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 3);
            this.groupPhase.get(3).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(3).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(3).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(4).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(4).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(4).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(4).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(4).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(4).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(4).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 3);
            this.groupPhase.get(4).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(4).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 3);
            this.groupPhase.get(4).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(4).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(4).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 4);
            this.groupPhase.get(4).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(4).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(5).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 3);
            this.groupPhase.get(5).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(5).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase.get(5).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase.get(5).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(5).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(5).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 3);
            this.groupPhase.get(5).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(5).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(5).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(5).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(5).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 3);
            this.groupPhase.get(5).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(5).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(5).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(5).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 3);
            this.groupPhase.get(5).getWeeks().get(4).getMatches().get(0).setHomeResult((byte) 3);
            this.groupPhase.get(5).getWeeks().get(4).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(5).getWeeks().get(5).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(5).getWeeks().get(5).getMatches().get(1).setAwayResult((byte) 3);
            this.groupPhase.get(6).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(6).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(6).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase.get(6).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(6).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(6).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(6).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(6).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(6).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(6).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(6).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(6).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(6).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 3);
            this.groupPhase.get(6).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(6).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(6).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 3);
            this.groupPhase.get(7).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(7).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(7).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(7).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase.get(7).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 4);
            this.groupPhase.get(7).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(7).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(7).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase.get(7).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(7).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(7).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(7).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(7).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 3);
            this.groupPhase.get(7).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(7).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase.get(7).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase.get(8).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(8).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(8).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 4);
            this.groupPhase.get(8).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(8).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(8).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(8).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(8).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 6);
            this.groupPhase.get(8).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(8).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(8).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(8).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase.get(8).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(8).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(8).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase.get(8).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(9).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(9).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(9).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(9).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(9).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(9).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(9).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(9).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(9).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 3);
            this.groupPhase.get(9).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(9).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 3);
            this.groupPhase.get(9).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase.get(9).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(9).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(9).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase.get(9).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(10).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(10).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(10).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(10).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(10).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(10).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(10).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(10).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(10).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(10).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(10).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(10).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(10).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(10).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(10).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase.get(10).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(11).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 4);
            this.groupPhase.get(11).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(11).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase.get(11).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(11).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(11).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(11).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase.get(11).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 5);
            this.groupPhase.get(11).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(11).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(11).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(11).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 3);
            this.groupPhase.get(11).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(11).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(11).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 4);
            this.groupPhase.get(11).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(12).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 3);
            this.groupPhase.get(12).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(12).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(12).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase.get(12).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(12).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(12).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(12).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase.get(12).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(12).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 4);
            this.groupPhase.get(12).getWeeks().get(2).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase.get(12).getWeeks().get(2).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase.get(12).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(12).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase.get(12).getWeeks().get(3).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase.get(12).getWeeks().get(3).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase.get(13).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase.get(13).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase.get(13).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase.get(13).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(13).getWeeks().get(2).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(13).getWeeks().get(2).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase.get(13).getWeeks().get(3).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase.get(13).getWeeks().get(3).getMatches().get(0).setAwayResult((byte) 0);
        }
    }

    int[][] getDaysAndWeeksForGroup(String group) {
        if (group.equals("D2")) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
            iArr[0] = new int[]{7, 22};
            iArr[1] = new int[]{3, 23};
            iArr[2] = new int[]{6, 23};
            iArr[3] = new int[]{2, 24};
            iArr[4] = new int[]{5, 38};
            iArr[5] = new int[]{1, 38};
            return iArr;
        }
        if (group.contains("B1")) {
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 12, 2);
            iArr2[0] = new int[]{5, 22};
            iArr2[1] = new int[]{3, 36};
            iArr2[2] = new int[]{1, 22};
            iArr2[3] = new int[]{1, 22};
            iArr2[4] = new int[]{7, 23};
            iArr2[5] = new int[]{7, 23};
            iArr2[6] = new int[]{3, 24};
            iArr2[7] = new int[]{3, 24};
            iArr2[8] = new int[]{6, 38};
            iArr2[9] = new int[]{6, 38};
            iArr2[10] = new int[]{2, 39};
            iArr2[11] = new int[]{2, 39};
            return iArr2;
        }
        if (group.contains("A") || group.contains("D")) {
            int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) int.class, 12, 2);
            iArr3[0] = new int[]{7, 22};
            iArr3[1] = new int[]{7, 22};
            iArr3[2] = new int[]{3, 23};
            iArr3[3] = new int[]{3, 23};
            iArr3[4] = new int[]{6, 23};
            iArr3[5] = new int[]{6, 23};
            iArr3[6] = new int[]{2, 24};
            iArr3[7] = new int[]{2, 24};
            iArr3[8] = new int[]{5, 38};
            iArr3[9] = new int[]{5, 38};
            iArr3[10] = new int[]{1, 38};
            iArr3[11] = new int[]{1, 38};
            return iArr3;
        }
        if (group.contains("B")) {
            int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) int.class, 12, 2);
            iArr4[0] = new int[]{5, 22};
            iArr4[1] = new int[]{5, 22};
            iArr4[2] = new int[]{1, 22};
            iArr4[3] = new int[]{1, 22};
            iArr4[4] = new int[]{7, 23};
            iArr4[5] = new int[]{7, 23};
            iArr4[6] = new int[]{3, 24};
            iArr4[7] = new int[]{3, 24};
            iArr4[8] = new int[]{6, 38};
            iArr4[9] = new int[]{6, 38};
            iArr4[10] = new int[]{2, 39};
            iArr4[11] = new int[]{2, 39};
            return iArr4;
        }
        if (!group.contains("C")) {
            return null;
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) int.class, 12, 2);
        iArr5[0] = new int[]{6, 22};
        iArr5[1] = new int[]{6, 22};
        iArr5[2] = new int[]{2, 23};
        iArr5[3] = new int[]{2, 23};
        iArr5[4] = new int[]{5, 23};
        iArr5[5] = new int[]{5, 23};
        iArr5[6] = new int[]{1, 24};
        iArr5[7] = new int[]{1, 24};
        iArr5[8] = new int[]{7, 38};
        iArr5[9] = new int[]{7, 38};
        iArr5[10] = new int[]{3, 39};
        iArr5[11] = new int[]{3, 39};
        return iArr5;
    }

    List<Week> getWeeksForGroupWith3Teams(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] daysAndWeeksForGroup = getDaysAndWeeksForGroup(group);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = i3 + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(daysAndWeeksForGroup[i5][0], (byte) daysAndWeeksForGroup[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    List<Week> getWeeksForGroupWith4Teams(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] daysAndWeeksForGroup = getDaysAndWeeksForGroup(group);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(daysAndWeeksForGroup[i5][0], (byte) daysAndWeeksForGroup[i5][1], this.year);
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

    public void initPlayoffs(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.groupPhase.get(8).getOrder(null).get(3).getTeam());
        arrayList.add(this.groupPhase.get(9).getOrder(null).get(3).getTeam());
        arrayList.add(this.groupPhase.get(10).getOrder(null).get(3).getTeam());
        arrayList.add(this.groupPhase.get(11).getOrder(null).get(3).getTeam());
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 2, 2);
        iArr[0] = new int[]{4, 12};
        iArr[1] = new int[]{4, 12};
        Week week = new Week("playOff1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match((Team) arrayList.get(0), (Team) arrayList.get(1), this));
        week.getMatches().add(new Match((Team) arrayList.get(2), (Team) arrayList.get(3), this));
        week.getMatches().get(0).setDayWeekAndYear(iArr[0][0], (byte) iArr[0][1], this.year + 2);
        week.getMatches().get(0).setVenue(((Team) arrayList.get(0)).getCountry().getNationalStadium());
        week.getMatches().get(1).setDayWeekAndYear(iArr[1][0], (byte) iArr[1][1], this.year + 2);
        week.getMatches().get(1).setVenue(((Team) arrayList.get(2)).getCountry().getNationalStadium());
        this.knockoutPhase.add(week);
        iArr[0] = new int[]{1, 12};
        iArr[1] = new int[]{1, 12};
        Week week2 = new Week("playOff2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        week2.getMatches().add(new Match((Team) arrayList.get(1), (Team) arrayList.get(0), this));
        week2.getMatches().add(new Match((Team) arrayList.get(3), (Team) arrayList.get(2), this));
        week2.getMatches().get(0).setDayWeekAndYear(iArr[0][0], (byte) iArr[0][1], this.year + 2);
        week2.getMatches().get(0).setVenue(((Team) arrayList.get(1)).getCountry().getNationalStadium());
        week2.getMatches().get(1).setDayWeekAndYear(iArr[1][0], (byte) iArr[1][1], this.year + 2);
        week2.getMatches().get(1).setVenue(((Team) arrayList.get(3)).getCountry().getNationalStadium());
        this.knockoutPhase.add(week2);
    }

    public void initSemiFinals(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.groupPhase.get(0).getOrder(null).get(0).getTeam());
        arrayList.add(this.groupPhase.get(1).getOrder(null).get(0).getTeam());
        arrayList.add(this.groupPhase.get(2).getOrder(null).get(0).getTeam());
        arrayList.add(this.groupPhase.get(3).getOrder(null).get(0).getTeam());
        Country country = ((Team) arrayList.get(new Random().nextInt(4))).getCountry();
        this.finalFourHost = country;
        Stadium stadium = country.getSortedStadiums().get(0);
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 2, 2);
        iArr[0] = new int[]{4, 22};
        iArr[1] = new int[]{5, 22};
        Week week = new Week("semifinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match((Team) arrayList.get(0), (Team) arrayList.get(1), this));
        week.getMatches().add(new Match((Team) arrayList.get(2), (Team) arrayList.get(3), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr[i][0], (byte) iArr[i][1], this.year + 1);
            week.getMatches().get(i).setVenue(stadium);
        }
        this.knockoutPhase.add(week);
    }

    public void init3rdPlaceMatch() {
        Stadium stadium = this.finalFourHost.getSortedStadiums().get(0);
        Week week = new Week("thirdPlaceMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(2).getMatches().get(0).getLostTeam(this.knockoutPhase.get(2).getRule()), this.knockoutPhase.get(2).getMatches().get(1).getLostTeam(this.knockoutPhase.get(2).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(7, 22, this.year + 1);
        week.getMatches().get(0).setVenue(stadium);
        this.knockoutPhase.add(week);
    }

    public void initFinalMatch() {
        Stadium stadium = this.finalFourHost.getSortedStadiums().get(0);
        Week week = new Week("finalMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(2).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(2).getRule()), this.knockoutPhase.get(2).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(2).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(1, 22, this.year + 1);
        week.getMatches().get(0).setVenue(stadium);
        this.knockoutPhase.add(week);
    }

    public void orderTeams(UserData ud, Context context) {
        List<CompetitionRecord> list;
        List<CompetitionRecord> list2;
        this.orderedCountries = new ArrayList();
        List<CompetitionRecord> order = this.groupPhase.get(0).getOrder(null);
        List<CompetitionRecord> order2 = this.groupPhase.get(1).getOrder(null);
        List<CompetitionRecord> order3 = this.groupPhase.get(2).getOrder(null);
        List<CompetitionRecord> order4 = this.groupPhase.get(3).getOrder(null);
        List<CompetitionRecord> order5 = this.groupPhase.get(4).getOrder(null);
        List<CompetitionRecord> order6 = this.groupPhase.get(5).getOrder(null);
        List<CompetitionRecord> order7 = this.groupPhase.get(6).getOrder(null);
        List<CompetitionRecord> order8 = this.groupPhase.get(7).getOrder(null);
        List<CompetitionRecord> order9 = this.groupPhase.get(8).getOrder(null);
        List<CompetitionRecord> order10 = this.groupPhase.get(9).getOrder(null);
        List<CompetitionRecord> order11 = this.groupPhase.get(10).getOrder(null);
        List<CompetitionRecord> order12 = this.groupPhase.get(11).getOrder(null);
        List<CompetitionRecord> order13 = this.groupPhase.get(12).getOrder(null);
        List<CompetitionRecord> order14 = this.groupPhase.get(13).getOrder(null);
        if (this.knockoutPhase.size() < 5) {
            ArrayList arrayList = new ArrayList();
            list = order13;
            arrayList.add(order.get(0));
            arrayList.add(order2.get(0));
            arrayList.add(order3.get(0));
            arrayList.add(order4.get(0));
            sort(arrayList);
            this.orderedCountries.add(arrayList.get(0).getTeam().getCountry());
            this.orderedCountries.add(arrayList.get(1).getTeam().getCountry());
            this.orderedCountries.add(arrayList.get(2).getTeam().getCountry());
            this.orderedCountries.add(arrayList.get(3).getTeam().getCountry());
            list2 = order12;
        } else {
            list = order13;
            list2 = order12;
            this.orderedCountries.add(this.knockoutPhase.get(4).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(4).getRule()).getCountry());
            this.orderedCountries.add(this.knockoutPhase.get(4).getMatches().get(0).getLostTeam(this.knockoutPhase.get(4).getRule()).getCountry());
            this.orderedCountries.add(this.knockoutPhase.get(3).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(3).getRule()).getCountry());
            this.orderedCountries.add(this.knockoutPhase.get(3).getMatches().get(0).getLostTeam(this.knockoutPhase.get(3).getRule()).getCountry());
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(order.get(1));
        arrayList2.add(order2.get(1));
        arrayList2.add(order3.get(1));
        arrayList2.add(order4.get(1));
        sort(arrayList2);
        this.orderedCountries.add(arrayList2.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList2.get(1).getTeam().getCountry());
        this.orderedCountries.add(arrayList2.get(2).getTeam().getCountry());
        this.orderedCountries.add(arrayList2.get(3).getTeam().getCountry());
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(order.get(2));
        arrayList3.add(order2.get(2));
        arrayList3.add(order3.get(2));
        arrayList3.add(order4.get(2));
        sort(arrayList3);
        this.orderedCountries.add(arrayList3.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList3.get(1).getTeam().getCountry());
        this.orderedCountries.add(arrayList3.get(2).getTeam().getCountry());
        this.orderedCountries.add(arrayList3.get(3).getTeam().getCountry());
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(order.get(3));
        arrayList4.add(order2.get(3));
        arrayList4.add(order3.get(3));
        arrayList4.add(order4.get(3));
        sort(arrayList4);
        this.orderedCountries.add(arrayList4.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList4.get(1).getTeam().getCountry());
        this.orderedCountries.add(arrayList4.get(2).getTeam().getCountry());
        this.orderedCountries.add(arrayList4.get(3).getTeam().getCountry());
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(order5.get(0));
        arrayList5.add(order6.get(0));
        arrayList5.add(order7.get(0));
        arrayList5.add(order8.get(0));
        sort(arrayList5);
        this.orderedCountries.add(arrayList5.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList5.get(1).getTeam().getCountry());
        this.orderedCountries.add(arrayList5.get(2).getTeam().getCountry());
        this.orderedCountries.add(arrayList5.get(3).getTeam().getCountry());
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(order5.get(1));
        arrayList6.add(order6.get(1));
        arrayList6.add(order7.get(1));
        arrayList6.add(order8.get(1));
        sort(arrayList6);
        this.orderedCountries.add(arrayList6.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList6.get(1).getTeam().getCountry());
        this.orderedCountries.add(arrayList6.get(2).getTeam().getCountry());
        this.orderedCountries.add(arrayList6.get(3).getTeam().getCountry());
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(order5.get(2));
        arrayList7.add(order6.get(2));
        arrayList7.add(order7.get(2));
        arrayList7.add(order8.get(2));
        sort(arrayList7);
        this.orderedCountries.add(arrayList7.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList7.get(1).getTeam().getCountry());
        this.orderedCountries.add(arrayList7.get(2).getTeam().getCountry());
        this.orderedCountries.add(arrayList7.get(3).getTeam().getCountry());
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(order5.get(3));
        arrayList8.add(order6.get(3));
        arrayList8.add(order7.get(3));
        arrayList8.add(order8.get(3));
        sort(arrayList8);
        this.orderedCountries.add(arrayList8.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList8.get(1).getTeam().getCountry());
        this.orderedCountries.add(arrayList8.get(2).getTeam().getCountry());
        this.orderedCountries.add(arrayList8.get(3).getTeam().getCountry());
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(order9.get(0));
        arrayList9.add(order10.get(0));
        arrayList9.add(order11.get(0));
        List<CompetitionRecord> list3 = list2;
        arrayList9.add(list3.get(0));
        sort(arrayList9);
        this.orderedCountries.add(arrayList9.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList9.get(1).getTeam().getCountry());
        this.orderedCountries.add(arrayList9.get(2).getTeam().getCountry());
        this.orderedCountries.add(arrayList9.get(3).getTeam().getCountry());
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(order9.get(1));
        arrayList10.add(order10.get(1));
        arrayList10.add(order11.get(1));
        arrayList10.add(list3.get(1));
        sort(arrayList10);
        this.orderedCountries.add(arrayList10.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList10.get(1).getTeam().getCountry());
        this.orderedCountries.add(arrayList10.get(2).getTeam().getCountry());
        this.orderedCountries.add(arrayList10.get(3).getTeam().getCountry());
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(order9.get(2));
        arrayList11.add(order10.get(2));
        arrayList11.add(order11.get(2));
        arrayList11.add(list3.get(2));
        sort(arrayList11);
        this.orderedCountries.add(arrayList11.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList11.get(1).getTeam().getCountry());
        this.orderedCountries.add(arrayList11.get(2).getTeam().getCountry());
        this.orderedCountries.add(arrayList11.get(3).getTeam().getCountry());
        if (this.knockoutPhase.size() < 5) {
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(order9.get(3));
            arrayList12.add(order10.get(3));
            arrayList12.add(order11.get(3));
            arrayList12.add(list3.get(3));
            sort(arrayList12);
            this.orderedCountries.add(arrayList12.get(0).getTeam().getCountry());
            this.orderedCountries.add(arrayList12.get(1).getTeam().getCountry());
            this.orderedCountries.add(arrayList12.get(2).getTeam().getCountry());
            this.orderedCountries.add(arrayList12.get(3).getTeam().getCountry());
        } else {
            this.orderedCountries.add(this.knockoutPhase.get(1).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(1).getRule()).getCountry());
            this.orderedCountries.add(this.knockoutPhase.get(1).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(1).getRule()).getCountry());
            this.orderedCountries.add(this.knockoutPhase.get(1).getMatches().get(0).getLostTeam(this.knockoutPhase.get(1).getRule()).getCountry());
            this.orderedCountries.add(this.knockoutPhase.get(1).getMatches().get(1).getLostTeam(this.knockoutPhase.get(1).getRule()).getCountry());
        }
        ArrayList arrayList13 = new ArrayList();
        List<CompetitionRecord> list4 = list;
        arrayList13.add(list4.get(0));
        arrayList13.add(order14.get(0));
        sort(arrayList13);
        this.orderedCountries.add(arrayList13.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList13.get(1).getTeam().getCountry());
        ArrayList arrayList14 = new ArrayList();
        arrayList14.add(list4.get(1));
        arrayList14.add(order14.get(1));
        sort(arrayList14);
        this.orderedCountries.add(arrayList14.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList14.get(1).getTeam().getCountry());
        ArrayList arrayList15 = new ArrayList();
        arrayList15.add(list4.get(2));
        arrayList15.add(order14.get(2));
        sort(arrayList15);
        this.orderedCountries.add(arrayList15.get(0).getTeam().getCountry());
        this.orderedCountries.add(arrayList15.get(1).getTeam().getCountry());
        ArrayList arrayList16 = new ArrayList();
        arrayList16.add(list4.get(3));
        sort(arrayList16);
        this.orderedCountries.add(arrayList16.get(0).getTeam().getCountry());
    }

    private void sort(List<CompetitionRecord> list) {
        Collections.sort(list, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.NationsCup2022.2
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
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase1() {
        return this.groupPhase;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase1() {
        return this.knockoutPhase;
    }

    public List<Country> getOrderedCountries() {
        return this.orderedCountries;
    }

    public void setQualifiedTeams(List<Country> qualifiedTeams) {
        this.orderedCountries = this.orderedCountries;
    }
}
