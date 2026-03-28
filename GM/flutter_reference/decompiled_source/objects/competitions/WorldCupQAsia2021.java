package pl.mkrstudio.truefootballnm.objects.competitions;

import com.google.android.gms.ads.RequestConfiguration;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.shaded.apache.http.conn.ssl.SSLSocketFactory;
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
import pl.mkrstudio.truefootballnm.objects.schedules.For5Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.For6Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class WorldCupQAsia2021 extends Competition {
    boolean asianHost;
    Country worldCupHost;
    List<Week> knockoutPhase0 = new ArrayList();
    List<Group> groupPhase1 = new ArrayList();
    List<Group> groupPhase2 = new ArrayList();
    List<Week> knockoutPhase2 = new ArrayList();
    List<Country> pot1 = new ArrayList();
    List<Team> asianCupQualifiersThirdRoundTeams = new ArrayList();
    List<Team> asianCupQualifiersPlayoffRoundTeams = new ArrayList();

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase3() {
        return null;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase1() {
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
        return true;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase1() {
        return false;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public boolean hasKnockoutPhase2() {
        return true;
    }

    public WorldCupQAsia2021(int year) {
        this.type = CompetitionType.WORLD_CUP_QUALIFICATION;
        this.id = "WC_QUALIFICATION_ASIA";
        this.year = year;
    }

    public void draw(List<Country> countries, Country host) {
        String str;
        String str2;
        String str3;
        String str4;
        this.worldCupHost = host;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(countries);
        this.asianHost = false;
        if (arrayList.contains(host)) {
            this.asianHost = true;
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2021.1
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
            arrayList2.add((Country) arrayList.get(arrayList.size() - 1));
            arrayList.remove(arrayList.get(arrayList.size() - 1));
        }
        Collections.shuffle(arrayList2);
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
        for (int i2 = 0; i2 < 6; i2++) {
            iArr[i2] = new int[]{5, 23};
        }
        Week week = new Week("firstRound1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        String str5 = "PAK";
        ArrayList arrayList3 = arrayList2;
        if (this.year == 2019) {
            str2 = "BHU";
            str = "MGL";
            week.getMatches().add(new Match(getNationalTeam("MGL", countries), getNationalTeam("BRU", countries), this));
            week.getMatches().add(new Match(getNationalTeam("MAC", countries), getNationalTeam("SRI", countries), this));
            week.getMatches().add(new Match(getNationalTeam("LAO", countries), getNationalTeam("BAN", countries), this));
            week.getMatches().add(new Match(getNationalTeam("MAS", countries), getNationalTeam(SSLSocketFactory.TLS, countries), this));
            week.getMatches().add(new Match(getNationalTeam("CAM", countries), getNationalTeam("PAK", countries), this));
            str3 = "GUM";
            str4 = "CAM";
            week.getMatches().add(new Match(getNationalTeam(str2, countries), getNationalTeam(str3, countries), this));
        } else {
            str = "MGL";
            str2 = "BHU";
            str3 = "GUM";
            str4 = "CAM";
            int i3 = 0;
            int i4 = 6;
            while (i3 < i4) {
                ArrayList arrayList4 = arrayList3;
                week.getMatches().add(new Match(((Country) arrayList4.get(i3)).getNationalTeam(), ((Country) arrayList4.get(i3 + 6)).getNationalTeam(), this));
                i3++;
                str5 = str5;
                str3 = str3;
                i4 = 6;
                arrayList3 = arrayList4;
            }
        }
        String str6 = str3;
        ArrayList arrayList5 = arrayList3;
        String str7 = str5;
        for (int i5 = 0; i5 < week.getMatches().size(); i5++) {
            week.getMatches().get(i5).setDayWeekAndYear(iArr[i5][0], (byte) iArr[i5][1], this.year);
            week.getMatches().get(i5).setVenue(week.getMatches().get(i5).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(i5).getAwayTeam()));
        }
        this.knockoutPhase0.add(week);
        for (int i6 = 0; i6 < 6; i6++) {
            iArr[i6] = new int[]{3, 24};
        }
        Week week2 = new Week("firstRound2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        if (this.year == 2019) {
            week2.getMatches().add(new Match(getNationalTeam("BRU", countries), getNationalTeam(str, countries), this));
            week2.getMatches().add(new Match(getNationalTeam("SRI", countries), getNationalTeam("MAC", countries), this));
            week2.getMatches().add(new Match(getNationalTeam("BAN", countries), getNationalTeam("LAO", countries), this));
            week2.getMatches().add(new Match(getNationalTeam(SSLSocketFactory.TLS, countries), getNationalTeam("MAS", countries), this));
            week2.getMatches().add(new Match(getNationalTeam(str7, countries), getNationalTeam(str4, countries), this));
            week2.getMatches().add(new Match(getNationalTeam(str6, countries), getNationalTeam(str2, countries), this));
        } else {
            for (int i7 = 0; i7 < 6; i7++) {
                week2.getMatches().add(new Match(((Country) arrayList5.get(i7 + 6)).getNationalTeam(), ((Country) arrayList5.get(i7)).getNationalTeam(), this));
            }
        }
        for (int i8 = 0; i8 < week2.getMatches().size(); i8++) {
            week2.getMatches().get(i8).setDayWeekAndYear(iArr[i8][0], (byte) iArr[i8][1], this.year);
            week2.getMatches().get(i8).setVenue(week2.getMatches().get(i8).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(i8).getAwayTeam()));
        }
        this.knockoutPhase0.add(week2);
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.pot1.add((Country) arrayList.get(0));
            arrayList.remove(arrayList.get(0));
        }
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

    public void playFirstRound2019() {
        this.knockoutPhase0.get(0).getMatches().get(0).setHomeResult((byte) 2);
        this.knockoutPhase0.get(0).getMatches().get(0).setAwayResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(1).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(1).setAwayResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(2).setHomeResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(2).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(3).setHomeResult((byte) 7);
        this.knockoutPhase0.get(0).getMatches().get(3).setAwayResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(4).setHomeResult((byte) 2);
        this.knockoutPhase0.get(0).getMatches().get(4).setAwayResult((byte) 0);
        this.knockoutPhase0.get(0).getMatches().get(5).setHomeResult((byte) 1);
        this.knockoutPhase0.get(0).getMatches().get(5).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(0).setHomeResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(0).setAwayResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(1).setHomeResult((byte) 3);
        this.knockoutPhase0.get(1).getMatches().get(1).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(2).setHomeResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(2).setAwayResult((byte) 0);
        this.knockoutPhase0.get(1).getMatches().get(3).setHomeResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(3).setAwayResult((byte) 5);
        this.knockoutPhase0.get(1).getMatches().get(4).setHomeResult((byte) 1);
        this.knockoutPhase0.get(1).getMatches().get(4).setAwayResult((byte) 2);
        this.knockoutPhase0.get(1).getMatches().get(5).setHomeResult((byte) 5);
        this.knockoutPhase0.get(1).getMatches().get(5).setAwayResult((byte) 0);
    }

    public Draw initFirstGroupPhase(UserData ud) {
        Draw draw = new Draw();
        List<Country> arrayList = new ArrayList<>();
        arrayList.addAll(this.pot1);
        for (int i = 0; i < this.knockoutPhase0.get(1).getMatches().size(); i++) {
            arrayList.add(this.knockoutPhase0.get(1).getMatches().get(i).getAdvancedTeam(this.knockoutPhase0.get(1).getRule()).getCountry());
            ud.getAsianChallengeCupQualifiedTeams().add(this.knockoutPhase0.get(1).getMatches().get(i).getLostTeam(this.knockoutPhase0.get(1).getRule()));
        }
        if (this.year == 2019) {
            arrayList = Zone.getZoneWithId(4, ud.getZones()).getCountries();
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2021.2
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
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 8, 5);
        if (this.year == 2019) {
            teamArr[0][0] = getNationalTeam("SYR", arrayList);
            teamArr[0][1] = getNationalTeam("CHN", arrayList);
            teamArr[0][2] = getNationalTeam("PHI", arrayList);
            teamArr[0][3] = getNationalTeam("MDV", arrayList);
            teamArr[0][4] = getNationalTeam("GUM", arrayList);
            teamArr[1][0] = getNationalTeam("AUS", arrayList);
            teamArr[1][1] = getNationalTeam("KUW", arrayList);
            teamArr[1][2] = getNationalTeam("JOR", arrayList);
            teamArr[1][3] = getNationalTeam("NEP", arrayList);
            teamArr[1][4] = getNationalTeam("TPE", arrayList);
            teamArr[2][0] = getNationalTeam("IRQ", arrayList);
            teamArr[2][1] = getNationalTeam("BHR", arrayList);
            teamArr[2][2] = getNationalTeam("IRN", arrayList);
            teamArr[2][3] = getNationalTeam("HKG", arrayList);
            teamArr[2][4] = getNationalTeam("CAM", arrayList);
            teamArr[3][0] = getNationalTeam("KSA", arrayList);
            teamArr[3][1] = getNationalTeam("UZB", arrayList);
            teamArr[3][2] = getNationalTeam("SIN", arrayList);
            teamArr[3][3] = getNationalTeam("YEM", arrayList);
            teamArr[3][4] = getNationalTeam("PLE", arrayList);
            teamArr[4][0] = getNationalTeam("QAT", arrayList);
            teamArr[4][1] = getNationalTeam("OMA", arrayList);
            teamArr[4][2] = getNationalTeam("AFG", arrayList);
            teamArr[4][3] = getNationalTeam("IND", arrayList);
            teamArr[4][4] = getNationalTeam("BAN", arrayList);
            teamArr[5][0] = getNationalTeam("JPN", arrayList);
            teamArr[5][1] = getNationalTeam("TJK", arrayList);
            teamArr[5][2] = getNationalTeam("KGZ", arrayList);
            teamArr[5][3] = getNationalTeam("MYA", arrayList);
            teamArr[5][4] = getNationalTeam("MGL", arrayList);
            teamArr[6][0] = getNationalTeam("VIE", arrayList);
            teamArr[6][1] = getNationalTeam("MAS", arrayList);
            teamArr[6][2] = getNationalTeam("THA", arrayList);
            teamArr[6][3] = getNationalTeam("UAE", arrayList);
            teamArr[6][4] = getNationalTeam("IDN", arrayList);
            teamArr[7][0] = getNationalTeam("KOR", arrayList);
            teamArr[7][1] = getNationalTeam("LIB", arrayList);
            teamArr[7][2] = getNationalTeam("TKM", arrayList);
            teamArr[7][3] = getNationalTeam("SRI", arrayList);
            teamArr[7][4] = getNationalTeam("PRK", arrayList);
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < 5; i2++) {
                arrayList2.add(new ArrayList());
                int size = arrayList.size();
                for (int i3 = 0; i3 < Math.min(8, size); i3++) {
                    arrayList2.get(i2).add(arrayList.get(0));
                    arrayList.remove(0);
                }
                Collections.shuffle(arrayList2.get(i2));
            }
            draw.setCompetitionId("WC_QUALIFICATION_ASIA");
            draw.setYear(this.year + 3);
            draw.setHost(this.worldCupHost);
            draw.setPots(arrayList2);
            for (int i4 = 0; i4 < 8; i4++) {
                for (int i5 = 0; i5 < 5; i5++) {
                    if (!arrayList2.get(i5).isEmpty()) {
                        teamArr[i4][i5] = arrayList2.get(i5).get(0).getNationalTeam();
                        arrayList2.get(i5).remove(0);
                    }
                }
            }
        }
        initFirstSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public Draw initSecondGroupPhase(UserData ud) {
        Team lostTeam;
        Draw draw = new Draw();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Country host = ud.getHost("ASIAN_CUP", getYear() + 4);
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            List<CompetitionRecord> order = it.next().getOrder(null);
            if (!order.get(0).getTeam().getCountry().getCode().equals(this.worldCupHost.getCode())) {
                arrayList.add(order.get(0).getTeam());
            }
            if (!order.get(0).getTeam().getCountry().getCode().equals(host.getCode())) {
                arrayList2.add(order.get(0).getTeam());
            }
            arrayList3.add(order.get(1));
            arrayList4.add(order.get(2));
            arrayList5.add(order.get(3));
            arrayList6.add(order.get(4));
        }
        Collections.sort(arrayList3, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2021.3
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
        Collections.sort(arrayList4, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2021.4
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
        Collections.sort(arrayList5, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2021.5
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
        Collections.sort(arrayList6, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2021.6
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
        for (int i = 0; i < 8; i++) {
            if (arrayList.size() < 12 && !((CompetitionRecord) arrayList3.get(0)).getTeam().getCountry().getCode().equals(this.worldCupHost.getCode())) {
                arrayList.add(((CompetitionRecord) arrayList3.get(0)).getTeam());
            }
            if (arrayList2.size() < 12 && !((CompetitionRecord) arrayList3.get(0)).getTeam().getCountry().getCode().equals(host.getCode())) {
                arrayList2.add(((CompetitionRecord) arrayList3.get(0)).getTeam());
            } else if (arrayList2.size() == 12) {
                this.asianCupQualifiersThirdRoundTeams.add(((CompetitionRecord) arrayList3.get(0)).getTeam());
            }
            arrayList3.remove(0);
        }
        for (int i2 = 0; i2 < 8; i2++) {
            if (this.asianCupQualifiersThirdRoundTeams.size() < 16 && !((CompetitionRecord) arrayList4.get(0)).getTeam().getCountry().getCode().equals(host.getCode())) {
                this.asianCupQualifiersThirdRoundTeams.add(((CompetitionRecord) arrayList4.get(0)).getTeam());
            }
            arrayList4.remove(0);
        }
        for (int i3 = 0; i3 < 8; i3++) {
            if (this.asianCupQualifiersThirdRoundTeams.size() < 16 && !((CompetitionRecord) arrayList5.get(0)).getTeam().getCountry().getCode().equals(host.getCode())) {
                this.asianCupQualifiersThirdRoundTeams.add(((CompetitionRecord) arrayList5.get(0)).getTeam());
            } else if (this.asianCupQualifiersThirdRoundTeams.size() == 16) {
                this.asianCupQualifiersPlayoffRoundTeams.add(((CompetitionRecord) arrayList5.get(0)).getTeam());
            }
            arrayList5.remove(0);
        }
        for (int i4 = 0; i4 < 8; i4++) {
            if (this.asianCupQualifiersPlayoffRoundTeams.size() < 12 && !((CompetitionRecord) arrayList6.get(0)).getTeam().getCountry().getCode().equals(host.getCode())) {
                this.asianCupQualifiersPlayoffRoundTeams.add(((CompetitionRecord) arrayList6.get(0)).getTeam());
            }
            arrayList6.remove(0);
        }
        Random random = new Random();
        while (this.asianCupQualifiersPlayoffRoundTeams.size() < 12) {
            while (true) {
                lostTeam = (lostTeam == null || this.asianCupQualifiersPlayoffRoundTeams.contains(lostTeam) || this.asianCupQualifiersThirdRoundTeams.contains(lostTeam) || arrayList.contains(lostTeam) || arrayList2.contains(lostTeam)) ? this.knockoutPhase0.get(1).getMatches().get(random.nextInt(this.knockoutPhase0.get(1).getMatches().size())).getLostTeam(this.knockoutPhase0.get(1).getRule()) : null;
            }
            this.asianCupQualifiersPlayoffRoundTeams.add(lostTeam);
        }
        ud.getAsianCupQualifiedTeams().addAll(arrayList2);
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2021.7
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
        ArrayList arrayList7 = new ArrayList();
        for (int i5 = 0; i5 < 6; i5++) {
            arrayList7.add(new ArrayList());
            int size = arrayList.size();
            for (int i6 = 0; i6 < Math.min(2, size); i6++) {
                arrayList7.get(i5).add(((Team) arrayList.get(0)).getCountry());
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList7.get(i5));
        }
        draw.setCompetitionId("WC_QUALIFICATION_ASIA");
        draw.setYear(this.year + 3);
        draw.setHost(this.worldCupHost);
        draw.setPots(arrayList7);
        Team[][] teamArr = (Team[][]) Array.newInstance((Class<?>) Team.class, 2, 6);
        for (int i7 = 0; i7 < 2; i7++) {
            for (int i8 = 0; i8 < 6; i8++) {
                if (!arrayList7.get(i8).isEmpty()) {
                    teamArr[i7][i8] = arrayList7.get(i8).get(0).getNationalTeam();
                    arrayList7.get(i8).remove(0);
                }
            }
        }
        initSecondSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initFirstSchedule(Team[][] teams) {
        For5Teams2Rounds for5Teams2Rounds = new For5Teams2Rounds();
        int[] iArr = {1, 1, 2, 2, -1, -1, -1, -1};
        this.groupPhase1.add(new Group("A", Arrays.asList(teams[0]), getWeeksForFirstGroupPhase("A", for5Teams2Rounds, teams[0]), iArr));
        this.groupPhase1.add(new Group("B", Arrays.asList(teams[1]), getWeeksForFirstGroupPhase("B", for5Teams2Rounds, teams[1]), iArr));
        this.groupPhase1.add(new Group("C", Arrays.asList(teams[2]), getWeeksForFirstGroupPhase("C", for5Teams2Rounds, teams[2]), iArr));
        this.groupPhase1.add(new Group("D", Arrays.asList(teams[3]), getWeeksForFirstGroupPhase("D", for5Teams2Rounds, teams[3]), iArr));
        this.groupPhase1.add(new Group("E", Arrays.asList(teams[4]), getWeeksForFirstGroupPhase("E", for5Teams2Rounds, teams[4]), iArr));
        this.groupPhase1.add(new Group("F", Arrays.asList(teams[5]), getWeeksForFirstGroupPhase("F", for5Teams2Rounds, teams[5]), iArr));
        this.groupPhase1.add(new Group(RequestConfiguration.MAX_AD_CONTENT_RATING_G, Arrays.asList(teams[6]), getWeeksForFirstGroupPhase(RequestConfiguration.MAX_AD_CONTENT_RATING_G, for5Teams2Rounds, teams[6]), iArr));
        this.groupPhase1.add(new Group("H", Arrays.asList(teams[7]), getWeeksForFirstGroupPhase("H", for5Teams2Rounds, teams[7]), iArr));
    }

    public void initSecondSchedule(Team[][] teams) {
        For6Teams2Rounds for6Teams2Rounds = new For6Teams2Rounds();
        int[] iArr = {1, 2, 3, 3, -1, -1, -1, -1};
        this.groupPhase2.add(new Group("A (2)", Arrays.asList(teams[0]), getWeeksForSecondGroupPhase("A", for6Teams2Rounds, teams[0]), iArr));
        this.groupPhase2.add(new Group("B (2)", Arrays.asList(teams[1]), getWeeksForSecondGroupPhase("B", for6Teams2Rounds, teams[1]), iArr));
    }

    void addWeeksForGroupA2019(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("SYR", teams);
        Team nationalTeam2 = getNationalTeam("CHN", teams);
        Team nationalTeam3 = getNationalTeam("PHI", teams);
        Team nationalTeam4 = getNationalTeam("MDV", teams);
        Team nationalTeam5 = getNationalTeam("GUM", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam5, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 0);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        week.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 5);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam5, nationalTeam3, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 4);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 5);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam2, nationalTeam5, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 7);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        week3.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 2);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 0);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 0);
        week4.getMatches().add(new Match(nationalTeam, nationalTeam5, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 4);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 1);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 2);
        week5.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 2);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam4, nationalTeam5, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 3);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 1);
        week6.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 1);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week6);
        Week week7 = new Week("group_phase_6");
        week7.setRule(Rule.GROUP_MATCH);
        week7.getMatches().add(new Match(nationalTeam5, nationalTeam2, this));
        week7.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        weeks.add(week7);
        Week week8 = new Week("group_phase_7");
        week8.setRule(Rule.GROUP_MATCH);
        week8.getMatches().add(new Match(nationalTeam3, nationalTeam5, this));
        week8.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        weeks.add(week8);
        Week week9 = new Week("group_phase_8");
        week9.setRule(Rule.GROUP_MATCH);
        week9.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week9.getMatches().add(new Match(nationalTeam5, nationalTeam, this));
        weeks.add(week9);
        Week week10 = new Week("group_phase_9");
        week10.setRule(Rule.GROUP_MATCH);
        week10.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week10.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        weeks.add(week10);
    }

    void addWeeksForGroupB2019(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("AUS", teams);
        Team nationalTeam2 = getNationalTeam("KUW", teams);
        Team nationalTeam3 = getNationalTeam("JOR", teams);
        Team nationalTeam4 = getNationalTeam("NEP", teams);
        Team nationalTeam5 = getNationalTeam("TPE", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam5, nationalTeam3, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 2);
        week.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 7);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam5, nationalTeam4, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 2);
        week2.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 3);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 5);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        week3.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 0);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam5, nationalTeam, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 1);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 7);
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 3);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam5, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 9);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 0);
        week5.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 0);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 0);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 1);
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam5, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 5);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week6);
        Week week7 = new Week("group_phase_6");
        week7.setRule(Rule.GROUP_MATCH);
        week7.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week7.getMatches().add(new Match(nationalTeam4, nationalTeam5, this));
        weeks.add(week7);
        Week week8 = new Week("group_phase_7");
        week8.setRule(Rule.GROUP_MATCH);
        week8.getMatches().add(new Match(nationalTeam, nationalTeam5, this));
        week8.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        weeks.add(week8);
        Week week9 = new Week("group_phase_8");
        week9.setRule(Rule.GROUP_MATCH);
        week9.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week9.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        weeks.add(week9);
        Week week10 = new Week("group_phase_9");
        week10.setRule(Rule.GROUP_MATCH);
        week10.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week10.getMatches().add(new Match(nationalTeam5, nationalTeam2, this));
        weeks.add(week10);
    }

    void addWeeksForGroupC2019(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("IRQ", teams);
        Team nationalTeam2 = getNationalTeam("BHR", teams);
        Team nationalTeam3 = getNationalTeam("IRN", teams);
        Team nationalTeam4 = getNationalTeam("HKG", teams);
        Team nationalTeam5 = getNationalTeam("CAM", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam5, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        week.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam5, nationalTeam2, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 1);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 2);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam3, nationalTeam5, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 14);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        week3.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 2);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam5, nationalTeam, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 0);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 4);
        week4.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 1);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 0);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 0);
        week5.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 2);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam4, nationalTeam5, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 2);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 0);
        week6.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 0);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week6);
        Week week7 = new Week("group_phase_6");
        week7.setRule(Rule.GROUP_MATCH);
        week7.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week7.getMatches().add(new Match(nationalTeam2, nationalTeam5, this));
        weeks.add(week7);
        Week week8 = new Week("group_phase_7");
        week8.setRule(Rule.GROUP_MATCH);
        week8.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week8.getMatches().add(new Match(nationalTeam, nationalTeam5, this));
        weeks.add(week8);
        Week week9 = new Week("group_phase_8");
        week9.setRule(Rule.GROUP_MATCH);
        week9.getMatches().add(new Match(nationalTeam5, nationalTeam3, this));
        week9.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        weeks.add(week9);
        Week week10 = new Week("group_phase_9");
        week10.setRule(Rule.GROUP_MATCH);
        week10.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week10.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        weeks.add(week10);
    }

    void addWeeksForGroupD2019(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("KSA", teams);
        Team nationalTeam2 = getNationalTeam("UZB", teams);
        Team nationalTeam3 = getNationalTeam("SIN", teams);
        Team nationalTeam4 = getNationalTeam("YEM", teams);
        Team nationalTeam5 = getNationalTeam("PLE", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 2);
        week.getMatches().add(new Match(nationalTeam5, nationalTeam2, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam3, nationalTeam5, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 2);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 1);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 2);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 2);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 5);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        week3.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 3);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 1);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 3);
        week4.getMatches().add(new Match(nationalTeam5, nationalTeam, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 0);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 2);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 3);
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam5, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 1);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam2, nationalTeam5, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 2);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 0);
        week6.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 1);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 2);
        weeks.add(week6);
        Week week7 = new Week("group_phase_6");
        week7.setRule(Rule.GROUP_MATCH);
        week7.getMatches().add(new Match(nationalTeam, nationalTeam5, this));
        week7.getMatches().get(week7.getMatches().size() - 1).setHomeResult((byte) 5);
        week7.getMatches().get(week7.getMatches().size() - 1).setAwayResult((byte) 0);
        week7.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        weeks.add(week7);
        Week week8 = new Week("group_phase_7");
        week8.setRule(Rule.GROUP_MATCH);
        week8.getMatches().add(new Match(nationalTeam5, nationalTeam3, this));
        week8.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        weeks.add(week8);
        Week week9 = new Week("group_phase_8");
        week9.setRule(Rule.GROUP_MATCH);
        week9.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week9.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        weeks.add(week9);
        Week week10 = new Week("group_phase_9");
        week10.setRule(Rule.GROUP_MATCH);
        week10.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week10.getMatches().add(new Match(nationalTeam5, nationalTeam4, this));
        weeks.add(week10);
    }

    void addWeeksForGroupE2019(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("QAT", teams);
        Team nationalTeam2 = getNationalTeam("OMA", teams);
        Team nationalTeam3 = getNationalTeam("AFG", teams);
        Team nationalTeam4 = getNationalTeam("IND", teams);
        Team nationalTeam5 = getNationalTeam("BAN", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 2);
        week.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 6);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam3, nationalTeam5, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
        week2.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam5, nationalTeam, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 0);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 2);
        week3.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 3);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam4, nationalTeam5, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 1);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 1);
        week4.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 2);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 1);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 1);
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam5, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 4);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 0);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 1);
        week6.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 1);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week6);
        Week week7 = new Week("group_phase_6");
        week7.setRule(Rule.GROUP_MATCH);
        week7.getMatches().add(new Match(nationalTeam, nationalTeam5, this));
        week7.getMatches().get(week7.getMatches().size() - 1).setHomeResult((byte) 5);
        week7.getMatches().get(week7.getMatches().size() - 1).setAwayResult((byte) 0);
        week7.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        weeks.add(week7);
        Week week8 = new Week("group_phase_7");
        week8.setRule(Rule.GROUP_MATCH);
        week8.getMatches().add(new Match(nationalTeam5, nationalTeam3, this));
        week8.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        weeks.add(week8);
        Week week9 = new Week("group_phase_8");
        week9.setRule(Rule.GROUP_MATCH);
        week9.getMatches().add(new Match(nationalTeam5, nationalTeam4, this));
        week9.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        weeks.add(week9);
        Week week10 = new Week("group_phase_9");
        week10.setRule(Rule.GROUP_MATCH);
        week10.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week10.getMatches().add(new Match(nationalTeam5, nationalTeam2, this));
        weeks.add(week10);
    }

    void addWeeksForGroupF2019(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("JPN", teams);
        Team nationalTeam2 = getNationalTeam("TJK", teams);
        Team nationalTeam3 = getNationalTeam("KGZ", teams);
        Team nationalTeam4 = getNationalTeam("MYA", teams);
        Team nationalTeam5 = getNationalTeam("MGL", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam5, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        week.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam5, nationalTeam2, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 1);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 2);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam, nationalTeam5, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 6);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        week3.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 7);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam5, nationalTeam3, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 1);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 2);
        week4.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 0);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 3);
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 4);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 3);
        week5.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 0);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 2);
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam4, nationalTeam5, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 1);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 0);
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 1);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week6);
        Week week7 = new Week("group_phase_6");
        week7.setRule(Rule.GROUP_MATCH);
        week7.getMatches().add(new Match(nationalTeam2, nationalTeam5, this));
        week7.getMatches().get(week7.getMatches().size() - 1).setHomeResult((byte) 3);
        week7.getMatches().get(week7.getMatches().size() - 1).setAwayResult((byte) 0);
        week7.getMatches().add(new Match(nationalTeam5, nationalTeam, this));
        week7.getMatches().get(week7.getMatches().size() - 1).setHomeResult((byte) 0);
        week7.getMatches().get(week7.getMatches().size() - 1).setAwayResult((byte) 14);
        weeks.add(week7);
        Week week8 = new Week("group_phase_7");
        week8.setRule(Rule.GROUP_MATCH);
        week8.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week8.getMatches().get(week8.getMatches().size() - 1).setHomeResult((byte) 10);
        week8.getMatches().get(week8.getMatches().size() - 1).setAwayResult((byte) 0);
        week8.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        weeks.add(week8);
        Week week9 = new Week("group_phase_8");
        week9.setRule(Rule.GROUP_MATCH);
        week9.getMatches().add(new Match(nationalTeam3, nationalTeam5, this));
        week9.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        weeks.add(week9);
        Week week10 = new Week("group_phase_9");
        week10.setRule(Rule.GROUP_MATCH);
        week10.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week10.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        weeks.add(week10);
    }

    void addWeeksForGroupG2019(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("VIE", teams);
        Team nationalTeam2 = getNationalTeam("MAS", teams);
        Team nationalTeam3 = getNationalTeam("THA", teams);
        Team nationalTeam4 = getNationalTeam("UAE", teams);
        Team nationalTeam5 = getNationalTeam("IDN", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 0);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        week.getMatches().add(new Match(nationalTeam5, nationalTeam2, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 3);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam5, nationalTeam3, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 3);
        week2.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 2);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 1);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        week3.getMatches().add(new Match(nationalTeam4, nationalTeam5, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 5);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam5, nationalTeam, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 1);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 3);
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 2);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 2);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 1);
        week5.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 1);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam2, nationalTeam5, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 2);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 0);
        week6.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 0);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week6);
        Week week7 = new Week("group_phase_6");
        week7.setRule(Rule.GROUP_MATCH);
        week7.getMatches().add(new Match(nationalTeam3, nationalTeam5, this));
        week7.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        weeks.add(week7);
        Week week8 = new Week("group_phase_7");
        week8.setRule(Rule.GROUP_MATCH);
        week8.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week8.getMatches().add(new Match(nationalTeam, nationalTeam5, this));
        weeks.add(week8);
        Week week9 = new Week("group_phase_8");
        week9.setRule(Rule.GROUP_MATCH);
        week9.getMatches().add(new Match(nationalTeam5, nationalTeam4, this));
        week9.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        weeks.add(week9);
        Week week10 = new Week("group_phase_9");
        week10.setRule(Rule.GROUP_MATCH);
        week10.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week10.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        weeks.add(week10);
    }

    void addWeeksForGroupH2019(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("KOR", teams);
        Team nationalTeam2 = getNationalTeam("LIB", teams);
        Team nationalTeam3 = getNationalTeam("TKM", teams);
        Team nationalTeam4 = getNationalTeam("SRI", teams);
        Team nationalTeam5 = getNationalTeam("PRK", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam5, nationalTeam2, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        week.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 0);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 2);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 2);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam5, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 8);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 0);
        week3.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week3.getMatches().get(week3.getMatches().size() - 1).setHomeResult((byte) 2);
        week3.getMatches().get(week3.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam5, nationalTeam, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 0);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 0);
        week4.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week4.getMatches().get(week4.getMatches().size() - 1).setHomeResult((byte) 0);
        week4.getMatches().get(week4.getMatches().size() - 1).setAwayResult((byte) 3);
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam3, nationalTeam5, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 3);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 1);
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week5.getMatches().get(week5.getMatches().size() - 1).setHomeResult((byte) 0);
        week5.getMatches().get(week5.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 2);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 0);
        week6.getMatches().add(new Match(nationalTeam2, nationalTeam5, this));
        week6.getMatches().get(week6.getMatches().size() - 1).setHomeResult((byte) 0);
        week6.getMatches().get(week6.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week6);
        Week week7 = new Week("group_phase_6");
        week7.setRule(Rule.GROUP_MATCH);
        week7.getMatches().add(new Match(nationalTeam5, nationalTeam4, this));
        week7.getMatches().add(new Match(nationalTeam, nationalTeam5, this));
        weeks.add(week7);
        Week week8 = new Week("group_phase_7");
        week8.setRule(Rule.GROUP_MATCH);
        week8.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week8.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        weeks.add(week8);
        Week week9 = new Week("group_phase_8");
        week9.setRule(Rule.GROUP_MATCH);
        week9.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week9.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        weeks.add(week9);
        Week week10 = new Week("group_phase_9");
        week10.setRule(Rule.GROUP_MATCH);
        week10.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week10.getMatches().add(new Match(nationalTeam5, nationalTeam3, this));
        weeks.add(week10);
    }

    List<Week> getWeeksForFirstGroupPhase(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        String str = "H";
        String str2 = "F";
        if (this.year == 2019) {
            if (group.equals("A")) {
                addWeeksForGroupA2019(arrayList, teams);
            } else if (group.equals("B")) {
                addWeeksForGroupB2019(arrayList, teams);
            } else if (group.equals("C")) {
                addWeeksForGroupC2019(arrayList, teams);
            } else if (group.equals("D")) {
                addWeeksForGroupD2019(arrayList, teams);
            } else if (group.equals("E")) {
                addWeeksForGroupE2019(arrayList, teams);
            } else if (group.equals("F")) {
                addWeeksForGroupF2019(arrayList, teams);
            } else if (group.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                addWeeksForGroupG2019(arrayList, teams);
            } else if (group.equals("H")) {
                addWeeksForGroupH2019(arrayList, teams);
            }
        } else {
            for (int i = 0; i < schedule.getSchedule().length; i++) {
                Week week = new Week("group_phase_" + i);
                week.setRule(Rule.GROUP_MATCH);
                int i2 = 0;
                while (i2 < schedule.getSchedule()[i].length) {
                    week.getMatches().add(new Match(teams[schedule.getSchedule()[i][i2][0]], teams[schedule.getSchedule()[i][i2][1]], this));
                    i2++;
                    str = str;
                    str2 = str2;
                }
                arrayList.add(week);
            }
        }
        String str3 = str;
        String str4 = str2;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 20, 2);
        iArr[0] = new int[]{5, 36};
        iArr[1] = new int[]{5, 36};
        iArr[2] = new int[]{3, 37};
        iArr[3] = new int[]{3, 37};
        iArr[4] = new int[]{5, 41};
        iArr[5] = new int[]{5, 41};
        iArr[6] = new int[]{3, 42};
        iArr[7] = new int[]{3, 42};
        iArr[8] = new int[]{5, 46};
        iArr[9] = new int[]{5, 46};
        iArr[10] = new int[]{3, 47};
        iArr[11] = new int[]{3, 47};
        if (group.equals("A")) {
            iArr[12] = new int[]{1, 21};
            iArr[13] = new int[]{2, 23};
            iArr[14] = new int[]{5, 22};
            iArr[15] = new int[]{5, 22};
            iArr[16] = new int[]{4, 23};
            iArr[17] = new int[]{6, 23};
            iArr[18] = new int[]{3, 24};
            iArr[19] = new int[]{3, 24};
        } else if (group.equals("B") || group.equals("C") || group.equals("E") || group.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
            iArr[12] = new int[]{5, 22};
            iArr[13] = new int[]{5, 22};
            iArr[14] = new int[]{2, 23};
            iArr[15] = new int[]{2, 23};
            iArr[16] = new int[]{6, 23};
            iArr[17] = new int[]{6, 23};
            iArr[18] = new int[]{3, 24};
            iArr[19] = new int[]{3, 24};
        } else if (group.equals("D")) {
            iArr[12] = new int[]{5, 22};
            iArr[13] = new int[]{7, 22};
            iArr[14] = new int[]{2, 23};
            iArr[15] = new int[]{2, 23};
            iArr[16] = new int[]{6, 23};
            iArr[17] = new int[]{6, 23};
            iArr[18] = new int[]{3, 24};
            iArr[19] = new int[]{3, 24};
        } else if (group.equals(str4)) {
            iArr[12] = new int[]{5, 12};
            iArr[13] = new int[]{3, 13};
            iArr[14] = new int[]{6, 21};
            iArr[15] = new int[]{6, 23};
            iArr[16] = new int[]{2, 23};
            iArr[17] = new int[]{2, 23};
            iArr[18] = new int[]{3, 24};
            iArr[19] = new int[]{3, 24};
        } else if (group.equals(str3)) {
            iArr[12] = new int[]{5, 22};
            iArr[13] = new int[]{2, 23};
            iArr[14] = new int[]{7, 22};
            iArr[15] = new int[]{7, 22};
            iArr[16] = new int[]{4, 23};
            iArr[17] = new int[]{4, 23};
            iArr[18] = new int[]{1, 23};
            iArr[19] = new int[]{3, 24};
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < arrayList.get(i3).getMatches().size(); i4++) {
                Match match = arrayList.get(i3).getMatches().get(i4);
                int i5 = (i3 * 2) + i4;
                int i6 = iArr[i5][0];
                byte b = (byte) iArr[i5][1];
                int i7 = this.year;
                if (i3 >= 6) {
                    i7 += 2;
                }
                match.setDayWeekAndYear(i6, b, i7);
                arrayList.get(i3).getMatches().get(i4).setVenue(arrayList.get(i3).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(arrayList.get(i3).getMatches().get(i4).getAwayTeam()));
            }
        }
        return arrayList;
    }

    List<Week> getWeeksForSecondGroupPhase(String group, Schedule schedule, Team[] teams) {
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
        iArr[0] = new int[]{5, 35};
        iArr[1] = new int[]{5, 35};
        iArr[2] = new int[]{5, 35};
        iArr[3] = new int[]{3, 36};
        iArr[4] = new int[]{3, 36};
        iArr[5] = new int[]{3, 36};
        iArr[6] = new int[]{5, 40};
        iArr[7] = new int[]{5, 40};
        iArr[8] = new int[]{5, 40};
        iArr[9] = new int[]{3, 41};
        iArr[10] = new int[]{3, 41};
        iArr[11] = new int[]{3, 41};
        iArr[12] = new int[]{5, 45};
        iArr[13] = new int[]{5, 45};
        iArr[14] = new int[]{5, 45};
        iArr[15] = new int[]{3, 46};
        iArr[16] = new int[]{3, 46};
        iArr[17] = new int[]{3, 46};
        iArr[18] = new int[]{5, 56};
        iArr[19] = new int[]{5, 56};
        iArr[20] = new int[]{5, 56};
        iArr[21] = new int[]{3, 57};
        iArr[22] = new int[]{3, 57};
        iArr[23] = new int[]{3, 57};
        iArr[24] = new int[]{5, 64};
        iArr[25] = new int[]{5, 64};
        iArr[26] = new int[]{5, 64};
        iArr[27] = new int[]{3, 65};
        iArr[28] = new int[]{3, 65};
        iArr[29] = new int[]{3, 65};
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (int i4 = 0; i4 < ((Week) arrayList.get(i3)).getMatches().size(); i4++) {
                int i5 = (i3 * 3) + i4;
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
        Iterator<Group> it2 = this.groupPhase2.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().getTodayMatches(time));
        }
        Iterator<Week> it3 = this.knockoutPhase0.iterator();
        while (it3.hasNext()) {
            arrayList.addAll(it3.next().getTodayMatches(time));
        }
        Iterator<Week> it4 = this.knockoutPhase2.iterator();
        while (it4.hasNext()) {
            arrayList.addAll(it4.next().getTodayMatches(time));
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
        Iterator<Week> it3 = this.knockoutPhase0.iterator();
        while (it3.hasNext()) {
            arrayList.addAll(it3.next().getMatches(dates, team));
        }
        Iterator<Week> it4 = this.knockoutPhase2.iterator();
        while (it4.hasNext()) {
            arrayList.addAll(it4.next().getMatches(dates, team));
        }
        return arrayList;
    }

    public void initPlayOffs() {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getOrder(null).get(2).getTeam());
        }
        Week week = new Week("playOff1");
        week.setRule(Rule.FIRST_LEG_EXTRA_TIME_PENALTIES);
        week.getMatches().add(new Match((Team) arrayList.get(0), (Team) arrayList.get(1), this));
        week.getMatches().get(0).setDayWeekAndYear(6, 19, this.year + 3);
        week.getMatches().get(0).setVenue(week.getMatches().get(0).getHomeTeam().getCountry().getStadiumForQualifierMatch(week.getMatches().get(0).getAwayTeam()));
        this.knockoutPhase2.add(week);
        Week week2 = new Week("playOff2");
        week2.setRule(Rule.SECOND_LEG_EXTRA_TIME_PENALTIES);
        week2.getMatches().add(new Match((Team) arrayList.get(1), (Team) arrayList.get(0), this));
        week2.getMatches().get(0).setDayWeekAndYear(3, 20, this.year + 3);
        week2.getMatches().get(0).setVenue(week2.getMatches().get(0).getHomeTeam().getCountry().getStadiumForQualifierMatch(week2.getMatches().get(0).getAwayTeam()));
        this.knockoutPhase2.add(week2);
    }

    public Team getTeamForPlayoff() {
        return this.knockoutPhase2.get(1).getMatches().get(0).getAdvancedTeam(this.knockoutPhase2.get(1).getRule());
    }

    public void qualifyTeams(UserData ud) {
        ArrayList arrayList = new ArrayList();
        for (Group group : this.groupPhase2) {
            arrayList.add(group.getOrder(null).get(0).getTeam());
            arrayList.add(group.getOrder(null).get(1).getTeam());
        }
        ud.setAsiaWCQualifiedTeams(arrayList);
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
    public List<Group> getGroupPhase2() {
        return this.groupPhase2;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Week> getKnockoutPhase2() {
        return this.knockoutPhase2;
    }

    public List<Team> getAsianCupQualifiersThirdRoundTeams() {
        return this.asianCupQualifiersThirdRoundTeams;
    }

    public void setAsianCupQualifiersThirdRoundTeams(List<Team> asianCupQualifiersThirdRoundTeams) {
        this.asianCupQualifiersThirdRoundTeams = asianCupQualifiersThirdRoundTeams;
    }

    public List<Team> getAsianCupQualifiersPlayoffRoundTeams() {
        return this.asianCupQualifiersPlayoffRoundTeams;
    }

    public void setAsianCupQualifiersPlayoffRoundTeams(List<Team> asianCupQualifiersPlayoffRoundTeams) {
        this.asianCupQualifiersPlayoffRoundTeams = asianCupQualifiersPlayoffRoundTeams;
    }
}
