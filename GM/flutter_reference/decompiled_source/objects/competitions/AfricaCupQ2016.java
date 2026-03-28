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
import pl.mkrstudio.truefootballnm.objects.schedules.For3Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.For4Teams2Rounds;
import pl.mkrstudio.truefootballnm.objects.schedules.Schedule;

/* loaded from: classes2.dex */
public class AfricaCupQ2016 extends Competition {
    Country africaCupHost;
    List<Group> groupPhase1 = new ArrayList();
    List<Country> pot1 = new ArrayList();
    List<Country> pot2 = new ArrayList();
    List<Team> qualifiedTeams = new ArrayList();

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

    public AfricaCupQ2016(int year) {
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION;
        this.id = "AC_QUALIFICATION";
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

    public Draw draw(List<Country> countries, Country host) {
        this.africaCupHost = host;
        new ArrayList();
        Draw draw = new Draw();
        draw.setCompetitionId("AC_QUALIFICATION");
        draw.setYear(this.year + 2);
        draw.setHost(this.africaCupHost);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(countries);
        arrayList.remove(host);
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AfricaCupQ2016.1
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
        for (int i = 0; i < 4; i++) {
            arrayList2.add(new ArrayList());
            int size = arrayList.size();
            for (int i2 = 0; i2 < Math.min(14, size); i2++) {
                arrayList2.get(i).add((Country) arrayList.get(0));
                arrayList.remove(0);
            }
            Collections.shuffle(arrayList2.get(i));
        }
        draw.setPots(arrayList2);
        Team[][] teamArr = new Team[14][];
        if (this.year == 2015) {
            teamArr[0][0] = getNationalTeam("TUN", countries);
            teamArr[0][1] = getNationalTeam("TOG", countries);
            teamArr[0][2] = getNationalTeam("LBR", countries);
            teamArr[0][3] = getNationalTeam("DJI", countries);
            teamArr[1][0] = getNationalTeam("COD", countries);
            teamArr[1][1] = getNationalTeam("CTA", countries);
            teamArr[1][2] = getNationalTeam("ANG", countries);
            teamArr[1][3] = getNationalTeam("MAD", countries);
            teamArr[2][0] = getNationalTeam("MLI", countries);
            teamArr[2][1] = getNationalTeam("BEN", countries);
            teamArr[2][2] = getNationalTeam("EQG", countries);
            teamArr[2][3] = getNationalTeam("SSD", countries);
            teamArr[3][0] = getNationalTeam("BFA", countries);
            teamArr[3][1] = getNationalTeam("UGA", countries);
            teamArr[3][2] = getNationalTeam("BOT", countries);
            teamArr[3][3] = getNationalTeam("COM", countries);
            teamArr[4][0] = getNationalTeam("GNB", countries);
            teamArr[4][1] = getNationalTeam("CGO", countries);
            teamArr[4][2] = getNationalTeam("ZAM", countries);
            teamArr[4][3] = getNationalTeam("KEN", countries);
            teamArr[5][0] = getNationalTeam("MAR", countries);
            teamArr[5][1] = getNationalTeam("CPV", countries);
            teamArr[5][2] = getNationalTeam("LBY", countries);
            teamArr[5][3] = getNationalTeam("STP", countries);
            teamArr[6][0] = getNationalTeam("EGY", countries);
            teamArr[6][1] = getNationalTeam("NGA", countries);
            teamArr[6][2] = getNationalTeam("TAN", countries);
            teamArr[6][3] = getNationalTeam("CHA", countries);
            teamArr[7][0] = getNationalTeam("GHA", countries);
            teamArr[7][1] = getNationalTeam("MOZ", countries);
            teamArr[7][2] = getNationalTeam("RWA", countries);
            teamArr[7][3] = getNationalTeam("MRI", countries);
            teamArr[8][0] = getNationalTeam("CIV", countries);
            teamArr[8][1] = getNationalTeam("SLE", countries);
            teamArr[8][2] = getNationalTeam("SDN", countries);
            teamArr[9][0] = getNationalTeam("ALG", countries);
            teamArr[9][1] = getNationalTeam("ETH", countries);
            teamArr[9][2] = getNationalTeam("SEY", countries);
            teamArr[9][3] = getNationalTeam("LES", countries);
            teamArr[10][0] = getNationalTeam("SEN", countries);
            teamArr[10][1] = getNationalTeam("BDI", countries);
            teamArr[10][2] = getNationalTeam("NAM", countries);
            teamArr[10][3] = getNationalTeam("NIG", countries);
            teamArr[11][0] = getNationalTeam("ZIM", countries);
            teamArr[11][1] = getNationalTeam("SWZ", countries);
            teamArr[11][2] = getNationalTeam("GUI", countries);
            teamArr[11][3] = getNationalTeam("MWI", countries);
            teamArr = new Team[][]{new Team[4], new Team[4], new Team[4], new Team[4], new Team[4], new Team[4], new Team[4], new Team[4], new Team[3], new Team[4], new Team[4], new Team[4], new Team[4]};
            teamArr[12][0] = getNationalTeam("CMR", countries);
            teamArr[12][1] = getNationalTeam("MTN", countries);
            teamArr[12][2] = getNationalTeam("RSA", countries);
            teamArr[12][3] = getNationalTeam("GAM", countries);
        } else {
            for (int i3 = 0; i3 < 14; i3++) {
                if (i3 < 11) {
                    teamArr[i3] = new Team[4];
                } else {
                    teamArr[i3] = new Team[3];
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!arrayList2.get(i4).isEmpty()) {
                        teamArr[i3][i4] = arrayList2.get(i4).get(0).getNationalTeam();
                        arrayList2.get(i4).remove(0);
                    }
                }
            }
        }
        initSchedule(teamArr);
        draw.setGroups(teamArr);
        return draw;
    }

    public void initSchedule(Team[][] teams) {
        For4Teams2Rounds for4Teams2Rounds = new For4Teams2Rounds();
        For3Teams2Rounds for3Teams2Rounds = new For3Teams2Rounds();
        int[] iArr = {1, 1, 2, 2, -1, -1, -1, -1};
        if (this.year == 2015) {
            this.groupPhase1.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroupPhase("A", for4Teams2Rounds, teams[0]), iArr));
            this.groupPhase1.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroupPhase("B", for4Teams2Rounds, teams[1]), iArr));
            this.groupPhase1.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroupPhase("C", for4Teams2Rounds, teams[2]), iArr));
            this.groupPhase1.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroupPhase("D", for4Teams2Rounds, teams[3]), iArr));
            this.groupPhase1.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroupPhase("E", for4Teams2Rounds, teams[4]), iArr));
            this.groupPhase1.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroupPhase("F", for4Teams2Rounds, teams[5]), iArr));
            this.groupPhase1.add(new Group(RequestConfiguration.MAX_AD_CONTENT_RATING_G, Arrays.asList(teams[6]), getWeeksForGroupPhase(RequestConfiguration.MAX_AD_CONTENT_RATING_G, for4Teams2Rounds, teams[6]), iArr));
            this.groupPhase1.add(new Group("H", Arrays.asList(teams[7]), getWeeksForGroupPhase("H", for4Teams2Rounds, teams[7]), iArr));
            this.groupPhase1.add(new Group("I", Arrays.asList(teams[8]), getWeeksForGroupPhase("I", for3Teams2Rounds, teams[8]), iArr));
            this.groupPhase1.add(new Group("J", Arrays.asList(teams[9]), getWeeksForGroupPhase("J", for4Teams2Rounds, teams[9]), iArr));
            this.groupPhase1.add(new Group("K", Arrays.asList(teams[10]), getWeeksForGroupPhase("K", for4Teams2Rounds, teams[10]), iArr));
            this.groupPhase1.add(new Group("L", Arrays.asList(teams[11]), getWeeksForGroupPhase("L", for4Teams2Rounds, teams[11]), iArr));
            this.groupPhase1.add(new Group("M", Arrays.asList(teams[12]), getWeeksForGroupPhase("M", for4Teams2Rounds, teams[12]), iArr));
            return;
        }
        this.groupPhase1.add(new Group("A", Arrays.asList(teams[0]), getWeeksForGroupPhase("A", for4Teams2Rounds, teams[0]), iArr));
        this.groupPhase1.add(new Group("B", Arrays.asList(teams[1]), getWeeksForGroupPhase("B", for4Teams2Rounds, teams[1]), iArr));
        this.groupPhase1.add(new Group("C", Arrays.asList(teams[2]), getWeeksForGroupPhase("C", for4Teams2Rounds, teams[2]), iArr));
        this.groupPhase1.add(new Group("D", Arrays.asList(teams[3]), getWeeksForGroupPhase("D", for4Teams2Rounds, teams[3]), iArr));
        this.groupPhase1.add(new Group("E", Arrays.asList(teams[4]), getWeeksForGroupPhase("E", for4Teams2Rounds, teams[4]), iArr));
        this.groupPhase1.add(new Group("F", Arrays.asList(teams[5]), getWeeksForGroupPhase("F", for4Teams2Rounds, teams[5]), iArr));
        this.groupPhase1.add(new Group(RequestConfiguration.MAX_AD_CONTENT_RATING_G, Arrays.asList(teams[6]), getWeeksForGroupPhase(RequestConfiguration.MAX_AD_CONTENT_RATING_G, for4Teams2Rounds, teams[6]), iArr));
        this.groupPhase1.add(new Group("H", Arrays.asList(teams[7]), getWeeksForGroupPhase("H", for4Teams2Rounds, teams[7]), iArr));
        this.groupPhase1.add(new Group("I", Arrays.asList(teams[8]), getWeeksForGroupPhase("I", for4Teams2Rounds, teams[8]), iArr));
        this.groupPhase1.add(new Group("J", Arrays.asList(teams[9]), getWeeksForGroupPhase("J", for4Teams2Rounds, teams[9]), iArr));
        this.groupPhase1.add(new Group("K", Arrays.asList(teams[10]), getWeeksForGroupPhase("K", for4Teams2Rounds, teams[10]), iArr));
        this.groupPhase1.add(new Group("L", Arrays.asList(teams[11]), getWeeksForGroupPhase("L", for3Teams2Rounds, teams[11]), iArr));
        this.groupPhase1.add(new Group("M", Arrays.asList(teams[12]), getWeeksForGroupPhase("M", for3Teams2Rounds, teams[12]), iArr));
        this.groupPhase1.add(new Group("N", Arrays.asList(teams[13]), getWeeksForGroupPhase("N", for3Teams2Rounds, teams[13]), iArr));
    }

    Team getNationalTeam(String code, Team[] teams) {
        for (Team team : teams) {
            if (team.getCountry().getCode().equals(code)) {
                return team;
            }
        }
        return null;
    }

    void addWeeksForGroupA2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("TUN", teams);
        Team nationalTeam2 = getNationalTeam("TOG", teams);
        Team nationalTeam3 = getNationalTeam("LBR", teams);
        Team nationalTeam4 = getNationalTeam("DJI", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 8);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        week.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 2);
        week2.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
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
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week5.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week6.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        weeks.add(week6);
    }

    void addWeeksForGroupB2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("COD", teams);
        Team nationalTeam2 = getNationalTeam("CTA", teams);
        Team nationalTeam3 = getNationalTeam("ANG", teams);
        Team nationalTeam4 = getNationalTeam("MAD", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 4);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        week.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
        week2.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 2);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week3.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week6.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        weeks.add(week6);
    }

    void addWeeksForGroupC2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("MLI", teams);
        Team nationalTeam2 = getNationalTeam("BEN", teams);
        Team nationalTeam3 = getNationalTeam("EQG", teams);
        Team nationalTeam4 = getNationalTeam("SSD", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        week.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
        week2.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week3.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week6.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        weeks.add(week6);
    }

    void addWeeksForGroupD2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("BFA", teams);
        Team nationalTeam2 = getNationalTeam("UGA", teams);
        Team nationalTeam3 = getNationalTeam("BOT", teams);
        Team nationalTeam4 = getNationalTeam("COM", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        week.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 1);
        week2.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week3.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week4.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week6.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        weeks.add(week6);
    }

    void addWeeksForGroupE2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("GNB", teams);
        Team nationalTeam2 = getNationalTeam("CGO", teams);
        Team nationalTeam3 = getNationalTeam("ZAM", teams);
        Team nationalTeam4 = getNationalTeam("KEN", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 0);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        week.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 2);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 4);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 2);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week3.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week4.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week6.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        weeks.add(week6);
    }

    void addWeeksForGroupF2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("MAR", teams);
        Team nationalTeam2 = getNationalTeam("CPV", teams);
        Team nationalTeam3 = getNationalTeam("LBY", teams);
        Team nationalTeam4 = getNationalTeam("STP", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        week.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 7);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 3);
        week2.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 2);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week3.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week4.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week6.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        weeks.add(week6);
    }

    void addWeeksForGroupG2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("EGY", teams);
        Team nationalTeam2 = getNationalTeam("NGA", teams);
        Team nationalTeam3 = getNationalTeam("TAN", teams);
        Team nationalTeam4 = getNationalTeam("CHA", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        week.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 3);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 5);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week3.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week4.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week5.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week6.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        weeks.add(week6);
    }

    void addWeeksForGroupH2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("GHA", teams);
        Team nationalTeam2 = getNationalTeam("MOZ", teams);
        Team nationalTeam3 = getNationalTeam("RWA", teams);
        Team nationalTeam4 = getNationalTeam("MRI", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 0);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        week.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 7);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 1);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week3.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week6.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        weeks.add(week6);
    }

    void addWeeksForGroupI2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("CIV", teams);
        Team nationalTeam2 = getNationalTeam("SLE", teams);
        Team nationalTeam3 = getNationalTeam("SDN", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        weeks.add(week6);
    }

    void addWeeksForGroupJ2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("ALG", teams);
        Team nationalTeam2 = getNationalTeam("ETH", teams);
        Team nationalTeam3 = getNationalTeam("SEY", teams);
        Team nationalTeam4 = getNationalTeam("LES", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 4);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        week.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 1);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 3);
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
        week5.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week6.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        weeks.add(week6);
    }

    void addWeeksForGroupK2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("SEN", teams);
        Team nationalTeam2 = getNationalTeam("BDI", teams);
        Team nationalTeam3 = getNationalTeam("NAM", teams);
        Team nationalTeam4 = getNationalTeam("NIG", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 3);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        week.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 2);
        week2.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 2);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week3.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week5.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week6.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        weeks.add(week6);
    }

    void addWeeksForGroupL2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("ZIM", teams);
        Team nationalTeam2 = getNationalTeam("SWZ", teams);
        Team nationalTeam3 = getNationalTeam("GUI", teams);
        Team nationalTeam4 = getNationalTeam("MWI", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 2);
        week.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 1);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 2);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 2);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 2);
        week2.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 1);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week3.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week4.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week5.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        weeks.add(week6);
    }

    void addWeeksForGroupM2015(List<Week> weeks, Team[] teams) {
        Team nationalTeam = getNationalTeam("CMR", teams);
        Team nationalTeam2 = getNationalTeam("MTN", teams);
        Team nationalTeam3 = getNationalTeam("RSA", teams);
        Team nationalTeam4 = getNationalTeam("GAM", teams);
        Week week = new Week("group_phase_0");
        week.setRule(Rule.GROUP_MATCH);
        week.getMatches().add(new Match(nationalTeam3, nationalTeam4, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 4);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 0);
        week.getMatches().add(new Match(nationalTeam, nationalTeam2, this));
        week.getMatches().get(week.getMatches().size() - 1).setHomeResult((byte) 2);
        week.getMatches().get(week.getMatches().size() - 1).setAwayResult((byte) 1);
        weeks.add(week);
        Week week2 = new Week("group_phase_1");
        week2.setRule(Rule.GROUP_MATCH);
        week2.getMatches().add(new Match(nationalTeam2, nationalTeam3, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 0);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
        week2.getMatches().add(new Match(nationalTeam4, nationalTeam, this));
        week2.getMatches().get(week2.getMatches().size() - 1).setHomeResult((byte) 2);
        week2.getMatches().get(week2.getMatches().size() - 1).setAwayResult((byte) 0);
        weeks.add(week2);
        Week week3 = new Week("group_phase_2");
        week3.setRule(Rule.GROUP_MATCH);
        week3.getMatches().add(new Match(nationalTeam2, nationalTeam4, this));
        week3.getMatches().add(new Match(nationalTeam, nationalTeam3, this));
        weeks.add(week3);
        Week week4 = new Week("group_phase_3");
        week4.setRule(Rule.GROUP_MATCH);
        week4.getMatches().add(new Match(nationalTeam4, nationalTeam2, this));
        week4.getMatches().add(new Match(nationalTeam3, nationalTeam, this));
        weeks.add(week4);
        Week week5 = new Week("group_phase_4");
        week5.setRule(Rule.GROUP_MATCH);
        week5.getMatches().add(new Match(nationalTeam2, nationalTeam, this));
        week5.getMatches().add(new Match(nationalTeam4, nationalTeam3, this));
        weeks.add(week5);
        Week week6 = new Week("group_phase_5");
        week6.setRule(Rule.GROUP_MATCH);
        week6.getMatches().add(new Match(nationalTeam3, nationalTeam2, this));
        week6.getMatches().add(new Match(nationalTeam, nationalTeam4, this));
        weeks.add(week6);
    }

    List<Week> getWeeksForGroupPhase(String group, Schedule schedule, Team[] teams) {
        ArrayList arrayList = new ArrayList();
        if (this.year == 2015) {
            if (group.equals("A")) {
                addWeeksForGroupA2015(arrayList, teams);
            } else if (group.equals("B")) {
                addWeeksForGroupB2015(arrayList, teams);
            } else if (group.equals("C")) {
                addWeeksForGroupC2015(arrayList, teams);
            } else if (group.equals("D")) {
                addWeeksForGroupD2015(arrayList, teams);
            } else if (group.equals("E")) {
                addWeeksForGroupE2015(arrayList, teams);
            } else if (group.equals("F")) {
                addWeeksForGroupF2015(arrayList, teams);
            } else if (group.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                addWeeksForGroupG2015(arrayList, teams);
            } else if (group.equals("H")) {
                addWeeksForGroupH2015(arrayList, teams);
            } else if (group.equals("I")) {
                addWeeksForGroupI2015(arrayList, teams);
            } else if (group.equals("J")) {
                addWeeksForGroupJ2015(arrayList, teams);
            } else if (group.equals("K")) {
                addWeeksForGroupK2015(arrayList, teams);
            } else if (group.equals("L")) {
                addWeeksForGroupL2015(arrayList, teams);
            } else if (group.equals("M")) {
                addWeeksForGroupM2015(arrayList, teams);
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
        if (teams.length == 3) {
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
            iArr2[0] = new int[]{6, 24};
            iArr2[1] = new int[]{6, 36};
            iArr2[2] = new int[]{6, 64};
            iArr2[3] = new int[]{4, 65};
            iArr2[4] = new int[]{6, 74};
            iArr2[5] = new int[]{4, 90};
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                for (int i4 = 0; i4 < arrayList.get(i3).getMatches().size(); i4++) {
                    int i5 = i3 + i4;
                    arrayList.get(i3).getMatches().get(i4).setDayWeekAndYear(iArr2[i5][0], (byte) iArr2[i5][1], this.year);
                    arrayList.get(i3).getMatches().get(i4).setVenue(arrayList.get(i3).getMatches().get(i4).getHomeTeam().getCountry().getStadiumForQualifierMatch(arrayList.get(i3).getMatches().get(i4).getAwayTeam()));
                }
            }
        } else {
            iArr[0] = new int[]{6, 24};
            iArr[1] = new int[]{7, 24};
            iArr[2] = new int[]{6, 36};
            iArr[3] = new int[]{7, 36};
            iArr[4] = new int[]{6, 64};
            iArr[5] = new int[]{7, 64};
            iArr[6] = new int[]{4, 65};
            iArr[7] = new int[]{4, 65};
            iArr[8] = new int[]{6, 74};
            iArr[9] = new int[]{7, 74};
            iArr[10] = new int[]{4, 90};
            iArr[11] = new int[]{4, 90};
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                for (int i7 = 0; i7 < arrayList.get(i6).getMatches().size(); i7++) {
                    int i8 = (i6 * 2) + i7;
                    arrayList.get(i6).getMatches().get(i7).setDayWeekAndYear(iArr[i8][0], (byte) iArr[i8][1], this.year);
                    arrayList.get(i6).getMatches().get(i7).setVenue(arrayList.get(i6).getMatches().get(i7).getHomeTeam().getCountry().getStadiumForQualifierMatch(arrayList.get(i6).getMatches().get(i7).getAwayTeam()));
                }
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

    public CompetitionRecord getTeamForSecondPlacesRanking(Group group) {
        List<CompetitionRecord> order = group.getOrder(null);
        CompetitionRecord competitionRecord = order.get(1);
        for (CompetitionRecord competitionRecord2 : group.getOrder(order.get(order.size() - 1).getTeam())) {
            if (competitionRecord2.getTeam() == competitionRecord.getTeam()) {
                return competitionRecord2;
            }
        }
        return null;
    }

    public void qualifyTeams(UserData ud, Context context) {
        ArrayList arrayList = new ArrayList();
        for (Group group : this.groupPhase1) {
            this.qualifiedTeams.add(group.getOrder(null).get(0).getTeam());
            arrayList.add(getTeamForSecondPlacesRanking(group));
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.competitions.AfricaCupQ2016.2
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
        this.qualifiedTeams.add(((CompetitionRecord) arrayList.get(0)).getTeam());
        this.qualifiedTeams.add(((CompetitionRecord) arrayList.get(1)).getTeam());
        Iterator<Team> it = this.qualifiedTeams.iterator();
        while (it.hasNext()) {
            possiblyRaiseReputation(it.next(), ud, context);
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
        return arrayList;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Match> getMatches(List<String> dates, Team team) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.groupPhase1.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getMatches(dates, team));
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
