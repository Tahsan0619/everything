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
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2RoundsAfricaCupQ2022;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes.dex */
public class AfricaCupQ2022 extends Competition {
    Country africaCupHost;
    List<Week> knockoutPhase0 = new ArrayList();
    List<Group> groupPhase1 = new ArrayList();
    List<Country> pot1 = new ArrayList();
    List<Country> pot2 = new ArrayList();
    List<Team> qualifiedTeams = new ArrayList();
    List<Country> groupPhaseCountries = new ArrayList();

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

    public AfricaCupQ2022(int year, Country host) {
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION;
        this.id = "AC_QUALIFICATION";
        this.year = year;
        this.africaCupHost = host;
    }

    Team getNationalTeam(String code, List<Country> countries) {
        for (Country country : countries) {
            if (country.getCode().equals(code)) {
                return country.getNationalTeam();
            }
        }
        return null;
    }

    public void drawFirstPhase(List<Country> countries) {
        ArrayList arrayList = new ArrayList();
        this.groupPhaseCountries = arrayList;
        arrayList.addAll(countries);
        Collections.sort(this.groupPhaseCountries, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AfricaCupQ2022.1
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
        for (int i = 0; i < 12; i++) {
            List<Country> list = this.groupPhaseCountries;
            arrayList2.add(list.get(list.size() - 1));
            List<Country> list2 = this.groupPhaseCountries;
            list2.remove(list2.get(list2.size() - 1));
        }
        Collections.shuffle(arrayList2);
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
        for (int i2 = 0; i2 < 6; i2++) {
            iArr[i2] = new int[]{4, 12};
        }
        Week week = new Week("firstRound1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        for (int i3 = 0; i3 < 6; i3++) {
            week.getMatches().add(new Match(((Country) arrayList2.get(i3)).getNationalTeam(), ((Country) arrayList2.get(i3 + 6)).getNationalTeam(), this));
        }
        for (int i4 = 0; i4 < week.getMatches().size(); i4++) {
            week.getMatches().get(i4).setDayWeekAndYear(iArr[i4][0], (byte) iArr[i4][1], this.year);
            week.getMatches().get(i4).setVenue(week.getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i4).getAwayTeam()));
        }
        this.knockoutPhase0.add(week);
        for (int i5 = 0; i5 < 6; i5++) {
            iArr[i5] = new int[]{7, 12};
        }
        Week week2 = new Week("firstRound2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        for (int i6 = 0; i6 < 6; i6++) {
            week2.getMatches().add(new Match(((Country) arrayList2.get(i6 + 6)).getNationalTeam(), ((Country) arrayList2.get(i6)).getNationalTeam(), this));
        }
        for (int i7 = 0; i7 < week2.getMatches().size(); i7++) {
            week2.getMatches().get(i7).setDayWeekAndYear(iArr[i7][0], (byte) iArr[i7][1], this.year);
            week2.getMatches().get(i7).setVenue(week2.getMatches().get(i7).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i7).getAwayTeam()));
        }
        this.knockoutPhase0.add(week2);
    }

    private Country getCountry(List<Country> countries, String code) {
        for (Country country : countries) {
            if (country.getCode().equals(code)) {
                return country;
            }
        }
        System.out.println("null " + code);
        return null;
    }

    public Draw draw(Country host, UserData ud) {
        Draw draw = new Draw();
        draw.setCompetitionId("AC_QUALIFICATION");
        draw.setYear(this.year + 2);
        draw.setHost(this.africaCupHost);
        if (this.year == 2022) {
            this.groupPhaseCountries.addAll(Zone.getZoneWithId(5, ud.getZones()).getCountries());
        } else {
            for (int i = 0; i < this.knockoutPhase0.get(1).getMatches().size(); i++) {
                this.groupPhaseCountries.add(this.knockoutPhase0.get(1).getMatches().get(i).getAdvancedTeam(this.knockoutPhase0.get(1).getRule()).getCountry());
            }
        }
        Collections.sort(this.groupPhaseCountries, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AfricaCupQ2022.2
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
        Team[][] teamArr = new Team[12][];
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.add(new ArrayList());
        }
        if (this.year == 2022) {
            arrayList.get(0).add(getCountry(this.groupPhaseCountries, "NGA"));
            arrayList.get(0).add(getCountry(this.groupPhaseCountries, "BFA"));
            arrayList.get(0).add(getCountry(this.groupPhaseCountries, "CMR"));
            arrayList.get(0).add(getCountry(this.groupPhaseCountries, "EGY"));
            arrayList.get(0).add(getCountry(this.groupPhaseCountries, "GHA"));
            arrayList.get(0).add(getCountry(this.groupPhaseCountries, "ALG"));
            arrayList.get(0).add(getCountry(this.groupPhaseCountries, "MLI"));
            arrayList.get(0).add(getCountry(this.groupPhaseCountries, "CIV"));
            arrayList.get(0).add(getCountry(this.groupPhaseCountries, "COD"));
            arrayList.get(0).add(getCountry(this.groupPhaseCountries, "TUN"));
            arrayList.get(0).add(getCountry(this.groupPhaseCountries, "MAR"));
            arrayList.get(0).add(getCountry(this.groupPhaseCountries, "SEN"));
            arrayList.get(1).add(getCountry(this.groupPhaseCountries, "SLE"));
            arrayList.get(1).add(getCountry(this.groupPhaseCountries, "CPV"));
            arrayList.get(1).add(getCountry(this.groupPhaseCountries, "KEN"));
            arrayList.get(1).add(getCountry(this.groupPhaseCountries, "GUI"));
            arrayList.get(1).add(getCountry(this.groupPhaseCountries, "MAD"));
            arrayList.get(1).add(getCountry(this.groupPhaseCountries, "UGA"));
            arrayList.get(1).add(getCountry(this.groupPhaseCountries, "CGO"));
            arrayList.get(1).add(getCountry(this.groupPhaseCountries, "ZAM"));
            arrayList.get(1).add(getCountry(this.groupPhaseCountries, "GAB"));
            arrayList.get(1).add(getCountry(this.groupPhaseCountries, "EQG"));
            arrayList.get(1).add(getCountry(this.groupPhaseCountries, "RSA"));
            arrayList.get(1).add(getCountry(this.groupPhaseCountries, "BEN"));
            arrayList.get(2).add(getCountry(this.groupPhaseCountries, "GNB"));
            arrayList.get(2).add(getCountry(this.groupPhaseCountries, "TOG"));
            arrayList.get(2).add(getCountry(this.groupPhaseCountries, "NAM"));
            arrayList.get(2).add(getCountry(this.groupPhaseCountries, "MWI"));
            arrayList.get(2).add(getCountry(this.groupPhaseCountries, "ANG"));
            arrayList.get(2).add(getCountry(this.groupPhaseCountries, "NIG"));
            arrayList.get(2).add(getCountry(this.groupPhaseCountries, "GAM"));
            arrayList.get(2).add(getCountry(this.groupPhaseCountries, "COM"));
            arrayList.get(2).add(getCountry(this.groupPhaseCountries, "MTN"));
            arrayList.get(2).add(getCountry(this.groupPhaseCountries, "LBY"));
            arrayList.get(2).add(getCountry(this.groupPhaseCountries, "ZIM"));
            arrayList.get(2).add(getCountry(this.groupPhaseCountries, "MOZ"));
            arrayList.get(3).add(getCountry(this.groupPhaseCountries, "STP"));
            arrayList.get(3).add(getCountry(this.groupPhaseCountries, "SWZ"));
            arrayList.get(3).add(getCountry(this.groupPhaseCountries, "BDI"));
            arrayList.get(3).add(getCountry(this.groupPhaseCountries, "ETH"));
            arrayList.get(3).add(getCountry(this.groupPhaseCountries, "CTA"));
            arrayList.get(3).add(getCountry(this.groupPhaseCountries, "TAN"));
            arrayList.get(3).add(getCountry(this.groupPhaseCountries, "SSD"));
            arrayList.get(3).add(getCountry(this.groupPhaseCountries, "LES"));
            arrayList.get(3).add(getCountry(this.groupPhaseCountries, "SDN"));
            arrayList.get(3).add(getCountry(this.groupPhaseCountries, "BOT"));
            arrayList.get(3).add(getCountry(this.groupPhaseCountries, "LBR"));
            arrayList.get(3).add(getCountry(this.groupPhaseCountries, "RWA"));
        } else {
            for (int i3 = 0; i3 < 4; i3++) {
                int size = this.groupPhaseCountries.size();
                for (int i4 = 0; i4 < Math.min(12, size); i4++) {
                    arrayList.get(i3).add(this.groupPhaseCountries.get(0));
                    this.groupPhaseCountries.remove(0);
                }
                Collections.shuffle(arrayList.get(i3));
            }
        }
        draw.setPots(arrayList);
        for (int i5 = 0; i5 < 12; i5++) {
            teamArr[i5] = new Team[4];
            for (int i6 = 0; i6 < 4; i6++) {
                if (!arrayList.get(i6).isEmpty()) {
                    teamArr[i5][i6] = arrayList.get(i6).get(0).getNationalTeam();
                    arrayList.get(i6).remove(0);
                }
            }
        }
        initSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        For4Teams2RoundsAfricaCupQ2022 for4Teams2RoundsAfricaCupQ2022 = new For4Teams2RoundsAfricaCupQ2022();
        int[] iArr = {1, 2, -1, -1, -1, -1, -1, -1};
        this.groupPhase1.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroupPhase("A", for4Teams2RoundsAfricaCupQ2022, teams[0]), iArr));
        this.groupPhase1.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroupPhase("B", for4Teams2RoundsAfricaCupQ2022, teams[1]), iArr));
        this.groupPhase1.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroupPhase("C", for4Teams2RoundsAfricaCupQ2022, teams[2]), iArr));
        this.groupPhase1.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroupPhase("D", for4Teams2RoundsAfricaCupQ2022, teams[3]), iArr));
        this.groupPhase1.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroupPhase("E", for4Teams2RoundsAfricaCupQ2022, teams[4]), iArr));
        this.groupPhase1.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroupPhase("F", for4Teams2RoundsAfricaCupQ2022, teams[5]), iArr));
        this.groupPhase1.add(new Group(RequestConfiguration.MAX_AD_CONTENT_RATING_G, Arrays.asList(teams[6]), getWeeksForGroupPhase(RequestConfiguration.MAX_AD_CONTENT_RATING_G, for4Teams2RoundsAfricaCupQ2022, teams[6]), iArr));
        this.groupPhase1.add(new Group("H", Arrays.asList(teams[7]), getWeeksForGroupPhase("H", for4Teams2RoundsAfricaCupQ2022, teams[7]), iArr));
        this.groupPhase1.add(new Group("I", Arrays.asList(teams[8]), getWeeksForGroupPhase("I", for4Teams2RoundsAfricaCupQ2022, teams[8]), iArr));
        this.groupPhase1.add(new Group("J", Arrays.asList(teams[9]), getWeeksForGroupPhase("J", for4Teams2RoundsAfricaCupQ2022, teams[9]), iArr));
        this.groupPhase1.add(new Group("K", Arrays.asList(teams[10]), getWeeksForGroupPhase("K", for4Teams2RoundsAfricaCupQ2022, teams[10]), iArr));
        this.groupPhase1.add(new Group("L", Arrays.asList(teams[11]), getWeeksForGroupPhase("L", for4Teams2RoundsAfricaCupQ2022, teams[11]), iArr));
        if (this.year == 2022) {
            this.groupPhase1.get(0).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 5);
            this.groupPhase1.get(0).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase1.get(0).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase1.get(0).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase1.get(0).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase1.get(0).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 10);
            this.groupPhase1.get(0).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase1.get(0).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 2);
            this.groupPhase1.get(1).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase1.get(1).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase1.get(1).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase1.get(1).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(1).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase1.get(1).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 3);
            this.groupPhase1.get(1).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase1.get(1).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(2).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase1.get(2).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase1.get(2).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 3);
            this.groupPhase1.get(2).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(2).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase1.get(2).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase1.get(2).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase1.get(2).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 3);
            this.groupPhase1.get(3).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase1.get(3).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase1.get(3).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase1.get(3).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(3).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase1.get(3).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase1.get(3).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase1.get(3).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(4).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase1.get(4).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase1.get(4).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 3);
            this.groupPhase1.get(4).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(4).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase1.get(4).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase1.get(4).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase1.get(4).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase1.get(5).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase1.get(5).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase1.get(5).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase1.get(5).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(5).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase1.get(5).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase1.get(5).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase1.get(5).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase1.get(6).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase1.get(6).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase1.get(6).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 4);
            this.groupPhase1.get(6).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(6).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase1.get(6).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 3);
            this.groupPhase1.get(6).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 1);
            this.groupPhase1.get(6).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(7).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase1.get(7).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase1.get(7).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 3);
            this.groupPhase1.get(7).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase1.get(7).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase1.get(7).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase1.get(7).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase1.get(7).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase1.get(8).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 3);
            this.groupPhase1.get(8).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase1.get(8).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase1.get(8).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase1.get(8).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 2);
            this.groupPhase1.get(8).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase1.get(8).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase1.get(8).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(9).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase1.get(9).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase1.get(9).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 4);
            this.groupPhase1.get(9).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(9).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase1.get(9).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 0);
            this.groupPhase1.get(9).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase1.get(9).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(10).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase1.get(10).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 3);
            this.groupPhase1.get(10).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 2);
            this.groupPhase1.get(10).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase1.get(10).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase1.get(10).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 2);
            this.groupPhase1.get(10).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 3);
            this.groupPhase1.get(10).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 0);
            this.groupPhase1.get(11).getWeeks().get(0).getMatches().get(0).setHomeResult((byte) 1);
            this.groupPhase1.get(11).getWeeks().get(0).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase1.get(11).getWeeks().get(0).getMatches().get(1).setHomeResult((byte) 3);
            this.groupPhase1.get(11).getWeeks().get(0).getMatches().get(1).setAwayResult((byte) 1);
            this.groupPhase1.get(11).getWeeks().get(1).getMatches().get(0).setHomeResult((byte) 0);
            this.groupPhase1.get(11).getWeeks().get(1).getMatches().get(0).setAwayResult((byte) 1);
            this.groupPhase1.get(11).getWeeks().get(1).getMatches().get(1).setHomeResult((byte) 0);
            this.groupPhase1.get(11).getWeeks().get(1).getMatches().get(1).setAwayResult((byte) 1);
        }
    }

    Team getNationalTeam(String code, Team[] teams) {
        for (Team team : teams) {
            if (team.getCountry().getCode().equals(code)) {
                return team;
            }
        }
        return null;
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
        iArr[0] = new int[]{7, 22};
        iArr[1] = new int[]{7, 22};
        iArr[2] = new int[]{4, 23};
        iArr[3] = new int[]{4, 23};
        iArr[4] = new int[]{4, 38};
        iArr[5] = new int[]{4, 38};
        iArr[6] = new int[]{7, 38};
        iArr[7] = new int[]{7, 38};
        iArr[8] = new int[]{4, 64};
        iArr[9] = new int[]{4, 64};
        iArr[10] = new int[]{7, 64};
        iArr[11] = new int[]{7, 64};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                ((Week) arrayList.get(i3)).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
                ((Week) arrayList.get(i3)).getMatches().get(i4).setVenue(((Week) arrayList.get(i3)).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(((Week) arrayList.get(i3)).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    void possiblyRaiseReputation(Team t, UserData ud, Context context) {
        if (t.getCountry().getSkill() <= 5.5d && t.getCountry().getSkill() >= 3.0d) {
            ud.raiseReputation(t.getCountry(), 10.0f, context);
        } else if (t.getCountry().getSkill() <= 2.5d) {
            ud.raiseReputation(t.getCountry(), 10.0f, context);
            ud.raiseReputation(t.getCountry(), 10.0f, context);
        }
    }

    void possiblyLowerReputation(Country c, UserData ud) {
        if (c.getSkill() >= 6.5d) {
            ud.lowerReputation(c);
        }
    }

    public void qualifyTeams(UserData ud, Context context) {
        System.out.println("AC QUALIFY TEAMS");
        new ArrayList();
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            List<CompetitionRecord> order = it.next().getOrder(null);
            this.qualifiedTeams.add(order.get(0).getTeam());
            if (order.get(2).getTeam().getCountry().getCode().equals(this.africaCupHost.getCode())) {
                this.qualifiedTeams.add(order.get(2).getTeam());
            } else if (order.get(3).getTeam().getCountry().getCode().equals(this.africaCupHost.getCode())) {
                this.qualifiedTeams.add(order.get(3).getTeam());
            } else {
                this.qualifiedTeams.add(order.get(1).getTeam());
            }
        }
        Iterator<Team> it2 = this.qualifiedTeams.iterator();
        while (it2.hasNext()) {
            possiblyRaiseReputation(it2.next(), ud, context);
        }
        for (Country country : Zone.getZoneWithId(5, ud.getZones()).getCountries()) {
            if (!this.qualifiedTeams.contains(country.getNationalTeam())) {
                possiblyLowerReputation(country, ud);
            }
        }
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

    public List<Team> getQualifiedTeams() {
        return this.qualifiedTeams;
    }

    public void setQualifiedTeams(List<Team> qualifiedTeams) {
        this.qualifiedTeams = qualifiedTeams;
    }
}
