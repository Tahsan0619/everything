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
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1RoundSAC1;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams1RoundSAC2;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes.dex */
public class SouthAfricaCup2022 extends Competition {
    Country host;
    List<Group> groupPhase = new ArrayList();
    List<Week> knockoutPhase = new ArrayList();
    List<Country> pot1 = new ArrayList();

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

    public SouthAfricaCup2022(int year, Country host) {
        this.type = CompetitionType.REGIONAL_CUP;
        this.id = "SOUTH_AFRICA_CUP";
        this.year = year;
        this.host = host;
    }

    private Country getCountry(List<Country> countries, String code) {
        for (Country country : countries) {
            if (country.getCode().equals(code)) {
                return country;
            }
        }
        System.out.println("null for " + code);
        return null;
    }

    public Draw draw(UserData ud, int year) {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        Iterator<Country> it = Zone.getZoneWithId(9, ud.getZones()).getCountries().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.SouthAfricaCup2022.1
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
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Country) it2.next()).getNationalTeam());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Team) it3.next()).getCountry());
        }
        Collections.sort(arrayList3, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.SouthAfricaCup2022.2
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
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < 8; i++) {
            arrayList4.add((Country) arrayList3.get(arrayList3.size() - 1));
            arrayList3.remove(arrayList3.get(arrayList3.size() - 1));
        }
        ArrayList arrayList5 = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList5.add(new ArrayList());
        }
        if (year == 2022) {
            arrayList5.get(0).add(getCountry(arrayList4, "COM"));
            arrayList5.get(0).add(getCountry(arrayList4, "MWI"));
            arrayList5.get(1).add(getCountry(arrayList4, "ANG"));
            arrayList5.get(1).add(getCountry(arrayList4, "SWZ"));
            arrayList5.get(2).add(getCountry(arrayList4, "BOT"));
            arrayList5.get(2).add(getCountry(arrayList4, "LES"));
            arrayList5.get(3).add(getCountry(arrayList4, "SEY"));
            arrayList5.get(3).add(getCountry(arrayList4, "MRI"));
            for (int i3 = 0; i3 < 8; i3++) {
                arrayList4.remove(0);
            }
        } else {
            for (int i4 = 0; i4 < 4; i4++) {
                for (int i5 = 0; i5 < 2; i5++) {
                    arrayList5.get(i4).add(arrayList4.get(0));
                    arrayList4.remove(0);
                }
                Collections.shuffle(arrayList5.get(i4));
            }
        }
        draw.setCompetitionId("SOUTH_AFRICA_CUP");
        draw.setYear(year);
        draw.setHost(ud.getHost("SOUTH_AFRICA_CUP", year));
        draw.setPots(arrayList5);
        arrayList4.clear();
        for (int i6 = 0; i6 < 4; i6++) {
            for (int i7 = 0; i7 < 4; i7++) {
                if (!arrayList5.get(i7).isEmpty()) {
                    arrayList4.add(arrayList5.get(i7).get(0));
                    arrayList5.get(i7).remove(0);
                }
            }
        }
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 2, 4);
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            teamArr[i8 / 4][i8 % 4] = arrayList4.get(i8).getNationalTeam();
        }
        initSchedule(teamArr);
        for (int i9 = 0; i9 < 6; i9++) {
            this.pot1.add((Country) arrayList3.get(arrayList3.size() - 1));
            arrayList3.remove(arrayList3.get(arrayList3.size() - 1));
        }
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        int[] iArr = {1, 1, -1, -1, -1, -1, -1, -1};
        this.groupPhase.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroup("A", new For4Teams1RoundSAC1(), teams[0]), iArr));
        this.groupPhase.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroup("B", new For4Teams1RoundSAC2(), teams[1]), iArr));
    }

    List<Week> getWeeksForGroup(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        for (int i = 0; i < schedule.getSchedule().length; i++) {
            Week week = new Week("group_phase_" + i);
            week.setRule(Rule.GROUP_MATCH);
            for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
            }
            arrayList.add(week);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
        int[] iArr2 = new int[6];
        if (group.equals("A")) {
            int[] iArr3 = new int[2];
            iArr3[0] = 3;
            iArr3[1] = (this.year == 2022 || this.year % 4 != 2) ? 27 : 29;
            iArr[0] = iArr3;
            int[] iArr4 = new int[2];
            iArr4[0] = 3;
            iArr4[1] = (this.year == 2022 || this.year % 4 != 2) ? 27 : 29;
            iArr[1] = iArr4;
            int[] iArr5 = new int[2];
            iArr5[0] = 5;
            iArr5[1] = (this.year == 2022 || this.year % 4 != 2) ? 27 : 29;
            iArr[2] = iArr5;
            int[] iArr6 = new int[2];
            iArr6[0] = 5;
            iArr6[1] = (this.year == 2022 || this.year % 4 != 2) ? 27 : 29;
            iArr[3] = iArr6;
            int[] iArr7 = new int[2];
            iArr7[0] = 1;
            iArr7[1] = (this.year == 2022 || this.year % 4 != 2) ? 27 : 29;
            iArr[4] = iArr7;
            int[] iArr8 = new int[2];
            iArr8[0] = 1;
            iArr8[1] = (this.year == 2022 || this.year % 4 != 2) ? 27 : 29;
            iArr[5] = iArr8;
            iArr2[0] = 1;
            iArr2[1] = 1;
            iArr2[2] = 1;
            iArr2[3] = 1;
            iArr2[4] = 1;
            iArr2[5] = 1;
        } else if (group.equals("B")) {
            int[] iArr9 = new int[2];
            iArr9[0] = 4;
            iArr9[1] = (this.year == 2022 || this.year % 4 != 2) ? 27 : 29;
            iArr[0] = iArr9;
            int[] iArr10 = new int[2];
            iArr10[0] = 4;
            iArr10[1] = (this.year == 2022 || this.year % 4 != 2) ? 27 : 29;
            iArr[1] = iArr10;
            int[] iArr11 = new int[2];
            iArr11[0] = 6;
            iArr11[1] = (this.year == 2022 || this.year % 4 != 2) ? 27 : 29;
            iArr[2] = iArr11;
            int[] iArr12 = new int[2];
            iArr12[0] = 6;
            iArr12[1] = (this.year == 2022 || this.year % 4 != 2) ? 27 : 29;
            iArr[3] = iArr12;
            int[] iArr13 = new int[2];
            iArr13[0] = 2;
            iArr13[1] = (this.year == 2022 || this.year % 4 != 2) ? 28 : 30;
            iArr[4] = iArr13;
            int[] iArr14 = new int[2];
            iArr14[0] = 2;
            iArr14[1] = (this.year == 2022 || this.year % 4 != 2) ? 28 : 30;
            iArr[5] = iArr14;
            iArr2[0] = 2;
            iArr2[1] = 2;
            iArr2[2] = 2;
            iArr2[3] = 2;
            iArr2[4] = 2;
            iArr2[5] = 2;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(sortedStadiums.get(iArr2[i5] - 1));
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

    public void initQuarterFinals() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int[] iArr = {1, 2, 1, 2};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 4, 2);
        int[] iArr3 = new int[2];
        iArr3[0] = 3;
        iArr3[1] = (this.year == 2022 || this.year % 4 != 2) ? 28 : 30;
        iArr2[0] = iArr3;
        int[] iArr4 = new int[2];
        iArr4[0] = 3;
        iArr4[1] = (this.year == 2022 || this.year % 4 != 2) ? 28 : 30;
        iArr2[1] = iArr4;
        int[] iArr5 = new int[2];
        iArr5[0] = 4;
        iArr5[1] = (this.year == 2022 || this.year % 4 != 2) ? 28 : 30;
        iArr2[2] = iArr5;
        int[] iArr6 = new int[2];
        iArr6[0] = 4;
        iArr6[1] = (this.year == 2022 || this.year % 4 != 2) ? 28 : 30;
        iArr2[3] = iArr6;
        Week week = new Week("quarterfinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.groupPhase.get(0).getOrder(null).get(0).getTeam(), this.pot1.get(5).getNationalTeam(), this));
        week.getMatches().add(new Match(this.pot1.get(0).getNationalTeam(), this.pot1.get(4).getNationalTeam(), this));
        week.getMatches().add(new Match(this.groupPhase.get(1).getOrder(null).get(0).getTeam(), this.pot1.get(2).getNationalTeam(), this));
        week.getMatches().add(new Match(this.pot1.get(1).getNationalTeam(), this.pot1.get(3).getNationalTeam(), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr2[i][0], (byte) iArr2[i][1], this.year);
            week.getMatches().get(i).setVenue(sortedStadiums.get(iArr[i] - 1));
        }
        this.knockoutPhase.add(week);
    }

    public void initSemiFinals() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        int[] iArr = {2, 1};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 2, 2);
        int[] iArr3 = new int[2];
        iArr3[0] = 6;
        iArr3[1] = (this.year == 2022 || this.year % 4 != 2) ? 28 : 30;
        iArr2[0] = iArr3;
        int[] iArr4 = new int[2];
        iArr4[0] = 6;
        iArr4[1] = (this.year == 2022 || this.year % 4 != 2) ? 28 : 30;
        iArr2[1] = iArr4;
        Week week = new Week("semifinals");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(2).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(3).getAdvancedTeam(this.knockoutPhase.get(0).getRule()), this));
        for (int i = 0; i < week.getMatches().size(); i++) {
            week.getMatches().get(i).setDayWeekAndYear(iArr2[i][0], (byte) iArr2[i][1], this.year);
            week.getMatches().get(i).setVenue(sortedStadiums.get(iArr[i] - 1));
        }
        this.knockoutPhase.add(week);
    }

    public void init3rdPlaceMatch() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        Week week = new Week("thirdPlaceMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(1).getMatches().get(0).getLostTeam(this.knockoutPhase.get(1).getRule()), this.knockoutPhase.get(1).getMatches().get(1).getLostTeam(this.knockoutPhase.get(1).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(1, (byte) ((this.year == 2022 || this.year % 4 != 2) ? 28 : 30), this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(1));
        this.knockoutPhase.add(week);
    }

    public void initFinalMatch() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        Week week = new Week("finalMatch");
        week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match(this.knockoutPhase.get(1).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this.knockoutPhase.get(1).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(1).getRule()), this));
        week.getMatches().get(0).setDayWeekAndYear(1, (byte) ((this.year == 2022 || this.year % 4 != 2) ? 28 : 30), this.year);
        week.getMatches().get(0).setVenue(sortedStadiums.get(0));
        this.knockoutPhase.add(week);
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase1() {
        return this.groupPhase;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase1() {
        return this.knockoutPhase;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public Country getHost() {
        return this.host;
    }
}
