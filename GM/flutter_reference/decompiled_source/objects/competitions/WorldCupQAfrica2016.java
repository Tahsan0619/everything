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
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.Time;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Week;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class WorldCupQAfrica2016 extends Competition {
    boolean africanHost;
    Country worldCupHost;
    List<Week> knockoutPhase0 = new ArrayList();
    List<Group> groupPhase1 = new ArrayList();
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

    public WorldCupQAfrica2016(int year) {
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
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica2016.1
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
            iArr[i5] = new int[]{1, 40};
        }
        Week week = new Week("firstRound1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        String str8 = "SLE";
        ArrayList arrayList3 = arrayList2;
        String str9 = "STP";
        if (this.year == 2015) {
            str = "COM";
            str2 = "SOM";
            week.getMatches().add(new Match(getNationalTeam("SOM", countries), getNationalTeam("NIG", countries), this));
            week.getMatches().add(new Match(getNationalTeam("SSD", countries), getNationalTeam("MTN", countries), this));
            week.getMatches().add(new Match(getNationalTeam("GAM", countries), getNationalTeam("NAM", countries), this));
            week.getMatches().add(new Match(getNationalTeam("STP", countries), getNationalTeam("ETH", countries), this));
            week.getMatches().add(new Match(getNationalTeam("CHA", countries), getNationalTeam("SLE", countries), this));
            str6 = "CHA";
            week.getMatches().add(new Match(getNationalTeam(str, countries), getNationalTeam("LES", countries), this));
            str5 = "LES";
            week.getMatches().add(new Match(getNationalTeam("DJI", countries), getNationalTeam("SWZ", countries), this));
            str3 = "BOT";
            str4 = "SWZ";
            week.getMatches().add(new Match(getNationalTeam("ERI", countries), getNationalTeam(str3, countries), this));
            week.getMatches().add(new Match(getNationalTeam("SEY", countries), getNationalTeam("BDI", countries), this));
            week.getMatches().add(new Match(getNationalTeam("LBR", countries), getNationalTeam("GNB", countries), this));
            week.getMatches().add(new Match(getNationalTeam("CTA", countries), getNationalTeam("MAD", countries), this));
            week.getMatches().add(new Match(getNationalTeam("MRI", countries), getNationalTeam("KEN", countries), this));
            week.getMatches().add(new Match(getNationalTeam("TAN", countries), getNationalTeam("MWI", countries), this));
            str7 = "SLE";
            i = i4;
        } else {
            str = "COM";
            str2 = "SOM";
            str3 = "BOT";
            str4 = "SWZ";
            str5 = "LES";
            str6 = "CHA";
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
            week.getMatches().get(i7).setDayWeekAndYear(iArr[i7][0], (byte) iArr[i7][1], this.year);
            week.getMatches().get(i7).setVenue(week.getMatches().get(i7).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i7).getAwayTeam()));
        }
        this.knockoutPhase0.add(week);
        for (int i8 = 0; i8 < i; i8++) {
            iArr[i8] = new int[]{4, 41};
        }
        Week week2 = new Week("firstRound2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        if (this.year == 2015) {
            week2.getMatches().add(new Match(getNationalTeam("NIG", countries), getNationalTeam(str2, countries), this));
            week2.getMatches().add(new Match(getNationalTeam("MTN", countries), getNationalTeam("SSD", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("NAM", countries), getNationalTeam("GAM", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("ETH", countries), getNationalTeam(str12, countries), this));
            week2.getMatches().add(new Match(getNationalTeam(str7, countries), getNationalTeam(str6, countries), this));
            week2.getMatches().add(new Match(getNationalTeam(str5, countries), getNationalTeam(str, countries), this));
            week2.getMatches().add(new Match(getNationalTeam(str4, countries), getNationalTeam("DJI", countries), this));
            week2.getMatches().add(new Match(getNationalTeam(str11, countries), getNationalTeam("ERI", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("BDI", countries), getNationalTeam("SEY", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("GNB", countries), getNationalTeam("LBR", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("MAD", countries), getNationalTeam("CTA", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("KEN", countries), getNationalTeam("MRI", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("MWI", countries), getNationalTeam("TAN", countries), this));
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

    public void playFirstRound2015() {
        this.knockoutPhase0.get(0).getMatches().get(0).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(0).setAwayResult((byte) 2);
        this.knockoutPhase0.get(0).getMatches().get(1).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(1).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(2).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(2).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(3).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(3).setAwayResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(4).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(4).setAwayResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(5).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(5).setAwayResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(6).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(6).setAwayResult((byte) 6);
        this.knockoutPhase0.get(0).getMatches().get(7).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(7).setAwayResult((byte) 2);
        this.knockoutPhase0.get(0).getMatches().get(8).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(8).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(9).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(9).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(10).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(10).setAwayResult((byte) 3);
        this.knockoutPhase0.get(0).getMatches().get(11).setHomeResult((byte) 2);
        this.knockoutPhase0.get(0).getMatches().get(11).setAwayResult((byte) 5);
        this.knockoutPhase0.get(0).getMatches().get(12).setHomeResult((byte) 2);
        this.knockoutPhase0.get(0).getMatches().get(12).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(0).setHomeResult((byte) 4);
        this.knockoutPhase0.get(1).getMatches().get(0).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(1).setHomeResult((byte) 4);
        this.knockoutPhase0.get(1).getMatches().get(1).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(2).setHomeResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(2).setAwayResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(3).setHomeResult((byte) 3);
        this.knockoutPhase0.get(1).getMatches().get(3).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(4).setHomeResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(4).setAwayResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(5).setHomeResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(5).setAwayResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(6).setHomeResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(6).setAwayResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(7).setHomeResult((byte) 3);
        this.knockoutPhase0.get(1).getMatches().get(7).setAwayResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(8).setHomeResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(8).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(9).setHomeResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(9).setAwayResult((byte) 3);
        this.knockoutPhase0.get(1).getMatches().get(10).setHomeResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(10).setAwayResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(11).setHomeResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(11).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(12).setHomeResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(12).setAwayResult((byte) 0);
    }

    public void playSecondRound2015() {
        this.knockoutPhase0.get(2).getMatches().get(0).setHomeResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(0).setAwayResult((byte) 3);
        this.knockoutPhase0.get(2).getMatches().get(1).setHomeResult((byte) 1);
        this.knockoutPhase0.get(2).getMatches().get(1).setAwayResult((byte) 2);
        this.knockoutPhase0.get(2).getMatches().get(2).setHomeResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(2).setAwayResult((byte) 1);
        this.knockoutPhase0.get(2).getMatches().get(3).setHomeResult((byte) 3);
        this.knockoutPhase0.get(2).getMatches().get(3).setAwayResult((byte) 4);
        this.knockoutPhase0.get(2).getMatches().get(4).setHomeResult((byte) 1);
        this.knockoutPhase0.get(2).getMatches().get(4).setAwayResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(5).setHomeResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(5).setAwayResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(6).setHomeResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(6).setAwayResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(7).setHomeResult((byte) 2);
        this.knockoutPhase0.get(2).getMatches().get(7).setAwayResult((byte) 1);
        this.knockoutPhase0.get(2).getMatches().get(8).setHomeResult((byte) 2);
        this.knockoutPhase0.get(2).getMatches().get(8).setAwayResult((byte) 3);
        this.knockoutPhase0.get(2).getMatches().get(9).setHomeResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(9).setAwayResult((byte) 1);
        this.knockoutPhase0.get(2).getMatches().get(10).setHomeResult((byte) 2);
        this.knockoutPhase0.get(2).getMatches().get(10).setAwayResult((byte) 2);
        this.knockoutPhase0.get(2).getMatches().get(11).setHomeResult((byte) 1);
        this.knockoutPhase0.get(2).getMatches().get(11).setAwayResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(12).setHomeResult((byte) 2);
        this.knockoutPhase0.get(2).getMatches().get(12).setAwayResult((byte) 2);
        this.knockoutPhase0.get(2).getMatches().get(13).setHomeResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(13).setAwayResult((byte) 1);
        this.knockoutPhase0.get(2).getMatches().get(14).setHomeResult((byte) 1);
        this.knockoutPhase0.get(2).getMatches().get(14).setAwayResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(15).setHomeResult((byte) 2);
        this.knockoutPhase0.get(2).getMatches().get(15).setAwayResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(16).setHomeResult((byte) 1);
        this.knockoutPhase0.get(2).getMatches().get(16).setAwayResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(17).setHomeResult((byte) 2);
        this.knockoutPhase0.get(2).getMatches().get(17).setAwayResult((byte) 1);
        this.knockoutPhase0.get(2).getMatches().get(18).setHomeResult((byte) 0);
        this.knockoutPhase0.get(2).getMatches().get(18).setAwayResult((byte) 1);
        this.knockoutPhase0.get(2).getMatches().get(19).setHomeResult((byte) 1);
        this.knockoutPhase0.get(2).getMatches().get(19).setAwayResult((byte) 3);
        this.knockoutPhase0.get(3).getMatches().get(0).setHomeResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(0).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(1).setHomeResult((byte) 2);
        this.knockoutPhase0.get(3).getMatches().get(1).setAwayResult((byte) 1);
        this.knockoutPhase0.get(3).getMatches().get(2).setHomeResult((byte) 2);
        this.knockoutPhase0.get(3).getMatches().get(2).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(3).setHomeResult((byte) 2);
        this.knockoutPhase0.get(3).getMatches().get(3).setAwayResult((byte) 1);
        this.knockoutPhase0.get(3).getMatches().get(4).setHomeResult((byte) 4);
        this.knockoutPhase0.get(3).getMatches().get(4).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(5).setHomeResult((byte) 2);
        this.knockoutPhase0.get(3).getMatches().get(5).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(6).setHomeResult((byte) 2);
        this.knockoutPhase0.get(3).getMatches().get(6).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(7).setHomeResult((byte) 2);
        this.knockoutPhase0.get(3).getMatches().get(7).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(8).setHomeResult((byte) 3);
        this.knockoutPhase0.get(3).getMatches().get(8).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(9).setHomeResult((byte) 3);
        this.knockoutPhase0.get(3).getMatches().get(9).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(10).setHomeResult((byte) 3);
        this.knockoutPhase0.get(3).getMatches().get(10).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(11).setHomeResult((byte) 2);
        this.knockoutPhase0.get(3).getMatches().get(11).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(12).setHomeResult((byte) 7);
        this.knockoutPhase0.get(3).getMatches().get(12).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(13).setHomeResult((byte) 2);
        this.knockoutPhase0.get(3).getMatches().get(13).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(14).setHomeResult((byte) 1);
        this.knockoutPhase0.get(3).getMatches().get(14).setAwayResult((byte) 3);
        this.knockoutPhase0.get(3).getMatches().get(15).setHomeResult((byte) 1);
        this.knockoutPhase0.get(3).getMatches().get(15).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(16).setHomeResult((byte) 1);
        this.knockoutPhase0.get(3).getMatches().get(16).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(17).setHomeResult((byte) 2);
        this.knockoutPhase0.get(3).getMatches().get(17).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(18).setHomeResult((byte) 3);
        this.knockoutPhase0.get(3).getMatches().get(18).setAwayResult((byte) 0);
        this.knockoutPhase0.get(3).getMatches().get(19).setHomeResult((byte) 1);
        this.knockoutPhase0.get(3).getMatches().get(19).setAwayResult((byte) 0);
    }

    public void initSecoundRound() {
        String str;
        String str2;
        String str3;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.knockoutPhase0.get(1).getMatches().size(); i++) {
            arrayList.add(this.knockoutPhase0.get(1).getMatches().get(i).getAdvancedTeam(this.knockoutPhase0.get(1).getRule()).getCountry());
        }
        Iterator<Country> it = this.pot1.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica2016.2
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
        for (int i2 = 0; i2 < 20; i2++) {
            arrayList2.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.size() - 1);
        }
        Collections.shuffle(arrayList);
        Collections.shuffle(arrayList2);
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 20, 2);
        for (int i3 = 0; i3 < 20; i3++) {
            iArr[i3] = new int[]{7, 46};
        }
        Week week = new Week("secondRound1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        ArrayList arrayList3 = arrayList;
        if (this.year == 2015) {
            str3 = "GHA";
            str2 = "NIG";
            week.getMatches().add(new Match(getNationalTeam("NIG", this.allCountries), getNationalTeam("CMR", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("MTN", this.allCountries), getNationalTeam("TUN", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("NAM", this.allCountries), getNationalTeam("GUI", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("ETH", this.allCountries), getNationalTeam("CGO", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("CHA", this.allCountries), getNationalTeam("EGY", this.allCountries), this));
            str = "COM";
            week.getMatches().add(new Match(getNationalTeam("COM", this.allCountries), getNationalTeam(str3, this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("SWZ", this.allCountries), getNationalTeam("NGA", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("BOT", this.allCountries), getNationalTeam("MLI", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("BDI", this.allCountries), getNationalTeam("COD", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("LBR", this.allCountries), getNationalTeam("CIV", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("MAD", this.allCountries), getNationalTeam("SEN", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("KEN", this.allCountries), getNationalTeam("CPV", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("TAN", this.allCountries), getNationalTeam("ALG", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("SDN", this.allCountries), getNationalTeam("ZAM", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("LBY", this.allCountries), getNationalTeam("RWA", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("MAR", this.allCountries), getNationalTeam("EQG", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("MOZ", this.allCountries), getNationalTeam("GAB", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("BEN", this.allCountries), getNationalTeam("BFA", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("TOG", this.allCountries), getNationalTeam("UGA", this.allCountries), this));
            week.getMatches().add(new Match(getNationalTeam("ANG", this.allCountries), getNationalTeam("RSA", this.allCountries), this));
        } else {
            str = "COM";
            str2 = "NIG";
            str3 = "GHA";
            int i4 = 0;
            while (i4 < 20) {
                ArrayList arrayList4 = arrayList3;
                week.getMatches().add(new Match(((Country) arrayList2.get(i4)).getNationalTeam(), ((Country) arrayList4.get(i4)).getNationalTeam(), this));
                i4++;
                arrayList3 = arrayList4;
            }
        }
        ArrayList arrayList5 = arrayList3;
        for (int i5 = 0; i5 < week.getMatches().size(); i5++) {
            week.getMatches().get(i5).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
            week.getMatches().get(i5).setVenue(week.getMatches().get(i5).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i5).getAwayTeam()));
        }
        this.knockoutPhase0.add(week);
        int i6 = 0;
        for (int i7 = 20; i6 < i7; i7 = 20) {
            iArr[i6] = new int[]{4, 47};
            i6++;
        }
        Week week2 = new Week("secondRound2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        if (this.year == 2015) {
            week2.getMatches().add(new Match(getNationalTeam("CMR", this.allCountries), getNationalTeam(str2, this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("TUN", this.allCountries), getNationalTeam("MTN", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("GUI", this.allCountries), getNationalTeam("NAM", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("CGO", this.allCountries), getNationalTeam("ETH", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("EGY", this.allCountries), getNationalTeam("CHA", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam(str3, this.allCountries), getNationalTeam(str, this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("NGA", this.allCountries), getNationalTeam("SWZ", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("MLI", this.allCountries), getNationalTeam("BOT", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("COD", this.allCountries), getNationalTeam("BDI", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("CIV", this.allCountries), getNationalTeam("LBR", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("SEN", this.allCountries), getNationalTeam("MAD", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("CPV", this.allCountries), getNationalTeam("KEN", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("ALG", this.allCountries), getNationalTeam("TAN", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("ZAM", this.allCountries), getNationalTeam("SDN", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("RWA", this.allCountries), getNationalTeam("LBY", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("EQG", this.allCountries), getNationalTeam("MAR", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("GAB", this.allCountries), getNationalTeam("MOZ", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("BFA", this.allCountries), getNationalTeam("BEN", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("UGA", this.allCountries), getNationalTeam("TOG", this.allCountries), this));
            week2.getMatches().add(new Match(getNationalTeam("RSA", this.allCountries), getNationalTeam("ANG", this.allCountries), this));
        } else {
            for (int i8 = 0; i8 < 20; i8++) {
                week2.getMatches().add(new Match(((Country) arrayList5.get(i8)).getNationalTeam(), ((Country) arrayList2.get(i8)).getNationalTeam(), this));
            }
        }
        for (int i9 = 0; i9 < week2.getMatches().size(); i9++) {
            week2.getMatches().get(i9).setDayWeekAndYear(iArr[i9][0], (byte) iArr[i9][1], this.year);
            week2.getMatches().get(i9).setVenue(week2.getMatches().get(i9).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i9).getAwayTeam()));
        }
        this.knockoutPhase0.add(week2);
    }

    public Draw initGroupPhase() {
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.knockoutPhase0.get(3).getMatches().size(); i++) {
            arrayList.add(this.knockoutPhase0.get(3).getMatches().get(i).getAdvancedTeam(this.knockoutPhase0.get(3).getRule()).getCountry());
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica2016.3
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
            for (int i3 = 0; i3 < Math.min(5, size); i3++) {
                arrayList2.get(i2).add((Country) arrayList.get(0));
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i2));
        }
        draw.setCompetitionId("WC_QUALIFICATION_AFRICA");
        draw.setYear(this.year + 3);
        draw.setHost(this.worldCupHost);
        draw.setPots(arrayList2);
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 5, 4);
        if (this.year == 2016) {
            teamArr[0][0] = getNationalTeam("TUN", this.allCountries);
            teamArr[0][1] = getNationalTeam("COD", this.allCountries);
            teamArr[0][2] = getNationalTeam("GUI", this.allCountries);
            teamArr[0][3] = getNationalTeam("LBY", this.allCountries);
            teamArr[1][0] = getNationalTeam("NGA", this.allCountries);
            teamArr[1][1] = getNationalTeam("CMR", this.allCountries);
            teamArr[1][2] = getNationalTeam("ZAM", this.allCountries);
            teamArr[1][3] = getNationalTeam("ALG", this.allCountries);
            teamArr[2][0] = getNationalTeam("CIV", this.allCountries);
            teamArr[2][1] = getNationalTeam("MAR", this.allCountries);
            teamArr[2][2] = getNationalTeam("GAB", this.allCountries);
            teamArr[2][3] = getNationalTeam("MLI", this.allCountries);
            teamArr[3][0] = getNationalTeam("BFA", this.allCountries);
            teamArr[3][1] = getNationalTeam("RSA", this.allCountries);
            teamArr[3][2] = getNationalTeam("SEN", this.allCountries);
            teamArr[3][3] = getNationalTeam("CPV", this.allCountries);
            teamArr[4][0] = getNationalTeam("UGA", this.allCountries);
            teamArr[4][1] = getNationalTeam("EGY", this.allCountries);
            teamArr[4][2] = getNationalTeam("GHA", this.allCountries);
            teamArr[4][3] = getNationalTeam("CGO", this.allCountries);
        } else {
            for (int i4 = 0; i4 < 5; i4++) {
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

    void addWeeksForGroupA2016(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("TUN", teams);
        Team nationalTeam2 = getNationalTeam("COD", teams);
        Team nationalTeam3 = getNationalTeam("GUI", teams);
        Team nationalTeam4 = getNationalTeam("LBY", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week2.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week3.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week4.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week6.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        weeks.add(week6);
    }

    void addWeeksForGroupB2016(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("NGA", teams);
        Team nationalTeam2 = getNationalTeam("CMR", teams);
        Team nationalTeam3 = getNationalTeam("ZAM", teams);
        Team nationalTeam4 = getNationalTeam("ALG", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week2.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week3.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week4.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week6.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        weeks.add(week6);
    }

    void addWeeksForGroupC2016(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("CIV", teams);
        Team nationalTeam2 = getNationalTeam("MAR", teams);
        Team nationalTeam3 = getNationalTeam("GAB", teams);
        Team nationalTeam4 = getNationalTeam("MLI", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week2.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week3.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week4.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        weeks.add(week6);
    }

    void addWeeksForGroupD2016(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("BFA", teams);
        Team nationalTeam2 = getNationalTeam("RSA", teams);
        Team nationalTeam3 = getNationalTeam("SEN", teams);
        Team nationalTeam4 = getNationalTeam("CPV", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week3.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week4.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        weeks.add(week6);
    }

    void addWeeksForGroupE2016(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("UGA", teams);
        Team nationalTeam2 = getNationalTeam("EGY", teams);
        Team nationalTeam3 = getNationalTeam("CGO", teams);
        Team nationalTeam4 = getNationalTeam("GHA", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week2.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week3.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week5.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week6.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        weeks.add(week6);
    }

    public void initSchedule(Team[][] teams) {
        For4Teams2Rounds for4Teams2Rounds = new For4Teams2Rounds();
        int[] iArr = {1, 1, -1, -1, -1, -1, -1, -1};
        this.groupPhase1.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroupPhase("A", for4Teams2Rounds, teams[0]), iArr));
        this.groupPhase1.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroupPhase("B", for4Teams2Rounds, teams[1]), iArr));
        this.groupPhase1.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroupPhase("C", for4Teams2Rounds, teams[2]), iArr));
        this.groupPhase1.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroupPhase("D", for4Teams2Rounds, teams[3]), iArr));
        this.groupPhase1.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroupPhase("E", for4Teams2Rounds, teams[4]), iArr));
    }

    List<Week> getWeeksForGroupPhase(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        if (this.year == 2016) {
            if (group.equals("A")) {
                addWeeksForGroupA2016(arrayList, teams);
            } else if (group.equals("B")) {
                addWeeksForGroupB2016(arrayList, teams);
            } else if (group.equals("C")) {
                addWeeksForGroupC2016(arrayList, teams);
            } else if (group.equals("D")) {
                addWeeksForGroupD2016(arrayList, teams);
            } else if (group.equals("E")) {
                addWeeksForGroupE2016(arrayList, teams);
            }
        } else {
            for (int i = 0; i < schedule.getSchedule().length; i++) {
                Week week = new Week("group_phase_" + i);
                week.setRule(Rule.GROUP_MATCH);
                for (int i2 = 0; i2 < schedule.getSchedule()[i].length; i2++) {
                    week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
                }
                arrayList.add(week);
            }
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 12, 2);
        iArr[0] = new int[]{7, 40};
        iArr[1] = new int[]{1, 40};
        iArr[2] = new int[]{7, 45};
        iArr[3] = new int[]{1, 45};
        iArr[4] = new int[]{7, 86};
        iArr[5] = new int[]{1, 86};
        iArr[6] = new int[]{7, 87};
        iArr[7] = new int[]{7, 87};
        iArr[8] = new int[]{7, 91};
        iArr[9] = new int[]{1, 91};
        iArr[10] = new int[]{7, 96};
        iArr[11] = new int[]{7, 96};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < arrayList.get(i3).getMatches().size(); i4++) {
                int i5 = (i3 * 2) + i4;
                arrayList.get(i3).getMatches().get(i4).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year + 1);
                arrayList.get(i3).getMatches().get(i4).setVenue(arrayList.get(i3).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(arrayList.get(i3).getMatches().get(i4).getAwayTeam()));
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
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getOrder(null).get(0).getTeam());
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
}
