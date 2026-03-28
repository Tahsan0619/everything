package pl.mkrstudio.truefootballnm.objects;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.multidex.MultiDexApplication;
import com.shaded.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.StringTokenizer;
import org.shaded.apache.http.HttpStatus;
import org.shaded.apache.http.conn.ssl.SSLSocketFactory;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.enums.CompetitionGoal;
import pl.mkrstudio.truefootballnm.enums.CompetitionType;
import pl.mkrstudio.truefootballnm.enums.Faces;
import pl.mkrstudio.truefootballnm.enums.MatchEventType;
import pl.mkrstudio.truefootballnm.enums.MatchGoal;
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.enums.Shape;
import pl.mkrstudio.truefootballnm.enums.Skill;
import pl.mkrstudio.truefootballnm.generators.PlayerGenerator;
import pl.mkrstudio.truefootballnm.helpers.AchievementHelper;
import pl.mkrstudio.truefootballnm.helpers.DataBaseHelper;
import pl.mkrstudio.truefootballnm.helpers.EventLauncher;
import pl.mkrstudio.truefootballnm.helpers.MessageHelper;
import pl.mkrstudio.truefootballnm.helpers.PositionHelper;
import pl.mkrstudio.truefootballnm.objects.competitions.AfricaCupQ2022;
import pl.mkrstudio.truefootballnm.objects.competitions.AmericaNationsCup2021;
import pl.mkrstudio.truefootballnm.objects.competitions.AmericaNationsCup2022;
import pl.mkrstudio.truefootballnm.objects.competitions.AsianCup;
import pl.mkrstudio.truefootballnm.objects.competitions.Competition;
import pl.mkrstudio.truefootballnm.objects.competitions.EastAsiaCupQ;
import pl.mkrstudio.truefootballnm.objects.competitions.EastAsiaCupQ2021;
import pl.mkrstudio.truefootballnm.objects.competitions.NationsCup;
import pl.mkrstudio.truefootballnm.objects.competitions.NationsCup2021;
import pl.mkrstudio.truefootballnm.objects.competitions.NationsCup2022;
import pl.mkrstudio.truefootballnm.objects.competitions.NationsCup2024;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthAfricaCup2022;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCupQ;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCupQ2018;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCupQ2021;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCupQ2022;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCup2022;

/* loaded from: classes.dex */
public class UserData extends MultiDexApplication {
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
    byte recoveryLevel = 5;
    byte medicalServicesLevel = 5;
    List<Interview> interviews = new ArrayList();
    List<Journalist> journalists = new ArrayList();
    List<Player> playersTransferredThisYear = new ArrayList();
    boolean automaticFriendlyArranges = true;
    List<FriendlyProposal> friendlyProposals = new ArrayList();
    List<Stadium> removedStadiums = new ArrayList();
    List<Trophy> trophies = new ArrayList();
    boolean gameOver = false;
    List<YearRank> highestRanks = new ArrayList();
    List<YearRank> lowestRanks = new ArrayList();
    boolean randomNames = false;
    List<JobOffer> jobOffers = new ArrayList();
    List other = new ArrayList();
    public List<String> daysWeeksZone1 = new ArrayList();
    public List<String> daysWeeksZone2 = new ArrayList();
    public List<String> daysWeeksZone3 = new ArrayList();
    public List<String> daysWeeksZone4 = new ArrayList();
    public List<String> daysWeeksZone5 = new ArrayList();
    public List<String> daysWeeksZone6 = new ArrayList();

    public void copyData(UserDataSerializable ud, Context ctx) {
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
        List other = ud.getOther();
        this.other = other;
        if (other.isEmpty()) {
            initU21Team(ctx, true);
        }
        if (this.other.size() == 1) {
            this.other.add(new ArrayList());
        }
        removePlayersWithWrongNationality();
        if (this.chosenCountry.getFutureStadiums().size() < 50) {
            generateFutureStadiums(this.chosenCountry);
        }
    }

    private void removePlayersWithWrongNationality() {
        ArrayList arrayList = new ArrayList();
        for (Player player : this.chosenCountry.getPlayers()) {
            if (player.getNationality() != this.chosenCountry) {
                arrayList.add(player);
            }
        }
        this.chosenCountry.getPlayers().removeAll(arrayList);
        arrayList.clear();
        for (Player player2 : this.chosenCountry.getNationalTeam().getPlayers()) {
            if (player2.getNationality() != this.chosenCountry) {
                arrayList.add(player2);
            }
        }
        this.chosenCountry.getNationalTeam().getPlayers().removeAll(arrayList);
        arrayList.clear();
        for (Player player3 : getU21Team()) {
            if (player3.getNationality() != this.chosenCountry) {
                arrayList.add(player3);
            }
        }
        getU21Team().removeAll(arrayList);
        arrayList.clear();
    }

    public void init(InitialGameData igd, Country chosenCountry, Context context, boolean randomNames) {
        List list;
        DataBaseHelper dataBaseHelper;
        this.version = "5.0";
        boolean z = chosenCountry.getContinent().getId() == 4;
        this.id = AchievementHelper.randomString(10);
        this.chosenCountry = chosenCountry;
        this.zones = igd.getZones();
        this.countries = igd.getCountries();
        Time time = new Time();
        this.time = time;
        time.init(z);
        this.competitions = new ArrayList();
        this.archivedMatches = new ArrayList();
        this.friendlies = new ArrayList();
        this.messages = new ArrayList();
        this.futureMessages = new ArrayList();
        this.selectionsMade = false;
        this.currentMatches = new ArrayList();
        this.federationConfidence = (byte) 50;
        this.fansConfidence = (byte) 50;
        this.previousMatches = new ArrayList();
        this.ECQualifiedTeams = new ArrayList();
        this.ACQualifiedTeams = new ArrayList();
        this.carribeanCupQualifiedTeams = new ArrayList();
        this.americaCupQualifiedTeams = new ArrayList();
        this.carribeanCupTitleHolders = null;
        this.oceaniaCupQualifiedTeam = null;
        this.oceaniaWCQQualifiedTeams = new ArrayList();
        this.oceaniaWCQPlayoffTeam = null;
        this.southAmericaWCQPlayoffTeam = null;
        this.northAmericaWCQPlayoffTeam = null;
        this.asiaWCQPlayoffTeam = null;
        this.europeWCQualifiedTeams = new ArrayList();
        this.asiaWCQualifiedTeams = new ArrayList();
        this.africaWCQualifiedTeams = new ArrayList();
        this.southAmericaWCQualifiedTeams = new ArrayList();
        this.northAmericaWCQualifiedTeams = new ArrayList();
        this.playoffsWCQualifiedTeams = new ArrayList();
        this.intercontinentalCupQualifiedTeamFromWorldCup = null;
        this.intercontinentalCupQualifiedEuropeanTeam = null;
        this.intercontinentalCupQualifiedAfricanTeam = null;
        this.intercontinentalCupQualifiedAsianTeam = null;
        this.intercontinentalCupQualifiedSouthAmericanTeam = null;
        this.intercontinentalCupQualifiedNorthAmericanTeam = null;
        this.intercontinentalCupQualifiedOceanianTeam = null;
        this.hosts = new HashMap();
        this.rankingCurrentChanges = new HashMap();
        this.rankingPlaceChanges = new HashMap();
        this.rankingScoreChanges = new HashMap();
        this.currentMatch = null;
        this.currentMatchGoal = null;
        this.currentCompetitionGoal = null;
        this.asianCupQualifiedTeams = new ArrayList();
        this.asianChallengeCupQualifiedTeams = new ArrayList();
        this.asianEmergingCountries = new ArrayList();
        this.availableWeeksForZones = new ArrayList();
        this.naturalizedPlayers = new ArrayList();
        this.interviews = new ArrayList();
        this.playersTransferredThisYear = new ArrayList();
        this.automaticFriendlyArranges = false;
        this.friendlyProposals = new ArrayList();
        this.removedStadiums = new ArrayList();
        this.trophies = new ArrayList();
        this.gameOver = false;
        this.highestRanks = new ArrayList();
        this.lowestRanks = new ArrayList();
        this.randomNames = randomNames;
        this.jobOffers = new ArrayList();
        this.other = new ArrayList();
        DataBaseHelper dataBaseHelper2 = new DataBaseHelper(context, null);
        try {
            dataBaseHelper2.copyDataBase();
        } catch (IOException e) {
            e.printStackTrace();
        }
        dataBaseHelper2.open();
        dataBaseHelper2.addStadiumsToCountries(this.countries);
        generateFutureStadiums(chosenCountry);
        dataBaseHelper2.addClubsToCountries(this.countries);
        dataBaseHelper2.addRegionalBelongingsToCountries(this.countries, this.zones);
        if (!this.randomNames) {
            this.editedData = new EditedData("edited_data", context, this.countries, PositionHelper.getAllPositions());
        } else {
            this.editedData = new EditedData();
        }
        PlayerGenerator.generatePlayersForCountry(dataBaseHelper2, chosenCountry, context, 50, Skill.MEDIUM, this.zones, true, this.editedData, this.randomNames);
        PlayerGenerator.generatePlayersForCountry(dataBaseHelper2, chosenCountry, context, 55, Skill.TOP, this.zones, true, this.editedData, this.randomNames);
        chosenCountry.setGenerationStage((byte) 3);
        DataBaseHelper dataBaseHelper3 = dataBaseHelper2;
        this.journalists = PlayerGenerator.generateJournalists(dataBaseHelper3, chosenCountry, context, 6);
        List asList = Arrays.asList("BRA", "ESP", "GER", "ARG", "NED", "ITA", "ENG", "FRA", "POR", "RUS", "UKR", "CRO", "BEL", "SWE", "CIV", "URU", "COL");
        Iterator<Country> it = this.countries.iterator();
        while (it.hasNext()) {
            Country next = it.next();
            if (asList.contains(next.getCode()) && next.getGenerationStage() == 0) {
                list = asList;
                dataBaseHelper = dataBaseHelper3;
                PlayerGenerator.generatePlayersForCountry(dataBaseHelper3, next, context, 25, Skill.TOP, this.zones, next == chosenCountry, this.editedData, this.randomNames);
                next.setGenerationStage((byte) 1);
            } else {
                list = asList;
                dataBaseHelper = dataBaseHelper3;
            }
            asList = list;
            dataBaseHelper3 = dataBaseHelper;
        }
        dataBaseHelper3.close();
        chosenCountry.getNationalTeam().makeSelections();
        chosenCountry.getNationalTeam().makeStartingLineup(null, chosenCountry.getNationalTeam().getTactics());
        initU21Team(context, true);
        this.other.add(new ArrayList());
        initAvailableWeeksForZones();
        addKnownHosts();
        this.messages.add(MessageHelper.buildChairmanStartingMessage(this.time.getDateString()));
        if (chosenCountry.getCode().equals("ENG") || chosenCountry.getCode().equals("ITA")) {
            chosenCountry.getNationalTeam().setTactics(Tactics.USER_TACTICS_442);
        } else {
            chosenCountry.getNationalTeam().setTactics(Tactics.USER_TACTICS_451);
        }
        WorldCup2022 worldCup2022 = new WorldCup2022(this.time.getYear(), getHost("WORLD_CUP", this.time.getYear()));
        worldCup2022.draw(this, this.time.getYear());
        this.competitions.add(worldCup2022);
        NationsCup2022 nationsCup2022 = new NationsCup2022(this.time.getYear());
        nationsCup2022.draw(this, this.time.getYear());
        getCompetitions().add(nationsCup2022);
        AmericaNationsCup2022 americaNationsCup2022 = new AmericaNationsCup2022(this.time.getYear());
        americaNationsCup2022.draw(this, this.time.getYear());
        getCompetitions().add(americaNationsCup2022);
        AfricaCupQ2022 africaCupQ2022 = new AfricaCupQ2022(this.time.getYear(), getHost("AFRICA_CUP", 2024));
        africaCupQ2022.draw(getHost("AFRICA_CUP", 2024), this);
        getCompetitions().add(africaCupQ2022);
        SouthAfricaCup2022 southAfricaCup2022 = new SouthAfricaCup2022(this.time.getYear(), getHost("SOUTH_AFRICA_CUP", 2022));
        southAfricaCup2022.draw(this, 2022);
        getCompetitions().add(southAfricaCup2022);
        SouthEastAsiaCupQ2022 southEastAsiaCupQ2022 = new SouthEastAsiaCupQ2022(this.time.getYear());
        southEastAsiaCupQ2022.draw(this, this.time.getYear());
        getCompetitions().add(southEastAsiaCupQ2022);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("JPN").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("SYR").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("QAT").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("KOR").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("AUS").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("IRN").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("KSA").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("UAE").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("CHN").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("IRQ").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("OMA").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("VIE").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("LIB").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("PLE").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("UZB").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("THA").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("IND").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("HKG").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("TJK").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("KGZ").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("BHR").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("MAS").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("JOR").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("IDN").getNationalTeam());
        setAsianCupQualifiedTeams(arrayList);
        EventLauncher.arrangeFriendlies(44, 4, 31, this, context);
        EventLauncher.arrangeFriendlies(52, 4, 38, this, context);
        Random random = new Random();
        Calendar copyCalendar = this.time.copyCalendar();
        copyCalendar.add(5, random.nextInt(3) + 3);
        Interview interview = new Interview(Time.getDate(copyCalendar), this.journalists.get(0), new ArrayList(), new ArrayList());
        interview.getQuestions().add(new InterviewQuestion("firstPlansQuestion", null));
        Player player = null;
        for (Player player2 : chosenCountry.getNationalTeam().getPlayers()) {
            if (player == null || player.getSkill() < player2.getSkill()) {
                player = player2;
            }
        }
        interview.getQuestions().add(new InterviewQuestion("starPlayerQuestion", player));
        this.interviews.add(interview);
        Collections.sort(this.countries, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.1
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
        this.highestRanks.add(new YearRank(this.time.getYear(), this.countries.indexOf(chosenCountry) + 1));
        this.lowestRanks.add(new YearRank(this.time.getYear(), this.countries.indexOf(chosenCountry) + 1));
    }

    public void changeTeam(Country newCountry, Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator<Player> it = this.chosenCountry.getPlayers().iterator();
        while (it.hasNext()) {
            arrayList.add(PlayerGenerator.convertToPlayer((CompletePlayer) it.next()));
        }
        this.chosenCountry.getPlayers().clear();
        this.chosenCountry.getPlayers().addAll(arrayList);
        arrayList.clear();
        Iterator<Player> it2 = this.chosenCountry.getNationalTeam().getPlayers().iterator();
        while (it2.hasNext()) {
            arrayList.add(PlayerGenerator.convertToPlayer((CompletePlayer) it2.next()));
        }
        this.chosenCountry.getNationalTeam().getPlayers().clear();
        this.chosenCountry.getNationalTeam().getPlayers().addAll(arrayList);
        arrayList.clear();
        this.chosenCountry = newCountry;
        ArrayList arrayList2 = new ArrayList();
        Iterator<Player> it3 = this.chosenCountry.getPlayers().iterator();
        while (it3.hasNext()) {
            arrayList2.add(PlayerGenerator.convertToCompletePlayer(it3.next(), this.zones));
        }
        this.chosenCountry.getPlayers().clear();
        this.chosenCountry.getPlayers().addAll(arrayList2);
        arrayList2.clear();
        Iterator<Player> it4 = this.chosenCountry.getNationalTeam().getPlayers().iterator();
        while (it4.hasNext()) {
            arrayList2.add(PlayerGenerator.convertToCompletePlayer(it4.next(), this.zones));
        }
        this.chosenCountry.getNationalTeam().getPlayers().clear();
        this.chosenCountry.getNationalTeam().getPlayers().addAll(arrayList2);
        arrayList2.clear();
        if (this.chosenCountry.getFutureStadiums().size() < 50) {
            generateFutureStadiums(this.chosenCountry);
        }
        this.archivedMatches = new ArrayList();
        this.friendlies = new ArrayList();
        this.messages = new ArrayList();
        this.futureMessages = new ArrayList();
        this.selectionsMade = false;
        this.currentMatches = new ArrayList();
        this.federationConfidence = (byte) 50;
        this.fansConfidence = (byte) 50;
        this.previousMatches = new ArrayList();
        Player player = null;
        this.currentMatch = null;
        this.currentMatchGoal = null;
        this.currentCompetitionGoal = null;
        this.naturalizedPlayers = new ArrayList();
        this.interviews = new ArrayList();
        this.playersTransferredThisYear = new ArrayList();
        this.automaticFriendlyArranges = false;
        this.friendlyProposals = new ArrayList();
        this.removedStadiums = new ArrayList();
        this.trophies = new ArrayList();
        this.gameOver = false;
        this.highestRanks = new ArrayList();
        this.lowestRanks = new ArrayList();
        this.randomNames = this.randomNames;
        this.jobOffers = new ArrayList();
        DataBaseHelper dataBaseHelper = new DataBaseHelper(context, null);
        try {
            dataBaseHelper.copyDataBase();
        } catch (IOException e) {
            e.printStackTrace();
        }
        dataBaseHelper.open();
        if (this.chosenCountry.getGenerationStage() == 0) {
            PlayerGenerator.generatePlayersForCountry(dataBaseHelper, this.chosenCountry, context, 30, Skill.WEAK, this.zones, true, this.editedData, this.randomNames);
            PlayerGenerator.generatePlayersForCountry(dataBaseHelper, this.chosenCountry, context, 50, Skill.MEDIUM, this.zones, true, this.editedData, this.randomNames);
            PlayerGenerator.generatePlayersForCountry(dataBaseHelper, this.chosenCountry, context, 25, Skill.TOP, this.zones, true, this.editedData, this.randomNames);
        } else if (this.chosenCountry.getGenerationStage() == 1) {
            PlayerGenerator.generatePlayersForCountry(dataBaseHelper, this.chosenCountry, context, 30, Skill.WEAK, this.zones, true, this.editedData, this.randomNames);
            PlayerGenerator.generatePlayersForCountry(dataBaseHelper, this.chosenCountry, context, 50, Skill.MEDIUM, this.zones, true, this.editedData, this.randomNames);
        }
        this.chosenCountry.setGenerationStage((byte) 3);
        this.journalists = PlayerGenerator.generateJournalists(dataBaseHelper, this.chosenCountry, context, 6);
        dataBaseHelper.close();
        this.chosenCountry.getNationalTeam().makeSelections();
        this.chosenCountry.getNationalTeam().makeStartingLineup(null, this.chosenCountry.getNationalTeam().getTactics());
        initU21Team(context, true);
        if (this.other.size() > 1) {
            this.other.set(1, new ArrayList());
        }
        this.messages.add(MessageHelper.buildChairmanStartingMessage(this.time.getDateString()));
        if (this.chosenCountry.getCode().equals("ENG") || this.chosenCountry.getCode().equals("ITA")) {
            this.chosenCountry.getNationalTeam().setTactics(Tactics.USER_TACTICS_442);
        } else {
            this.chosenCountry.getNationalTeam().setTactics(Tactics.USER_TACTICS_451);
        }
        Interview interview = new Interview(this.time.getDateString(), this.journalists.get(0), new ArrayList(), new ArrayList());
        interview.getQuestions().add(new InterviewQuestion("firstPlansQuestion", null));
        for (Player player2 : this.chosenCountry.getNationalTeam().getPlayers()) {
            if (player == null || player.getSkill() < player2.getSkill()) {
                player = player2;
            }
        }
        interview.getQuestions().add(new InterviewQuestion("starPlayerQuestion", player));
        this.interviews.add(interview);
        Collections.sort(this.countries, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.2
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
        this.highestRanks.add(new YearRank(this.time.getYear(), this.countries.indexOf(this.chosenCountry) + 1));
        this.lowestRanks.add(new YearRank(this.time.getYear(), this.countries.indexOf(this.chosenCountry) + 1));
    }

    public List<Match> getNextMatches(Team nationalTeam, int howMany) {
        ArrayList arrayList = new ArrayList();
        for (Competition competition : this.competitions) {
            if (competition.hasGroupPhase1()) {
                Iterator<Group> it = competition.getGroupPhase1().iterator();
                while (it.hasNext()) {
                    Iterator<Week> it2 = it.next().getWeeks().iterator();
                    while (it2.hasNext()) {
                        for (Match match : it2.next().getMatches()) {
                            if (match.getHomeResult() == -1 && match.getAwayResult() == -1 && (match.getHomeTeam().equals(nationalTeam) || match.getAwayTeam().equals(nationalTeam))) {
                                arrayList.add(match);
                            }
                        }
                    }
                }
            }
            if (competition.hasGroupPhase2()) {
                Iterator<Group> it3 = competition.getGroupPhase2().iterator();
                while (it3.hasNext()) {
                    Iterator<Week> it4 = it3.next().getWeeks().iterator();
                    while (it4.hasNext()) {
                        for (Match match2 : it4.next().getMatches()) {
                            if (match2.getHomeResult() == -1 && match2.getAwayResult() == -1 && (match2.getHomeTeam().equals(nationalTeam) || match2.getAwayTeam().equals(nationalTeam))) {
                                arrayList.add(match2);
                            }
                        }
                    }
                }
            }
            if (competition.hasGroupPhase3()) {
                Iterator<Group> it5 = competition.getGroupPhase3().iterator();
                while (it5.hasNext()) {
                    Iterator<Week> it6 = it5.next().getWeeks().iterator();
                    while (it6.hasNext()) {
                        for (Match match3 : it6.next().getMatches()) {
                            if (match3.getHomeResult() == -1 && match3.getAwayResult() == -1 && (match3.getHomeTeam().equals(nationalTeam) || match3.getAwayTeam().equals(nationalTeam))) {
                                arrayList.add(match3);
                            }
                        }
                    }
                }
            }
            if (competition.hasKnockoutPhase0()) {
                Iterator<Week> it7 = competition.getKnockoutPhase0().iterator();
                while (it7.hasNext()) {
                    for (Match match4 : it7.next().getMatches()) {
                        if (match4.getHomeResult() == -1 && match4.getAwayResult() == -1 && (match4.getHomeTeam().equals(nationalTeam) || match4.getAwayTeam().equals(nationalTeam))) {
                            arrayList.add(match4);
                        }
                    }
                }
            }
            if (competition.hasKnockoutPhase1()) {
                Iterator<Week> it8 = competition.getKnockoutPhase1().iterator();
                while (it8.hasNext()) {
                    for (Match match5 : it8.next().getMatches()) {
                        if (match5.getHomeResult() == -1 && match5.getAwayResult() == -1) {
                            try {
                                if (match5.getHomeTeam().equals(nationalTeam) || match5.getAwayTeam().equals(nationalTeam)) {
                                    arrayList.add(match5);
                                }
                            } catch (Exception unused) {
                                System.out.println(match5);
                            }
                        }
                    }
                }
            }
            if (competition.hasKnockoutPhase2()) {
                Iterator<Week> it9 = competition.getKnockoutPhase2().iterator();
                while (it9.hasNext()) {
                    for (Match match6 : it9.next().getMatches()) {
                        if (match6.getHomeResult() == -1 && match6.getAwayResult() == -1 && (match6.getHomeTeam().equals(nationalTeam) || match6.getAwayTeam().equals(nationalTeam))) {
                            arrayList.add(match6);
                        }
                    }
                }
            }
        }
        for (Match match7 : this.friendlies) {
            if (match7.getHomeResult() == -1 && match7.getAwayResult() == -1 && (match7.getHomeTeam().equals(nationalTeam) || match7.getAwayTeam().equals(nationalTeam))) {
                arrayList.add(match7);
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.3
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                return ((Match) o1).getDate().compareTo(((Match) o2).getDate());
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < howMany; i++) {
            if (arrayList.size() > i) {
                arrayList2.add((Match) arrayList.get(i));
            }
        }
        return arrayList2;
    }

    void answerFriendlyProposals(Context context) {
        int i;
        Match match;
        ArrayList arrayList = new ArrayList();
        for (FriendlyProposal friendlyProposal : this.friendlyProposals) {
            friendlyProposal.setDaysToResponse((byte) (friendlyProposal.getDaysToResponse() - 1));
            if (friendlyProposal.getDaysToResponse() == 0) {
                arrayList.add(friendlyProposal);
                Random random = new Random();
                if (this.chosenCountry.getContinent() == friendlyProposal.getRival().getContinent()) {
                    i = Math.abs(this.chosenCountry.getSkill() - friendlyProposal.getRival().getSkill()) <= 2.0f ? 75 : this.chosenCountry.getSkill() - friendlyProposal.getRival().getSkill() > 2.0f ? 85 : friendlyProposal.getRival().getSkill() - this.chosenCountry.getSkill() > 6.0f ? 20 : friendlyProposal.getRival().getSkill() - this.chosenCountry.getSkill() > 4.0f ? 40 : friendlyProposal.getRival().getSkill() - this.chosenCountry.getSkill() > 2.0f ? 60 : 50;
                    if (friendlyProposal.isHome()) {
                        i -= 25;
                    }
                } else {
                    i = Math.abs(this.chosenCountry.getSkill() - friendlyProposal.getRival().getSkill()) <= 2.0f ? 55 : 15;
                    if (friendlyProposal.isHome()) {
                        i -= 30;
                    }
                }
                if (i < 5) {
                    i = 5;
                }
                if (random.nextInt(100) < i) {
                    AchievementHelper.setAchievementResult(3, 1, context);
                    if (friendlyProposal.isHome()) {
                        match = new Match(this.chosenCountry.getNationalTeam(), friendlyProposal.getRival().getNationalTeam(), null);
                    } else {
                        match = new Match(friendlyProposal.getRival().getNationalTeam(), this.chosenCountry.getNationalTeam(), null);
                    }
                    match.setDayWeekAndYear(4, friendlyProposal.getWeek(), friendlyProposal.getYear());
                    match.setVenue(match.getHomeTeam().getCountry().getStadiumForFriendlyMatch(match.getAwayTeam()));
                    this.friendlies.add(match);
                    this.messages.add(MessageHelper.buildFriendlyMatchArticle(this.time.getDateString(), match, context));
                } else {
                    this.availableWeeksForZones.get(this.chosenCountry.getContinent().getId() - 1).add(Integer.valueOf(friendlyProposal.getWeek()));
                    this.messages.add(MessageHelper.buildFriendlyProposalRejectedArticle(this.time.getDateString(), friendlyProposal.getRival(), this.chosenCountry, context));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.friendlyProposals.remove((FriendlyProposal) it.next());
        }
    }

    boolean canU21MatchBePlayed() {
        List list = this.other;
        if (list == null || list.size() < 2) {
            return false;
        }
        List list2 = (List) this.other.get(1);
        if (list2.isEmpty()) {
            return true;
        }
        try {
            U21Match u21Match = (U21Match) list2.get(list2.size() - 1);
            Calendar copyCalendar = this.time.copyCalendar();
            for (int i = 0; i < 3; i++) {
                copyCalendar.add(6, -1);
                if (Time.getDate(copyCalendar).equals(u21Match.getDate())) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    void playU21Matches() {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (Player player : (List) this.other.get(0)) {
            if (player.getFirstPosition() == Position.GK) {
                i++;
            }
            if (player.getFirstPosition() == Position.LB || player.getFirstPosition() == Position.CB || player.getFirstPosition() == Position.RB || player.getFirstPosition() == Position.SW || player.getFirstPosition() == Position.LWB || player.getFirstPosition() == Position.RWB) {
                i2++;
            }
            if (player.getFirstPosition() == Position.DM || player.getFirstPosition() == Position.CM || player.getFirstPosition() == Position.AM || player.getFirstPosition() == Position.LM || player.getFirstPosition() == Position.RM || player.getFirstPosition() == Position.LW || player.getFirstPosition() == Position.RW) {
                i3++;
            }
            if (player.getFirstPosition() == Position.CF) {
                i4++;
            }
        }
        if (i < 1 || i2 < 5 || i3 < 5 || i4 < 2 || !canU21MatchBePlayed()) {
            return;
        }
        Random random = new Random();
        if (random.nextInt(45) == 0) {
            getU21Matches().add(generateU21Match(random));
            if (getU21Matches().size() > 50) {
                getU21Matches().remove(0);
            }
        }
    }

    List<Player> generateSquadForU21Match() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 11; i++) {
            Player player = null;
            byte b = 0;
            for (Player player2 : (List) this.other.get(0)) {
                if (!player2.isInjured() && !arrayList.contains(player2) && player2.getSkill(Tactics.AI_TACTICS_451.getFormation().getPositions()[i]) > b) {
                    b = player2.getSkill(Tactics.AI_TACTICS_451.getFormation().getPositions()[i]);
                    player = player2;
                }
            }
            if (player != null) {
                arrayList.add(player);
            }
        }
        return arrayList;
    }

    U21Match generateU21Match(Random random) {
        Random random2;
        U21Match u21Match;
        List<Player> list;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Zone.getZoneWithId(this.chosenCountry.getContinent().getId(), this.zones).getCountries());
        arrayList.remove(this.chosenCountry);
        Country country = (Country) arrayList.get(random.nextInt(arrayList.size()));
        U21Match u21Match2 = new U21Match();
        u21Match2.setDate(this.time.getDateString());
        boolean nextBoolean = random.nextBoolean();
        u21Match2.setHomeTeamCode(nextBoolean ? this.chosenCountry.getCode() : country.getCode());
        u21Match2.setAwayTeamCode(nextBoolean ? country.getCode() : this.chosenCountry.getCode());
        List<Player> generateSquadForU21Match = generateSquadForU21Match();
        float f = 0.0f;
        while (generateSquadForU21Match.iterator().hasNext()) {
            f += r7.next().getSkill();
        }
        float f2 = f / 11.0f;
        float skill = (country.getSkill() * 10.0f) - 20.0f;
        if (skill < 1.0f) {
            skill = random.nextInt(10);
        }
        float f3 = nextBoolean ? f2 : skill;
        if (nextBoolean) {
            f2 = skill;
        }
        int[] iArr = {80, 50, 40, 30, 20, 10, 0};
        int[][] iArr2 = {new int[]{8, 22, 15, 5, 0, 0, 0, 0, 0}, new int[]{2, 11, 28, 7, 1, 1, 0, 0, 0}, new int[]{0, 6, 29, 12, 2, 1, 0, 0, 0}, new int[]{0, 4, 18, 21, 5, 2, 0, 0, 0}, new int[]{0, 2, 10, 25, 9, 4, 0, 0, 0}, new int[]{0, 0, 4, 26, 12, 8, 0, 0, 0}, new int[]{0, 0, 4, 13, 16, 13, 4, 0, 0}};
        int[] iArr3 = {59, 20, 7, 6, 2, 3, 1, 2};
        int[] iArr4 = {9, 10, 10, 9, 12, 11, 13, 11};
        int[] iArr5 = {0, 0, 1, 1, 0, 0, 0, 1};
        int[] iArr6 = {59, 20, 7, 6, 2, 3, 1, 2};
        int[] iArr7 = {5, 6, 6, 7, 7, 8, 8, 9};
        int[] iArr8 = {0, 0, 1, 0, 1, 0, 1, 0};
        int[] iArr9 = {47, 30, 14, 5, 3, 1};
        int[] iArr10 = {3, 4, 4, 5, 5, 6};
        List<Player> list2 = generateSquadForU21Match;
        int[] iArr11 = {0, 0, 1, 1, 2, 2};
        int[] iArr12 = {32, 27, 21, 8, 6, 4, 1, 1};
        int[] iArr13 = {1, 2, 2, 3, 3, 4, 4, 5};
        int[] iArr14 = {0, 0, 1, 1, 2, 2, 3, 3};
        float f4 = f2;
        float f5 = f3;
        int[][] iArr15 = {iArr3, iArr6, iArr9, iArr12, new int[]{41, 35, 17, 6, 1}, iArr12, iArr9, iArr6, iArr3};
        int[][] iArr16 = {iArr4, iArr7, iArr10, iArr13, new int[]{1, 0, 2, 3, 4}, iArr14, iArr11, iArr8, iArr5};
        int[][] iArr17 = {iArr5, iArr8, iArr11, iArr14, new int[]{1, 0, 2, 3, 4}, iArr13, iArr10, iArr7, iArr4};
        int abs = Math.abs(((int) f5) - ((int) f4));
        int i = 0;
        while (true) {
            if (i >= 7) {
                random2 = random;
                break;
            }
            if (abs >= iArr[i]) {
                random2 = random;
                int nextInt = random2.nextInt(50);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i2 >= 9) {
                        break;
                    }
                    i3 += iArr2[i][i2];
                    if (i3 > nextInt) {
                        int nextInt2 = random2.nextInt(100);
                        int i4 = 0;
                        for (int i5 = 0; i5 < iArr15[i2].length; i5++) {
                            i4 += iArr15[i2][i5];
                            if (i4 > nextInt2) {
                                if (f5 > f4) {
                                    u21Match = u21Match2;
                                    u21Match.setHomeResult((byte) iArr16[i2][i5]);
                                    u21Match.setAwayResult((byte) iArr17[i2][i5]);
                                } else {
                                    u21Match = u21Match2;
                                    u21Match.setHomeResult((byte) iArr17[i2][i5]);
                                    u21Match.setAwayResult((byte) iArr16[i2][i5]);
                                }
                            }
                        }
                    } else {
                        i2++;
                    }
                }
            } else {
                i++;
            }
        }
        u21Match = u21Match2;
        Iterator<Player> it = list2.iterator();
        while (it.hasNext()) {
            u21Match.getUserPlayerList().add(it.next().getName());
        }
        int[] iArr18 = {0, 2, 1, 1, 2, 4, 4, 7, 7, 7, 12};
        int i6 = 0;
        while (true) {
            if (i6 >= (nextBoolean ? u21Match.getHomeResult() : u21Match.getAwayResult())) {
                return u21Match;
            }
            int nextInt3 = random2.nextInt(47);
            int i7 = 0;
            int i8 = 0;
            while (i7 < 11) {
                i8 += iArr18[i7];
                if (i8 > nextInt3) {
                    list = list2;
                    u21Match.getUserGoalScorers().add(list.get(i7).getName());
                    i8 = Integer.MIN_VALUE;
                } else {
                    list = list2;
                }
                i7++;
                list2 = list;
            }
            i6++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:365:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x08a9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<Object> nextDay(Context context, boolean afterMatch) {
        boolean z;
        DataBaseHelper dataBaseHelper;
        int i;
        int i2;
        int i3;
        int rankingPoints;
        boolean z2;
        Match match;
        Player player;
        Match match2;
        new Date();
        List list = this.other;
        if (list != null && !list.isEmpty()) {
            playU21Matches();
        }
        answerFriendlyProposals(context);
        ArrayList arrayList = new ArrayList();
        List<Match> todayMatches = getTodayMatches();
        boolean z3 = false;
        for (Match match3 : todayMatches) {
            if (match3.isImportant(this.chosenCountry) && (match3.getHomeTeam().getCountry().getGenerationStage() == 0 || match3.getAwayTeam().getCountry().getGenerationStage() == 0)) {
                z3 = true;
            }
        }
        Random random = new Random();
        if (random.nextInt(365) == 0) {
            z3 = true;
            z = true;
        } else {
            z = false;
        }
        boolean z4 = this.time.getDateString().contains("12.31") ? true : z3;
        Player player2 = null;
        if (z4) {
            DataBaseHelper dataBaseHelper2 = new DataBaseHelper(context, null);
            try {
                dataBaseHelper2.copyDataBase();
            } catch (IOException e) {
                e.printStackTrace();
            }
            dataBaseHelper2.open();
            dataBaseHelper = dataBaseHelper2;
        } else {
            dataBaseHelper = null;
        }
        if (z) {
            Country country = this.chosenCountry;
            List<Object> generatePlayerToNaturalize = PlayerGenerator.generatePlayerToNaturalize(dataBaseHelper, country, country.getContinent().getCountries(), this.zones);
            Interview interview = new Interview(this.time.getDateString(), (Player) generatePlayerToNaturalize.get(0), new ArrayList(), new ArrayList());
            interview.getQuestions().add(new InterviewQuestion("playerToNaturalizeGreeting", generatePlayerToNaturalize));
            this.interviews.add(interview);
        }
        Iterator<Match> it = todayMatches.iterator();
        while (true) {
            i = 7;
            if (!it.hasNext()) {
                break;
            }
            Match next = it.next();
            if (next.getHomeTeam() == this.chosenCountry.getNationalTeam() || next.getAwayTeam() == this.chosenCountry.getNationalTeam()) {
                match = next;
                player = player2;
                arrayList.add(match);
                if (!this.currentMatches.isEmpty()) {
                    this.currentMatches.remove(match);
                    if (this.currentMatches.isEmpty()) {
                        this.selectionsMade = false;
                    }
                }
            } else {
                if (next.isImportant(this.chosenCountry)) {
                    if (next.getHomeTeam().getCountry().getGenerationStage() == 0) {
                        match2 = next;
                        player = null;
                        PlayerGenerator.generatePlayersForCountry(dataBaseHelper, next.getHomeTeam().getCountry(), context, 30, Skill.TOP, this.zones, false, this.editedData, this.randomNames);
                        match2.getHomeTeam().getCountry().setGenerationStage((byte) 1);
                    } else {
                        match2 = next;
                        player = player2;
                    }
                    if (match2.getAwayTeam().getCountry().getGenerationStage() == 0) {
                        PlayerGenerator.generatePlayersForCountry(dataBaseHelper, match2.getAwayTeam().getCountry(), context, 30, Skill.TOP, this.zones, false, this.editedData, this.randomNames);
                        match2.getAwayTeam().getCountry().setGenerationStage((byte) 1);
                    }
                    match2.getHomeTeam().makeSelections();
                    match2.getHomeTeam().makeStartingLineup(match2.getCompetition(), match2.getHomeTeam().getTactics());
                    match2.getAwayTeam().makeSelections();
                    match2.getAwayTeam().makeStartingLineup(match2.getCompetition(), match2.getAwayTeam().getTactics());
                    match = match2;
                } else {
                    player = player2;
                    match = next;
                }
                match.simulateMatch(this);
            }
            if (match.getHomeTeam() == this.chosenCountry.getNationalTeam() || match.getAwayTeam() == this.chosenCountry.getNationalTeam()) {
                this.previousMatches.add(match);
                if (this.previousMatches.size() > 3) {
                    this.previousMatches.remove(0);
                }
                if (match.getCompetition() == null && match.getDay() == 4 && (match.getWeek() == 3 || match.getWeek() == 7 || match.getWeek() == 8 || match.getWeek() == 18 || match.getWeek() == 32 || match.getWeek() == 33)) {
                    this.availableWeeksForZones.get(this.chosenCountry.getContinent().getId() - 1).add(Integer.valueOf(match.getWeek()));
                    Collections.sort(this.availableWeeksForZones.get(this.chosenCountry.getContinent().getId() - 1));
                }
            }
            addRankingChanges(match);
            if (match.getCompetition() == null && match.getHomeTeam() != this.chosenCountry.getNationalTeam() && match.getAwayTeam() != this.chosenCountry.getNationalTeam()) {
                this.friendlies.remove(match);
            }
            player2 = player;
        }
        Player player3 = player2;
        Iterator<Event> it2 = this.time.getTodayEvents().iterator();
        while (it2.hasNext()) {
            Object executeEvent = EventLauncher.executeEvent(it2.next(), this, context);
            if (executeEvent != null) {
                arrayList.add(executeEvent);
            }
        }
        for (Interview interview2 : this.interviews) {
            if (interview2.getDate().equals(this.time.getDateString())) {
                arrayList.add(interview2);
            }
        }
        List<Match> nextMatches = getNextMatches(getChosenCountry().getNationalTeam(), 8);
        for (Match match4 : nextMatches) {
            if (match4.getCompetition() == null) {
                Calendar calendar = Time.getCalendar(match4.getDay(), match4.getWeek(), match4.getYear());
                for (Match match5 : nextMatches) {
                    if (match4 != match5 && areCalendarsColliding(calendar, Time.getCalendar(match5.getDay(), match5.getWeek(), match5.getYear())) && this.friendlies.contains(match4)) {
                        this.friendlies.remove(match4);
                    }
                }
            }
        }
        for (Match match6 : nextMatches) {
            if (match6.getCompetition() != null && match6.getCompetition().getType() == CompetitionType.WORLD_CUP_QUALIFICATION) {
                for (Match match7 : nextMatches) {
                    if (match6 != match7 && match7.getCompetition() != null && match7.getCompetition().getType() != CompetitionType.WORLD_CUP_QUALIFICATION && match7.getDate().equals(match6.getDate())) {
                        match6.setWeek((byte) (match6.getWeek() + 1));
                    }
                }
            }
        }
        if (!this.selectionsMade) {
            List<Match> incomingMatches = getIncomingMatches();
            ArrayList arrayList2 = new ArrayList();
            for (Match match8 : incomingMatches) {
                if (match8.getCompetition() != null && (match8.getCompetition().getType() == CompetitionType.CONTINENTAL_CHAMPIONSHIP || match8.getCompetition().getType() == CompetitionType.CONTINENTAL_CUP || match8.getCompetition().getType() == CompetitionType.REGIONAL_CUP || match8.getCompetition().getType() == CompetitionType.WORLD_CUP)) {
                    arrayList2.add(match8);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                incomingMatches.remove((Match) it3.next());
            }
            if (!incomingMatches.isEmpty()) {
                arrayList.add(incomingMatches);
                for (Match match9 : incomingMatches) {
                    if (!this.currentMatches.contains(match9)) {
                        this.currentMatches.add(match9);
                    }
                }
            }
        }
        List<Match> nextMatches2 = getNextMatches(getChosenCountry().getNationalTeam(), 1);
        if (!nextMatches2.isEmpty()) {
            Calendar copyCalendar = getTime().copyCalendar();
            copyCalendar.add(5, 1);
            getTime();
            if (Time.getDate(copyCalendar).equals(nextMatches2.get(0).getDate())) {
                if (nextMatches2.get(0).getHomeTeam() == getChosenCountry().getNationalTeam()) {
                    rankingPoints = nextMatches2.get(0).getHomeTeam().getCountry().getRankingPoints() - nextMatches2.get(0).getAwayTeam().getCountry().getRankingPoints();
                    if (nextMatches2.get(0).getVenue().getCountry() == nextMatches2.get(0).getHomeTeam().getCountry()) {
                        rankingPoints += 50;
                    } else if (nextMatches2.get(0).getVenue().getCountry() == nextMatches2.get(0).getAwayTeam().getCountry()) {
                        rankingPoints -= 50;
                    }
                    z2 = true;
                } else {
                    rankingPoints = nextMatches2.get(0).getAwayTeam().getCountry().getRankingPoints() - nextMatches2.get(0).getHomeTeam().getCountry().getRankingPoints();
                    if (nextMatches2.get(0).getVenue().getCountry() == nextMatches2.get(0).getAwayTeam().getCountry()) {
                        rankingPoints += 50;
                    } else if (nextMatches2.get(0).getVenue().getCountry() == nextMatches2.get(0).getHomeTeam().getCountry()) {
                        rankingPoints -= 50;
                    }
                    z2 = false;
                }
                if (rankingPoints > 400) {
                    setCurrentMatchGoal(MatchGoal.BIG_WIN);
                } else if (rankingPoints > 100) {
                    setCurrentMatchGoal(MatchGoal.WIN);
                } else if (rankingPoints > -100) {
                    setCurrentMatchGoal(MatchGoal.DRAW);
                } else {
                    setCurrentMatchGoal(MatchGoal.SMALL_LOSS);
                }
                getMessages().add(MessageHelper.buildNextMatchGoalArticle(getTime().getDateString(), nextMatches2.get(0).getHomeTeam().getCountry().getCode(), nextMatches2.get(0).getAwayTeam().getCountry().getCode(), z2, getCurrentMatchGoal(), nextMatches2.get(0)));
            }
        }
        updatePlayers(true, context);
        if (checkJobOffers()) {
            arrayList.add(new JobOffer());
        }
        if (this.time.getCalendar().get(2) == 0 || this.time.getCalendar().get(2) == 5 || this.time.getCalendar().get(2) == 6) {
            boolean z5 = this.time.getYear() == 2018 && getVersion().equals("3.0") && (this.time.getCalendar().get(2) == 0 || this.time.getCalendar().get(2) == 1);
            boolean z6 = this.time.getYear() == 2021 && getVersion().equals("4.0") && (this.time.getCalendar().get(2) == 0 || this.time.getCalendar().get(2) == 1);
            if (!z5 && !z6) {
                makeTransfers(random, context.getSharedPreferences("settings", 0).getString("currencyName", "EUR"), context);
            }
        }
        this.time.nextDay();
        int i4 = getVersion().equals("4.0") ? 2021 : getVersion().equals("3.0") ? 2018 : getVersion().equals("2.0") ? 2016 : 2014;
        if (getVersion().equals("5.0")) {
            i4 = 2022;
        }
        if (this.time.getDateString().contains(".09.01")) {
            AchievementHelper.setAchievementResult(13, this.time.getYear() - i4, context);
            AchievementHelper.setAchievementResult(22, this.time.getYear() - i4, context);
            AchievementHelper.setAchievementResult(27, this.time.getYear() - i4, context);
            AchievementHelper.setAchievementResult(29, this.time.getYear() - i4, context);
        }
        int i5 = 50;
        if (this.time.getDateString().endsWith(".01")) {
            announceNewRanking(context);
            initU21Team(context, false);
            int i6 = (getVersion().equals("4.0") || getVersion().equals("5.0")) ? 7 : 6;
            int i7 = 1;
            while (i7 <= i6) {
                if (i7 == i) {
                    i7 = 17;
                }
                for (Country country2 : Zone.getZoneWithId(i7, this.zones).getCountries()) {
                    if (!country2.getCode().equals(this.chosenCountry.getCode())) {
                        for (Player player4 : country2.getPlayers()) {
                            int calculatePotential = calculatePotential(player4);
                            int nextInt = random.nextInt(3);
                            if (nextInt == 0) {
                                int i8 = calculatePotential > 90 ? 45 : calculatePotential > 80 ? 35 : calculatePotential > 70 ? 27 : calculatePotential > 60 ? 23 : calculatePotential > i5 ? 18 : 15;
                                if (player4.getAge() > 35) {
                                    i3 = i8 - 30;
                                } else if (player4.getAge() > 34) {
                                    i3 = i8 - 20;
                                } else if (player4.getAge() > 33) {
                                    i3 = i8 - 10;
                                } else if (player4.getAge() > 31) {
                                    i3 = i8 - 5;
                                } else if (player4.getAge() > 30) {
                                    i3 = i8 - 4;
                                } else if (player4.getAge() > 28) {
                                    i3 = i8 - 3;
                                } else if (player4.getAge() > 26) {
                                    i3 = i8 - 2;
                                } else if (player4.getAge() > 24) {
                                    i3 = i8 - 1;
                                } else {
                                    i3 = player4.getAge() > 21 ? i8 + 0 : i8 + 2;
                                }
                                if (random.nextInt(40) <= i3) {
                                    int skill = player4.getSkill() - (Math.min(9, (int) player4.getNationality().getSkill()) * 10);
                                    if (!(skill > 1 && random.nextInt(skill) != 0)) {
                                        player4.improve();
                                    }
                                }
                            } else if (nextInt == 2) {
                                if (player4.getAge() > 35) {
                                    i2 = 30;
                                } else if (player4.getAge() > 34) {
                                    i2 = 26;
                                } else {
                                    if (player4.getAge() > 33) {
                                        i2 = 20;
                                    } else if (player4.getAge() > 31) {
                                        i2 = 14;
                                    } else if (player4.getAge() > 30) {
                                        i2 = 12;
                                    } else if (player4.getAge() > 28) {
                                        i2 = 10;
                                    } else if (player4.getAge() > 26) {
                                        i2 = 9;
                                    } else {
                                        i2 = (player4.getAge() <= 24 && player4.getAge() <= 21) ? 6 : 7;
                                    }
                                    if (random.nextInt(40) > i2) {
                                        player4.worsen();
                                    }
                                    i5 = 50;
                                }
                                if (random.nextInt(40) > i2) {
                                }
                                i5 = 50;
                            }
                            i5 = 50;
                        }
                    }
                    i5 = 50;
                }
                i7++;
                i5 = 50;
                i = 7;
            }
        }
        if (this.time.getDateString().endsWith(".01.01")) {
            if (random.nextInt(3) == 0 && dataBaseHelper != null) {
                this.journalists.set(random.nextInt(6), PlayerGenerator.generateJournalist(dataBaseHelper, this.chosenCountry, context));
            }
            this.playersTransferredThisYear = new ArrayList();
            checkForNewStadiums();
            int i9 = getVersion().equals("4.0") ? 7 : 6;
            int i10 = 1;
            while (i10 <= i9) {
                if (i10 == 7) {
                    i10 = 17;
                }
                Iterator<Country> it4 = Zone.getZoneWithId(i10, this.zones).getCountries().iterator();
                while (it4.hasNext()) {
                    Country next2 = it4.next();
                    ArrayList<Player> arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    for (Player player5 : next2.getNationalTeam().getPlayers()) {
                        player5.setAge((byte) (player5.getAge() + 1));
                        if (player5.getAge() > random.nextInt(5) + 35) {
                            arrayList4.add(PlayerGenerator.replaceWithPlayer(dataBaseHelper, player5, this.zones, next2 == this.chosenCountry, 18, 7));
                            arrayList3.add(player5);
                        }
                    }
                    Iterator it5 = arrayList4.iterator();
                    while (it5.hasNext()) {
                        next2.getPlayers().add((Player) it5.next());
                    }
                    for (Player player6 : arrayList3) {
                        next2.getNationalTeam().getPlayers().remove(player6);
                        if (player6.getNationality() == this.chosenCountry) {
                            this.messages.add(MessageHelper.buildEndOfCareerArticle(this.time.getDateString(), player6));
                        }
                    }
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList<Player> arrayList6 = new ArrayList();
                    for (Player player7 : next2.getPlayers()) {
                        player7.setAge((byte) (player7.getAge() + 1));
                        if (player7.getAge() > random.nextInt(5) + 35) {
                            arrayList5.add(PlayerGenerator.replaceWithPlayer(dataBaseHelper, player7, this.zones, next2 == this.chosenCountry, 18, 7));
                            arrayList6.add(player7);
                        }
                    }
                    Iterator it6 = arrayList5.iterator();
                    while (it6.hasNext()) {
                        next2.getPlayers().add((Player) it6.next());
                    }
                    for (Player player8 : arrayList6) {
                        next2.getPlayers().remove(player8);
                        if (player8.getNationality() == this.chosenCountry) {
                            this.messages.add(MessageHelper.buildEndOfCareerArticle(this.time.getDateString(), player8));
                        }
                    }
                }
                i10++;
            }
            ArrayList<Player> arrayList7 = new ArrayList();
            ArrayList<Player> arrayList8 = new ArrayList();
            for (Player player9 : getU21Team()) {
                player9.setAge((byte) (player9.getAge() + 1));
                if (player9.getAge() > 21) {
                    arrayList7.add(player9);
                }
            }
            for (Player player10 : arrayList7) {
                Player player11 = player3;
                for (Player player12 : this.chosenCountry.getPlayers()) {
                    if (!arrayList8.contains(player12) && player10 != player12 && player12.getAge() < 22 && player10.getFirstPosition() == player12.getFirstPosition() && (player11 == null || player11.getSkill() < player12.getSkill())) {
                        player11 = player12;
                    }
                }
                if (player11 != null) {
                    arrayList8.add(player11);
                } else {
                    arrayList8.add(PlayerGenerator.replaceWithPlayer(dataBaseHelper, player10, this.zones, true, 16, 3));
                }
            }
            for (Player player13 : arrayList7) {
                getU21Team().remove(player13);
                this.chosenCountry.getPlayers().add(player13);
            }
            for (Player player14 : arrayList8) {
                getU21Team().add(player14);
                this.chosenCountry.getPlayers().remove(player14);
            }
        }
        checkFutureMessages();
        if (z4) {
            dataBaseHelper.close();
        }
        if (this.messages.size() > 50) {
            Collections.sort(this.messages, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.4
                @Override // java.util.Comparator
                public int compare(Object o1, Object o2) {
                    return ((Message) o1).getDate().compareTo(((Message) o2).getDate());
                }
            });
            while (this.messages.size() > 50) {
                this.messages.remove(0);
            }
        }
        List<TeamAnalysis> analyzedTeams = getAnalyzedTeams();
        ArrayList arrayList9 = new ArrayList();
        for (TeamAnalysis teamAnalysis : analyzedTeams) {
            if (teamAnalysis.getDaysLeftToResults() > 0) {
                teamAnalysis.setDaysLeftToResults(teamAnalysis.getDaysLeftToResults() - 1);
                if (teamAnalysis.getDaysLeftToResults() == 0) {
                    teamAnalysis.generateResults();
                }
            } else if (teamAnalysis.getDaysLeftToResults() == 0) {
                teamAnalysis.setDaysLeftToExpire(teamAnalysis.getDaysLeftToExpire() - 1);
                if (teamAnalysis.getDaysLeftToExpire() <= 0) {
                    arrayList9.add(teamAnalysis);
                }
            }
        }
        Iterator it7 = arrayList9.iterator();
        while (it7.hasNext()) {
            removeAnalyzedTeam(((TeamAnalysis) it7.next()).getAnalyzedTeam().getCountry());
        }
        checkIfGameOver();
        return arrayList;
    }

    boolean checkJobOffers() {
        double d;
        double d2;
        ArrayList arrayList = new ArrayList();
        for (JobOffer jobOffer : this.jobOffers) {
            jobOffer.setDaysLeft((byte) (jobOffer.getDaysLeft() - 1));
            if (jobOffer.getDaysLeft() == 0) {
                arrayList.add(jobOffer);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.jobOffers.remove((JobOffer) it.next());
        }
        if (this.time.getCalendar().get(3) >= 7 && this.time.getCalendar().get(3) <= 16 && getFederationConfidence() > 85) {
            Random random = new Random();
            if (random.nextInt(20) == 0) {
                float skill = this.chosenCountry.getSkill();
                if (getFederationConfidence() > 95) {
                    d = skill;
                    d2 = 1.0d;
                    Double.isNaN(d);
                } else {
                    d = skill;
                    d2 = 0.5d;
                    Double.isNaN(d);
                }
                float f = (float) (d + d2);
                ArrayList arrayList2 = new ArrayList();
                for (Country country : this.countries) {
                    if (country != this.chosenCountry && (country.getSkill() == f || (f >= 9.0d && country.getSkill() >= 9.0d))) {
                        arrayList2.add(country);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    this.jobOffers.add(new JobOffer((Country) arrayList2.get(random.nextInt(arrayList2.size())), (byte) (random.nextInt(3) + 3)));
                    return true;
                }
            }
        }
        return false;
    }

    public boolean areCalendarsColliding(Calendar c1, Calendar c2) {
        return c1.get(1) == c2.get(1) && Math.abs(c1.get(6) - c2.get(6)) < 3;
    }

    void checkIfGameOver() {
        if (this.federationConfidence < 5) {
            this.gameOver = true;
            this.messages.add(MessageHelper.buildGameOverMessage(this.time.getDateString()));
        }
    }

    void makeTransfers(Random random, String currency, Context context) {
        Iterator<Player> it = this.chosenCountry.getPlayers().iterator();
        while (it.hasNext()) {
            makePossibleTransfer(it.next(), random, currency, context);
        }
        Iterator<Player> it2 = this.chosenCountry.getNationalTeam().getPlayers().iterator();
        while (it2.hasNext()) {
            makePossibleTransfer(it2.next(), random, currency, context);
        }
    }

    void makePossibleTransfer(Player p, Random random, String currency, Context context) {
        Club chooseClub;
        if (this.playersTransferredThisYear.contains(p)) {
            return;
        }
        int i = HttpStatus.SC_BAD_REQUEST;
        CompletePlayer completePlayer = (CompletePlayer) p;
        if (completePlayer.getClubStatus() == 1 || completePlayer.getClubStatus() == 5 || completePlayer.getClubStatus() == 6) {
            i = 40;
        }
        if (completePlayer.isAskedToChangeClub()) {
            i = 10;
        }
        if (random.nextInt(i) != 0 || (chooseClub = PlayerGenerator.chooseClub(p.getNationality(), p, this.zones)) == null || chooseClub == completePlayer.getClub()) {
            return;
        }
        if (isImportant(p)) {
            this.messages.add(MessageHelper.buildPlayerTransferredArticle(this.time.getDateString(), p, completePlayer.getClub(), chooseClub, currency));
        }
        completePlayer.setClub(chooseClub);
        this.playersTransferredThisYear.add(p);
        if (completePlayer.isAskedToChangeClub()) {
            AchievementHelper.setAchievementResult(4, 1, context);
        }
        completePlayer.setAskedToChangeClub(false);
    }

    public int calculatePotential(Player player) {
        if (player.getName().equals("Robert Lenadowski") || player.getName().equals("Robert Lewandowski")) {
            return 91;
        }
        return Math.abs(((player.getName().hashCode() + player.getFirstName().hashCode()) + player.getLastName().hashCode()) % 100);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dc  */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean updatePlayer(Player player, Random random, Context context, boolean z) {
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        ?? r10;
        int i5;
        int i6;
        int i7;
        if (player.getCondition() < 100) {
            player.recover(-1, random, (byte) 10);
        }
        if (z) {
            player.updateShape();
        }
        int calculatePotential = calculatePotential(player);
        int i8 = 8;
        if (player.getShape() == Shape.VERY_GOOD || player.getShape() == Shape.GOOD || ((player.getShape() == Shape.AVERAGE && calculatePotential > 60) || (player.getShape() == Shape.BAD && calculatePotential > 80))) {
            if (player.getShape() == Shape.VERY_GOOD) {
                i8 = 10;
            } else if (player.getShape() != Shape.GOOD) {
                i8 = 6;
            }
            if (calculatePotential > 95) {
                i8 += 25;
            } else if (calculatePotential > 90) {
                i8 += 22;
            } else if (calculatePotential > 80) {
                i8 += 13;
            } else if (calculatePotential > 70) {
                i8 += 12;
            } else if (calculatePotential > 60) {
                i8 += 8;
            } else if (calculatePotential > 50) {
                i8 += 3;
            }
            CompletePlayer completePlayer = (CompletePlayer) player;
            if (completePlayer.getClub() != null) {
                i8 = ((double) completePlayer.getClub().getSkill()) > 8.5d ? i8 + 6 : ((double) completePlayer.getClub().getSkill()) > 7.5d ? i8 + 4 : ((double) completePlayer.getClub().getSkill()) > 6.0d ? i8 + 2 : ((double) completePlayer.getClub().getSkill()) > 4.5d ? i8 + 1 : ((double) completePlayer.getClub().getSkill()) > 3.0d ? i8 - 1 : ((double) completePlayer.getClub().getSkill()) > 1.5d ? i8 - 2 : i8 - 3;
                if (player.getAge() > 35) {
                    i4 = i8 - 40;
                } else if (player.getAge() > 34) {
                    i4 = i8 - 30;
                } else if (player.getAge() > 33) {
                    i4 = i8 - 10;
                } else if (player.getAge() > 31) {
                    i4 = i8 - 5;
                } else if (player.getAge() > 30) {
                    i4 = i8 - 4;
                } else if (player.getAge() > 28) {
                    i4 = i8 - 3;
                } else if (player.getAge() <= 26) {
                    if (player.getAge() > 24) {
                        i4 = i8 - 1;
                    } else {
                        if (player.getAge() > 21) {
                            z2 = false;
                            i = i8 + 0;
                        } else {
                            z2 = false;
                            i = i8 + 2;
                        }
                        i2 = i;
                        i3 = 1200;
                        r10 = z2;
                        if (random.nextInt(i3) <= i2) {
                            int skill = ((player.getSkill() + 12) - (calculatePotential / 10)) - (Math.min(9, (int) (player.getNationality().getSkill() + random.nextInt(2))) * 10);
                            boolean z3 = skill > 1 && random.nextInt(skill) > 0;
                            if (player.getSkill() >= calculatePotential && random.nextInt(((player.getSkill() - calculatePotential) + 1) * 10) > 0) {
                                z3 = true;
                            }
                            if (player.getSkill() >= 93 && random.nextInt(((player.getSkill() - 93) + 1) * 6) > 0) {
                                z3 = true;
                            }
                            if (!z3) {
                                int clubStatus = completePlayer.getClubStatus();
                                player.improve();
                                if (completePlayer.getClubStatus() > clubStatus) {
                                    if (completePlayer.getClubStatus() == 6) {
                                        if (isImportant(player) && !this.playersTransferredThisYear.contains(player)) {
                                            this.messages.add(MessageHelper.buildPlayerBecomesStarArticle(this.time.getDateString(), player));
                                        }
                                    } else if (completePlayer.getClubStatus() >= 4 && isImportant(player) && !this.playersTransferredThisYear.contains(player)) {
                                        this.messages.add(MessageHelper.buildPlayerGettingBetterArticle(this.time.getDateString(), player));
                                    }
                                }
                            }
                        }
                    }
                }
                i2 = i4;
                i3 = 1200;
                r10 = 0;
                if (random.nextInt(i3) <= i2) {
                }
            }
            i4 = i8 - 2;
            i2 = i4;
            i3 = 1200;
            r10 = 0;
            if (random.nextInt(i3) <= i2) {
            }
        } else {
            if (player.getShape() == Shape.VERY_BAD || player.getShape() == Shape.BAD || ((player.getShape() == Shape.AVERAGE && calculatePotential < 40) || (player.getShape() == Shape.GOOD && calculatePotential < 20))) {
                int i9 = player.getShape() == Shape.VERY_BAD ? 10 : player.getShape() == Shape.BAD ? 8 : 6;
                CompletePlayer completePlayer2 = (CompletePlayer) player;
                if (completePlayer2.getClub() != null) {
                    if (completePlayer2.getClub().getSkill() > 8.5d) {
                        i5 = i9 - 2;
                    } else if (completePlayer2.getClub().getSkill() > 6.0d) {
                        i5 = i9 - 1;
                    } else if (completePlayer2.getClub().getSkill() > 3.5d) {
                        i5 = i9 + 1;
                    }
                    if (player.getAge() <= 35) {
                        i7 = i5 + 44;
                    } else if (player.getAge() > 34) {
                        i7 = i5 + 32;
                    } else {
                        if (player.getAge() > 33) {
                            i6 = 24;
                        } else if (player.getAge() > 32) {
                            i7 = i5 + 16;
                        } else if (player.getAge() > 31) {
                            i7 = i5 + 12;
                        } else if (player.getAge() > 30) {
                            i7 = i5 + 8;
                        } else if (player.getAge() > 28) {
                            i7 = i5 + 5;
                        } else if (player.getAge() > 26) {
                            i7 = i5 + 3;
                        } else if (player.getAge() <= 24 && player.getAge() <= 21) {
                            i6 = 0;
                        } else {
                            i7 = i5 + 1;
                        }
                        i7 = i5 + i6;
                    }
                    if (random.nextInt(1200) <= i7) {
                        int clubStatus2 = completePlayer2.getClubStatus();
                        player.worsen();
                        if (completePlayer2.getClubStatus() < clubStatus2 && ((completePlayer2.getClubStatus() == 1 || completePlayer2.getClubStatus() == 2) && isImportant(player) && !this.playersTransferredThisYear.contains(player))) {
                            this.messages.add(MessageHelper.buildPlayerDoingWorseArticle(this.time.getDateString(), player));
                        }
                    }
                }
                i5 = i9 + 2;
                if (player.getAge() <= 35) {
                }
                if (random.nextInt(1200) <= i7) {
                }
            }
            r10 = 0;
        }
        if (player.isInjured()) {
            player.heal();
        } else {
            player.possiblyInjure(this.medicalServicesLevel, random, context, this, true);
        }
        CompletePlayer completePlayer3 = (CompletePlayer) player;
        completePlayer3.setDaysToNextCall((byte) (completePlayer3.getDaysToNextCall() - 1));
        if (completePlayer3.getDaysToNextCall() < 0) {
            completePlayer3.setDaysToNextCall(r10);
        }
        if (player.getMorale() == 1 && isImportant(player)) {
            if (!completePlayer3.isUnhappyMessageSent()) {
                this.messages.add(MessageHelper.buildPlayerUnhappyMessage(this.time.getDateString(), player));
                completePlayer3.setUnhappyMessageSent(true);
            } else if (random.nextInt(2500) == 0) {
                this.messages.add(MessageHelper.buildPlayerRetiredFromNationalTeamArticle(this.time.getDateString(), player));
                return true;
            }
        }
        if (player.getMorale() != 0 || !isImportant(player)) {
            return r10;
        }
        this.messages.add(MessageHelper.buildPlayerRetiredFromNationalTeamArticle(this.time.getDateString(), player));
        return true;
    }

    boolean isImportant(Player p) {
        return this.chosenCountry.getNationalTeam().getPlayers().contains(p) || ((float) p.getSkill()) >= (p.getNationality().getSkill() * 10.0f) - 20.0f;
    }

    public void updatePlayers(boolean shape, Context context) {
        Random random = new Random();
        ArrayList<Player> arrayList = new ArrayList();
        for (Player player : this.chosenCountry.getPlayers()) {
            if (updatePlayer(player, random, context, shape)) {
                arrayList.add(player);
            }
        }
        for (Player player2 : this.chosenCountry.getNationalTeam().getPlayers()) {
            if (updatePlayer(player2, random, context, shape)) {
                arrayList.add(player2);
            }
        }
        for (Player player3 : getU21Team()) {
            if (updatePlayer(player3, random, context, shape)) {
                arrayList.add(player3);
            }
        }
        for (Player player4 : arrayList) {
            this.chosenCountry.getPlayers().remove(player4);
            this.chosenCountry.getNationalTeam().getPlayers().remove(player4);
            getU21Team().remove(player4);
        }
    }

    public void nextDayAfterMatch(Context context) {
        this.time.nextDay();
        if (this.time.getDateString().endsWith(".01")) {
            announceNewRanking(context);
        }
        if (this.time.getDateString().endsWith(".01.01")) {
            checkForNewStadiums();
        }
    }

    void checkFutureMessages() {
        ArrayList arrayList = new ArrayList();
        for (Message message : this.futureMessages) {
            if (message.getDate().equals(this.time.getDateString())) {
                this.messages.add(message);
                arrayList.add(message);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.futureMessages.remove((Message) it.next());
        }
    }

    void announceNewRanking(Context context) {
        for (String str : this.rankingCurrentChanges.keySet()) {
            this.rankingScoreChanges.put(str, this.rankingCurrentChanges.get(str));
            this.rankingCurrentChanges.put(str, 0);
        }
        Collections.sort(this.countries, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.5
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
        HashMap hashMap = new HashMap();
        int i = 0;
        while (i < this.countries.size()) {
            int i2 = i + 1;
            hashMap.put(this.countries.get(i).getCode(), Integer.valueOf(i2));
            if (this.rankingScoreChanges.get(this.countries.get(i).getCode()) != null) {
                this.countries.get(i).setRankingPoints(this.countries.get(i).getRankingPoints() + this.rankingScoreChanges.get(this.countries.get(i).getCode()).intValue());
            }
            i = i2;
        }
        Collections.sort(this.countries, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.6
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
        int i3 = -1;
        int i4 = 0;
        while (i4 < this.countries.size()) {
            if (this.countries.get(i4) == this.chosenCountry) {
                i3 = i4 + 1;
            }
            Map<String, Integer> map = this.rankingPlaceChanges;
            String code = this.countries.get(i4).getCode();
            int intValue = ((Integer) hashMap.get(this.countries.get(i4).getCode())).intValue();
            i4++;
            map.put(code, Integer.valueOf(intValue - i4));
        }
        boolean z = false;
        for (YearRank yearRank : this.highestRanks) {
            if (yearRank.getYear() == this.time.getYear()) {
                if (yearRank.getRank() > i3) {
                    yearRank.setRank(i3);
                }
                z = true;
            }
        }
        if (!z) {
            this.highestRanks.add(new YearRank(this.time.getYear(), i3));
        }
        boolean z2 = false;
        for (YearRank yearRank2 : this.lowestRanks) {
            if (yearRank2.getYear() == this.time.getYear()) {
                if (yearRank2.getRank() < i3) {
                    yearRank2.setRank(i3);
                }
                z2 = true;
            }
        }
        if (!z2) {
            this.lowestRanks.add(new YearRank(this.time.getYear(), i3));
        }
        this.messages.add(MessageHelper.buildNewRankingArticle(this.time.getDateString(), this.countries.get(0), this.chosenCountry, i3, context));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addRankingChanges(Match match) {
        int rankingPoints = match.getHomeTeam().getCountry().getRankingPoints();
        int rankingPoints2 = match.getAwayTeam().getCountry().getRankingPoints();
        double d = rankingPoints2;
        double d2 = rankingPoints;
        Double.isNaN(d);
        Double.isNaN(d2);
        double pow = 1.0d / (Math.pow(10.0d, (d - d2) / 400.0d) + 1.0d);
        Double.isNaN(d2);
        Double.isNaN(d);
        double pow2 = 1.0d / (Math.pow(10.0d, (d2 - d) / 400.0d) + 1.0d);
        int i = rankingPoints > 2100 ? 24 : 32;
        if (rankingPoints > 2400) {
            i = 16;
        }
        int i2 = rankingPoints2 <= 2400 ? rankingPoints2 <= 2100 ? 32 : 24 : 16;
        double d3 = 0.5d;
        double d4 = match.getHomeResult() > match.getAwayResult() ? 1.0d : match.getHomeResult() == match.getAwayResult() ? 0.5d : 0.0d;
        double d5 = 1.0d - d4;
        if (match.getCompetition() != null) {
            if (match.getCompetition().getType() == CompetitionType.WORLD_CUP) {
                d3 = 0.75d;
            } else if (match.getCompetition().getType() == CompetitionType.CONTINENTAL_CHAMPIONSHIP) {
                d3 = 0.6d;
            } else if (match.getCompetition().getType() != CompetitionType.WORLD_CUP_QUALIFICATION) {
                if (match.getCompetition().getType() == CompetitionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION) {
                    d3 = 0.4d;
                }
            }
            double d6 = i;
            Double.isNaN(d6);
            int i3 = (int) (d6 * d3 * (d4 - pow));
            double d7 = i2;
            Double.isNaN(d7);
            int i4 = (int) (d3 * d7 * (d5 - pow2));
            if (this.rankingCurrentChanges.get(match.getHomeTeam().getCountry().getCode()) != null) {
                this.rankingCurrentChanges.put(match.getHomeTeam().getCountry().getCode(), Integer.valueOf(i3));
            } else {
                this.rankingCurrentChanges.put(match.getHomeTeam().getCountry().getCode(), Integer.valueOf(i3 + this.rankingCurrentChanges.get(match.getHomeTeam().getCountry().getCode()).intValue()));
            }
            if (this.rankingCurrentChanges.get(match.getAwayTeam().getCountry().getCode()) != null) {
                this.rankingCurrentChanges.put(match.getAwayTeam().getCountry().getCode(), Integer.valueOf(i4));
                return;
            } else {
                this.rankingCurrentChanges.put(match.getAwayTeam().getCountry().getCode(), Integer.valueOf(i4 + this.rankingCurrentChanges.get(match.getAwayTeam().getCountry().getCode()).intValue()));
                return;
            }
        }
        d3 = 0.25d;
        double d62 = i;
        Double.isNaN(d62);
        int i32 = (int) (d62 * d3 * (d4 - pow));
        double d72 = i2;
        Double.isNaN(d72);
        int i42 = (int) (d3 * d72 * (d5 - pow2));
        if (this.rankingCurrentChanges.get(match.getHomeTeam().getCountry().getCode()) != null) {
        }
        if (this.rankingCurrentChanges.get(match.getAwayTeam().getCountry().getCode()) != null) {
        }
    }

    List<Match> getIncomingMatches() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Calendar copyCalendar = this.time.copyCalendar();
        for (int i = 1; i <= 10; i++) {
            copyCalendar.add(5, 1);
            arrayList2.add(Time.getDate(copyCalendar));
        }
        arrayList.addAll(getMatches(arrayList2, this.chosenCountry.getNationalTeam()));
        if (!arrayList.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            for (int i2 = 1; i2 <= 7; i2++) {
                copyCalendar.add(5, 1);
                arrayList3.add(Time.getDate(copyCalendar));
            }
            arrayList.addAll(getMatches(arrayList3, this.chosenCountry.getNationalTeam()));
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            for (int i3 = 1; i3 <= 7; i3++) {
                copyCalendar.add(5, 1);
                arrayList4.add(Time.getDate(copyCalendar));
            }
            arrayList.addAll(getMatches(arrayList4, this.chosenCountry.getNationalTeam()));
        }
        return arrayList;
    }

    void checkForNewStadiums() {
        new ArrayList();
        for (Country country : this.countries) {
            ArrayList arrayList = new ArrayList();
            for (Stadium stadium : country.getFutureStadiums()) {
                if (stadium.getYear() <= this.time.getYear() && stadium.getYear() >= 2022) {
                    if (country == this.chosenCountry) {
                        arrayList.add(stadium);
                        this.messages.add(MessageHelper.buildNewStadiumArticle(this.time.getDateString(), stadium));
                        if (stadium.getImportance() == 1) {
                            for (Stadium stadium2 : country.getStadiums()) {
                                if (stadium2.getImportance() == 1) {
                                    stadium2.setImportance((byte) 2);
                                }
                            }
                        }
                        country.addStadium(stadium);
                    } else {
                        arrayList.add(stadium);
                        country.addStadium(stadium);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                country.getFutureStadiums().remove((Stadium) it.next());
            }
        }
    }

    List<Match> getTodayMatches() {
        ArrayList arrayList = new ArrayList();
        Iterator<Competition> it = this.competitions.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getTodayMatches(this.time));
        }
        for (Match match : this.friendlies) {
            if (match.getHomeResult() == -1 && match.getAwayResult() == -1 && match.getDate().equals(this.time.getDateString())) {
                arrayList.add(match);
            }
        }
        return arrayList;
    }

    List<Match> getMatches(List<String> dates, Team team) {
        ArrayList arrayList = new ArrayList();
        Iterator<Competition> it = this.competitions.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getMatches(dates, team));
        }
        for (Match match : this.friendlies) {
            if (match.getHomeResult() == -1 && match.getAwayResult() == -1 && (match.getHomeTeam() == team || match.getAwayTeam() == team)) {
                String date = match.getDate();
                Iterator<String> it2 = dates.iterator();
                while (it2.hasNext()) {
                    if (it2.next().equals(date)) {
                        arrayList.add(match);
                    }
                }
            }
        }
        return arrayList;
    }

    public Competition getCurrentCompetitionById(String id) {
        for (Competition competition : this.competitions) {
            if (competition.getId().equals(id) && !competition.isFinished()) {
                return competition;
            }
        }
        return null;
    }

    public void divideAsianTeams(int year) {
        this.asianEmergingCountries.clear();
        if (year == 2014 || year == 2018) {
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("AFG").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("BAN").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("BHU").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("BRU").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("CAM").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("TPE").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("GUM").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("IND").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("KGZ").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("LAO").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("MAC").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("MDV").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("MGL").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("MYA").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("NEP").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("PRK").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("PAK").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("PLE").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("PHI").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("SRI").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("TJK").getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry(SSLSocketFactory.TLS).getNationalTeam());
            this.asianEmergingCountries.add(Zone.getZoneWithId(4, this.zones).getCountry("TKM").getNationalTeam());
            return;
        }
        this.asianEmergingCountries.clear();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Zone.getZoneWithId(4, this.zones).getCountries());
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.7
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Country country = (Country) o1;
                Country country2 = (Country) o2;
                if (country.getRankingPoints() < country2.getRankingPoints()) {
                    return -1;
                }
                return country.getRankingPoints() > country2.getRankingPoints() ? 1 : 0;
            }
        });
        for (int i = 0; i < 23; i++) {
            this.asianEmergingCountries.add(((Country) arrayList.get(i)).getNationalTeam());
        }
        this.asianCupQualifiedTeams.clear();
        AsianCup asianCup = (AsianCup) getCurrentCompetitionById("ASIAN_CUP");
        Team advancedTeam = asianCup.getKnockoutPhase1().get(2).getMatches().get(0).getAdvancedTeam(asianCup.getKnockoutPhase1().get(2).getRule());
        Team homeTeam = asianCup.getKnockoutPhase1().get(3).getMatches().get(0).getHomeTeam();
        Team awayTeam = asianCup.getKnockoutPhase1().get(3).getMatches().get(0).getAwayTeam();
        int i2 = year + 4;
        if (getHost("ASIAN_CUP", i2).getNationalTeam() != advancedTeam) {
            this.asianCupQualifiedTeams.add(advancedTeam);
        }
        if (getHost("ASIAN_CUP", i2).getNationalTeam() != homeTeam) {
            this.asianCupQualifiedTeams.add(homeTeam);
        }
        if (getHost("ASIAN_CUP", i2).getNationalTeam() != awayTeam) {
            this.asianCupQualifiedTeams.add(awayTeam);
        }
    }

    Country generateHost(String competition, int year, int zoneId, int howManyStadiums, int howBigStadiums, int howOftenHeld, int howLongBreakForOneHost, boolean asianEmergingCountries) {
        ArrayList<Country> arrayList = new ArrayList();
        if (zoneId == -1) {
            for (int i = 1; i < 6; i++) {
                arrayList.addAll(Zone.getZoneWithId(i, this.zones).getCountries());
            }
        } else {
            arrayList.addAll(Zone.getZoneWithId(zoneId, this.zones).getCountries());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 1; i2 < howLongBreakForOneHost; i2++) {
            Country country = this.hosts.get((year - (i2 * howOftenHeld)) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + competition);
            if (country != null) {
                arrayList2.add(country);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Country country2 : arrayList) {
            int i3 = 0;
            Iterator<Stadium> it = country2.getStadiums().iterator();
            while (it.hasNext()) {
                if (it.next().getCapacity() >= howBigStadiums) {
                    i3++;
                }
            }
            if (i3 < howManyStadiums) {
                arrayList3.add(country2);
            }
            if (getVersion().equals("2.0") || getVersion().equals("3.0") || getVersion().equals("4.0")) {
                if (asianEmergingCountries && !getAsianChallengeCupQualifiedTeams().contains(country2.getNationalTeam())) {
                    arrayList3.add(country2);
                }
            } else if (asianEmergingCountries) {
                if (!getAsianEmergingCountries().contains(country2.getNationalTeam())) {
                    arrayList3.add(country2);
                }
            } else if (getAsianEmergingCountries().contains(country2.getNationalTeam())) {
                arrayList3.add(country2);
            }
            if (arrayList2.contains(country2)) {
                arrayList3.add(country2);
            }
            if (competition.equals("WORLD_CUP") && country2.getCode().equals("USA")) {
                arrayList3.add(country2);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList.remove((Country) it2.next());
        }
        return (Country) arrayList.get(new Random().nextInt(arrayList.size()));
    }

    public void addKnownHosts() {
        this.hosts.put("2014 ASIAN_CHALLENGE_CUP", Zone.getZoneWithId(4, this.zones).getCountry("MDV"));
        this.hosts.put("2011 ASIAN_CUP", Zone.getZoneWithId(4, this.zones).getCountry("QAT"));
        this.hosts.put("2015 ASIAN_CUP", Zone.getZoneWithId(4, this.zones).getCountry("AUS"));
        this.hosts.put("2019 ASIAN_CUP", Zone.getZoneWithId(4, this.zones).getCountry("UAE"));
        this.hosts.put("2012 OCEANIAN_CUP", Zone.getZoneWithId(6, this.zones).getCountry("SOL"));
        this.hosts.put("2016 OCEANIAN_CUP", Zone.getZoneWithId(6, this.zones).getCountry("PNG"));
        this.hosts.put("2011 AFRICA_CUP", Zone.getZoneWithId(5, this.zones).getCountry("ANG"));
        this.hosts.put("2013 AFRICA_CUP", Zone.getZoneWithId(5, this.zones).getCountry("RSA"));
        this.hosts.put("2015 AFRICA_CUP", Zone.getZoneWithId(5, this.zones).getCountry("MAR"));
        this.hosts.put("2017 AFRICA_CUP", Zone.getZoneWithId(5, this.zones).getCountry("GAB"));
        this.hosts.put("2019 AFRICA_CUP", Zone.getZoneWithId(5, this.zones).getCountry("CMR"));
        this.hosts.put("2021 AFRICA_CUP", Zone.getZoneWithId(5, this.zones).getCountry("CIV"));
        this.hosts.put("2024 AFRICA_CUP", Zone.getZoneWithId(5, this.zones).getCountry("KEN"));
        this.hosts.put("2026 AFRICA_CUP", Zone.getZoneWithId(5, this.zones).getCountry("GUI"));
        this.hosts.put("2007 SOUTH_AMERICA_CUP", Zone.getZoneWithId(2, this.zones).getCountry("VEN"));
        this.hosts.put("2011 SOUTH_AMERICA_CUP", Zone.getZoneWithId(2, this.zones).getCountry("ARG"));
        this.hosts.put("2015 SOUTH_AMERICA_CUP", Zone.getZoneWithId(2, this.zones).getCountry("CHI"));
        this.hosts.put("2019 SOUTH_AMERICA_CUP", Zone.getZoneWithId(2, this.zones).getCountry("BRA"));
        this.hosts.put("2013 SOUTH_AFRICA_CUP", Zone.getZoneWithId(9, this.zones).getCountry("ZAM"));
        this.hosts.put("2013 WEST_AFRICA_CUP", Zone.getZoneWithId(7, this.zones).getCountry("GHA"));
        this.hosts.put("2013 EAST_CENTRAL_AFRICA_CUP", Zone.getZoneWithId(8, this.zones).getCountry("KEN"));
        this.hosts.put("2004 EUROPA_CUP", Zone.getZoneWithId(1, this.zones).getCountry("POR"));
        this.hosts.put("2008 EUROPA_CUP", Zone.getZoneWithId(1, this.zones).getCountry("AUT"));
        this.hosts.put("2008 EUROPA_CUP", Zone.getZoneWithId(1, this.zones).getCountry("SUI"));
        this.hosts.put("2012 EUROPA_CUP", Zone.getZoneWithId(1, this.zones).getCountry("POL"));
        this.hosts.put("2012 EUROPA_CUP", Zone.getZoneWithId(1, this.zones).getCountry("UKR"));
        this.hosts.put("2016 EUROPA_CUP", Zone.getZoneWithId(1, this.zones).getCountry("FRA"));
        this.hosts.put("2021 EUROPA_CUP", getEuropeAsCountry());
        this.hosts.put("2002 WORLD_CUP", Zone.getZoneWithId(4, this.zones).getCountry("JPN"));
        this.hosts.put("2002 WORLD_CUP", Zone.getZoneWithId(4, this.zones).getCountry("KOR"));
        this.hosts.put("2006 WORLD_CUP", Zone.getZoneWithId(1, this.zones).getCountry("GER"));
        this.hosts.put("2010 WORLD_CUP", Zone.getZoneWithId(5, this.zones).getCountry("RSA"));
        this.hosts.put("2014 WORLD_CUP", Zone.getZoneWithId(2, this.zones).getCountry("BRA"));
        this.hosts.put("2018 WORLD_CUP", Zone.getZoneWithId(1, this.zones).getCountry("RUS"));
        this.hosts.put("2022 WORLD_CUP", Zone.getZoneWithId(4, this.zones).getCountry("QAT"));
        this.hosts.put("2016 AMERICA_CENTURY_CUP", Zone.getZoneWithId(3, this.zones).getCountry("USA"));
        this.hosts.put("2021 SOUTH_AMERICA_CUP", Zone.getZoneWithId(2, this.zones).getCountry("ARG"));
        this.hosts.put("2022 AFRICA_CUP", Zone.getZoneWithId(5, this.zones).getCountry("CMR"));
        this.hosts.put("2023 ASIAN_CUP", Zone.getZoneWithId(4, this.zones).getCountry("QAT"));
        this.hosts.put("2026 WORLD_CUP", getNorthAmericaAsCountry());
        this.hosts.put("2022 SOUTH_EAST_ASIA_CUP", getAsiaAsCountry());
        this.hosts.put("2024 EUROPA_CUP", Zone.getZoneWithId(1, this.zones).getCountry("GER"));
        this.hosts.put("2022 EAST_ASIA_CUP", Zone.getZoneWithId(4, this.zones).getCountry("JPN"));
    }

    Country getEuropeAsCountry() {
        Country country = new Country("EUR", null, null, null, 10.0f, 1, (byte) 10, "", "", "");
        country.addStadium(new Stadium(country, "Bakı", 68700, (byte) 1, -1));
        country.addStadium(new Stadium(country, "København", 38050, (byte) 2, -1));
        country.addStadium(new Stadium(country, "London", 90000, (byte) 3, -1));
        country.addStadium(new Stadium(country, "München", 75000, (byte) 4, -1));
        country.addStadium(new Stadium(country, "Budapest", 68000, (byte) 5, -1));
        country.addStadium(new Stadium(country, "Roma", 72698, (byte) 6, -1));
        country.addStadium(new Stadium(country, "Amsterdam", 56000, (byte) 7, -1));
        country.addStadium(new Stadium(country, "Bucureşti", 55600, (byte) 8, -1));
        country.addStadium(new Stadium(country, "St. Petersburg", 67000, (byte) 9, -1));
        country.addStadium(new Stadium(country, "Glasgow", 52063, (byte) 10, -1));
        country.addStadium(new Stadium(country, "Sevilla", 57619, (byte) 11, -1));
        return country;
    }

    Country getNorthAmericaAsCountry() {
        Country country = new Country("MUC", new Zone(-1, "-"), null, null, 10.0f, 1, (byte) 10, "", "", "");
        country.addStadium(new Stadium(country, "Montréal", 61004, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Edmonton", 55819, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Toronto", 30000, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Mexico City", 87523, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Monterrey", 53500, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Guadalajara", 49850, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Los Angeles", 92542, (byte) 2, -1));
        country.addStadium(new Stadium(country, "New York", 82500, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Washington, D.C.", 82000, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Atlanta", 71000, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Seattle", 69000, (byte) 2, -1));
        country.addStadium(new Stadium(country, "San Francisco", 68500, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Denver", 76125, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Miami", 64767, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Houston", 72220, (byte) 2, -1));
        country.addStadium(new Stadium(country, "Cincinnati", 65515, (byte) 2, -1));
        return country;
    }

    Country getAsiaAsCountry() {
        return new Country("ASI", new Zone(-1, "-"), null, null, 10.0f, 1, (byte) 10, "", "", "");
    }

    public Country getSouthEasiaCupHost(int year, UserData ud) {
        if (this.hosts.get(year + " SOUTH_EAST_ASIA_CUP") != null) {
            return this.hosts.get(year + " SOUTH_EAST_ASIA_CUP");
        }
        if (ud.getVersion().equals("5.0")) {
            SouthEastAsiaCupQ2022 southEastAsiaCupQ2022 = (SouthEastAsiaCupQ2022) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION");
            Country country = southEastAsiaCupQ2022.getQualifiedTeams().get(new Random().nextInt(southEastAsiaCupQ2022.getQualifiedTeams().size())).getCountry();
            this.hosts.put(year + " SOUTH_EAST_ASIA_CUP", country);
            return country;
        }
        if (ud.getVersion().equals("4.0")) {
            SouthEastAsiaCupQ2021 southEastAsiaCupQ2021 = (SouthEastAsiaCupQ2021) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION");
            Country country2 = southEastAsiaCupQ2021.getQualifiedTeams().get(new Random().nextInt(southEastAsiaCupQ2021.getQualifiedTeams().size())).getCountry();
            this.hosts.put(year + " SOUTH_EAST_ASIA_CUP", country2);
            return country2;
        }
        if (ud.getVersion().equals("3.0")) {
            SouthEastAsiaCupQ2018 southEastAsiaCupQ2018 = (SouthEastAsiaCupQ2018) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION");
            Country country3 = southEastAsiaCupQ2018.getQualifiedTeams().get(new Random().nextInt(southEastAsiaCupQ2018.getQualifiedTeams().size())).getCountry();
            this.hosts.put(year + " SOUTH_EAST_ASIA_CUP", country3);
            return country3;
        }
        SouthEastAsiaCupQ southEastAsiaCupQ = (SouthEastAsiaCupQ) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION");
        Country country4 = southEastAsiaCupQ.getQualifiedTeams().get(new Random().nextInt(southEastAsiaCupQ.getQualifiedTeams().size())).getCountry();
        this.hosts.put(year + " SOUTH_EAST_ASIA_CUP", country4);
        return country4;
    }

    public Country getEastAsiaCupHost(int year, UserData ud) {
        if (this.hosts.get(year + " EAST_ASIA_CUP") != null) {
            return this.hosts.get(year + " EAST_ASIA_CUP");
        }
        if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
            EastAsiaCupQ2021 eastAsiaCupQ2021 = (EastAsiaCupQ2021) ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION");
            Country country = eastAsiaCupQ2021.getQualifiedTeams().get(new Random().nextInt(eastAsiaCupQ2021.getQualifiedTeams().size())).getCountry();
            this.hosts.put(year + " EAST_ASIA_CUP", country);
            return country;
        }
        EastAsiaCupQ eastAsiaCupQ = (EastAsiaCupQ) ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION");
        Country country2 = eastAsiaCupQ.getQualifiedTeams().get(new Random().nextInt(eastAsiaCupQ.getQualifiedTeams().size())).getCountry();
        this.hosts.put(year + " EAST_ASIA_CUP", country2);
        return country2;
    }

    public Country getSouthAsiaCupHost(int year, UserData ud) {
        if (this.hosts.get(year + " SOUTH_ASIA_CUP") != null) {
            return this.hosts.get(year + " SOUTH_ASIA_CUP");
        }
        List<Country> countries = Zone.getZoneWithId(15, ud.getZones()).getCountries();
        ArrayList arrayList = new ArrayList();
        Iterator<Country> it = countries.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getNationalTeam());
        }
        Country country = ((Team) arrayList.get(new Random().nextInt(arrayList.size()))).getCountry();
        this.hosts.put(year + " SOUTH_ASIA_CUP", country);
        return country;
    }

    public Country getWestAsiaCupHost(int year, UserData ud) {
        if (this.hosts.get(year + " WEST_ASIA_CUP") != null) {
            return this.hosts.get(year + " WEST_ASIA_CUP");
        }
        List<Country> countries = Zone.getZoneWithId(16, ud.getZones()).getCountries();
        ArrayList arrayList = new ArrayList();
        Iterator<Country> it = countries.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getNationalTeam());
        }
        Country country = ((Team) arrayList.get(new Random().nextInt(arrayList.size()))).getCountry();
        this.hosts.put(year + " WEST_ASIA_CUP", country);
        return country;
    }

    public Country getHost(String competition, int year) {
        if (this.hosts.get(year + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + competition) != null) {
            return this.hosts.get(year + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + competition);
        }
        Country country = null;
        if (competition.equals("ASIAN_CHALLENGE_CUP")) {
            country = generateHost(competition, year, 4, 2, 0, 2, 5, true);
        } else if (competition.equals("ASIAN_COMMUNITY_CUP")) {
            country = generateHost(competition, year, 4, 2, 0, 4, 5, true);
        } else if (competition.equals("ASIAN_CUP")) {
            country = generateHost(competition, year, 4, 5, 20000, 4, 5, false);
        } else if (competition.equals("CARRIBEAN_CUP")) {
            country = generateHost(competition, year, 11, 2, 0, 2, 2, false);
        } else if (competition.equals("OCEANIA_CUP")) {
            country = generateHost(competition, year, 6, 1, 0, 4, 2, false);
        } else if (competition.equals("AMERICA_CUP")) {
            country = Zone.getZoneWithId(3, this.zones).getCountry("USA");
        } else if (competition.equals("CENTRAL_AMERICA_CUP")) {
            country = generateHost(competition, year, 12, 1, 10000, 2, 2, false);
        } else if (competition.equals("AFRICA_CUP")) {
            country = generateHost(competition, year, 5, 4, 20000, 2, 5, false);
        } else if (competition.equals("SOUTH_AMERICA_CUP")) {
            country = generateHost(competition, year, 2, 8, 15000, 4, 4, false);
        } else if (competition.equals("SOUTH_AFRICA_CUP")) {
            country = generateHost(competition, year, 9, 2, 0, 2, 3, false);
        } else if (competition.equals("WEST_AFRICA_CUP")) {
            country = generateHost(competition, year, 7, 2, 0, 2, 3, false);
        } else if (competition.equals("EAST_CENTRAL_AFRICA_CUP")) {
            country = generateHost(competition, year, 8, 5, 0, 2, 3, false);
        } else if (competition.equals("EUROPA_CUP")) {
            country = generateHost(competition, year, 1, 11, 35000, 4, 5, false);
        } else if (competition.equals("WORLD_CUP")) {
            country = generateHost(competition, year, -1, 16, 40000, 4, 5, false);
        } else if (competition.equals("AMERICA_CENTURY_CUP")) {
            country = generateHost(competition, year, -1, 12, 40000, 4, 5, false);
        } else if (competition.equals("INTERCONTINENTAL_CUP")) {
            country = generateHost(competition, year, -1, 1, 80000, 4, 5, false);
        }
        this.hosts.put(year + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + competition, country);
        return country;
    }

    public List<Country> getTeamsForWCQPlayoffs() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.asiaWCQPlayoffTeam.getCountry());
        arrayList.add(this.southAmericaWCQPlayoffTeam.getCountry());
        arrayList.add(this.northAmericaWCQPlayoffTeam.getCountry());
        arrayList.add(this.oceaniaWCQPlayoffTeam.getCountry());
        return arrayList;
    }

    public List<Team> getTeamsForAsianCup(int year) {
        ArrayList arrayList = new ArrayList();
        if (year == 2015) {
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("JPN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("KOR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("PRK").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("BHR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("UAE").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("KSA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("OMA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("UZB").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("QAT").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("IRN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("KUW").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("JOR").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("CHN").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("IRQ").getNationalTeam());
            arrayList.add(this.asianCupQualifiedTeams.get(0));
            this.asianCupQualifiedTeams.remove(0);
            Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.8
                @Override // java.util.Comparator
                public int compare(Object o1, Object o2) {
                    Team team = (Team) o1;
                    Team team2 = (Team) o2;
                    if (team.getCountry().getRankingPoints() > team2.getCountry().getRankingPoints()) {
                        return -1;
                    }
                    return team.getCountry().getRankingPoints() < team2.getCountry().getRankingPoints() ? 1 : 0;
                }
            });
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            while (i < 4) {
                arrayList2.add(new ArrayList());
                int i2 = i == 0 ? 3 : 4;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((List) arrayList2.get(i)).add(((Team) arrayList.get(0)).getCountry());
                    arrayList.remove(0);
                }
                Collections.shuffle((List) arrayList2.get(i));
                if (i == 0) {
                    ((List) arrayList2.get(i)).add(0, getHost("ASIAN_CUP", year));
                }
                i++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < 4; i4++) {
                for (int i5 = 0; i5 < 4; i5++) {
                    if (!((List) arrayList2.get(i5)).isEmpty()) {
                        arrayList.add(((Country) ((List) arrayList2.get(i5)).get(0)).getNationalTeam());
                        ((List) arrayList2.get(i5)).remove(0);
                    }
                }
            }
        } else {
            Collections.sort(this.asianCupQualifiedTeams, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.9
                @Override // java.util.Comparator
                public int compare(Object o1, Object o2) {
                    Team team = (Team) o1;
                    Team team2 = (Team) o2;
                    if (team.getCountry().getRankingPoints() > team2.getCountry().getRankingPoints()) {
                        return -1;
                    }
                    return team.getCountry().getRankingPoints() < team2.getCountry().getRankingPoints() ? 1 : 0;
                }
            });
            ArrayList arrayList3 = new ArrayList();
            int i6 = 0;
            while (i6 < 4) {
                arrayList3.add(new ArrayList());
                int i7 = i6 == 0 ? 3 : 4;
                for (int i8 = 0; i8 < i7; i8++) {
                    ((List) arrayList3.get(i6)).add(this.asianCupQualifiedTeams.get(0).getCountry());
                    this.asianCupQualifiedTeams.remove(0);
                }
                Collections.shuffle((List) arrayList3.get(i6));
                if (i6 == 0) {
                    ((List) arrayList3.get(i6)).add(0, getHost("ASIAN_CUP", year));
                }
                i6++;
            }
            this.asianCupQualifiedTeams.clear();
            for (int i9 = 0; i9 < 4; i9++) {
                for (int i10 = 0; i10 < 4; i10++) {
                    if (!((List) arrayList3.get(i10)).isEmpty()) {
                        arrayList.add(((Country) ((List) arrayList3.get(i10)).get(0)).getNationalTeam());
                        ((List) arrayList3.get(i10)).remove(0);
                    }
                }
            }
        }
        return arrayList;
    }

    public List<Team> getTeamsForAsianChallengeCup(int year) {
        ArrayList arrayList = new ArrayList();
        if (year == 2014) {
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("MDV").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("PLE").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("KGZ").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("MYA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("TKM").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("PHI").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("AFG").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(4, this.zones).getCountry("LAO").getNationalTeam());
        } else {
            Collections.sort(this.asianChallengeCupQualifiedTeams, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.10
                @Override // java.util.Comparator
                public int compare(Object o1, Object o2) {
                    Team team = (Team) o1;
                    Team team2 = (Team) o2;
                    if (team.getCountry().getRankingPoints() > team2.getCountry().getRankingPoints()) {
                        return -1;
                    }
                    return team.getCountry().getRankingPoints() < team2.getCountry().getRankingPoints() ? 1 : 0;
                }
            });
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                }
                arrayList2.add(new ArrayList());
                int i2 = i == 0 ? 1 : 2;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((List) arrayList2.get(i)).add(this.asianChallengeCupQualifiedTeams.get(0).getCountry());
                    this.asianChallengeCupQualifiedTeams.remove(0);
                }
                Collections.shuffle((List) arrayList2.get(i));
                if (i == 0) {
                    ((List) arrayList2.get(i)).add(0, getHost("ASIAN_CHALLENGE_CUP", year));
                }
                i++;
            }
            this.asianChallengeCupQualifiedTeams.clear();
            for (int i4 = 0; i4 < 2; i4++) {
                for (int i5 = 0; i5 < 4; i5++) {
                    if (!((List) arrayList2.get(i5)).isEmpty()) {
                        arrayList.add(((Country) ((List) arrayList2.get(i5)).get(0)).getNationalTeam());
                        ((List) arrayList2.get(i5)).remove(0);
                    }
                }
            }
        }
        return arrayList;
    }

    public List<Country> getTeamsForEC2016Qualifiers() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("KAZ"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("LVA"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("CZE"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("NED"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("ISL"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("TUR"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("AND"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("WAL"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("BIH"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("CYP"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("ISR"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("BEL"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("LUX"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("BLR"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("ESP"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("MKD"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("UKR"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("SVK"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("GEO"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("IRL"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("GER"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("SCO"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("GIB"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("POL"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("EST"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("SVN"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("SMR"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("LTU"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("SUI"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("ENG"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("HUN"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("NIR"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("FRO"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("FIN"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("GRE"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("ROM"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("RUS"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("LIE"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("AUT"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("SWE"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("MNE"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("MDA"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("AZE"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("BUL"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("CRO"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("MLT"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("NOR"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("ITA"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("DEN"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("ARM"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("POR"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("ALB"));
        arrayList.add(Zone.getZoneWithId(1, this.zones).getCountry("SRB"));
        return arrayList;
    }

    public List<Team> getTeamsForAmericaCup(int year) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Zone.getZoneWithId(3, this.zones).getCountry("USA").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(3, this.zones).getCountry("CAN").getNationalTeam());
        arrayList.add(Zone.getZoneWithId(3, this.zones).getCountry("MEX").getNationalTeam());
        arrayList.addAll(this.americaCupQualifiedTeams);
        this.americaCupQualifiedTeams.clear();
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.11
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Team team = (Team) o1;
                Team team2 = (Team) o2;
                if (team.getCountry().getRankingPoints() > team2.getCountry().getRankingPoints()) {
                    return -1;
                }
                return team.getCountry().getRankingPoints() < team2.getCountry().getRankingPoints() ? 1 : 0;
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < 4; i++) {
            arrayList2.add(new ArrayList());
            for (int i2 = 0; i2 < 3; i2++) {
                ((List) arrayList2.get(i)).add(((Team) arrayList.get(0)).getCountry());
                arrayList.remove(0);
            }
            Collections.shuffle((List) arrayList2.get(i));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i3 = 0; i3 < 3; i3++) {
            for (int i4 = 0; i4 < 4; i4++) {
                if (!((List) arrayList2.get(i4)).isEmpty()) {
                    arrayList3.add(((Country) ((List) arrayList2.get(i4)).get(0)).getNationalTeam());
                    ((List) arrayList2.get(i4)).remove(0);
                }
            }
        }
        return arrayList3;
    }

    public List<Team> getTeamsForCentralAmericaCup(int year) {
        ArrayList arrayList = new ArrayList();
        if (year == 2014) {
            arrayList.add(Zone.getZoneWithId(12, this.zones).getCountry("BLZ").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(12, this.zones).getCountry("SLV").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(12, this.zones).getCountry("GUA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(12, this.zones).getCountry("HON").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(12, this.zones).getCountry("CRC").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(12, this.zones).getCountry("NCA").getNationalTeam());
            arrayList.add(Zone.getZoneWithId(12, this.zones).getCountry("PAN").getNationalTeam());
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator<Country> it = Zone.getZoneWithId(12, this.zones).getCountries().iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next());
            }
            Collections.sort(arrayList2, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.12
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
            ArrayList arrayList3 = new ArrayList();
            for (int i = 0; i < 4; i++) {
                arrayList3.add(new ArrayList());
                int min = Math.min(2, arrayList2.size());
                for (int i2 = 0; i2 < min; i2++) {
                    ((List) arrayList3.get(i)).add((Country) arrayList2.get(0));
                    arrayList2.remove(0);
                }
                Collections.shuffle((List) arrayList3.get(i));
            }
            for (int i3 = 0; i3 < 2; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!((List) arrayList3.get(i4)).isEmpty()) {
                        arrayList.add(((Country) ((List) arrayList3.get(i4)).get(0)).getNationalTeam());
                        ((List) arrayList3.get(i4)).remove(0);
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean dateCollides(int day, byte week, int year, Team nationalTeam) {
        ArrayList arrayList = new ArrayList();
        Calendar calendar = Time.getCalendar(day, week, year);
        String date = Time.getDate(calendar);
        calendar.add(5, -3);
        for (int i = 0; i < 5; i++) {
            calendar.add(5, 1);
            arrayList.add(Time.getDate(calendar));
        }
        int i2 = 0;
        for (Match match : getNextMatches(nationalTeam, 100)) {
            if (date.substring(0, 7).equals(match.getDate().substring(0, 7))) {
                i2++;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(match.getDate())) {
                    return true;
                }
            }
        }
        return i2 > 1;
    }

    public void initAvailableWeeksForZones() {
        for (int i = 0; i < 6; i++) {
            this.availableWeeksForZones.add(new ArrayList());
        }
        this.availableWeeksForZones.get(0).add(3);
        this.availableWeeksForZones.get(0).add(5);
        this.availableWeeksForZones.get(0).add(18);
        this.availableWeeksForZones.get(0).add(31);
        this.availableWeeksForZones.get(1).add(3);
        this.availableWeeksForZones.get(1).add(31);
        this.availableWeeksForZones.get(2).add(5);
        this.availableWeeksForZones.get(2).add(31);
        this.availableWeeksForZones.get(3).add(18);
        this.availableWeeksForZones.get(3).add(31);
        this.availableWeeksForZones.get(4).add(18);
        this.availableWeeksForZones.get(4).add(31);
        this.availableWeeksForZones.get(5).add(18);
        this.availableWeeksForZones.get(5).add(31);
    }

    public void organizeExtraFriendlyMatch(Context context) {
        int i;
        Country country;
        int i2;
        Match match;
        int i3;
        int year = this.time.getYear();
        Random random = new Random();
        int i4 = 0;
        while (true) {
            if (i4 >= 6) {
                i = year;
                country = null;
                i2 = -1;
                break;
            }
            int i5 = i4 + 1;
            if (Zone.getZoneWithId(i5, this.zones).getCountries().contains(this.chosenCountry)) {
                int i6 = this.time.getCalendar().get(3) + 8;
                if (i6 > 31) {
                    i = year + 1;
                    i3 = 0;
                } else {
                    i = year;
                    i3 = i6;
                }
                Iterator<Integer> it = this.availableWeeksForZones.get(i4).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    Integer next = it.next();
                    if (next.intValue() > i3) {
                        i2 = next.intValue();
                        break;
                    }
                }
                for (int i7 = 0; i7 < this.availableWeeksForZones.get(i4).size(); i7++) {
                    if (this.availableWeeksForZones.get(i4).get(i7).intValue() == i2) {
                        this.availableWeeksForZones.get(i4).remove(i7);
                    }
                }
                country = null;
                while (true) {
                    if (country != null && country != this.chosenCountry) {
                        break;
                    } else {
                        country = Zone.getZoneWithId(i5, this.zones).getCountries().get(random.nextInt(Zone.getZoneWithId(i5, this.zones).getCountries().size()));
                    }
                }
            } else {
                i4 = i5;
            }
        }
        boolean nextBoolean = random.nextBoolean();
        if (country == null || i2 == -1) {
            return;
        }
        if (nextBoolean) {
            match = new Match(this.chosenCountry.getNationalTeam(), country.getNationalTeam(), null);
        } else {
            match = new Match(country.getNationalTeam(), this.chosenCountry.getNationalTeam(), null);
        }
        match.setDayWeekAndYear(4, i2, i);
        match.setVenue(match.getHomeTeam().getCountry().getStadiumForFriendlyMatch(match.getAwayTeam()));
        this.friendlies.add(match);
        this.messages.add(MessageHelper.buildFriendlyMatchArticle(this.time.getDateString(), match, context));
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01cb, code lost:
    
        if (r1 > r2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ee, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01ef, code lost:
    
        r2 = r1;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01eb, code lost:
    
        if (r1 > r2) goto L66;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateAchievements(Context context) {
        int[] iArr = this.currentMatch.getHomeTeam() == this.chosenCountry.getNationalTeam() ? new int[]{this.currentMatch.getHomeResult(), this.currentMatch.getAwayResult()} : new int[]{this.currentMatch.getAwayResult(), this.currentMatch.getHomeResult()};
        if (iArr[0] > iArr[1]) {
            AchievementHelper.setAchievementResult(0, 1, context);
            AchievementHelper.addToAchievementResult(7, 1, context);
            AchievementHelper.addToAchievementResult(12, 1, context);
            AchievementHelper.addToAchievementResult(23, 1, context);
            AchievementHelper.addToAchievementResult(28, 1, context);
            AchievementHelper.setAchievementResult(5, iArr[0] - iArr[1], context);
            AchievementHelper.setAchievementResult(11, iArr[0] - iArr[1], context);
            AchievementHelper.setAchievementResult(21, iArr[0] - iArr[1], context);
        }
        ArrayList<PlayerStatsTableItem> arrayList = new ArrayList();
        ArrayList<PlayerStatsTableItem> arrayList2 = new ArrayList();
        for (ArchivedMatch archivedMatch : this.archivedMatches) {
            for (Player player : archivedMatch.getUserPlayers()) {
                boolean z = false;
                for (PlayerStatsTableItem playerStatsTableItem : arrayList2) {
                    if (playerStatsTableItem.getPlayer() == player) {
                        playerStatsTableItem.setResult(playerStatsTableItem.getResult() + 1);
                        z = true;
                    }
                }
                if (!z) {
                    arrayList2.add(new PlayerStatsTableItem(player, 1));
                }
            }
            Iterator<MatchReportEvent> it = archivedMatch.getReport().getEvents().iterator();
            while (it.hasNext()) {
                MatchReportEvent next = it.next();
                if (next.getType() == MatchEventType.GOAL || next.getType() == MatchEventType.PENALTY_GOAL) {
                    boolean z2 = false;
                    for (PlayerStatsTableItem playerStatsTableItem2 : arrayList) {
                        if (playerStatsTableItem2.getPlayer() == next.getPlayer()) {
                            playerStatsTableItem2.setResult(playerStatsTableItem2.getResult() + 1);
                            z2 = true;
                        }
                    }
                    if (!z2) {
                        arrayList.add(new PlayerStatsTableItem(next.getPlayer(), 1));
                    }
                }
            }
        }
        int i = 0;
        for (PlayerStatsTableItem playerStatsTableItem3 : arrayList) {
            if (i < playerStatsTableItem3.getResult()) {
                i = playerStatsTableItem3.getResult();
            }
        }
        int i2 = 0;
        for (PlayerStatsTableItem playerStatsTableItem4 : arrayList2) {
            if (i2 < playerStatsTableItem4.getResult()) {
                i2 = playerStatsTableItem4.getResult();
            }
        }
        AchievementHelper.setAchievementResult(10, i, context);
        AchievementHelper.setAchievementResult(18, i, context);
        AchievementHelper.setAchievementResult(25, i, context);
        AchievementHelper.setAchievementResult(31, i, context);
        AchievementHelper.setAchievementResult(8, i2, context);
        AchievementHelper.setAchievementResult(16, i2, context);
        AchievementHelper.setAchievementResult(24, i2, context);
        AchievementHelper.setAchievementResult(30, i2, context);
        Collections.sort(this.archivedMatches, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.13
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                return ((ArchivedMatch) o1).getDate().compareTo(((ArchivedMatch) o2).getDate());
            }
        });
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < this.archivedMatches.size(); i5++) {
            if (this.archivedMatches.get(i5).getHomeTeam().getCountry() == this.chosenCountry) {
                if (this.archivedMatches.get(i5).getHomeResult() <= this.archivedMatches.get(i5).getAwayResult()) {
                }
                i3++;
            } else {
                if (this.archivedMatches.get(i5).getHomeResult() >= this.archivedMatches.get(i5).getAwayResult()) {
                }
                i3++;
            }
        }
        if (i3 <= i4) {
            i3 = i4;
        }
        AchievementHelper.setAchievementResult(19, i3, context);
        AchievementHelper.setAchievementResult(26, i3, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02a9 A[EDGE_INSN: B:119:0x02a9->B:120:0x02a9 BREAK  A[LOOP:4: B:96:0x020f->B:110:0x02a6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x021c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void reactForCallUps(int importance, String cupName, Context context) {
        Interview interview;
        ArrayList arrayList;
        Iterator<Player> it;
        Iterator<Player> it2;
        double d;
        int i;
        List<Match> nextMatches;
        Journalist journalist;
        Random random = new Random();
        if (!this.journalists.isEmpty()) {
            Collections.shuffle(this.journalists);
            Iterator<Journalist> it3 = this.journalists.iterator();
            while (true) {
                if (it3.hasNext()) {
                    journalist = it3.next();
                    if (journalist.getRelationsWithPlayer() > 0) {
                        break;
                    }
                } else {
                    journalist = null;
                    break;
                }
            }
            if (journalist != null) {
                Calendar copyCalendar = this.time.copyCalendar();
                copyCalendar.add(5, random.nextInt(3) + 3);
                interview = new Interview(Time.getDate(copyCalendar), journalist, new ArrayList(), new ArrayList());
                if (random.nextInt(5) == 0) {
                    Player player = null;
                    for (Player player2 : this.chosenCountry.getNationalTeam().getPlayers()) {
                        if (player == null || player.getSkill() < player2.getSkill()) {
                            player = player2;
                        }
                    }
                    Player player3 = null;
                    for (Player player4 : this.chosenCountry.getPlayers()) {
                        if (player3 == null || player3.getSkill() < player4.getSkill()) {
                            player3 = player4;
                        }
                    }
                    if (player.getSkill() >= player3.getSkill()) {
                        interview.getQuestions().add(new InterviewQuestion("starPlayerQuestion", player));
                    }
                }
                if (!cupName.equals("") && interview != null && !interview.existsQuestion("tournamentQuestion")) {
                    interview.getQuestions().add(new InterviewQuestion("tournamentQuestion", cupName));
                }
                if (interview != null && !interview.existsQuestion("nextGameQuestion")) {
                    nextMatches = getNextMatches(this.chosenCountry.getNationalTeam(), 1);
                    if (!nextMatches.isEmpty()) {
                        String[] strArr = new String[2];
                        strArr[0] = context.getString(nextMatches.get(0).getHomeTeam() == this.chosenCountry.getNationalTeam() ? getResources().getIdentifier(nextMatches.get(0).getAwayTeam().getCountry().getCode().toUpperCase(new Locale("en")), "string", getPackageName()) : getResources().getIdentifier(nextMatches.get(0).getHomeTeam().getCountry().getCode().toUpperCase(new Locale("en")), "string", getPackageName()));
                        strArr[1] = nextMatches.get(0).getCompetition() == null ? "yes" : "no";
                        interview.getQuestions().add(new InterviewQuestion("nextGameQuestion", strArr));
                    }
                }
                arrayList = new ArrayList();
                it = this.chosenCountry.getNationalTeam().getPlayers().iterator();
                while (it.hasNext()) {
                    CompletePlayer completePlayer = (CompletePlayer) it.next();
                    if (completePlayer.isNaturalized()) {
                        arrayList.add(completePlayer);
                        if (arrayList.size() <= 3) {
                            changeFansConfidence((byte) -3);
                        } else if (arrayList.size() <= 7) {
                            changeFansConfidence((byte) -2);
                        } else if (arrayList.size() <= 12) {
                            changeFansConfidence((byte) -1);
                        }
                    }
                }
                if (!arrayList.isEmpty() && interview != null) {
                    interview.getQuestions().add(new InterviewQuestion("naturalizedPlayerQuestion", arrayList.get(random.nextInt(arrayList.size()))));
                }
                it2 = this.chosenCountry.getNationalTeam().getPlayers().iterator();
                while (true) {
                    d = 5.0d;
                    if (it2.hasNext()) {
                        break;
                    }
                    Player next = it2.next();
                    if (next.getCaps() == 0) {
                        CompletePlayer completePlayer2 = (CompletePlayer) next;
                        double nextDouble = (random.nextDouble() / 5.0d) + 0.9d;
                        Double.isNaN((importance + 1) * 8);
                        completePlayer2.changeMorale((byte) (r12 * nextDouble));
                        if (random.nextInt(2) == 0) {
                            Calendar copyCalendar2 = this.time.copyCalendar();
                            copyCalendar2.add(5, random.nextInt(3) + 1);
                            this.futureMessages.add(MessageHelper.buildPlayerLookingForDebutArticle(Time.getDate(copyCalendar2), next, importance, cupName));
                            completePlayer2.changeMorale((byte) 5);
                        }
                        if (interview != null && random.nextInt(1) == 0 && !interview.existsQuestion("debutantQuestion")) {
                            interview.getQuestions().add(new InterviewQuestion("debutantQuestion", next));
                        }
                    } else if (next.getCaps() < 15) {
                        double nextDouble2 = (random.nextDouble() / 5.0d) + 0.9d;
                        Double.isNaN((importance + 1) * 2);
                        ((CompletePlayer) next).changeMorale((byte) (r12 * nextDouble2));
                    }
                }
                Player player5 = null;
                Player player6 = null;
                for (Player player7 : this.chosenCountry.getNationalTeam().getPlayers()) {
                    if (player5 != null) {
                        if (player6 != null) {
                            if (player5.getSkill() > player7.getSkill()) {
                                player6 = player5;
                            } else if (player6.getSkill() <= player7.getSkill()) {
                            }
                        }
                        player6 = player7;
                    }
                    player5 = player7;
                }
                if (random.nextInt(2) == 0) {
                    double nextDouble3 = (random.nextDouble() / 5.0d) + 0.9d;
                    Double.isNaN((importance + 1) * 6);
                    ((CompletePlayer) player5).changeMorale((byte) (nextDouble3 * r14));
                    Calendar copyCalendar3 = this.time.copyCalendar();
                    copyCalendar3.add(5, random.nextInt(3) + 1);
                    this.futureMessages.add(MessageHelper.buildPlayerThankfulForTrustArticle(Time.getDate(copyCalendar3), player5, this.chosenCountry.getCode()));
                }
                if (random.nextInt(2) == 0) {
                    double nextDouble4 = (random.nextDouble() / 5.0d) + 0.9d;
                    Double.isNaN((importance + 1) * 4);
                    ((CompletePlayer) player6).changeMorale((byte) (nextDouble4 * r14));
                    Calendar copyCalendar4 = this.time.copyCalendar();
                    copyCalendar4.add(5, random.nextInt(3) + 1);
                    this.futureMessages.add(MessageHelper.buildPlayerThankfulForTrustArticle(Time.getDate(copyCalendar4), player6, this.chosenCountry.getCode()));
                }
                if (interview != null) {
                    if (random.nextBoolean()) {
                        if (!interview.existsQuestion("weakPlayerQuestion")) {
                            interview.getQuestions().add(new InterviewQuestion("weakPlayerQuestion", player5));
                        }
                    } else if (!interview.existsQuestion("weakPlayerQuestion")) {
                        interview.getQuestions().add(new InterviewQuestion("weakPlayerQuestion", player6));
                    }
                }
                Collections.sort(this.chosenCountry.getPlayers(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.14
                    @Override // java.util.Comparator
                    public int compare(Object o1, Object o2) {
                        Player player8 = (Player) o1;
                        Player player9 = (Player) o2;
                        if (player8.getSkill() > player9.getSkill()) {
                            return -1;
                        }
                        return player8.getSkill() < player9.getSkill() ? 1 : 0;
                    }
                });
                i = 0;
                while (i < 10) {
                    Player player8 = this.chosenCountry.getPlayers().get(i);
                    CompletePlayer completePlayer3 = (CompletePlayer) player8;
                    double nextDouble5 = ((random.nextDouble() / d) + 0.9d) * (-1.0d);
                    Double.isNaN((importance + 1) * 5);
                    completePlayer3.changeMorale((byte) (nextDouble5 * r6));
                    if (!player8.isInjured() && !player8.isSuspended()) {
                        if (random.nextInt(3) == 0 && importance != 0) {
                            Calendar copyCalendar5 = this.time.copyCalendar();
                            copyCalendar5.add(5, random.nextInt(3) + 1);
                            Player player9 = null;
                            Player player10 = null;
                            for (Player player11 : this.chosenCountry.getNationalTeam().getPlayers()) {
                                if (player8.getSkill(player8.getFirstPosition()) > player11.getSkill(player8.getFirstPosition()) && player11.getFirstPosition() == player8.getFirstPosition()) {
                                    if (player9 == null) {
                                        player9 = player11;
                                    } else {
                                        player10 = player11;
                                    }
                                }
                            }
                            this.futureMessages.add(MessageHelper.buildPlayerUnhappyNotCalledUpArticle(Time.getDate(copyCalendar5), player8, player9, player10));
                            completePlayer3.changeMorale((byte) -5);
                        }
                        if (interview != null && importance != 0 && random.nextInt(1) == 0 && !interview.existsQuestion("playerMissingQuestion")) {
                            interview.getQuestions().add(new InterviewQuestion("playerMissingQuestion", player8));
                        }
                        if (player8.getCaps() > 10 && player8.getCharisma() > 50 && player8.getCaps() + player8.getCharisma() > 100) {
                            for (Player player12 : this.chosenCountry.getNationalTeam().getPlayers()) {
                                if (player12.getCaps() > 10 && player12.getCharisma() > 50 && player12.getCaps() + player12.getCharisma() > 100) {
                                    ((CompletePlayer) player12).changeMorale((byte) ((random.nextInt(3) + 3) * (-1)));
                                }
                            }
                            if (random.nextInt(1) == 0) {
                                Calendar copyCalendar6 = this.time.copyCalendar();
                                copyCalendar6.add(5, random.nextInt(3) + 1);
                                this.futureMessages.add(MessageHelper.buildPlayersUnhappyLackOfPlayerArticle(Time.getDate(copyCalendar6), player8));
                            }
                            if (interview != null && random.nextInt(1) == 0 && !interview.existsQuestion("playersUnhappyMissingPlayerQuestion")) {
                                interview.getQuestions().add(new InterviewQuestion("playersUnhappyMissingPlayerQuestion", player8));
                            }
                            i++;
                            d = 5.0d;
                        }
                    }
                    i++;
                    d = 5.0d;
                }
                if (interview == null) {
                    this.interviews.add(interview);
                    return;
                }
                return;
            }
        }
        interview = null;
        if (!cupName.equals("")) {
            interview.getQuestions().add(new InterviewQuestion("tournamentQuestion", cupName));
        }
        if (interview != null) {
            nextMatches = getNextMatches(this.chosenCountry.getNationalTeam(), 1);
            if (!nextMatches.isEmpty()) {
            }
        }
        arrayList = new ArrayList();
        it = this.chosenCountry.getNationalTeam().getPlayers().iterator();
        while (it.hasNext()) {
        }
        if (!arrayList.isEmpty()) {
            interview.getQuestions().add(new InterviewQuestion("naturalizedPlayerQuestion", arrayList.get(random.nextInt(arrayList.size()))));
        }
        it2 = this.chosenCountry.getNationalTeam().getPlayers().iterator();
        while (true) {
            d = 5.0d;
            if (it2.hasNext()) {
            }
        }
        Player player52 = null;
        Player player62 = null;
        while (r2.hasNext()) {
        }
        if (random.nextInt(2) == 0) {
        }
        if (random.nextInt(2) == 0) {
        }
        if (interview != null) {
        }
        Collections.sort(this.chosenCountry.getPlayers(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.14
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Player player82 = (Player) o1;
                Player player92 = (Player) o2;
                if (player82.getSkill() > player92.getSkill()) {
                    return -1;
                }
                return player82.getSkill() < player92.getSkill() ? 1 : 0;
            }
        });
        i = 0;
        while (i < 10) {
        }
        if (interview == null) {
        }
    }

    public void setGoalForCompetition(Competition competition, Context context) {
        List<Team> allTeams = competition.getAllTeams();
        Collections.sort(allTeams, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.15
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Team team = (Team) o1;
                Team team2 = (Team) o2;
                if (team.getCountry().getRankingPoints() > team2.getCountry().getRankingPoints()) {
                    return -1;
                }
                return team.getCountry().getRankingPoints() < team2.getCountry().getRankingPoints() ? 1 : 0;
            }
        });
        int i = -1;
        for (int i2 = 0; i2 < allTeams.size(); i2++) {
            if (allTeams.get(i2) == this.chosenCountry.getNationalTeam()) {
                i = i2 + 1;
            }
        }
        if (competition.getId().equals("AFRICA_CUP")) {
            if (i <= 4) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 8) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else if (i <= 14) {
                setCurrentCompetitionGoal(CompetitionGoal.PLAYOFF);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("AMERICA_CUP")) {
            if (i <= 3) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 6) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else if (i <= 10) {
                setCurrentCompetitionGoal(CompetitionGoal.PLAYOFF);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("ASIAN_CHALLENGE_CUP")) {
            if (i <= 3) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 6) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("ASIAN_CUP")) {
            if (i <= 4) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 8) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else if (i <= 14) {
                setCurrentCompetitionGoal(CompetitionGoal.PLAYOFF);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("CARRIBEAN_CUP")) {
            if (i <= 3) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 6) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("CENTRAL_AMERICA_CUP")) {
            if (i <= 3) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 6) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("EAST_CENTRAL_AFRICA_CUP")) {
            if (i <= 3) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 6) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else if (i <= 10) {
                setCurrentCompetitionGoal(CompetitionGoal.PLAYOFF);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("EUROPA_CUP")) {
            if (i <= 4) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 10) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else if (i <= 20) {
                setCurrentCompetitionGoal(CompetitionGoal.PLAYOFF);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("INTERCONTINENTAL_CUP")) {
            if (i <= 3) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 6) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("OCEANIA_CUP")) {
            if (i <= 3) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 6) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("SOUTH_AFRICA_CUP")) {
            if (i <= 3) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 6) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("SOUTH_AMERICA_CUP")) {
            if (i <= 3) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 6) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else if (i <= 10) {
                setCurrentCompetitionGoal(CompetitionGoal.PLAYOFF);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("WEST_AFRICA_CUP")) {
            if (i <= 3) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 6) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        } else if (competition.getId().equals("WORLD_CUP")) {
            if (i <= 6) {
                setCurrentCompetitionGoal(CompetitionGoal.TROPHY);
            } else if (i <= 12) {
                setCurrentCompetitionGoal(CompetitionGoal.TOP4);
            } else if (i <= 28) {
                setCurrentCompetitionGoal(CompetitionGoal.PLAYOFF);
            } else {
                setCurrentCompetitionGoal(CompetitionGoal.NOTHING);
            }
        }
        this.messages.add(MessageHelper.buildTournamentGoalMessage(this.time.getDateString(), competition.getId(), this.currentCompetitionGoal));
    }

    public int getChairmanFaceResource() {
        if (this.chosenCountry.getFaces() == Faces.AFRICAN || this.chosenCountry.getFaces() == Faces.CARRIBEAN || this.chosenCountry.getFaces() == Faces.OCEANIAN) {
            return R.drawable.face_chairman_african;
        }
        if (this.chosenCountry.getFaces() == Faces.AMERICAN || this.chosenCountry.getFaces() == Faces.EUROPEAN || this.chosenCountry.getFaces() == Faces.EUROPEAN_BRITISH || this.chosenCountry.getFaces() == Faces.EUROPEAN_NORTHERN || this.chosenCountry.getFaces() == Faces.EUROPEAN_SOUTHERN) {
            return R.drawable.face_chairman_european;
        }
        if (this.chosenCountry.getFaces() == Faces.ARABIC) {
            return R.drawable.face_chairman_arabic;
        }
        if (this.chosenCountry.getFaces() == Faces.CAUCASIAN || this.chosenCountry.getFaces() == Faces.LATIN) {
            return R.drawable.face_chairman_latin;
        }
        if (this.chosenCountry.getFaces() == Faces.INDIAN) {
            return R.drawable.face_chairman_indian;
        }
        if (this.chosenCountry.getFaces() == Faces.ORIENTAL) {
            return R.drawable.face_chairman_oriental;
        }
        return 0;
    }

    public int getAssistantFaceResource() {
        if (this.chosenCountry.getFaces() == Faces.AFRICAN || this.chosenCountry.getFaces() == Faces.CARRIBEAN || this.chosenCountry.getFaces() == Faces.OCEANIAN) {
            return R.drawable.face_assistant_african;
        }
        if (this.chosenCountry.getFaces() == Faces.AMERICAN || this.chosenCountry.getFaces() == Faces.EUROPEAN || this.chosenCountry.getFaces() == Faces.EUROPEAN_BRITISH || this.chosenCountry.getFaces() == Faces.EUROPEAN_NORTHERN || this.chosenCountry.getFaces() == Faces.EUROPEAN_SOUTHERN) {
            return R.drawable.face_assistant_european;
        }
        if (this.chosenCountry.getFaces() == Faces.ARABIC) {
            return R.drawable.face_assistant_arabic;
        }
        if (this.chosenCountry.getFaces() == Faces.CAUCASIAN || this.chosenCountry.getFaces() == Faces.LATIN) {
            return R.drawable.face_assistant_latin;
        }
        if (this.chosenCountry.getFaces() == Faces.INDIAN) {
            return R.drawable.face_assistant_indian;
        }
        if (this.chosenCountry.getFaces() == Faces.ORIENTAL) {
            return R.drawable.face_assistant_oriental;
        }
        return 0;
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

    public Time getTime() {
        return this.time;
    }

    public void setTime(Time time) {
        this.time = time;
    }

    public Country getChosenCountry() {
        return this.chosenCountry;
    }

    public void setChosenCountry(Country chosenCountry) {
        this.chosenCountry = chosenCountry;
    }

    public List<Competition> getCompetitions() {
        return this.competitions;
    }

    public void setCompetitions(List<Competition> competitions) {
        this.competitions = competitions;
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

    public Team getCarribeanCupTitleHolders() {
        return this.carribeanCupTitleHolders;
    }

    public void setCarribeanCupTitleHolders(Team carribeanCupTitleHolders) {
        this.carribeanCupTitleHolders = carribeanCupTitleHolders;
    }

    public List<Team> getAmericaCupQualifiedTeams() {
        return this.americaCupQualifiedTeams;
    }

    public void setAmericaCupQualifiedTeams(List<Team> americaCupQualifiedTeams) {
        this.americaCupQualifiedTeams = americaCupQualifiedTeams;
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

    public Team getIntercontinentalCupQualifiedTeamFromWorldCup() {
        return this.intercontinentalCupQualifiedTeamFromWorldCup;
    }

    public void setIntercontinentalCupQualifiedTeamFromWorldCup(Team intercontinentalCupQualifiedTeamFromWorldCup) {
        this.intercontinentalCupQualifiedTeamFromWorldCup = intercontinentalCupQualifiedTeamFromWorldCup;
    }

    public List<Message> getMessages() {
        return this.messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }

    public Map<String, Country> getHosts() {
        return this.hosts;
    }

    public void setHosts(Map<String, Country> hosts) {
        this.hosts = hosts;
    }

    public byte getFederationConfidence() {
        return this.federationConfidence;
    }

    public byte getFansConfidence() {
        return this.fansConfidence;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void changeFansConfidence(byte howMuch) {
        double d;
        double d2;
        byte b;
        byte b2 = this.fansConfidence;
        if (b2 + howMuch > 110) {
            this.fansConfidence = (byte) 100;
            return;
        }
        if (b2 > 90 || b2 < 10) {
            d = howMuch;
            d2 = 2.0d;
            Double.isNaN(d);
        } else if (b2 > 80 || b2 < 20) {
            d = howMuch;
            d2 = 1.5d;
            Double.isNaN(d);
        } else {
            if (b2 > 70 || b2 < 30) {
                d = howMuch;
                d2 = 1.25d;
                Double.isNaN(d);
            }
            b = (byte) (b2 + howMuch);
            this.fansConfidence = b;
            if (b > 100) {
                this.fansConfidence = (byte) 100;
            }
            if (this.fansConfidence >= 0) {
                this.fansConfidence = (byte) 0;
                return;
            }
            return;
        }
        howMuch = (byte) (d / d2);
        b = (byte) (b2 + howMuch);
        this.fansConfidence = b;
        if (b > 100) {
        }
        if (this.fansConfidence >= 0) {
        }
    }

    public void changeFederationConfidence(byte howMuch) {
        byte b = this.federationConfidence;
        if (b + howMuch > 110) {
            this.federationConfidence = (byte) 100;
            return;
        }
        byte b2 = (byte) (b + howMuch);
        this.federationConfidence = b2;
        if (b2 > 100) {
            this.federationConfidence = (byte) 100;
        }
        if (this.federationConfidence < 0) {
            this.federationConfidence = (byte) 0;
        }
    }

    public void changePlayersConfidence(byte howMuch) {
        Random random = new Random();
        Iterator<Player> it = this.chosenCountry.getNationalTeam().getStartingLineup().iterator();
        while (it.hasNext()) {
            ((CompletePlayer) it.next()).changeMorale((byte) ((random.nextInt(4) - 2) + howMuch));
        }
    }

    public byte getPlayersConfidence() {
        Iterator<Player> it = this.chosenCountry.getNationalTeam().getPlayers().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().getMorale();
        }
        if (!this.chosenCountry.getNationalTeam().getPlayers().isEmpty()) {
            i /= this.chosenCountry.getNationalTeam().getPlayers().size();
        }
        return (byte) i;
    }

    public byte getMediaConfidence() {
        Iterator<Journalist> it = this.journalists.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().getRelationsWithPlayer();
        }
        if (!this.journalists.isEmpty()) {
            i /= 6;
        }
        return (byte) i;
    }

    public List<Match> getPreviousMatches() {
        return this.previousMatches;
    }

    public void setPreviousMatches(List<Match> previousMatches) {
        this.previousMatches = previousMatches;
    }

    public List<Match> getFriendlies() {
        return this.friendlies;
    }

    public void setFriendlies(List<Match> friendlies) {
        this.friendlies = friendlies;
    }

    public boolean isSelectionsMade() {
        return this.selectionsMade;
    }

    public void setSelectionsMade(boolean selectionsMade) {
        this.selectionsMade = selectionsMade;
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

    public List<Match> getCurrentMatches() {
        return this.currentMatches;
    }

    public void setCurrentMatches(List<Match> currentMatches) {
        this.currentMatches = currentMatches;
    }

    public Map<String, Integer> getRankingCurrentChanges() {
        return this.rankingCurrentChanges;
    }

    public void setRankingCurrentChanges(Map<String, Integer> rankingCurrentChanges) {
        this.rankingCurrentChanges = rankingCurrentChanges;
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

    public List<Message> getFutureMessages() {
        return this.futureMessages;
    }

    public void setFutureMessages(List<Message> futureMessages) {
        this.futureMessages = futureMessages;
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

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0180, code lost:
    
        if (r30.equals("WORLD_CUP") != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0182, code lost:
    
        r6 = 25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0186, code lost:
    
        r6 = 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x029d, code lost:
    
        if (r30.equals("WORLD_CUP") != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0323, code lost:
    
        if (r30.equals("WORLD_CUP") != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x03a3, code lost:
    
        if (r30.equals("WORLD_CUP") != false) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void changeMoraleAfterMatch(String p1, String p2, String p3, String competitionId) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = competitionId.equals("") ? 2 : 1;
        int i6 = -4;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        if (p1.equals("0")) {
            if (p3.equals("0")) {
                if (getCurrentMatchGoal() == MatchGoal.BIG_WIN) {
                    i7 = (-30) / i5;
                    i4 = (-18) / i5;
                    i = (-12) / i5;
                } else if (getCurrentMatchGoal() == MatchGoal.WIN) {
                    i7 = (-20) / i5;
                    i4 = (-14) / i5;
                    i = (-8) / i5;
                } else {
                    i4 = 0;
                    i = 0;
                }
                if (p2.equals("1")) {
                    i = -4;
                    i2 = -6;
                    i6 = -10;
                } else {
                    p2.equals("2");
                    i2 = i4;
                    i6 = i7;
                }
            } else if (p3.equals("1")) {
                if (getCurrentMatchGoal() == MatchGoal.BIG_WIN) {
                    i6 = (-16) / i5;
                    i8 = (-12) / i5;
                    i = (-8) / i5;
                } else if (getCurrentMatchGoal() == MatchGoal.WIN) {
                    i6 = (-14) / i5;
                    i8 = (-10) / i5;
                    i = (-6) / i5;
                } else {
                    i = 0;
                    i6 = 0;
                }
                if (p2.equals("1")) {
                    i = -2;
                    i2 = -3;
                    i6 = -6;
                } else {
                    p2.equals("2");
                    i2 = i8;
                }
            } else {
                if (p3.equals("2")) {
                    if (getCurrentMatchGoal() == MatchGoal.BIG_WIN) {
                        i6 = (-12) / i5;
                        i8 = (-8) / i5;
                        i9 = (-6) / i5;
                    } else if (getCurrentMatchGoal() == MatchGoal.WIN) {
                        i9 = (-4) / i5;
                        i6 = (-8) / i5;
                        i8 = (-6) / i5;
                    } else {
                        i6 = 0;
                    }
                    if (!p2.equals("1") && !p2.equals("2") && p2.equals("3")) {
                        i6 = competitionId.equals("WORLD_CUP") ? 25 : 12;
                        i2 = competitionId.equals("WORLD_CUP") ? 25 : 12;
                        i = competitionId.equals("WORLD_CUP") ? 20 : 10;
                    }
                    i2 = i8;
                    i = i9;
                }
                i = 0;
                i2 = 0;
                i6 = 0;
            }
        } else if (p1.equals("1")) {
            if (p3.equals("2")) {
                if (getCurrentMatchGoal() == MatchGoal.SMALL_LOSS) {
                    i6 = 12 / i5;
                    i8 = 8 / i5;
                    i9 = 4 / i5;
                } else {
                    i6 = 0;
                }
                if (p2.equals("1")) {
                    i = 3;
                    i2 = 6;
                    i6 = 10;
                } else {
                    if (!p2.equals("2") && p2.equals("3")) {
                        i6 = competitionId.equals("WORLD_CUP") ? 30 : 15;
                        i2 = competitionId.equals("WORLD_CUP") ? 30 : 15;
                    }
                    i2 = i8;
                    i = i9;
                }
            } else if (p3.equals("3")) {
                if (getCurrentMatchGoal() == MatchGoal.SMALL_LOSS) {
                    i6 = 16 / i5;
                    i8 = 10 / i5;
                    i9 = 6 / i5;
                } else {
                    i6 = 0;
                }
                if (p2.equals("1")) {
                    i = 4;
                    i2 = 8;
                    i6 = 12;
                } else {
                    if (!p2.equals("2") && p2.equals("3")) {
                        i6 = competitionId.equals("WORLD_CUP") ? 36 : 18;
                        i2 = competitionId.equals("WORLD_CUP") ? 36 : 18;
                        i = competitionId.equals("WORLD_CUP") ? 30 : 15;
                    }
                    i2 = i8;
                    i = i9;
                }
            } else {
                if (p3.equals("4")) {
                    if (getCurrentMatchGoal() == MatchGoal.SMALL_LOSS) {
                        i6 = 18 / i5;
                        i8 = 12 / i5;
                        i9 = 10 / i5;
                    } else {
                        i6 = 0;
                    }
                    if (p2.equals("1")) {
                        i6 = 16;
                        i = 10;
                        i2 = 12;
                    } else {
                        if (!p2.equals("2") && p2.equals("3")) {
                            i6 = competitionId.equals("WORLD_CUP") ? 40 : 20;
                            i2 = competitionId.equals("WORLD_CUP") ? 40 : 20;
                            i = competitionId.equals("WORLD_CUP") ? 36 : 18;
                        }
                        i2 = i8;
                        i = i9;
                    }
                }
                i = 0;
                i2 = 0;
                i6 = 0;
            }
        } else if (p1.equals("2")) {
            if (p3.equals("2")) {
                getCurrentMatchGoal();
                MatchGoal matchGoal = MatchGoal.DRAW;
                if (p2.equals("1")) {
                    i = 2;
                    i2 = 3;
                    i6 = 6;
                } else if (p2.equals("2")) {
                    i = -2;
                    i2 = -2;
                } else if (p2.equals("3")) {
                    i6 = competitionId.equals("WORLD_CUP") ? 30 : 15;
                    i2 = competitionId.equals("WORLD_CUP") ? 30 : 15;
                }
            }
            i = 0;
            i2 = 0;
            i6 = 0;
        } else if (p1.equals("3")) {
            if (p3.equals("3")) {
                if (getCurrentMatchGoal() == MatchGoal.BIG_WIN) {
                    i3 = 1 / i5;
                    i8 = i3;
                    i6 = 3 / i5;
                } else if (getCurrentMatchGoal() == MatchGoal.WIN) {
                    i3 = 2 / i5;
                    i8 = 3 / i5;
                    i6 = 6 / i5;
                } else if (getCurrentMatchGoal() == MatchGoal.DRAW) {
                    i6 = 8 / i5;
                    i3 = 4 / i5;
                    i8 = 6 / i5;
                } else {
                    i3 = 0;
                    i6 = 0;
                }
                if (p2.equals("1")) {
                    i6 += 6;
                    i2 = i8 + 3;
                    i = i3 + 2;
                } else if (p2.equals("2")) {
                    i6 -= 6;
                    i2 = i8 - 3;
                    i = i3 - 2;
                } else if (p2.equals("3")) {
                    i6 = competitionId.equals("WORLD_CUP") ? 30 : 15;
                    i2 = competitionId.equals("WORLD_CUP") ? 30 : 15;
                } else {
                    i = i3;
                    i2 = i8;
                }
            } else {
                if (p3.equals("4")) {
                    if (getCurrentMatchGoal() == MatchGoal.BIG_WIN) {
                        i8 = 2 / i5;
                        i9 = i8;
                        i6 = 4 / i5;
                    } else if (getCurrentMatchGoal() == MatchGoal.WIN) {
                        i6 = 8 / i5;
                        i9 = 3 / i5;
                        i8 = 4 / i5;
                    } else if (getCurrentMatchGoal() == MatchGoal.DRAW) {
                        i6 = 10 / i5;
                        i8 = 8 / i5;
                        i9 = 6 / i5;
                    } else {
                        i6 = 0;
                    }
                    if (p2.equals("1")) {
                        i6 += 6;
                        i2 = i8 + 3;
                        i = i9 + 2;
                    } else {
                        if (!p2.equals("2") && p2.equals("3")) {
                            i6 = competitionId.equals("WORLD_CUP") ? 30 : 15;
                            i2 = competitionId.equals("WORLD_CUP") ? 30 : 15;
                        }
                        i2 = i8;
                        i = i9;
                    }
                }
                i = 0;
                i2 = 0;
                i6 = 0;
            }
        } else {
            if (p1.equals("4")) {
                if (p3.equals("0")) {
                    if (getCurrentMatchGoal() == MatchGoal.SMALL_LOSS) {
                        i8 = (-4) / i5;
                        i9 = (-2) / i5;
                        i6 = (-8) / i5;
                    } else if (getCurrentMatchGoal() == MatchGoal.DRAW) {
                        i8 = (-8) / i5;
                        i9 = (-4) / i5;
                        i6 = (-12) / i5;
                    } else {
                        i6 = 0;
                    }
                    if (!p2.equals("1")) {
                        p2.equals("2");
                        i2 = i8;
                        i = i9;
                    }
                    i = 1;
                    i2 = 2;
                    i6 = 4;
                } else if (p3.equals("1")) {
                    if (getCurrentMatchGoal() == MatchGoal.SMALL_LOSS) {
                        i8 = (-3) / i5;
                        i9 = (-1) / i5;
                        i6 = (-6) / i5;
                    } else if (getCurrentMatchGoal() == MatchGoal.DRAW) {
                        i8 = (-5) / i5;
                        i9 = (-3) / i5;
                        i6 = (-10) / i5;
                    } else {
                        i6 = 0;
                    }
                    if (!p2.equals("1")) {
                        p2.equals("2");
                        i2 = i8;
                        i = i9;
                    }
                    i = 1;
                    i2 = 2;
                    i6 = 4;
                }
            }
            i = 0;
            i2 = 0;
            i6 = 0;
        }
        changeFansConfidence((byte) i2);
        changeFederationConfidence((byte) i);
        for (Player player : this.chosenCountry.getNationalTeam().getPlayers()) {
            if (player.getSelection() >= 0 && player.getSelection() <= 10) {
                ((CompletePlayer) player).changeMorale((byte) i6);
            } else if (player.getSelection() != -1) {
                ((CompletePlayer) player).changeMorale((byte) (i6 / 2));
            }
        }
    }

    public void raiseReputation(Country c, float max, Context context) {
        double skill = c.getSkill();
        Double.isNaN(skill);
        c.setSkill((float) (skill + 0.5d));
        if (c.getSkill() > max) {
            c.setSkill(max);
        }
        if (c == this.chosenCountry) {
            AchievementHelper.setAchievementResult(14, 1, context);
        }
    }

    public void lowerReputation(Country c) {
        double skill = c.getSkill();
        Double.isNaN(skill);
        c.setSkill((float) (skill - 0.5d));
        if (c.getSkill() < 0.5d) {
            c.setSkill(0.5f);
        }
    }

    public void addTrophy(String competitionId, Context context) {
        if (competitionId.equals("WORLD_CUP")) {
            raiseReputation(this.chosenCountry, 10.0f, context);
            raiseReputation(this.chosenCountry, 10.0f, context);
            raiseReputation(this.chosenCountry, 10.0f, context);
        } else if (competitionId.equals("INTERCONTINENTAL_CUP")) {
            raiseReputation(this.chosenCountry, 9.0f, context);
        } else if (competitionId.equals("EUROPA_CUP") || competitionId.equals("ASIAN_CUP") || competitionId.equals("AFRICA_CUP") || competitionId.equals("SOUTH_AMERICA_CUP") || competitionId.equals("NORTH_AMERICA_CUP") || competitionId.equals("OCEANIA_CUP")) {
            float f = 0.0f;
            for (Country country : this.chosenCountry.getContinent().getCountries()) {
                if (country.getSkill() > f) {
                    f = country.getSkill();
                }
            }
            Country country2 = this.chosenCountry;
            Double.isNaN(f);
            raiseReputation(country2, (float) Math.min(10.0d, (float) (r4 + 0.5d)), context);
        }
        this.trophies.add(new Trophy(competitionId, this.time.getYear()));
        saveTrophy(context, competitionId);
    }

    void saveTrophy(Context context, String competitionId) {
        int i;
        if (competitionId.equals("WORLD_CUP")) {
            i = 80;
        } else {
            i = (competitionId.equals("EUROPA_CUP") || competitionId.equals("ASIAN_CUP") || competitionId.equals("AFRICA_CUP") || competitionId.equals("SOUTH_AMERICA_CUP") || competitionId.equals("NORTH_AMERICA_CUP")) ? 50 : 25;
        }
        int maxSkill = (int) (i * ((getCurrentCompetitionById(competitionId).getMaxSkill() + 1.0f) - this.chosenCountry.getSkill()));
        String str = this.time.getYear() + "" + getId();
        String format = new SimpleDateFormat("yyyy.MM.dd").format(new Date(System.currentTimeMillis()));
        SharedPreferences sharedPreferences = context.getSharedPreferences("trophies", 0);
        int i2 = sharedPreferences.getInt("trophies_size", 0);
        boolean z = false;
        for (int i3 = 0; i3 < i2; i3++) {
            StringTokenizer stringTokenizer = new StringTokenizer(sharedPreferences.getString("trophies_" + i3, null), ";");
            if (str.equals(stringTokenizer.nextElement()) && competitionId.equals(stringTokenizer.nextElement())) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("trophies_" + i2, str + ";" + competitionId + ";" + format + ";" + maxSkill + ";" + this.chosenCountry.getCode() + ";false");
        edit.putInt("trophies_size", i2 + 1);
        edit.putBoolean("new_trophy", true);
        edit.commit();
    }

    public List<Player> getNaturalizedPlayers() {
        return this.naturalizedPlayers;
    }

    public void setNaturalizedPlayers(List<Player> naturalizedPlayers) {
        this.naturalizedPlayers = naturalizedPlayers;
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

    public List<ArchivedMatch> getArchivedMatches() {
        return this.archivedMatches;
    }

    public void setArchivedMatches(List<ArchivedMatch> archivedMatches) {
        this.archivedMatches = archivedMatches;
    }

    public int calculateKnowLevel() {
        if (this.chosenCountry.getNationalTeam().getStartingLineup().size() != 11) {
            return -1;
        }
        int max = Math.max(0, 100 - (this.archivedMatches.size() * 10));
        List<Player> startingLineup = this.chosenCountry.getNationalTeam().getStartingLineup();
        Iterator<Player> it = startingLineup.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().getCaps();
        }
        int i2 = i < 50 ? 0 : i > 250 ? 10 : (int) ((i - 50) / 20.0f);
        int i3 = 0;
        for (Player player : startingLineup) {
            for (Player player2 : startingLineup) {
                if (player != player2) {
                    for (ArchivedMatch archivedMatch : this.archivedMatches) {
                        if (archivedMatch.getUserPlayers().contains(player) && archivedMatch.getUserPlayers().contains(player2)) {
                            i3++;
                        }
                    }
                }
            }
        }
        int min = Math.min(10, this.archivedMatches.size()) * 110;
        if (i3 > min) {
            i3 = min;
        }
        return ((i2 * max) + ((min > 0 ? (i3 * 10) / min : 0) * (100 - max))) / 100;
    }

    public int calculateFormationKnowLevel() {
        double d;
        double d2;
        if (this.chosenCountry.getNationalTeam().getStartingLineup().size() != 11) {
            return -1;
        }
        int max = Math.max(0, 100 - (this.archivedMatches.size() * 10));
        List<Player> startingLineup = this.chosenCountry.getNationalTeam().getStartingLineup();
        Iterator<Player> it = startingLineup.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().getCaps();
        }
        if (this.chosenCountry.getNationalTeam().getTactics().getFormation().getName().equals("4-5-1")) {
            d2 = i;
            d = 1.5d;
            Double.isNaN(d2);
        } else {
            d = 1.25d;
            if (this.chosenCountry.getNationalTeam().getTactics().getFormation().getName().equals("4-5-1 (2)")) {
                d2 = i;
                Double.isNaN(d2);
            } else if (this.chosenCountry.getNationalTeam().getTactics().getFormation().getName().equals("4-4-2")) {
                d2 = i;
                Double.isNaN(d2);
            } else {
                d = 0.75d;
                if (this.chosenCountry.getNationalTeam().getTactics().getFormation().getName().equals("4-3-2-1")) {
                    d2 = i;
                    Double.isNaN(d2);
                } else if (this.chosenCountry.getNationalTeam().getTactics().getFormation().getName().equals("4-4-2 (2)")) {
                    d2 = i;
                    Double.isNaN(d2);
                } else if (this.chosenCountry.getNationalTeam().getTactics().getFormation().getName().equals("4-1-2-1-2")) {
                    d2 = i;
                    Double.isNaN(d2);
                } else if (this.chosenCountry.getNationalTeam().getTactics().getFormation().getName().equals("4-3-3")) {
                    d2 = i;
                    Double.isNaN(d2);
                } else {
                    d2 = i;
                    d = 0.5d;
                    Double.isNaN(d2);
                }
            }
        }
        int i2 = (int) (d2 * d);
        int i3 = i2 < 50 ? 0 : i2 > 250 ? 10 : (int) ((i2 - 50) / 20.0f);
        int i4 = 0;
        for (Player player : startingLineup) {
            for (ArchivedMatch archivedMatch : this.archivedMatches) {
                if (archivedMatch.getUserPlayers().contains(player) && archivedMatch.getFormation().getName().equals(this.chosenCountry.getNationalTeam().getTactics().getFormation().getName())) {
                    i4++;
                }
            }
        }
        int min = Math.min(10, this.archivedMatches.size()) * 11;
        if (i4 > min) {
            i4 = min;
        }
        return ((i3 * max) + ((min > 0 ? (i4 * 10) / min : 0) * (100 - max))) / 100;
    }

    Player getNewU21Player(DataBaseHelper dbh, Random random, Position pos) {
        return PlayerGenerator.generateU21Player(dbh, pos, this.chosenCountry, (byte) (random.nextInt(3) + 19), (byte) Math.max(1.0f, (((this.chosenCountry.getSkill() * 10.0f) - 25.0f) + random.nextInt(10)) - random.nextInt(10)), this.zones);
    }

    public List<U21Match> getU21Matches() {
        if (this.other.size() >= 2) {
            return (List) this.other.get(1);
        }
        return new ArrayList();
    }

    void initU21Team(Context context, boolean generate) {
        List<Player> list;
        if (this.other.isEmpty()) {
            list = new ArrayList();
        } else {
            list = (List) this.other.get(0);
        }
        for (Player player : list) {
            if (player.getNationality().getCode().equals(this.chosenCountry.getCode())) {
                this.chosenCountry.getPlayers().add(player);
            }
        }
        list.clear();
        Random random = new Random();
        DataBaseHelper dataBaseHelper = null;
        if (generate) {
            DataBaseHelper dataBaseHelper2 = new DataBaseHelper(context, null);
            try {
                dataBaseHelper2.copyDataBase();
            } catch (IOException e) {
                e.printStackTrace();
            }
            dataBaseHelper2.open();
            dataBaseHelper = dataBaseHelper2;
        }
        List<Player> u21Players = getU21Players(Position.GK);
        for (int i = 0; i < 2; i++) {
            if (u21Players.size() > i) {
                list.add(u21Players.get(i));
                this.chosenCountry.getPlayers().remove(u21Players.get(i));
            } else if (generate) {
                list.add(getNewU21Player(dataBaseHelper, random, Position.GK));
            }
        }
        List<Player> u21Players2 = getU21Players(Position.CB);
        for (int i2 = 0; i2 < 3; i2++) {
            if (u21Players2.size() > i2) {
                list.add(u21Players2.get(i2));
                this.chosenCountry.getPlayers().remove(u21Players2.get(i2));
            } else if (generate) {
                list.add(getNewU21Player(dataBaseHelper, random, Position.CB));
            }
        }
        List<Player> u21Players3 = getU21Players(Position.LB);
        for (int i3 = 0; i3 < 2; i3++) {
            if (u21Players3.size() > i3) {
                list.add(u21Players3.get(i3));
                this.chosenCountry.getPlayers().remove(u21Players3.get(i3));
            } else if (generate) {
                list.add(getNewU21Player(dataBaseHelper, random, Position.LB));
            }
        }
        List<Player> u21Players4 = getU21Players(Position.RB);
        for (int i4 = 0; i4 < 2; i4++) {
            if (u21Players4.size() > i4) {
                list.add(u21Players4.get(i4));
                this.chosenCountry.getPlayers().remove(u21Players4.get(i4));
            } else if (generate) {
                list.add(getNewU21Player(dataBaseHelper, random, Position.RB));
            }
        }
        List<Player> u21Players5 = getU21Players(Position.DM);
        for (int i5 = 0; i5 < 1; i5++) {
            if (u21Players5.size() > i5) {
                list.add(u21Players5.get(i5));
                this.chosenCountry.getPlayers().remove(u21Players5.get(i5));
            } else if (generate) {
                list.add(getNewU21Player(dataBaseHelper, random, Position.DM));
            }
        }
        List<Player> u21Players6 = getU21Players(Position.CM);
        for (int i6 = 0; i6 < 1; i6++) {
            if (u21Players6.size() > i6) {
                list.add(u21Players6.get(i6));
                this.chosenCountry.getPlayers().remove(u21Players6.get(i6));
            } else if (generate) {
                list.add(getNewU21Player(dataBaseHelper, random, Position.CM));
            }
        }
        List<Player> u21Players7 = getU21Players(Position.AM);
        for (int i7 = 0; i7 < 2; i7++) {
            if (u21Players7.size() > i7) {
                list.add(u21Players7.get(i7));
                this.chosenCountry.getPlayers().remove(u21Players7.get(i7));
            } else if (generate) {
                list.add(getNewU21Player(dataBaseHelper, random, Position.AM));
            }
        }
        List<Player> u21Players8 = getU21Players(Position.LW);
        for (int i8 = 0; i8 < 2; i8++) {
            if (u21Players8.size() > i8) {
                list.add(u21Players8.get(i8));
                this.chosenCountry.getPlayers().remove(u21Players8.get(i8));
            } else if (generate) {
                list.add(getNewU21Player(dataBaseHelper, random, Position.LW));
            }
        }
        List<Player> u21Players9 = getU21Players(Position.RW);
        for (int i9 = 0; i9 < 2; i9++) {
            if (u21Players9.size() > i9) {
                list.add(u21Players9.get(i9));
                this.chosenCountry.getPlayers().remove(u21Players9.get(i9));
            } else if (generate) {
                list.add(getNewU21Player(dataBaseHelper, random, Position.RW));
            }
        }
        List<Player> u21Players10 = getU21Players(Position.CF);
        for (int i10 = 0; i10 < 2; i10++) {
            if (u21Players10.size() > i10) {
                list.add(u21Players10.get(i10));
                this.chosenCountry.getPlayers().remove(u21Players10.get(i10));
            } else if (generate) {
                list.add(getNewU21Player(dataBaseHelper, random, Position.CF));
            }
        }
        if (generate) {
            dataBaseHelper.close();
        }
        if (this.other.isEmpty()) {
            this.other.add(list);
        } else {
            this.other.set(0, list);
        }
    }

    List<Player> getU21Players(Position pos) {
        ArrayList arrayList = new ArrayList();
        for (Player player : this.chosenCountry.getPlayers()) {
            if (player.getFirstPosition() == pos && player.getAge() <= 21 && player.getSkill() >= Math.max(1.0f, (this.chosenCountry.getSkill() * 10.0f) - 35.0f)) {
                arrayList.add(player);
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.UserData.16
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Player player2 = (Player) o1;
                Player player3 = (Player) o2;
                if (player2.getSkill() > player3.getSkill()) {
                    return -1;
                }
                return player2.getSkill() < player3.getSkill() ? 1 : 0;
            }
        });
        return arrayList;
    }

    public List<Player> getU21Team() {
        if (this.other.size() > 0) {
            return (List) this.other.get(0);
        }
        return new ArrayList();
    }

    public List<Trophy> getTrophies() {
        return this.trophies;
    }

    public void setTrophies(List<Trophy> trophies) {
        this.trophies = trophies;
    }

    public int getMaximumMoraleOfPlayer() {
        byte b = 0;
        for (Player player : this.chosenCountry.getPlayers()) {
            if (b < player.getMorale()) {
                b = player.getMorale();
            }
        }
        for (Player player2 : this.chosenCountry.getNationalTeam().getPlayers()) {
            if (b < player2.getMorale()) {
                b = player2.getMorale();
            }
        }
        return b;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Player> getPlayersTransferredThisYear() {
        return this.playersTransferredThisYear;
    }

    public void setPlayersTransferredThisYear(List<Player> playersTransferredThisYear) {
        this.playersTransferredThisYear = playersTransferredThisYear;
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

    public List<Country> getOrderFromLastNationsCup() {
        List list = this.other;
        if (list != null && list.size() >= 3) {
            return (List) this.other.get(2);
        }
        return null;
    }

    public List<Country> getOrderFromLastAmericaNationsCup() {
        List list = this.other;
        if (list != null && list.size() >= 4) {
            return (List) this.other.get(3);
        }
        return null;
    }

    public List<Country> getNationsCupGroupWinners(List<Team> europeanTeams) {
        ArrayList arrayList = new ArrayList();
        if (this.other.size() < 3 || ((List) this.other.get(2)).isEmpty()) {
            arrayList.add(getCountry("ITA", europeanTeams));
            arrayList.add(getCountry("BEL", europeanTeams));
            arrayList.add(getCountry("FRA", europeanTeams));
            arrayList.add(getCountry("ESP", europeanTeams));
            arrayList.add(getCountry("AUT", europeanTeams));
            arrayList.add(getCountry("CZE", europeanTeams));
            arrayList.add(getCountry("HUN", europeanTeams));
            arrayList.add(getCountry("WAL", europeanTeams));
            arrayList.add(getCountry("MNE", europeanTeams));
            arrayList.add(getCountry("ARM", europeanTeams));
            arrayList.add(getCountry("SVN", europeanTeams));
            arrayList.add(getCountry("ALB", europeanTeams));
            arrayList.add(getCountry("FRO", europeanTeams));
            arrayList.add(getCountry("GIB", europeanTeams));
            return arrayList;
        }
        List list = (List) this.other.get(2);
        for (int i = 0; i < 4; i++) {
            arrayList.add((Country) list.get(i));
        }
        for (int i2 = 16; i2 < 20; i2++) {
            arrayList.add((Country) list.get(i2));
        }
        for (int i3 = 32; i3 < 36; i3++) {
            arrayList.add((Country) list.get(i3));
        }
        for (int i4 = 48; i4 < 50; i4++) {
            arrayList.add((Country) list.get(i4));
        }
        return arrayList;
    }

    Country getCountry(String code, List<Team> teams) {
        for (Team team : teams) {
            if (team.getCountry().getCode().equals(code)) {
                return team.getCountry();
            }
        }
        return null;
    }

    public void updateNationsCupOrder(NationsCup nc) {
        if (this.other.size() < 3) {
            this.other.add(nc.getOrderedCountries());
        } else {
            this.other.set(2, nc.getOrderedCountries());
        }
    }

    public void updateNationsCupOrder(NationsCup2021 nc) {
        if (this.other.size() < 3) {
            this.other.add(nc.getOrderedCountries());
        } else {
            this.other.set(2, nc.getOrderedCountries());
        }
    }

    public void updateNationsCupOrder(NationsCup2022 nc) {
        if (this.other.size() < 3) {
            this.other.add(nc.getOrderedCountries());
        } else {
            this.other.set(2, nc.getOrderedCountries());
        }
    }

    public void updateNationsCupOrder(NationsCup2024 nc) {
        if (this.other.size() < 3) {
            this.other.add(nc.getOrderedCountries());
        } else {
            this.other.set(2, nc.getOrderedCountries());
        }
    }

    public void updateAmericaNationsCupOrder(AmericaNationsCup2021 nc) {
        if (this.other.size() < 3) {
            this.other.add(new ArrayList());
            this.other.add(nc.getOrderedCountries());
        } else if (this.other.size() < 4) {
            this.other.add(nc.getOrderedCountries());
        } else {
            this.other.set(3, nc.getOrderedCountries());
        }
    }

    public void updateAmericaNationsCupOrder(AmericaNationsCup2022 nc) {
        if (this.other.size() < 3) {
            this.other.add(new ArrayList());
            this.other.add(nc.getOrderedCountries());
        } else if (this.other.size() < 4) {
            this.other.add(nc.getOrderedCountries());
        } else {
            this.other.set(3, nc.getOrderedCountries());
        }
    }

    public List<TeamAnalysis> getAnalyzedTeams() {
        if (this.other.size() < 3) {
            this.other.add(new ArrayList());
            this.other.add(new ArrayList());
            this.other.add(new ArrayList());
        } else if (this.other.size() < 4) {
            this.other.add(new ArrayList());
            this.other.add(new ArrayList());
        } else if (this.other.size() < 5) {
            this.other.add(new ArrayList());
        }
        return (List) this.other.get(4);
    }

    public List<TeamAnalysis> getCurrentAnalyzedTeams() {
        List<TeamAnalysis> analyzedTeams = getAnalyzedTeams();
        ArrayList arrayList = new ArrayList();
        for (TeamAnalysis teamAnalysis : analyzedTeams) {
            if (teamAnalysis.isFinished()) {
                arrayList.add(teamAnalysis);
            }
        }
        return analyzedTeams;
    }

    public void addAnalyzedTeam(Country country) {
        List<TeamAnalysis> analyzedTeams = getAnalyzedTeams();
        analyzedTeams.add(new TeamAnalysis(country.getNationalTeam(), this.time.getDateString()));
        this.other.set(4, analyzedTeams);
    }

    public void removeAnalyzedTeam(Country country) {
        List<TeamAnalysis> analyzedTeams = getAnalyzedTeams();
        TeamAnalysis teamAnalysis = null;
        for (TeamAnalysis teamAnalysis2 : analyzedTeams) {
            if (teamAnalysis2.getAnalyzedTeam().getCountry().getCode().equals(country.getCode())) {
                teamAnalysis = teamAnalysis2;
            }
        }
        if (teamAnalysis != null) {
            analyzedTeams.remove(teamAnalysis);
            this.other.set(4, analyzedTeams);
        }
    }

    void generateFutureStadiums(Country country) {
        Random random = new Random();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 1000; i++) {
            if (random.nextBoolean()) {
                Iterator<Stadium> it = country.getStadiums().iterator();
                int i2 = 0;
                int i3 = 0;
                while (it.hasNext()) {
                    i2 += it.next().getCapacity();
                    i3++;
                }
                Iterator<Stadium> it2 = country.getFutureStadiums().iterator();
                while (it2.hasNext()) {
                    i2 += it2.next().getCapacity();
                    i3++;
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    i2 += ((Stadium) it3.next()).getCapacity();
                    i3++;
                }
                int nextFloat = (((int) ((random.nextFloat() * 2.0f) * (i2 / i3))) / 1000) * 1000;
                if (nextFloat > 120000) {
                    nextFloat = 120000;
                }
                int i4 = nextFloat < 10000 ? 10000 : nextFloat;
                boolean nextBoolean = random.nextBoolean();
                if (country.getFutureStadiums().isEmpty()) {
                    nextBoolean = true;
                }
                arrayList.add(new Stadium(country, nextBoolean ? country.getStadiums().get(random.nextInt(country.getStadiums().size())).getCity() : country.getFutureStadiums().get(random.nextInt(country.getFutureStadiums().size())).getCity(), i4, (byte) 2, 2022 + i));
            }
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            country.addFutureStadium((Stadium) it4.next());
        }
    }
}
