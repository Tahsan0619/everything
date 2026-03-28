package pl.mkrstudio.truefootballnm.objects.competitions;

import android.content.Context;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import pl.mkrstudio.truefootballnm.enums.CompetitionType;
import pl.mkrstudio.truefootballnm.enums.Rule;
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.Group;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Stadium;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.Time;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Week;
import pl.mkrstudio.truefootballnm.objects.Zone;

/* loaded from: classes2.dex */
public class AmericaCupQ2021 extends Competition {
    Country host;
    List<Week> knockoutPhase = new ArrayList();
    List<Team> notSeededTeams;
    List<Team> seededTeams;

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public int getCurrentGroupOrWeek(Country chosenCountry) {
        return 0;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Group> getGroupPhase1() {
        return null;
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
        return false;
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

    public AmericaCupQ2021(int year, Country host) {
        this.type = CompetitionType.CONTINENTAL_CHAMPIONSHIP;
        this.id = "AMERICA_CUP_QUALIFICATION";
        this.year = year;
        this.host = host;
    }

    public void draw(List<Team> seededTeams, List<Team> notSeededTeams, UserData ud, int year) {
        this.seededTeams = seededTeams;
        this.notSeededTeams = notSeededTeams;
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        if (year == 2021) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 6, 2);
            iArr[0] = new int[]{6, 25};
            iArr[1] = new int[]{6, 25};
            iArr[2] = new int[]{6, 25};
            iArr[3] = new int[]{7, 25};
            iArr[4] = new int[]{7, 25};
            iArr[5] = new int[]{7, 25};
            Collections.shuffle(seededTeams);
            Collections.shuffle(notSeededTeams);
            Week week = new Week("playOff1");
            week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
            week.getMatches().add(new Match(seededTeams.get(0), notSeededTeams.get(0), this));
            week.getMatches().add(new Match(seededTeams.get(1), notSeededTeams.get(1), this));
            week.getMatches().add(new Match(seededTeams.get(2), notSeededTeams.get(2), this));
            week.getMatches().add(new Match(seededTeams.get(3), notSeededTeams.get(3), this));
            week.getMatches().add(new Match(seededTeams.get(4), notSeededTeams.get(4), this));
            week.getMatches().add(new Match(seededTeams.get(5), notSeededTeams.get(5), this));
            for (int i = 0; i < week.getMatches().size(); i++) {
                week.getMatches().get(i).setDayWeekAndYear(iArr[i][0], (byte) iArr[i][1], this.year);
                week.getMatches().get(i).setVenue(sortedStadiums.get(10));
            }
            this.knockoutPhase.add(week);
            return;
        }
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 4, 2);
        iArr2[0] = new int[]{6, 25};
        iArr2[1] = new int[]{6, 25};
        iArr2[2] = new int[]{7, 25};
        iArr2[3] = new int[]{7, 25};
        Collections.shuffle(seededTeams);
        Collections.shuffle(notSeededTeams);
        Week week2 = new Week("playOff1");
        week2.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week2.getMatches().add(new Match(notSeededTeams.get(0), notSeededTeams.get(1), this));
        week2.getMatches().add(new Match(notSeededTeams.get(2), notSeededTeams.get(3), this));
        week2.getMatches().add(new Match(notSeededTeams.get(4), notSeededTeams.get(5), this));
        week2.getMatches().add(new Match(notSeededTeams.get(6), notSeededTeams.get(7), this));
        for (int i2 = 0; i2 < week2.getMatches().size(); i2++) {
            week2.getMatches().get(i2).setDayWeekAndYear(iArr2[i2][0], (byte) iArr2[i2][1], this.year);
            week2.getMatches().get(i2).setVenue(sortedStadiums.get(10));
        }
        this.knockoutPhase.add(week2);
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Match> getTodayMatches(Time time) {
        ArrayList arrayList = new ArrayList();
        Iterator<Week> it = this.knockoutPhase.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getTodayMatches(time));
        }
        return arrayList;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.competitions.Competition
    public List<Match> getMatches(List<String> dates, Team team) {
        ArrayList arrayList = new ArrayList();
        Iterator<Week> it = this.knockoutPhase.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getMatches(dates, team));
        }
        return arrayList;
    }

    public void initFinalRound() {
        List<Stadium> sortedStadiums = this.host.getSortedStadiums();
        if (this.year == 2021) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 3, 2);
            iArr[0] = new int[]{4, 26};
            iArr[1] = new int[]{4, 26};
            iArr[2] = new int[]{4, 26};
            Week week = new Week("playOff2");
            week.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
            week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getMatches().get(0).getRule()), this.knockoutPhase.get(0).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getMatches().get(1).getRule()), this));
            week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(2).getAdvancedTeam(this.knockoutPhase.get(0).getMatches().get(2).getRule()), this.knockoutPhase.get(0).getMatches().get(3).getAdvancedTeam(this.knockoutPhase.get(0).getMatches().get(3).getRule()), this));
            week.getMatches().add(new Match(this.knockoutPhase.get(0).getMatches().get(4).getAdvancedTeam(this.knockoutPhase.get(0).getMatches().get(4).getRule()), this.knockoutPhase.get(0).getMatches().get(5).getAdvancedTeam(this.knockoutPhase.get(0).getMatches().get(5).getRule()), this));
            for (int i = 0; i < week.getMatches().size(); i++) {
                week.getMatches().get(i).setDayWeekAndYear(iArr[i][0], (byte) iArr[i][1], this.year);
                week.getMatches().get(i).setVenue(sortedStadiums.get(10));
            }
            this.knockoutPhase.add(week);
            return;
        }
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, 4, 2);
        iArr2[0] = new int[]{4, 26};
        iArr2[1] = new int[]{4, 26};
        iArr2[2] = new int[]{4, 26};
        iArr2[3] = new int[]{4, 26};
        Week week2 = new Week("playOff2");
        week2.setRule(Rule.DRAW_EXTRA_TIME_PENALTIES);
        week2.getMatches().add(new Match(this.seededTeams.get(0), this.knockoutPhase.get(0).getMatches().get(0).getAdvancedTeam(this.knockoutPhase.get(0).getMatches().get(0).getRule()), this));
        week2.getMatches().add(new Match(this.seededTeams.get(1), this.knockoutPhase.get(0).getMatches().get(1).getAdvancedTeam(this.knockoutPhase.get(0).getMatches().get(1).getRule()), this));
        week2.getMatches().add(new Match(this.seededTeams.get(2), this.knockoutPhase.get(0).getMatches().get(2).getAdvancedTeam(this.knockoutPhase.get(0).getMatches().get(2).getRule()), this));
        week2.getMatches().add(new Match(this.seededTeams.get(3), this.knockoutPhase.get(0).getMatches().get(3).getAdvancedTeam(this.knockoutPhase.get(0).getMatches().get(3).getRule()), this));
        for (int i2 = 0; i2 < week2.getMatches().size(); i2++) {
            week2.getMatches().get(i2).setDayWeekAndYear(iArr2[i2][0], (byte) iArr2[i2][1], this.year);
            week2.getMatches().get(i2).setVenue(sortedStadiums.get(9));
        }
        this.knockoutPhase.add(week2);
    }

    public void qualifyTeams(UserData ud, Context context) {
        int i = this.year == 2021 ? 3 : 4;
        for (int i2 = 0; i2 < i; i2++) {
            ud.getAmericaCupQualifiedTeams().add(this.knockoutPhase.get(1).getMatches().get(i2).getAdvancedTeam(this.knockoutPhase.get(1).getMatches().get(i2).getRule()));
        }
        Iterator<Team> it = ud.getAmericaCupQualifiedTeams().iterator();
        while (it.hasNext()) {
            possiblyRaiseReputation(it.next(), ud, context);
        }
        for (Country country : Zone.getZoneWithId(4, ud.getZones()).getCountries()) {
            if (!ud.getAmericaCupQualifiedTeams().contains(country.getNationalTeam())) {
                possiblyLowerReputation(country, ud);
            }
        }
    }

    void possiblyRaiseReputation(Team t, UserData ud, Context context) {
        if (t.getCountry().getSkill() <= 5.0d && t.getCountry().getSkill() >= 2.5d) {
            ud.raiseReputation(t.getCountry(), 10.0f, context);
        } else if (t.getCountry().getSkill() <= 2.0d) {
            ud.raiseReputation(t.getCountry(), 10.0f, context);
            ud.raiseReputation(t.getCountry(), 10.0f, context);
        }
    }

    void possiblyLowerReputation(Country c, UserData ud) {
        if (c.getSkill() >= 6.0d) {
            ud.lowerReputation(c);
        }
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
