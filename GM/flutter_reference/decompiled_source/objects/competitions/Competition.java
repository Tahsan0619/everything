package pl.mkrstudio.truefootballnm.objects.competitions;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pl.mkrstudio.truefootballnm.enums.CompetitionType;
import pl.mkrstudio.truefootballnm.enums.MatchEventType;
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.Group;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.PlayerStatsTableItem;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.Time;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Week;
import pl.mkrstudio.truefootballnm.objects.Zone;

/* loaded from: classes.dex */
public class Competition implements Serializable {
    String id;
    CompetitionType type;
    int year;
    Zone zone;
    boolean finished = false;
    boolean started = false;
    int currentWeek = 0;
    List<PlayerStatsTableItem> scorers = new ArrayList();
    List<PlayerStatsTableItem> apps = new ArrayList();
    List<PlayerStatsTableItem> assists = new ArrayList();
    List<PlayerStatsTableItem> yellowCards = new ArrayList();
    List<PlayerStatsTableItem> redCards = new ArrayList();

    public int getCurrentGroupOrWeek(Country chosenCountry) {
        return -1;
    }

    public List<Group> getGroupPhase1() {
        return null;
    }

    public List<Group> getGroupPhase2() {
        return null;
    }

    public List<Group> getGroupPhase3() {
        return null;
    }

    public Country getHost() {
        return null;
    }

    public List<Week> getKnockoutPhase0() {
        return null;
    }

    public List<Week> getKnockoutPhase1() {
        return null;
    }

    public List<Week> getKnockoutPhase2() {
        return null;
    }

    public List<Match> getMatches(List<String> dates, Team team) {
        return null;
    }

    public int getNumberOfWeeks() {
        return -1;
    }

    public List<Match> getTodayMatches(Time time) {
        return null;
    }

    public boolean hasGroupPhase1() {
        return false;
    }

    public boolean hasGroupPhase2() {
        return false;
    }

    public boolean hasGroupPhase3() {
        return false;
    }

    public boolean hasKnockoutPhase0() {
        return false;
    }

    public boolean hasKnockoutPhase1() {
        return false;
    }

    public boolean hasKnockoutPhase2() {
        return false;
    }

    public void addToStats(Player player, MatchEventType eventType, int howMany, UserData ud) {
        boolean z = false;
        if (eventType == MatchEventType.GOAL) {
            for (PlayerStatsTableItem playerStatsTableItem : this.scorers) {
                if (playerStatsTableItem.getPlayer() == player) {
                    playerStatsTableItem.setResult(playerStatsTableItem.getResult() + howMany);
                    z = true;
                }
            }
            if (z) {
                return;
            }
            this.scorers.add(new PlayerStatsTableItem(player, howMany));
            return;
        }
        if (eventType == MatchEventType.YELLOW_CARD) {
            for (PlayerStatsTableItem playerStatsTableItem2 : this.yellowCards) {
                if (playerStatsTableItem2.getPlayer() == player) {
                    playerStatsTableItem2.setResult(playerStatsTableItem2.getResult() + howMany);
                    z = true;
                }
            }
            if (z) {
                return;
            }
            this.yellowCards.add(new PlayerStatsTableItem(player, howMany));
            return;
        }
        if (eventType == MatchEventType.RED_CARD) {
            for (PlayerStatsTableItem playerStatsTableItem3 : this.redCards) {
                if (playerStatsTableItem3.getPlayer() == player) {
                    playerStatsTableItem3.setResult(playerStatsTableItem3.getResult() + howMany);
                    z = true;
                }
            }
            if (z) {
                return;
            }
            this.redCards.add(new PlayerStatsTableItem(player, howMany));
            return;
        }
        if (eventType == MatchEventType.ASSIST) {
            for (PlayerStatsTableItem playerStatsTableItem4 : this.assists) {
                if (playerStatsTableItem4.getPlayer() == player) {
                    playerStatsTableItem4.setResult(playerStatsTableItem4.getResult() + howMany);
                    z = true;
                }
            }
            if (z) {
                return;
            }
            this.assists.add(new PlayerStatsTableItem(player, howMany));
            return;
        }
        if (eventType == null) {
            for (PlayerStatsTableItem playerStatsTableItem5 : this.apps) {
                if (playerStatsTableItem5.getPlayer() == player) {
                    playerStatsTableItem5.setResult(playerStatsTableItem5.getResult() + howMany);
                    z = true;
                }
            }
            if (z) {
                return;
            }
            this.apps.add(new PlayerStatsTableItem(player, howMany));
        }
    }

    public List<Match> getMatchesOfTeam(Team team) {
        ArrayList arrayList = new ArrayList();
        if (hasGroupPhase1()) {
            Iterator<Group> it = getGroupPhase1().iterator();
            while (it.hasNext()) {
                Iterator<Week> it2 = it.next().getWeeks().iterator();
                while (it2.hasNext()) {
                    for (Match match : it2.next().getMatches()) {
                        if (match.getHomeTeam() == team || match.getAwayTeam() == team) {
                            arrayList.add(match);
                        }
                    }
                }
            }
        }
        if (hasGroupPhase2()) {
            Iterator<Group> it3 = getGroupPhase2().iterator();
            while (it3.hasNext()) {
                Iterator<Week> it4 = it3.next().getWeeks().iterator();
                while (it4.hasNext()) {
                    for (Match match2 : it4.next().getMatches()) {
                        if (match2.getHomeTeam() == team || match2.getAwayTeam() == team) {
                            arrayList.add(match2);
                        }
                    }
                }
            }
        }
        if (hasGroupPhase3()) {
            Iterator<Group> it5 = getGroupPhase3().iterator();
            while (it5.hasNext()) {
                Iterator<Week> it6 = it5.next().getWeeks().iterator();
                while (it6.hasNext()) {
                    for (Match match3 : it6.next().getMatches()) {
                        if (match3.getHomeTeam() == team || match3.getAwayTeam() == team) {
                            arrayList.add(match3);
                        }
                    }
                }
            }
        }
        if (hasKnockoutPhase0()) {
            Iterator<Week> it7 = getKnockoutPhase0().iterator();
            while (it7.hasNext()) {
                for (Match match4 : it7.next().getMatches()) {
                    if (match4.getHomeTeam() == team || match4.getAwayTeam() == team) {
                        arrayList.add(match4);
                    }
                }
            }
        }
        if (hasKnockoutPhase1()) {
            Iterator<Week> it8 = getKnockoutPhase1().iterator();
            while (it8.hasNext()) {
                for (Match match5 : it8.next().getMatches()) {
                    if (match5.getHomeTeam() == team || match5.getAwayTeam() == team) {
                        arrayList.add(match5);
                    }
                }
            }
        }
        if (hasKnockoutPhase2()) {
            Iterator<Week> it9 = getKnockoutPhase2().iterator();
            while (it9.hasNext()) {
                for (Match match6 : it9.next().getMatches()) {
                    if (match6.getHomeTeam() == team || match6.getAwayTeam() == team) {
                        arrayList.add(match6);
                    }
                }
            }
        }
        return arrayList;
    }

    public List<Team> getAllTeams() {
        ArrayList arrayList = new ArrayList();
        if (hasGroupPhase1()) {
            Iterator<Group> it = getGroupPhase1().iterator();
            while (it.hasNext()) {
                Iterator<Week> it2 = it.next().getWeeks().iterator();
                while (it2.hasNext()) {
                    for (Match match : it2.next().getMatches()) {
                        if (!arrayList.contains(match.getHomeTeam())) {
                            arrayList.add(match.getHomeTeam());
                        }
                        if (!arrayList.contains(match.getAwayTeam())) {
                            arrayList.add(match.getAwayTeam());
                        }
                    }
                }
            }
        }
        if (hasGroupPhase2()) {
            Iterator<Group> it3 = getGroupPhase2().iterator();
            while (it3.hasNext()) {
                Iterator<Week> it4 = it3.next().getWeeks().iterator();
                while (it4.hasNext()) {
                    for (Match match2 : it4.next().getMatches()) {
                        if (!arrayList.contains(match2.getHomeTeam())) {
                            arrayList.add(match2.getHomeTeam());
                        }
                        if (!arrayList.contains(match2.getAwayTeam())) {
                            arrayList.add(match2.getAwayTeam());
                        }
                    }
                }
            }
        }
        if (hasGroupPhase3()) {
            Iterator<Group> it5 = getGroupPhase3().iterator();
            while (it5.hasNext()) {
                Iterator<Week> it6 = it5.next().getWeeks().iterator();
                while (it6.hasNext()) {
                    for (Match match3 : it6.next().getMatches()) {
                        if (!arrayList.contains(match3.getHomeTeam())) {
                            arrayList.add(match3.getHomeTeam());
                        }
                        if (!arrayList.contains(match3.getAwayTeam())) {
                            arrayList.add(match3.getAwayTeam());
                        }
                    }
                }
            }
        }
        if (hasKnockoutPhase0()) {
            Iterator<Week> it7 = getKnockoutPhase0().iterator();
            while (it7.hasNext()) {
                for (Match match4 : it7.next().getMatches()) {
                    if (!arrayList.contains(match4.getHomeTeam())) {
                        arrayList.add(match4.getHomeTeam());
                    }
                    if (!arrayList.contains(match4.getAwayTeam())) {
                        arrayList.add(match4.getAwayTeam());
                    }
                }
            }
        }
        if (hasKnockoutPhase1()) {
            Iterator<Week> it8 = getKnockoutPhase1().iterator();
            while (it8.hasNext()) {
                for (Match match5 : it8.next().getMatches()) {
                    if (!arrayList.contains(match5.getHomeTeam())) {
                        arrayList.add(match5.getHomeTeam());
                    }
                    if (!arrayList.contains(match5.getAwayTeam())) {
                        arrayList.add(match5.getAwayTeam());
                    }
                }
            }
        }
        if (hasKnockoutPhase2()) {
            Iterator<Week> it9 = getKnockoutPhase2().iterator();
            while (it9.hasNext()) {
                for (Match match6 : it9.next().getMatches()) {
                    if (!arrayList.contains(match6.getHomeTeam())) {
                        arrayList.add(match6.getHomeTeam());
                    }
                    if (!arrayList.contains(match6.getAwayTeam())) {
                        arrayList.add(match6.getAwayTeam());
                    }
                }
            }
        }
        return arrayList;
    }

    public float getMaxSkill() {
        float f = 0.0f;
        for (Team team : getAllTeams()) {
            if (f < team.getCountry().getSkill()) {
                f = team.getCountry().getSkill();
            }
        }
        return f;
    }

    public boolean doesTeamCompete(Team team) {
        return !getMatchesOfTeam(team).isEmpty();
    }

    public int getTeamWins(Team team) {
        int i = 0;
        for (Match match : getMatchesOfTeam(team)) {
            if (match.getHomeResult() != -1 && (match.getHomeTeam() == team || match.getAwayTeam() == team)) {
                if ((match.getHomeTeam() == team && match.getHomeResult() > match.getAwayResult()) || (match.getAwayTeam() == team && match.getAwayResult() > match.getHomeResult())) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getTeamDraws(Team team) {
        int i = 0;
        for (Match match : getMatchesOfTeam(team)) {
            if (match.getHomeResult() != -1 && (match.getHomeTeam() == team || match.getAwayTeam() == team)) {
                if (match.getHomeResult() == match.getAwayResult()) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getTeamLosses(Team team) {
        int i = 0;
        for (Match match : getMatchesOfTeam(team)) {
            if (match.getHomeResult() != -1 && (match.getHomeTeam() == team || match.getAwayTeam() == team)) {
                if ((match.getHomeTeam() == team && match.getHomeResult() < match.getAwayResult()) || (match.getAwayTeam() == team && match.getAwayResult() < match.getHomeResult())) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getTeamGoalsScored(Team team) {
        byte homeResult;
        int i = 0;
        for (Match match : getMatchesOfTeam(team)) {
            if (match.getHomeResult() != -1) {
                if (match.getHomeTeam() == team) {
                    homeResult = match.getHomeResult();
                } else if (match.getAwayTeam() == team) {
                    homeResult = match.getAwayResult();
                }
                i += homeResult;
            }
        }
        return i;
    }

    public int getTeamGoalsLost(Team team) {
        byte awayResult;
        int i = 0;
        for (Match match : getMatchesOfTeam(team)) {
            if (match.getHomeResult() != -1) {
                if (match.getHomeTeam() == team) {
                    awayResult = match.getAwayResult();
                } else if (match.getAwayTeam() == team) {
                    awayResult = match.getHomeResult();
                }
                i += awayResult;
            }
        }
        return i;
    }

    public Zone getZone() {
        return this.zone;
    }

    public void setZone(Zone zone) {
        this.zone = zone;
    }

    public CompetitionType getType() {
        return this.type;
    }

    public void setType(CompetitionType type) {
        this.type = type;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public boolean isStarted() {
        return this.started;
    }

    public void setStarted(boolean started) {
        this.started = started;
    }

    public int getYear() {
        return this.year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public List<PlayerStatsTableItem> getScorers() {
        return this.scorers;
    }

    public void setScorers(List<PlayerStatsTableItem> scorers) {
        this.scorers = scorers;
    }

    public List<PlayerStatsTableItem> getApps() {
        return this.apps;
    }

    public void setApps(List<PlayerStatsTableItem> apps) {
        this.apps = apps;
    }

    public List<PlayerStatsTableItem> getYellowCards() {
        return this.yellowCards;
    }

    public void setYellowCards(List<PlayerStatsTableItem> yellowCards) {
        this.yellowCards = yellowCards;
    }

    public List<PlayerStatsTableItem> getRedCards() {
        return this.redCards;
    }

    public void setRedCards(List<PlayerStatsTableItem> redCards) {
        this.redCards = redCards;
    }

    public List<PlayerStatsTableItem> getAssists() {
        return this.assists;
    }

    public void setAssists(List<PlayerStatsTableItem> assists) {
        this.assists = assists;
    }
}
