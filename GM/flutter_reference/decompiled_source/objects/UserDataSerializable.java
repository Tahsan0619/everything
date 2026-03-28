package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import pl.mkrstudio.truefootballnm.enums.CompetitionGoal;
import pl.mkrstudio.truefootballnm.enums.MatchGoal;
import pl.mkrstudio.truefootballnm.objects.competitions.Competition;

/* loaded from: classes.dex */
public class UserDataSerializable implements Serializable {
    Team asiaWCQPlayoffTeam;
    Team carribeanCupTitleHolders;
    Country chosenCountry;
    List<Country> countries;
    CompetitionGoal currentCompetitionGoal;
    Match currentMatch;
    MatchGoal currentMatchGoal;
    EditedData editedData;
    String id;
    Team intercontinentalCupQualifiedAfricanTeam;
    Team intercontinentalCupQualifiedAsianTeam;
    Team intercontinentalCupQualifiedEuropeanTeam;
    Team intercontinentalCupQualifiedNorthAmericanTeam;
    Team intercontinentalCupQualifiedOceanianTeam;
    Team intercontinentalCupQualifiedSouthAmericanTeam;
    Team intercontinentalCupQualifiedTeamFromWorldCup;
    Team northAmericaWCQPlayoffTeam;
    Team oceaniaCupQualifiedTeam;
    Team oceaniaWCQPlayoffTeam;
    boolean randomNames;
    Team southAmericaWCQPlayoffTeam;
    Time time;
    String version;
    List<Zone> zones;
    String playerName = "mkr";
    List<ArchivedMatch> archivedMatches = new ArrayList();
    List<Competition> competitions = new ArrayList();
    List<Match> friendlies = new ArrayList();
    List<Message> messages = new ArrayList();
    List<Message> futureMessages = new ArrayList();
    boolean selectionsMade = false;
    List<Match> currentMatches = new ArrayList();
    byte federationConfidence = 50;
    byte fansConfidence = 50;
    List<Match> previousMatches = new ArrayList();
    List<Team> ECQualifiedTeams = new ArrayList();
    List<Team> ACQualifiedTeams = new ArrayList();
    List<Team> carribeanCupQualifiedTeams = new ArrayList();
    List<Team> americaCupQualifiedTeams = new ArrayList();
    List<Team> oceaniaWCQQualifiedTeams = new ArrayList();
    List<Team> europeWCQualifiedTeams = new ArrayList();
    List<Team> asiaWCQualifiedTeams = new ArrayList();
    List<Team> africaWCQualifiedTeams = new ArrayList();
    List<Team> southAmericaWCQualifiedTeams = new ArrayList();
    List<Team> northAmericaWCQualifiedTeams = new ArrayList();
    List<Team> playoffsWCQualifiedTeams = new ArrayList();
    Map<String, Country> hosts = new HashMap();
    Map<String, Integer> rankingCurrentChanges = new HashMap();
    Map<String, Integer> rankingPlaceChanges = new HashMap();
    Map<String, Integer> rankingScoreChanges = new HashMap();
    List<Team> asianCupQualifiedTeams = new ArrayList();
    List<Team> asianChallengeCupQualifiedTeams = new ArrayList();
    List<Team> asianEmergingCountries = new ArrayList();
    List<List<Integer>> availableWeeksForZones = new ArrayList();
    List<Player> naturalizedPlayers = new ArrayList();
    boolean gameOver = false;
    byte recoveryLevel = 5;
    byte medicalServicesLevel = 5;
    List<Interview> interviews = new ArrayList();
    List<Journalist> journalists = new ArrayList();
    List<Player> playersTransferredThisYear = new ArrayList();
    boolean automaticFriendlyArranges = true;
    List<FriendlyProposal> friendlyProposals = new ArrayList();
    List<Stadium> removedStadiums = new ArrayList();
    List<Trophy> trophies = new ArrayList();
    List<YearRank> highestRanks = new ArrayList();
    List<YearRank> lowestRanks = new ArrayList();
    List<JobOffer> jobOffers = new ArrayList();
    List other = new ArrayList();

    public void copyData(UserData ud) {
        this.playerName = ud.getPlayerName();
        this.id = ud.getId();
        this.chosenCountry = ud.getChosenCountry();
        this.zones = ud.getZones();
        this.countries = ud.getCountries();
        this.competitions = ud.getCompetitions();
        this.archivedMatches = ud.getArchivedMatches();
        this.friendlies = ud.getFriendlies();
        this.time = ud.getTime();
        this.messages = ud.getMessages();
        this.futureMessages = ud.getFutureMessages();
        this.selectionsMade = ud.isSelectionsMade();
        this.currentMatches = ud.getCurrentMatches();
        this.federationConfidence = ud.getFederationConfidence();
        this.fansConfidence = ud.getFansConfidence();
        this.previousMatches = ud.getPreviousMatches();
        this.ECQualifiedTeams = ud.getECQualifiedTeams();
        this.ACQualifiedTeams = ud.getACQualifiedTeams();
        this.carribeanCupQualifiedTeams = ud.getCarribeanCupQualifiedTeams();
        this.americaCupQualifiedTeams = ud.getAmericaCupQualifiedTeams();
        this.carribeanCupTitleHolders = ud.getCarribeanCupTitleHolders();
        this.oceaniaCupQualifiedTeam = ud.getOceaniaCupQualifiedTeam();
        this.oceaniaWCQQualifiedTeams = ud.getOceaniaWCQQualifiedTeams();
        this.oceaniaWCQPlayoffTeam = ud.getOceaniaWCQPlayoffTeam();
        this.southAmericaWCQPlayoffTeam = ud.getSouthAmericaWCQPlayoffTeam();
        this.northAmericaWCQPlayoffTeam = ud.getNorthAmericaWCQPlayoffTeam();
        this.asiaWCQPlayoffTeam = ud.getAsiaWCQPlayoffTeam();
        this.europeWCQualifiedTeams = ud.getEuropeWCQualifiedTeams();
        this.asiaWCQualifiedTeams = ud.getAsiaWCQualifiedTeams();
        this.africaWCQualifiedTeams = ud.getAfricaWCQualifiedTeams();
        this.southAmericaWCQualifiedTeams = ud.getSouthAmericaWCQualifiedTeams();
        this.northAmericaWCQualifiedTeams = ud.getNorthAmericaWCQualifiedTeams();
        this.playoffsWCQualifiedTeams = ud.getPlayoffsWCQualifiedTeams();
        this.intercontinentalCupQualifiedAfricanTeam = ud.getIntercontinentalCupQualifiedAfricanTeam();
        this.intercontinentalCupQualifiedAsianTeam = ud.getIntercontinentalCupQualifiedAsianTeam();
        this.intercontinentalCupQualifiedEuropeanTeam = ud.getIntercontinentalCupQualifiedEuropeanTeam();
        this.intercontinentalCupQualifiedNorthAmericanTeam = ud.getIntercontinentalCupQualifiedNorthAmericanTeam();
        this.intercontinentalCupQualifiedOceanianTeam = ud.getIntercontinentalCupQualifiedOceanianTeam();
        this.intercontinentalCupQualifiedSouthAmericanTeam = ud.getIntercontinentalCupQualifiedSouthAmericanTeam();
        this.intercontinentalCupQualifiedTeamFromWorldCup = ud.getIntercontinentalCupQualifiedTeamFromWorldCup();
        this.hosts = ud.getHosts();
        this.rankingCurrentChanges = ud.getRankingCurrentChanges();
        this.rankingPlaceChanges = ud.getRankingPlaceChanges();
        this.rankingScoreChanges = ud.getRankingScoreChanges();
        this.currentMatch = ud.getCurrentMatch();
        this.currentMatchGoal = ud.getCurrentMatchGoal();
        this.currentCompetitionGoal = ud.getCurrentCompetitionGoal();
        this.editedData = ud.getEditedData();
        this.asianCupQualifiedTeams = ud.getAsianCupQualifiedTeams();
        this.asianChallengeCupQualifiedTeams = ud.getAsianChallengeCupQualifiedTeams();
        this.asianEmergingCountries = ud.getAsianEmergingCountries();
        this.availableWeeksForZones = ud.getAvailableWeeksForZones();
        this.naturalizedPlayers = ud.getNaturalizedPlayers();
        this.interviews = ud.getInterviews();
        this.journalists = ud.getJournalists();
        this.playersTransferredThisYear = ud.getPlayersTransferredThisYear();
        this.automaticFriendlyArranges = ud.isAutomaticFriendlyArranges();
        this.friendlyProposals = ud.getFriendlyProposals();
        this.removedStadiums = ud.getRemovedStadiums();
        this.trophies = ud.getTrophies();
        this.gameOver = ud.isGameOver();
        this.highestRanks = ud.getHighestRanks();
        this.lowestRanks = ud.getLowestRanks();
        this.randomNames = ud.isRandomNames();
        this.jobOffers = ud.getJobOffers();
        this.version = ud.getVersion();
        this.other = ud.getOther();
    }

    public Country getChosenCountry() {
        return this.chosenCountry;
    }

    public void setChosenCountry(Country chosenCountry) {
        this.chosenCountry = chosenCountry;
    }

    public List<Zone> getZones() {
        return this.zones;
    }

    public void setZones(List<Zone> zones) {
        this.zones = zones;
    }

    public List<Country> getCountries() {
        return this.countries;
    }

    public void setCountries(List<Country> countries) {
        this.countries = countries;
    }

    public List<Competition> getCompetitions() {
        return this.competitions;
    }

    public void setCompetitions(List<Competition> competitions) {
        this.competitions = competitions;
    }

    public List<Match> getFriendlies() {
        return this.friendlies;
    }

    public void setFriendlies(List<Match> friendlies) {
        this.friendlies = friendlies;
    }

    public Time getTime() {
        return this.time;
    }

    public void setTime(Time time) {
        this.time = time;
    }

    public List<Message> getMessages() {
        return this.messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }

    public boolean isSelectionsMade() {
        return this.selectionsMade;
    }

    public void setSelectionsMade(boolean selectionsMade) {
        this.selectionsMade = selectionsMade;
    }

    public List<Match> getCurrentMatches() {
        return this.currentMatches;
    }

    public void setCurrentMatches(List<Match> currentMatches) {
        this.currentMatches = currentMatches;
    }

    public byte getFederationConfidence() {
        return this.federationConfidence;
    }

    public void setFederationConfidence(byte federationConfidence) {
        this.federationConfidence = federationConfidence;
    }

    public byte getFansConfidence() {
        return this.fansConfidence;
    }

    public void setFansConfidence(byte fansConfidence) {
        this.fansConfidence = fansConfidence;
    }

    public List<Match> getPreviousMatches() {
        return this.previousMatches;
    }

    public void setPreviousMatches(List<Match> previousMatches) {
        this.previousMatches = previousMatches;
    }

    public List<Team> getECQualifiedTeams() {
        return this.ECQualifiedTeams;
    }

    public void setECQualifiedTeams(List<Team> eCQualifiedTeams) {
        this.ECQualifiedTeams = eCQualifiedTeams;
    }

    public List<Team> getACQualifiedTeams() {
        return this.ACQualifiedTeams;
    }

    public void setACQualifiedTeams(List<Team> aCQualifiedTeams) {
        this.ACQualifiedTeams = aCQualifiedTeams;
    }

    public List<Team> getCarribeanCupQualifiedTeams() {
        return this.carribeanCupQualifiedTeams;
    }

    public void setCarribeanCupQualifiedTeams(List<Team> carribeanCupQualifiedTeams) {
        this.carribeanCupQualifiedTeams = carribeanCupQualifiedTeams;
    }

    public List<Team> getAmericaCupQualifiedTeams() {
        return this.americaCupQualifiedTeams;
    }

    public void setAmericaCupQualifiedTeams(List<Team> americaCupQualifiedTeams) {
        this.americaCupQualifiedTeams = americaCupQualifiedTeams;
    }

    public Team getCarribeanCupTitleHolders() {
        return this.carribeanCupTitleHolders;
    }

    public void setCarribeanCupTitleHolders(Team carribeanCupTitleHolders) {
        this.carribeanCupTitleHolders = carribeanCupTitleHolders;
    }

    public Team getOceaniaCupQualifiedTeam() {
        return this.oceaniaCupQualifiedTeam;
    }

    public void setOceaniaCupQualifiedTeam(Team oceaniaCupQualifiedTeam) {
        this.oceaniaCupQualifiedTeam = oceaniaCupQualifiedTeam;
    }

    public List<Team> getOceaniaWCQQualifiedTeams() {
        return this.oceaniaWCQQualifiedTeams;
    }

    public void setOceaniaWCQQualifiedTeams(List<Team> oceaniaWCQQualifiedTeams) {
        this.oceaniaWCQQualifiedTeams = oceaniaWCQQualifiedTeams;
    }

    public Team getOceaniaWCQPlayoffTeam() {
        return this.oceaniaWCQPlayoffTeam;
    }

    public void setOceaniaWCQPlayoffTeam(Team oceaniaWCQPlayoffTeam) {
        this.oceaniaWCQPlayoffTeam = oceaniaWCQPlayoffTeam;
    }

    public Team getSouthAmericaWCQPlayoffTeam() {
        return this.southAmericaWCQPlayoffTeam;
    }

    public void setSouthAmericaWCQPlayoffTeam(Team southAmericaWCQPlayoffTeam) {
        this.southAmericaWCQPlayoffTeam = southAmericaWCQPlayoffTeam;
    }

    public Team getNorthAmericaWCQPlayoffTeam() {
        return this.northAmericaWCQPlayoffTeam;
    }

    public void setNorthAmericaWCQPlayoffTeam(Team northAmericaWCQPlayoffTeam) {
        this.northAmericaWCQPlayoffTeam = northAmericaWCQPlayoffTeam;
    }

    public Team getAsiaWCQPlayoffTeam() {
        return this.asiaWCQPlayoffTeam;
    }

    public void setAsiaWCQPlayoffTeam(Team asiaWCQPlayoffTeam) {
        this.asiaWCQPlayoffTeam = asiaWCQPlayoffTeam;
    }

    public List<Team> getEuropeWCQualifiedTeams() {
        return this.europeWCQualifiedTeams;
    }

    public void setEuropeWCQualifiedTeams(List<Team> europeWCQualifiedTeams) {
        this.europeWCQualifiedTeams = europeWCQualifiedTeams;
    }

    public List<Team> getAsiaWCQualifiedTeams() {
        return this.asiaWCQualifiedTeams;
    }

    public void setAsiaWCQualifiedTeams(List<Team> asiaWCQualifiedTeams) {
        this.asiaWCQualifiedTeams = asiaWCQualifiedTeams;
    }

    public List<Team> getAfricaWCQualifiedTeams() {
        return this.africaWCQualifiedTeams;
    }

    public void setAfricaWCQualifiedTeams(List<Team> africaWCQualifiedTeams) {
        this.africaWCQualifiedTeams = africaWCQualifiedTeams;
    }

    public List<Team> getSouthAmericaWCQualifiedTeams() {
        return this.southAmericaWCQualifiedTeams;
    }

    public void setSouthAmericaWCQualifiedTeams(List<Team> southAmericaWCQualifiedTeams) {
        this.southAmericaWCQualifiedTeams = southAmericaWCQualifiedTeams;
    }

    public List<Team> getNorthAmericaWCQualifiedTeams() {
        return this.northAmericaWCQualifiedTeams;
    }

    public void setNorthAmericaWCQualifiedTeams(List<Team> northAmericaWCQualifiedTeams) {
        this.northAmericaWCQualifiedTeams = northAmericaWCQualifiedTeams;
    }

    public List<Team> getPlayoffsWCQualifiedTeams() {
        return this.playoffsWCQualifiedTeams;
    }

    public void setPlayoffsWCQualifiedTeams(List<Team> playoffsWCQualifiedTeams) {
        this.playoffsWCQualifiedTeams = playoffsWCQualifiedTeams;
    }

    public Team getIntercontinentalCupQualifiedTeamFromWorldCup() {
        return this.intercontinentalCupQualifiedTeamFromWorldCup;
    }

    public void setIntercontinentalCupQualifiedTeamFromWorldCup(Team intercontinentalCupQualifiedTeamFromWorldCup) {
        this.intercontinentalCupQualifiedTeamFromWorldCup = intercontinentalCupQualifiedTeamFromWorldCup;
    }

    public Team getIntercontinentalCupQualifiedEuropeanTeam() {
        return this.intercontinentalCupQualifiedEuropeanTeam;
    }

    public void setIntercontinentalCupQualifiedEuropeanTeam(Team intercontinentalCupQualifiedEuropeanTeam) {
        this.intercontinentalCupQualifiedEuropeanTeam = intercontinentalCupQualifiedEuropeanTeam;
    }

    public Team getIntercontinentalCupQualifiedAfricanTeam() {
        return this.intercontinentalCupQualifiedAfricanTeam;
    }

    public void setIntercontinentalCupQualifiedAfricanTeam(Team intercontinentalCupQualifiedAfricanTeam) {
        this.intercontinentalCupQualifiedAfricanTeam = intercontinentalCupQualifiedAfricanTeam;
    }

    public Team getIntercontinentalCupQualifiedAsianTeam() {
        return this.intercontinentalCupQualifiedAsianTeam;
    }

    public void setIntercontinentalCupQualifiedAsianTeam(Team intercontinentalCupQualifiedAsianTeam) {
        this.intercontinentalCupQualifiedAsianTeam = intercontinentalCupQualifiedAsianTeam;
    }

    public Team getIntercontinentalCupQualifiedSouthAmericanTeam() {
        return this.intercontinentalCupQualifiedSouthAmericanTeam;
    }

    public void setIntercontinentalCupQualifiedSouthAmericanTeam(Team intercontinentalCupQualifiedSouthAmericanTeam) {
        this.intercontinentalCupQualifiedSouthAmericanTeam = intercontinentalCupQualifiedSouthAmericanTeam;
    }

    public Team getIntercontinentalCupQualifiedNorthAmericanTeam() {
        return this.intercontinentalCupQualifiedNorthAmericanTeam;
    }

    public void setIntercontinentalCupQualifiedNorthAmericanTeam(Team intercontinentalCupQualifiedNorthAmericanTeam) {
        this.intercontinentalCupQualifiedNorthAmericanTeam = intercontinentalCupQualifiedNorthAmericanTeam;
    }

    public Team getIntercontinentalCupQualifiedOceanianTeam() {
        return this.intercontinentalCupQualifiedOceanianTeam;
    }

    public void setIntercontinentalCupQualifiedOceanianTeam(Team intercontinentalCupQualifiedOceanianTeam) {
        this.intercontinentalCupQualifiedOceanianTeam = intercontinentalCupQualifiedOceanianTeam;
    }

    public Map<String, Country> getHosts() {
        return this.hosts;
    }

    public void setHosts(Map<String, Country> hosts) {
        this.hosts = hosts;
    }

    public Map<String, Integer> getRankingCurrentChanges() {
        return this.rankingCurrentChanges;
    }

    public void setRankingCurrentChanges(Map<String, Integer> rankingCurrentChanges) {
        this.rankingCurrentChanges = rankingCurrentChanges;
    }

    public Map<String, Integer> getRankingPlaceChanges() {
        return this.rankingPlaceChanges;
    }

    public void setRankingPlaceChanges(Map<String, Integer> rankingPlaceChanges) {
        this.rankingPlaceChanges = rankingPlaceChanges;
    }

    public Map<String, Integer> getRankingScoreChanges() {
        return this.rankingScoreChanges;
    }

    public void setRankingScoreChanges(Map<String, Integer> rankingScoreChanges) {
        this.rankingScoreChanges = rankingScoreChanges;
    }

    public Match getCurrentMatch() {
        return this.currentMatch;
    }

    public void setCurrentMatch(Match currentMatch) {
        this.currentMatch = currentMatch;
    }

    public EditedData getEditedData() {
        return this.editedData;
    }

    public void setEditedData(EditedData editedData) {
        this.editedData = editedData;
    }

    public List<Team> getAsianCupQualifiedTeams() {
        return this.asianCupQualifiedTeams;
    }

    public void setAsianCupQualifiedTeams(List<Team> asianCupQualifiedTeams) {
        this.asianCupQualifiedTeams = asianCupQualifiedTeams;
    }

    public List<Team> getAsianChallengeCupQualifiedTeams() {
        return this.asianChallengeCupQualifiedTeams;
    }

    public void setAsianChallengeCupQualifiedTeams(List<Team> asianChallengeCupQualifiedTeams) {
        this.asianChallengeCupQualifiedTeams = asianChallengeCupQualifiedTeams;
    }

    public List<Team> getAsianEmergingCountries() {
        return this.asianEmergingCountries;
    }

    public void setAsianEmergingCountries(List<Team> asianEmergingCountries) {
        this.asianEmergingCountries = asianEmergingCountries;
    }

    public List<List<Integer>> getAvailableWeeksForZones() {
        return this.availableWeeksForZones;
    }

    public void setAvailableWeeksForZones(List<List<Integer>> availableWeeksForZones) {
        this.availableWeeksForZones = availableWeeksForZones;
    }

    public String getPlayerName() {
        return this.playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<ArchivedMatch> getArchivedMatches() {
        return this.archivedMatches;
    }

    public void setArchivedMatches(List<ArchivedMatch> archivedMatches) {
        this.archivedMatches = archivedMatches;
    }

    public List<Message> getFutureMessages() {
        return this.futureMessages;
    }

    public void setFutureMessages(List<Message> futureMessages) {
        this.futureMessages = futureMessages;
    }

    public MatchGoal getCurrentMatchGoal() {
        return this.currentMatchGoal;
    }

    public void setCurrentMatchGoal(MatchGoal currentMatchGoal) {
        this.currentMatchGoal = currentMatchGoal;
    }

    public CompetitionGoal getCurrentCompetitionGoal() {
        return this.currentCompetitionGoal;
    }

    public void setCurrentCompetitionGoal(CompetitionGoal currentCompetitionGoal) {
        this.currentCompetitionGoal = currentCompetitionGoal;
    }

    public List<Player> getNaturalizedPlayers() {
        return this.naturalizedPlayers;
    }

    public void setNaturalizedPlayers(List<Player> naturalizedPlayers) {
        this.naturalizedPlayers = naturalizedPlayers;
    }

    public byte getRecoveryLevel() {
        return this.recoveryLevel;
    }

    public void setRecoveryLevel(byte recoveryLevel) {
        this.recoveryLevel = recoveryLevel;
    }

    public byte getMedicalServicesLevel() {
        return this.medicalServicesLevel;
    }

    public void setMedicalServicesLevel(byte medicalServicesLevel) {
        this.medicalServicesLevel = medicalServicesLevel;
    }

    public List<Interview> getInterviews() {
        return this.interviews;
    }

    public void setInterviews(List<Interview> interviews) {
        this.interviews = interviews;
    }

    public List<Journalist> getJournalists() {
        return this.journalists;
    }

    public void setJournalists(List<Journalist> journalists) {
        this.journalists = journalists;
    }

    public List<Player> getPlayersTransferredThisYear() {
        return this.playersTransferredThisYear;
    }

    public void setPlayersTransferredThisYear(List<Player> playersTransferredThisYear) {
        this.playersTransferredThisYear = playersTransferredThisYear;
    }

    public boolean isAutomaticFriendlyArranges() {
        return this.automaticFriendlyArranges;
    }

    public void setAutomaticFriendlyArranges(boolean automaticFriendlyArranges) {
        this.automaticFriendlyArranges = automaticFriendlyArranges;
    }

    public List<FriendlyProposal> getFriendlyProposals() {
        return this.friendlyProposals;
    }

    public void setFriendlyProposals(List<FriendlyProposal> friendlyProposals) {
        this.friendlyProposals = friendlyProposals;
    }

    public List<Stadium> getRemovedStadiums() {
        return this.removedStadiums;
    }

    public void setRemovedStadiums(List<Stadium> removedStadiums) {
        this.removedStadiums = removedStadiums;
    }

    public List<Trophy> getTrophies() {
        return this.trophies;
    }

    public void setTrophies(List<Trophy> trophies) {
        this.trophies = trophies;
    }

    public boolean isGameOver() {
        return this.gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public List<YearRank> getHighestRanks() {
        return this.highestRanks;
    }

    public void setHighestRanks(List<YearRank> highestRanks) {
        this.highestRanks = highestRanks;
    }

    public List<YearRank> getLowestRanks() {
        return this.lowestRanks;
    }

    public void setLowestRanks(List<YearRank> lowestRanks) {
        this.lowestRanks = lowestRanks;
    }

    public boolean isRandomNames() {
        return this.randomNames;
    }

    public void setRandomNames(boolean randomNames) {
        this.randomNames = randomNames;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public List<JobOffer> getJobOffers() {
        return this.jobOffers;
    }

    public void setJobOffers(List<JobOffer> jobOffers) {
        this.jobOffers = jobOffers;
    }

    public List getOther() {
        return this.other;
    }

    public void setOther(List other) {
        this.other = other;
    }
}
