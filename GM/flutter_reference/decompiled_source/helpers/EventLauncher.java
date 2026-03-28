package pl.mkrstudio.truefootballnm.helpers;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import pl.mkrstudio.truefootballnm.enums.EventType;
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.Draw;
import pl.mkrstudio.truefootballnm.objects.Event;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Team;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.Zone;
import pl.mkrstudio.truefootballnm.objects.competitions.AfricaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.AfricaCup2018;
import pl.mkrstudio.truefootballnm.objects.competitions.AfricaCup2021;
import pl.mkrstudio.truefootballnm.objects.competitions.AfricaCup2022;
import pl.mkrstudio.truefootballnm.objects.competitions.AfricaCupQ;
import pl.mkrstudio.truefootballnm.objects.competitions.AfricaCupQ2016;
import pl.mkrstudio.truefootballnm.objects.competitions.AfricaCupQ2018;
import pl.mkrstudio.truefootballnm.objects.competitions.AfricaCupQ2021;
import pl.mkrstudio.truefootballnm.objects.competitions.AfricaCupQ2022;
import pl.mkrstudio.truefootballnm.objects.competitions.AmericaCenturyCup;
import pl.mkrstudio.truefootballnm.objects.competitions.AmericaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.AmericaCup2021;
import pl.mkrstudio.truefootballnm.objects.competitions.AmericaCupQ2021;
import pl.mkrstudio.truefootballnm.objects.competitions.AmericaNationsCup2021;
import pl.mkrstudio.truefootballnm.objects.competitions.AmericaNationsCup2022;
import pl.mkrstudio.truefootballnm.objects.competitions.AsianChallengeCup;
import pl.mkrstudio.truefootballnm.objects.competitions.AsianChallengeCupQ;
import pl.mkrstudio.truefootballnm.objects.competitions.AsianCommunityCup;
import pl.mkrstudio.truefootballnm.objects.competitions.AsianCup;
import pl.mkrstudio.truefootballnm.objects.competitions.AsianCup2016;
import pl.mkrstudio.truefootballnm.objects.competitions.AsianCup2021;
import pl.mkrstudio.truefootballnm.objects.competitions.AsianCupQ;
import pl.mkrstudio.truefootballnm.objects.competitions.AsianCupQ2016;
import pl.mkrstudio.truefootballnm.objects.competitions.AsianCupQ2021;
import pl.mkrstudio.truefootballnm.objects.competitions.CarribeanCup;
import pl.mkrstudio.truefootballnm.objects.competitions.CarribeanCupQ;
import pl.mkrstudio.truefootballnm.objects.competitions.CentralAmericaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.EastAsiaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.EastAsiaCup2021;
import pl.mkrstudio.truefootballnm.objects.competitions.EastAsiaCup2022;
import pl.mkrstudio.truefootballnm.objects.competitions.EastAsiaCupQ;
import pl.mkrstudio.truefootballnm.objects.competitions.EastAsiaCupQ2021;
import pl.mkrstudio.truefootballnm.objects.competitions.EastCentralAfricaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.EuropaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.EuropaCup2016;
import pl.mkrstudio.truefootballnm.objects.competitions.EuropaCup2020;
import pl.mkrstudio.truefootballnm.objects.competitions.EuropaCupQ;
import pl.mkrstudio.truefootballnm.objects.competitions.EuropaCupQ2016;
import pl.mkrstudio.truefootballnm.objects.competitions.EuropaCupQ2018;
import pl.mkrstudio.truefootballnm.objects.competitions.EuropaCupQ2021;
import pl.mkrstudio.truefootballnm.objects.competitions.EuropaCupQ2022;
import pl.mkrstudio.truefootballnm.objects.competitions.IntercontinentalCup;
import pl.mkrstudio.truefootballnm.objects.competitions.IntercontinentalCup2018;
import pl.mkrstudio.truefootballnm.objects.competitions.IntercontinentalCup2022;
import pl.mkrstudio.truefootballnm.objects.competitions.NationsCup;
import pl.mkrstudio.truefootballnm.objects.competitions.NationsCup2021;
import pl.mkrstudio.truefootballnm.objects.competitions.NationsCup2022;
import pl.mkrstudio.truefootballnm.objects.competitions.NationsCup2024;
import pl.mkrstudio.truefootballnm.objects.competitions.OceaniaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.OceaniaCup2016;
import pl.mkrstudio.truefootballnm.objects.competitions.OceaniaCup2021;
import pl.mkrstudio.truefootballnm.objects.competitions.OceaniaCupQ2021;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthAfricaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthAfricaCup2018;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthAfricaCup2022;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthAmericaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthAmericaCup2021;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthAsiaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCup2018;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCup2021;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCup2022;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCupQ;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCupQ2018;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCupQ2021;
import pl.mkrstudio.truefootballnm.objects.competitions.SouthEastAsiaCupQ2022;
import pl.mkrstudio.truefootballnm.objects.competitions.WestAfricaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.WestAfricaCup2018;
import pl.mkrstudio.truefootballnm.objects.competitions.WestAsiaCup;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCup;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCup2021;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCup2022;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCup2026;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica2016;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica2021;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAfrica2026;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2016;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2021;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQAsia2026;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQEurope;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQEurope2016;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQEurope2018;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQEurope2021;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQEurope2026;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica2016;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica2021;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQNorthAmerica2026;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQOceania;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQOceania2016;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQOceania2021;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQOceania2026;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQPlayoffs;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQPlayoffs2021;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQPlayoffs2026;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQSouthAmerica;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQSouthAmerica2021;
import pl.mkrstudio.truefootballnm.objects.competitions.WorldCupQSouthAmerica2026;

/* loaded from: classes.dex */
public class EventLauncher {
    public static Object executeEvent(Event event, UserData ud, Context context) {
        AsianCup2021 asianCup2021;
        AsianCup2016 asianCup2016;
        EastAsiaCup2022 eastAsiaCup2022;
        AfricaCup africaCup;
        AfricaCup2018 africaCup2018;
        AfricaCup2021 africaCup2021;
        AfricaCup2022 africaCup2022;
        System.out.println("Jest " + ud.getTime().getDateString() + ". Wykonuj� event: " + event.getName() + ", " + ((int) event.getNumber()));
        if (event.getName().equals("WORLD_CUP")) {
            if (ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    if (event.getNumber() == 0) {
                        ((WorldCup2022) ud.getCurrentCompetitionById("WORLD_CUP")).initRoundOf16();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        ((WorldCup2022) ud.getCurrentCompetitionById("WORLD_CUP")).initQuarterFinals();
                        return null;
                    }
                    if (event.getNumber() == 2) {
                        ((WorldCup2022) ud.getCurrentCompetitionById("WORLD_CUP")).initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() == 3) {
                        WorldCup2022 worldCup2022 = (WorldCup2022) ud.getCurrentCompetitionById("WORLD_CUP");
                        worldCup2022.init3rdPlaceMatch();
                        worldCup2022.initFinalMatch();
                        return null;
                    }
                    if (event.getNumber() == 4) {
                        ((WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP")).initRoundOf32();
                        return null;
                    }
                    if (event.getNumber() == 5) {
                        ((WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP")).initRoundOf16();
                        return null;
                    }
                    if (event.getNumber() == 6) {
                        ((WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP")).initQuarterFinals();
                        return null;
                    }
                    if (event.getNumber() == 7) {
                        ((WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP")).initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 8) {
                        return null;
                    }
                    WorldCup2026 worldCup2026 = (WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP");
                    worldCup2026.init3rdPlaceMatch();
                    worldCup2026.initFinalMatch();
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    if (event.getNumber() == -1) {
                        WorldCup2022 worldCup20222 = new WorldCup2022(ud.getTime().getYear(), ud.getHost("WORLD_CUP", ud.getTime().getYear()));
                        Draw draw = worldCup20222.draw(ud, ud.getTime().getYear());
                        ud.getCompetitions().add(worldCup20222);
                        return draw;
                    }
                    if (event.getNumber() != -2) {
                        return null;
                    }
                    WorldCup2026 worldCup20262 = new WorldCup2026(ud.getTime().getYear() + 1, ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1));
                    Draw draw2 = worldCup20262.draw(ud, ud.getTime().getYear() + 1);
                    ud.getCompetitions().add(worldCup20262);
                    return draw2;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (event.getNumber() == 0) {
                        if (ud.getCurrentCompetitionById("WORLD_CUP") == null) {
                            return null;
                        }
                        ud.getCompetitions().remove((WorldCup2022) ud.getCurrentCompetitionById("WORLD_CUP"));
                        return null;
                    }
                    if (event.getNumber() != 1 || ud.getCurrentCompetitionById("WORLD_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    if (event.getNumber() == 0) {
                        WorldCup2022 worldCup20223 = (WorldCup2022) ud.getCurrentCompetitionById("WORLD_CUP");
                        if (worldCup20223.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                            return worldCup20223;
                        }
                        return null;
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    WorldCup2026 worldCup20263 = (WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP");
                    if (worldCup20263.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return worldCup20263;
                    }
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION) {
                    return null;
                }
                if (event.getNumber() == 0) {
                    if (!((WorldCup2022) ud.getCurrentCompetitionById("WORLD_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return null;
                    }
                    ud.setSelectionsMade(false);
                    return null;
                }
                if (event.getNumber() != 1 || !((WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (ud.getVersion().equals("4.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    if (event.getNumber() == 0) {
                        ((WorldCup2021) ud.getCurrentCompetitionById("WORLD_CUP")).initRoundOf16();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        ((WorldCup2021) ud.getCurrentCompetitionById("WORLD_CUP")).initQuarterFinals();
                        return null;
                    }
                    if (event.getNumber() == 2) {
                        ((WorldCup2021) ud.getCurrentCompetitionById("WORLD_CUP")).initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() == 3) {
                        WorldCup2021 worldCup2021 = (WorldCup2021) ud.getCurrentCompetitionById("WORLD_CUP");
                        worldCup2021.init3rdPlaceMatch();
                        worldCup2021.initFinalMatch();
                        return null;
                    }
                    if (event.getNumber() == 4) {
                        ((WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP")).initRoundOf32();
                        return null;
                    }
                    if (event.getNumber() == 5) {
                        ((WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP")).initRoundOf16();
                        return null;
                    }
                    if (event.getNumber() == 6) {
                        ((WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP")).initQuarterFinals();
                        return null;
                    }
                    if (event.getNumber() == 7) {
                        ((WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP")).initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 8) {
                        return null;
                    }
                    WorldCup2026 worldCup20264 = (WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP");
                    worldCup20264.init3rdPlaceMatch();
                    worldCup20264.initFinalMatch();
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    if (event.getNumber() == -1) {
                        WorldCup2021 worldCup20212 = new WorldCup2021(ud.getTime().getYear(), ud.getHost("WORLD_CUP", ud.getTime().getYear()));
                        Draw draw3 = worldCup20212.draw(ud, ud.getTime().getYear());
                        ud.getCompetitions().add(worldCup20212);
                        return draw3;
                    }
                    if (event.getNumber() != -2) {
                        return null;
                    }
                    WorldCup2026 worldCup20265 = new WorldCup2026(ud.getTime().getYear() + 1, ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1));
                    Draw draw4 = worldCup20265.draw(ud, ud.getTime().getYear() + 1);
                    ud.getCompetitions().add(worldCup20265);
                    return draw4;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (event.getNumber() == 0) {
                        if (ud.getCurrentCompetitionById("WORLD_CUP") == null) {
                            return null;
                        }
                        ud.getCompetitions().remove((WorldCup2021) ud.getCurrentCompetitionById("WORLD_CUP"));
                        return null;
                    }
                    if (event.getNumber() != 1 || ud.getCurrentCompetitionById("WORLD_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    if (event.getNumber() == 0) {
                        WorldCup2021 worldCup20213 = (WorldCup2021) ud.getCurrentCompetitionById("WORLD_CUP");
                        if (worldCup20213.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                            return worldCup20213;
                        }
                        return null;
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    WorldCup2026 worldCup20266 = (WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP");
                    if (worldCup20266.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return worldCup20266;
                    }
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION) {
                    return null;
                }
                if (event.getNumber() == 0) {
                    if (!((WorldCup2021) ud.getCurrentCompetitionById("WORLD_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return null;
                    }
                    ud.setSelectionsMade(false);
                    return null;
                }
                if (event.getNumber() != 1 || !((WorldCup2026) ud.getCurrentCompetitionById("WORLD_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                WorldCup worldCup = (WorldCup) ud.getCurrentCompetitionById("WORLD_CUP");
                if (event.getNumber() == 0) {
                    worldCup.initRoundOf16();
                    return null;
                }
                if (event.getNumber() == 1) {
                    worldCup.initQuarterFinals();
                    return null;
                }
                if (event.getNumber() == 2) {
                    worldCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 3) {
                    return null;
                }
                worldCup.init3rdPlaceMatch();
                worldCup.initFinalMatch();
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                WorldCup worldCup2 = new WorldCup(ud.getTime().getYear() + 1, ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1));
                Draw draw5 = worldCup2.draw(ud, ud.getTime().getYear() + 1);
                ud.getCompetitions().add(worldCup2);
                return draw5;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("WORLD_CUP") == null) {
                    return null;
                }
                WorldCup worldCup3 = (WorldCup) ud.getCurrentCompetitionById("WORLD_CUP");
                Team advancedTeam = worldCup3.getKnockoutPhase1().get(4).getMatches().get(0).getAdvancedTeam(worldCup3.getKnockoutPhase1().get(4).getRule());
                Team lostTeam = worldCup3.getKnockoutPhase1().get(4).getMatches().get(0).getLostTeam(worldCup3.getKnockoutPhase1().get(4).getRule());
                if (advancedTeam.getCountry() == ud.getHost("WORLD_CUP", ud.getTime().getYear() + 4)) {
                    ud.setIntercontinentalCupQualifiedTeamFromWorldCup(lostTeam);
                } else {
                    ud.setIntercontinentalCupQualifiedTeamFromWorldCup(advancedTeam);
                }
                ud.getCompetitions().remove(worldCup3);
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                WorldCup worldCup4 = (WorldCup) ud.getCurrentCompetitionById("WORLD_CUP");
                if (worldCup4.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return worldCup4;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((WorldCup) ud.getCurrentCompetitionById("WORLD_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("EUROPA_CUP")) {
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                    EuropaCup2020 europaCup2020 = (EuropaCup2020) ud.getCurrentCompetitionById("EUROPA_CUP");
                    if (event.getNumber() == 0) {
                        europaCup2020.initRoundOf16();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        europaCup2020.initQuarterFinals();
                        return null;
                    }
                    if (event.getNumber() == 2) {
                        europaCup2020.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 3) {
                        return null;
                    }
                    europaCup2020.initFinalMatch();
                    return null;
                }
                if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                    EuropaCup2016 europaCup2016 = (EuropaCup2016) ud.getCurrentCompetitionById("EUROPA_CUP");
                    if (event.getNumber() == 0) {
                        europaCup2016.initRoundOf16();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        europaCup2016.initQuarterFinals();
                        return null;
                    }
                    if (event.getNumber() == 2) {
                        europaCup2016.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 3) {
                        return null;
                    }
                    europaCup2016.initFinalMatch();
                    return null;
                }
                EuropaCup europaCup = (EuropaCup) ud.getCurrentCompetitionById("EUROPA_CUP");
                if (event.getNumber() == 0) {
                    europaCup.initRoundOf16();
                    return null;
                }
                if (event.getNumber() == 1) {
                    europaCup.initQuarterFinals();
                    return null;
                }
                if (event.getNumber() == 2) {
                    europaCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 3) {
                    return null;
                }
                europaCup.initFinalMatch();
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                    EuropaCup2020 europaCup20202 = new EuropaCup2020(ud.getTime().getYear(), ud.getHost("EUROPA_CUP", ud.getTime().getYear()));
                    Draw draw6 = europaCup20202.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(europaCup20202);
                    return draw6;
                }
                if (ud.getVersion().equals("3.0")) {
                    EuropaCup2016 europaCup20162 = new EuropaCup2016(ud.getTime().getYear(), ud.getHost("EUROPA_CUP", ud.getTime().getYear()));
                    Draw draw7 = europaCup20162.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(europaCup20162);
                    return draw7;
                }
                if (ud.getVersion().equals("2.0")) {
                    EuropaCup2016 europaCup20163 = new EuropaCup2016(ud.getTime().getYear() + 1, ud.getHost("EUROPA_CUP", ud.getTime().getYear() + 1));
                    Draw draw8 = europaCup20163.draw(ud, ud.getTime().getYear() + 1);
                    ud.getCompetitions().add(europaCup20163);
                    return draw8;
                }
                EuropaCup europaCup2 = new EuropaCup(ud.getTime().getYear() + 1, ud.getHost("EUROPA_CUP", ud.getTime().getYear() + 1));
                Draw draw9 = europaCup2.draw(ud, ud.getTime().getYear() + 1);
                ud.getCompetitions().add(europaCup2);
                return draw9;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                    EuropaCup2020 europaCup20203 = (EuropaCup2020) ud.getCurrentCompetitionById("EUROPA_CUP");
                    Team advancedTeam2 = europaCup20203.getKnockoutPhase1().get(3).getMatches().get(0).getAdvancedTeam(europaCup20203.getKnockoutPhase1().get(3).getRule());
                    Team lostTeam2 = europaCup20203.getKnockoutPhase1().get(3).getMatches().get(0).getLostTeam(europaCup20203.getKnockoutPhase1().get(3).getRule());
                    Team lostTeam3 = europaCup20203.getKnockoutPhase1().get(2).getMatches().get(0).getLostTeam(europaCup20203.getKnockoutPhase1().get(2).getRule());
                    if (ud.getCurrentCompetitionById("EUROPA_CUP") != null) {
                        if (ud.getVersion().equals("4.0")) {
                            if (advancedTeam2.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && advancedTeam2 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                                ud.setIntercontinentalCupQualifiedEuropeanTeam(advancedTeam2);
                            } else if (lostTeam2.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && lostTeam2 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                                ud.setIntercontinentalCupQualifiedEuropeanTeam(lostTeam2);
                            } else {
                                ud.setIntercontinentalCupQualifiedEuropeanTeam(lostTeam3);
                            }
                        } else {
                            ud.setIntercontinentalCupQualifiedEuropeanTeam(advancedTeam2);
                        }
                    }
                    ud.getCompetitions().remove(europaCup20203);
                    return null;
                }
                if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                    EuropaCup2016 europaCup20164 = (EuropaCup2016) ud.getCurrentCompetitionById("EUROPA_CUP");
                    Team advancedTeam3 = europaCup20164.getKnockoutPhase1().get(3).getMatches().get(0).getAdvancedTeam(europaCup20164.getKnockoutPhase1().get(3).getRule());
                    Team lostTeam4 = europaCup20164.getKnockoutPhase1().get(3).getMatches().get(0).getLostTeam(europaCup20164.getKnockoutPhase1().get(3).getRule());
                    Team lostTeam5 = europaCup20164.getKnockoutPhase1().get(2).getMatches().get(0).getLostTeam(europaCup20164.getKnockoutPhase1().get(2).getRule());
                    if (ud.getCurrentCompetitionById("EUROPA_CUP") != null) {
                        if (advancedTeam3.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && advancedTeam3 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                            ud.setIntercontinentalCupQualifiedEuropeanTeam(advancedTeam3);
                        } else if (lostTeam4.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && lostTeam4 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                            ud.setIntercontinentalCupQualifiedEuropeanTeam(lostTeam4);
                        } else {
                            ud.setIntercontinentalCupQualifiedEuropeanTeam(lostTeam5);
                        }
                    }
                    ud.getCompetitions().remove(europaCup20164);
                    return null;
                }
                EuropaCup europaCup3 = (EuropaCup) ud.getCurrentCompetitionById("EUROPA_CUP");
                Team advancedTeam4 = europaCup3.getKnockoutPhase1().get(3).getMatches().get(0).getAdvancedTeam(europaCup3.getKnockoutPhase1().get(3).getRule());
                Team lostTeam6 = europaCup3.getKnockoutPhase1().get(3).getMatches().get(0).getLostTeam(europaCup3.getKnockoutPhase1().get(3).getRule());
                Team lostTeam7 = europaCup3.getKnockoutPhase1().get(2).getMatches().get(0).getLostTeam(europaCup3.getKnockoutPhase1().get(2).getRule());
                if (ud.getCurrentCompetitionById("EUROPA_CUP") != null) {
                    if (advancedTeam4.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && advancedTeam4 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedEuropeanTeam(advancedTeam4);
                    } else if (lostTeam6.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && lostTeam6 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedEuropeanTeam(lostTeam6);
                    } else {
                        ud.setIntercontinentalCupQualifiedEuropeanTeam(lostTeam7);
                    }
                }
                ud.getCompetitions().remove(europaCup3);
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                    EuropaCup2020 europaCup20204 = (EuropaCup2020) ud.getCurrentCompetitionById("EUROPA_CUP");
                    if (europaCup20204 == null || !europaCup20204.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return null;
                    }
                    return europaCup20204;
                }
                if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                    EuropaCup2016 europaCup20165 = (EuropaCup2016) ud.getCurrentCompetitionById("EUROPA_CUP");
                    if (europaCup20165.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return europaCup20165;
                    }
                    return null;
                }
                EuropaCup europaCup4 = (EuropaCup) ud.getCurrentCompetitionById("EUROPA_CUP");
                if (europaCup4.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return europaCup4;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION) {
                return null;
            }
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (!((EuropaCup2020) ud.getCurrentCompetitionById("EUROPA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                if (!((EuropaCup2016) ud.getCurrentCompetitionById("EUROPA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (!((EuropaCup) ud.getCurrentCompetitionById("EUROPA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("SOUTH_AMERICA_CUP")) {
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    SouthAmericaCup2021 southAmericaCup2021 = (SouthAmericaCup2021) ud.getCurrentCompetitionById("SOUTH_AMERICA_CUP");
                    if (event.getNumber() == 0) {
                        southAmericaCup2021.initQuarterFinals();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        southAmericaCup2021.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    southAmericaCup2021.init3rdPlaceMatch();
                    southAmericaCup2021.initFinalMatch();
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    SouthAmericaCup2021 southAmericaCup20212 = new SouthAmericaCup2021(ud.getTime().getYear() + 1, ud.getHost("SOUTH_AMERICA_CUP", ud.getTime().getYear() + 1));
                    Draw draw10 = southAmericaCup20212.draw(ud, ud.getTime().getYear() + 1);
                    ud.getCompetitions().add(southAmericaCup20212);
                    return draw10;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("SOUTH_AMERICA_CUP") == null) {
                        return null;
                    }
                    SouthAmericaCup2021 southAmericaCup20213 = (SouthAmericaCup2021) ud.getCurrentCompetitionById("SOUTH_AMERICA_CUP");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(southAmericaCup20213.getKnockoutPhase1().get(3).getMatches().get(0).getAdvancedTeam(southAmericaCup20213.getKnockoutPhase1().get(3).getRule()));
                    arrayList.add(southAmericaCup20213.getKnockoutPhase1().get(3).getMatches().get(0).getLostTeam(southAmericaCup20213.getKnockoutPhase1().get(3).getRule()));
                    arrayList.add(southAmericaCup20213.getKnockoutPhase1().get(2).getMatches().get(0).getAdvancedTeam(southAmericaCup20213.getKnockoutPhase1().get(2).getRule()));
                    arrayList.add(southAmericaCup20213.getKnockoutPhase1().get(2).getMatches().get(0).getLostTeam(southAmericaCup20213.getKnockoutPhase1().get(2).getRule()));
                    arrayList.add(southAmericaCup20213.getKnockoutPhase1().get(0).getMatches().get(0).getLostTeam(southAmericaCup20213.getKnockoutPhase1().get(2).getRule()));
                    if (ud.getVersion().equals("4.0")) {
                        if (((Team) arrayList.get(0)).getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && arrayList.get(0) != ud.getIntercontinentalCupQualifiedTeamFromWorldCup() && Zone.getZoneWithId(2, ud.getZones()).getCountries().contains(((Team) arrayList.get(0)).getCountry())) {
                            ud.setIntercontinentalCupQualifiedSouthAmericanTeam((Team) arrayList.get(0));
                        } else if (((Team) arrayList.get(1)).getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && arrayList.get(1) != ud.getIntercontinentalCupQualifiedTeamFromWorldCup() && Zone.getZoneWithId(2, ud.getZones()).getCountries().contains(((Team) arrayList.get(1)).getCountry())) {
                            ud.setIntercontinentalCupQualifiedSouthAmericanTeam((Team) arrayList.get(1));
                        } else if (((Team) arrayList.get(2)).getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && arrayList.get(2) != ud.getIntercontinentalCupQualifiedTeamFromWorldCup() && Zone.getZoneWithId(2, ud.getZones()).getCountries().contains(((Team) arrayList.get(2)).getCountry())) {
                            ud.setIntercontinentalCupQualifiedSouthAmericanTeam((Team) arrayList.get(2));
                        } else if (((Team) arrayList.get(3)).getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && arrayList.get(3) != ud.getIntercontinentalCupQualifiedTeamFromWorldCup() && Zone.getZoneWithId(2, ud.getZones()).getCountries().contains(((Team) arrayList.get(3)).getCountry())) {
                            ud.setIntercontinentalCupQualifiedSouthAmericanTeam((Team) arrayList.get(3));
                        } else if (((Team) arrayList.get(4)).getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1) && arrayList.get(4) != ud.getIntercontinentalCupQualifiedTeamFromWorldCup() && Zone.getZoneWithId(2, ud.getZones()).getCountries().contains(((Team) arrayList.get(4)).getCountry())) {
                            ud.setIntercontinentalCupQualifiedSouthAmericanTeam((Team) arrayList.get(4));
                        }
                    } else {
                        ud.setIntercontinentalCupQualifiedSouthAmericanTeam((Team) arrayList.get(0));
                    }
                    ud.getCompetitions().remove(southAmericaCup20213);
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    SouthAmericaCup2021 southAmericaCup20214 = (SouthAmericaCup2021) ud.getCurrentCompetitionById("SOUTH_AMERICA_CUP");
                    if (southAmericaCup20214.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return southAmericaCup20214;
                    }
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || !((SouthAmericaCup2021) ud.getCurrentCompetitionById("SOUTH_AMERICA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                SouthAmericaCup southAmericaCup = (SouthAmericaCup) ud.getCurrentCompetitionById("SOUTH_AMERICA_CUP");
                if (event.getNumber() == 0) {
                    southAmericaCup.initQuarterFinals();
                    return null;
                }
                if (event.getNumber() == 1) {
                    southAmericaCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 2) {
                    return null;
                }
                southAmericaCup.init3rdPlaceMatch();
                southAmericaCup.initFinalMatch();
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                SouthAmericaCup southAmericaCup2 = new SouthAmericaCup(ud.getTime().getYear() + 1, ud.getHost("SOUTH_AMERICA_CUP", ud.getTime().getYear() + 1));
                Draw draw11 = southAmericaCup2.draw(ud, ud.getTime().getYear() + 1);
                ud.getCompetitions().add(southAmericaCup2);
                return draw11;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("SOUTH_AMERICA_CUP") == null) {
                    return null;
                }
                SouthAmericaCup southAmericaCup3 = (SouthAmericaCup) ud.getCurrentCompetitionById("SOUTH_AMERICA_CUP");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(southAmericaCup3.getKnockoutPhase1().get(3).getMatches().get(0).getAdvancedTeam(southAmericaCup3.getKnockoutPhase1().get(3).getRule()));
                arrayList2.add(southAmericaCup3.getKnockoutPhase1().get(3).getMatches().get(0).getLostTeam(southAmericaCup3.getKnockoutPhase1().get(3).getRule()));
                arrayList2.add(southAmericaCup3.getKnockoutPhase1().get(2).getMatches().get(0).getAdvancedTeam(southAmericaCup3.getKnockoutPhase1().get(2).getRule()));
                arrayList2.add(southAmericaCup3.getKnockoutPhase1().get(2).getMatches().get(0).getLostTeam(southAmericaCup3.getKnockoutPhase1().get(2).getRule()));
                arrayList2.add(southAmericaCup3.getKnockoutPhase1().get(0).getMatches().get(0).getLostTeam(southAmericaCup3.getKnockoutPhase1().get(2).getRule()));
                if (((Team) arrayList2.get(0)).getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && arrayList2.get(0) != ud.getIntercontinentalCupQualifiedTeamFromWorldCup() && Zone.getZoneWithId(2, ud.getZones()).getCountries().contains(((Team) arrayList2.get(0)).getCountry())) {
                    ud.setIntercontinentalCupQualifiedSouthAmericanTeam((Team) arrayList2.get(0));
                } else if (((Team) arrayList2.get(1)).getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && arrayList2.get(1) != ud.getIntercontinentalCupQualifiedTeamFromWorldCup() && Zone.getZoneWithId(2, ud.getZones()).getCountries().contains(((Team) arrayList2.get(1)).getCountry())) {
                    ud.setIntercontinentalCupQualifiedSouthAmericanTeam((Team) arrayList2.get(1));
                } else if (((Team) arrayList2.get(2)).getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && arrayList2.get(2) != ud.getIntercontinentalCupQualifiedTeamFromWorldCup() && Zone.getZoneWithId(2, ud.getZones()).getCountries().contains(((Team) arrayList2.get(2)).getCountry())) {
                    ud.setIntercontinentalCupQualifiedSouthAmericanTeam((Team) arrayList2.get(2));
                } else if (((Team) arrayList2.get(3)).getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && arrayList2.get(3) != ud.getIntercontinentalCupQualifiedTeamFromWorldCup() && Zone.getZoneWithId(2, ud.getZones()).getCountries().contains(((Team) arrayList2.get(3)).getCountry())) {
                    ud.setIntercontinentalCupQualifiedSouthAmericanTeam((Team) arrayList2.get(3));
                } else if (((Team) arrayList2.get(4)).getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && arrayList2.get(4) != ud.getIntercontinentalCupQualifiedTeamFromWorldCup() && Zone.getZoneWithId(2, ud.getZones()).getCountries().contains(((Team) arrayList2.get(4)).getCountry())) {
                    ud.setIntercontinentalCupQualifiedSouthAmericanTeam((Team) arrayList2.get(4));
                }
                ud.getCompetitions().remove(southAmericaCup3);
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                SouthAmericaCup southAmericaCup4 = (SouthAmericaCup) ud.getCurrentCompetitionById("SOUTH_AMERICA_CUP");
                if (southAmericaCup4.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return southAmericaCup4;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((SouthAmericaCup) ud.getCurrentCompetitionById("SOUTH_AMERICA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("AFRICA_CUP")) {
            if (ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    AfricaCup2022 africaCup20222 = (AfricaCup2022) ud.getCurrentCompetitionById("AFRICA_CUP");
                    if (africaCup20222 != null && event.getNumber() == 0) {
                        africaCup20222.initRoundOf16();
                        return null;
                    }
                    if (africaCup20222 != null && event.getNumber() == 1) {
                        africaCup20222.initQuarterFinals();
                        return null;
                    }
                    if (africaCup20222 != null && event.getNumber() == 2) {
                        africaCup20222.initSemiFinals();
                        return null;
                    }
                    if (africaCup20222 != null && event.getNumber() == 3) {
                        africaCup20222.init3rdPlaceMatch();
                        africaCup20222.initFinalMatch();
                        return null;
                    }
                    if (africaCup20222 == null || event.getNumber() != 4 || ud.getTime().getYear() % 4 != 3) {
                        return null;
                    }
                    Team advancedTeam5 = africaCup20222.getKnockoutPhase1().get(4).getMatches().get(0).getAdvancedTeam(africaCup20222.getKnockoutPhase1().get(4).getRule());
                    Team lostTeam8 = africaCup20222.getKnockoutPhase1().get(4).getMatches().get(0).getLostTeam(africaCup20222.getKnockoutPhase1().get(4).getRule());
                    Team advancedTeam6 = africaCup20222.getKnockoutPhase1().get(3).getMatches().get(0).getAdvancedTeam(africaCup20222.getKnockoutPhase1().get(3).getRule());
                    if (advancedTeam5.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1) && advancedTeam5 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedAfricanTeam(advancedTeam5);
                        return null;
                    }
                    if (lostTeam8.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1) && lostTeam8 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedAfricanTeam(lostTeam8);
                        return null;
                    }
                    ud.setIntercontinentalCupQualifiedAfricanTeam(advancedTeam6);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    AfricaCup2022 africaCup20223 = new AfricaCup2022(ud.getTime().getYear(), ud.getHost("AFRICA_CUP", ud.getTime().getYear()));
                    Draw draw12 = africaCup20223.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(africaCup20223);
                    return draw12;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("AFRICA_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((AfricaCup2022) ud.getCurrentCompetitionById("AFRICA_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    AfricaCup2022 africaCup20224 = (AfricaCup2022) ud.getCurrentCompetitionById("AFRICA_CUP");
                    if (africaCup20224 == null || !africaCup20224.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return null;
                    }
                    return africaCup20224;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || (africaCup2022 = (AfricaCup2022) ud.getCurrentCompetitionById("AFRICA_CUP")) == null || !africaCup2022.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (ud.getVersion().equals("4.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    AfricaCup2021 africaCup20212 = (AfricaCup2021) ud.getCurrentCompetitionById("AFRICA_CUP");
                    if (africaCup20212 != null && event.getNumber() == 0) {
                        africaCup20212.initRoundOf16();
                        return null;
                    }
                    if (africaCup20212 != null && event.getNumber() == 1) {
                        africaCup20212.initQuarterFinals();
                        return null;
                    }
                    if (africaCup20212 != null && event.getNumber() == 2) {
                        africaCup20212.initSemiFinals();
                        return null;
                    }
                    if (africaCup20212 != null && event.getNumber() == 3) {
                        africaCup20212.init3rdPlaceMatch();
                        africaCup20212.initFinalMatch();
                        return null;
                    }
                    if (africaCup20212 == null || event.getNumber() != 4 || ud.getTime().getYear() % 4 != 3) {
                        return null;
                    }
                    Team advancedTeam7 = africaCup20212.getKnockoutPhase1().get(4).getMatches().get(0).getAdvancedTeam(africaCup20212.getKnockoutPhase1().get(4).getRule());
                    Team lostTeam9 = africaCup20212.getKnockoutPhase1().get(4).getMatches().get(0).getLostTeam(africaCup20212.getKnockoutPhase1().get(4).getRule());
                    Team advancedTeam8 = africaCup20212.getKnockoutPhase1().get(3).getMatches().get(0).getAdvancedTeam(africaCup20212.getKnockoutPhase1().get(3).getRule());
                    if (advancedTeam7.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1) && advancedTeam7 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedAfricanTeam(advancedTeam7);
                        return null;
                    }
                    if (lostTeam9.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1) && lostTeam9 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedAfricanTeam(lostTeam9);
                        return null;
                    }
                    ud.setIntercontinentalCupQualifiedAfricanTeam(advancedTeam8);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    AfricaCup2021 africaCup20213 = new AfricaCup2021(ud.getTime().getYear(), ud.getHost("AFRICA_CUP", ud.getTime().getYear()));
                    Draw draw13 = africaCup20213.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(africaCup20213);
                    return draw13;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("AFRICA_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((AfricaCup2021) ud.getCurrentCompetitionById("AFRICA_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    AfricaCup2021 africaCup20214 = (AfricaCup2021) ud.getCurrentCompetitionById("AFRICA_CUP");
                    if (africaCup20214 == null || !africaCup20214.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return null;
                    }
                    return africaCup20214;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || (africaCup2021 = (AfricaCup2021) ud.getCurrentCompetitionById("AFRICA_CUP")) == null || !africaCup2021.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    AfricaCup2018 africaCup20182 = (AfricaCup2018) ud.getCurrentCompetitionById("AFRICA_CUP");
                    if (africaCup20182 != null && event.getNumber() == 0) {
                        africaCup20182.initRoundOf16();
                        return null;
                    }
                    if (africaCup20182 != null && event.getNumber() == 1) {
                        africaCup20182.initQuarterFinals();
                        return null;
                    }
                    if (africaCup20182 != null && event.getNumber() == 2) {
                        africaCup20182.initSemiFinals();
                        return null;
                    }
                    if (africaCup20182 != null && event.getNumber() == 3) {
                        africaCup20182.init3rdPlaceMatch();
                        africaCup20182.initFinalMatch();
                        return null;
                    }
                    if (africaCup20182 == null || event.getNumber() != 4 || ud.getTime().getYear() % 4 != 3) {
                        return null;
                    }
                    Team advancedTeam9 = africaCup20182.getKnockoutPhase1().get(4).getMatches().get(0).getAdvancedTeam(africaCup20182.getKnockoutPhase1().get(4).getRule());
                    Team lostTeam10 = africaCup20182.getKnockoutPhase1().get(4).getMatches().get(0).getLostTeam(africaCup20182.getKnockoutPhase1().get(4).getRule());
                    Team advancedTeam10 = africaCup20182.getKnockoutPhase1().get(3).getMatches().get(0).getAdvancedTeam(africaCup20182.getKnockoutPhase1().get(3).getRule());
                    if (advancedTeam9.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1) && advancedTeam9 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedAfricanTeam(advancedTeam9);
                        return null;
                    }
                    if (lostTeam10.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1) && lostTeam10 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedAfricanTeam(lostTeam10);
                        return null;
                    }
                    ud.setIntercontinentalCupQualifiedAfricanTeam(advancedTeam10);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    AfricaCup2018 africaCup20183 = new AfricaCup2018(ud.getTime().getYear(), ud.getHost("AFRICA_CUP", ud.getTime().getYear()));
                    Draw draw14 = africaCup20183.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(africaCup20183);
                    return draw14;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("AFRICA_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((AfricaCup2018) ud.getCurrentCompetitionById("AFRICA_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    AfricaCup2018 africaCup20184 = (AfricaCup2018) ud.getCurrentCompetitionById("AFRICA_CUP");
                    if (africaCup20184 == null || !africaCup20184.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return null;
                    }
                    return africaCup20184;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || (africaCup2018 = (AfricaCup2018) ud.getCurrentCompetitionById("AFRICA_CUP")) == null || !africaCup2018.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                AfricaCup africaCup2 = (AfricaCup) ud.getCurrentCompetitionById("AFRICA_CUP");
                if (africaCup2 != null && event.getNumber() == 0) {
                    africaCup2.initQuarterFinals();
                    return null;
                }
                if (africaCup2 != null && event.getNumber() == 1) {
                    africaCup2.initSemiFinals();
                    return null;
                }
                if (africaCup2 != null && event.getNumber() == 2) {
                    africaCup2.init3rdPlaceMatch();
                    africaCup2.initFinalMatch();
                    return null;
                }
                if (africaCup2 == null || event.getNumber() != 3 || ud.getTime().getYear() % 4 != 1) {
                    return null;
                }
                Team advancedTeam11 = africaCup2.getKnockoutPhase1().get(3).getMatches().get(0).getAdvancedTeam(africaCup2.getKnockoutPhase1().get(3).getRule());
                Team lostTeam11 = africaCup2.getKnockoutPhase1().get(3).getMatches().get(0).getLostTeam(africaCup2.getKnockoutPhase1().get(3).getRule());
                Team advancedTeam12 = africaCup2.getKnockoutPhase1().get(2).getMatches().get(0).getAdvancedTeam(africaCup2.getKnockoutPhase1().get(2).getRule());
                if (advancedTeam11.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1) && advancedTeam11 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                    ud.setIntercontinentalCupQualifiedAfricanTeam(advancedTeam11);
                    return null;
                }
                if (lostTeam11.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1) && lostTeam11 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                    ud.setIntercontinentalCupQualifiedAfricanTeam(lostTeam11);
                    return null;
                }
                ud.setIntercontinentalCupQualifiedAfricanTeam(advancedTeam12);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                AfricaCup africaCup3 = new AfricaCup(ud.getTime().getYear() + 1, ud.getHost("AFRICA_CUP", ud.getTime().getYear() + 1));
                Draw draw15 = africaCup3.draw(ud, ud.getTime().getYear() + 1);
                ud.getCompetitions().add(africaCup3);
                return draw15;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("AFRICA_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((AfricaCup) ud.getCurrentCompetitionById("AFRICA_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                AfricaCup africaCup4 = (AfricaCup) ud.getCurrentCompetitionById("AFRICA_CUP");
                if (africaCup4 == null || !africaCup4.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                return africaCup4;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || (africaCup = (AfricaCup) ud.getCurrentCompetitionById("AFRICA_CUP")) == null || !africaCup.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("WC_QUALIFICATION_EUROPE")) {
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                    if (event.getNumber() == 0) {
                        WorldCupQEurope2021 worldCupQEurope2021 = (WorldCupQEurope2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE");
                        worldCupQEurope2021.initPlayOffFirstRound(ud.getNationsCupGroupWinners(worldCupQEurope2021.getAllTeams()));
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        ((WorldCupQEurope2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE")).initFinalMatches();
                        return null;
                    }
                    if (event.getNumber() == 2) {
                        ((WorldCupQEurope2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE")).qualifyTeams(ud);
                        return null;
                    }
                    if (event.getNumber() == 3) {
                        WorldCupQEurope2026 worldCupQEurope2026 = (WorldCupQEurope2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE");
                        worldCupQEurope2026.initPlayOffFirstRound(ud.getNationsCupGroupWinners(worldCupQEurope2026.getAllTeams()));
                        return null;
                    }
                    if (event.getNumber() != 4) {
                        return null;
                    }
                    ((WorldCupQEurope2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE")).qualifyTeams(ud);
                    return null;
                }
                if (ud.getVersion().equals("3.0")) {
                    WorldCupQEurope2018 worldCupQEurope2018 = (WorldCupQEurope2018) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE");
                    if (event.getNumber() == 0) {
                        worldCupQEurope2018.initPlayOffs();
                        return null;
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    worldCupQEurope2018.qualifyTeams(ud);
                    return null;
                }
                if (ud.getVersion().equals("2.0")) {
                    WorldCupQEurope2016 worldCupQEurope2016 = (WorldCupQEurope2016) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE");
                    if (event.getNumber() == 0) {
                        worldCupQEurope2016.initPlayOffs();
                        return null;
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    worldCupQEurope2016.qualifyTeams(ud);
                    return null;
                }
                WorldCupQEurope worldCupQEurope = (WorldCupQEurope) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE");
                if (event.getNumber() == 0) {
                    worldCupQEurope.initPlayOffs();
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                worldCupQEurope.qualifyTeams(ud);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                    WorldCupQEurope2026 worldCupQEurope20262 = new WorldCupQEurope2026(ud.getTime().getYear() + 1);
                    Draw draw16 = worldCupQEurope20262.draw(Zone.getZoneWithId(1, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2));
                    ud.getCompetitions().add(worldCupQEurope20262);
                    return draw16;
                }
                if (ud.getVersion().equals("3.0")) {
                    WorldCupQEurope2018 worldCupQEurope20182 = new WorldCupQEurope2018(ud.getTime().getYear() + 1);
                    Draw draw17 = worldCupQEurope20182.draw(Zone.getZoneWithId(1, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3));
                    ud.getCompetitions().add(worldCupQEurope20182);
                    return draw17;
                }
                if (ud.getVersion().equals("2.0")) {
                    WorldCupQEurope2016 worldCupQEurope20162 = new WorldCupQEurope2016(ud.getTime().getYear() + 1);
                    Draw draw18 = worldCupQEurope20162.draw(Zone.getZoneWithId(1, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3));
                    ud.getCompetitions().add(worldCupQEurope20162);
                    return draw18;
                }
                WorldCupQEurope worldCupQEurope2 = new WorldCupQEurope(ud.getTime().getYear() + 1);
                Draw draw19 = worldCupQEurope2.draw(Zone.getZoneWithId(1, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3));
                ud.getCompetitions().add(worldCupQEurope2);
                return draw19;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY) {
                return null;
            }
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE") == null) {
                    return null;
                }
                if (event.getNumber() == 0) {
                    ud.getCompetitions().remove((WorldCupQEurope2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE"));
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQEurope2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE"));
                return null;
            }
            if (ud.getVersion().equals("3.0")) {
                if (ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQEurope2018) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE"));
                return null;
            }
            if (ud.getVersion().equals("2.0")) {
                if (ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQEurope2016) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE"));
                return null;
            }
            if (ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE") == null) {
                return null;
            }
            ud.getCompetitions().remove((WorldCupQEurope) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE"));
            return null;
        }
        if (event.getName().equals("WC_QUALIFICATION_ASIA")) {
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                    if (event.getNumber() == 0) {
                        return ((WorldCupQAsia2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA")).initFirstGroupPhase(ud);
                    }
                    if (event.getNumber() == 1) {
                        return ((WorldCupQAsia2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA")).initSecondGroupPhase(ud);
                    }
                    if (event.getNumber() == 2) {
                        WorldCupQAsia2021 worldCupQAsia2021 = (WorldCupQAsia2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA");
                        worldCupQAsia2021.initPlayOffs();
                        worldCupQAsia2021.qualifyTeams(ud);
                        return null;
                    }
                    if (event.getNumber() == 3) {
                        ud.setAsiaWCQPlayoffTeam(((WorldCupQAsia2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA")).getTeamForPlayoff());
                        return null;
                    }
                    if (event.getNumber() == 4) {
                        return ((WorldCupQAsia2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA")).initFirstGroupPhase(ud);
                    }
                    if (event.getNumber() == 5) {
                        return ((WorldCupQAsia2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA")).initSecondGroupPhase(ud);
                    }
                    if (event.getNumber() != 6) {
                        return null;
                    }
                    WorldCupQAsia2026 worldCupQAsia2026 = (WorldCupQAsia2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA");
                    worldCupQAsia2026.qualifyTeams(ud);
                    ud.setAsiaWCQPlayoffTeam(worldCupQAsia2026.getTeamsForPlayoff().get(0));
                    return null;
                }
                if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                    WorldCupQAsia2016 worldCupQAsia2016 = (WorldCupQAsia2016) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA");
                    if (worldCupQAsia2016 == null) {
                        return null;
                    }
                    if (event.getNumber() == 0) {
                        return worldCupQAsia2016.initFirstGroupPhase(ud);
                    }
                    if (event.getNumber() == 1) {
                        return worldCupQAsia2016.initSecondGroupPhase(ud);
                    }
                    if (event.getNumber() == 2) {
                        worldCupQAsia2016.initPlayOffs();
                        worldCupQAsia2016.qualifyTeams(ud);
                        return null;
                    }
                    if (event.getNumber() != 3) {
                        return null;
                    }
                    ud.setAsiaWCQPlayoffTeam(worldCupQAsia2016.getTeamForPlayoff());
                    return null;
                }
                WorldCupQAsia worldCupQAsia = (WorldCupQAsia) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA");
                if (worldCupQAsia == null) {
                    return null;
                }
                if (event.getNumber() == 0) {
                    worldCupQAsia.initSecoundRound();
                    return null;
                }
                if (event.getNumber() == 1) {
                    return worldCupQAsia.initFirstGroupPhase();
                }
                if (event.getNumber() == 2) {
                    return worldCupQAsia.initSecondGroupPhase();
                }
                if (event.getNumber() == 3) {
                    worldCupQAsia.initPlayOffs();
                    worldCupQAsia.qualifyTeams(ud);
                    return null;
                }
                if (event.getNumber() != 4) {
                    return null;
                }
                ud.setAsiaWCQPlayoffTeam(worldCupQAsia.getTeamForPlayoff());
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                    WorldCupQAsia2026 worldCupQAsia20262 = new WorldCupQAsia2026(ud.getTime().getYear());
                    worldCupQAsia20262.draw(Zone.getZoneWithId(4, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3));
                    ud.getCompetitions().add(worldCupQAsia20262);
                    return null;
                }
                if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                    WorldCupQAsia2016 worldCupQAsia20162 = new WorldCupQAsia2016(ud.getTime().getYear());
                    worldCupQAsia20162.draw(Zone.getZoneWithId(4, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3));
                    ud.getCompetitions().add(worldCupQAsia20162);
                    return null;
                }
                WorldCupQAsia worldCupQAsia2 = new WorldCupQAsia(ud.getTime().getYear());
                worldCupQAsia2.draw(Zone.getZoneWithId(4, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3));
                ud.getCompetitions().add(worldCupQAsia2);
                return null;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY) {
                return null;
            }
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (event.getNumber() == 0) {
                    if (ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((WorldCupQAsia2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA"));
                    return null;
                }
                if (event.getNumber() != 1 || ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQAsia2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA"));
                return null;
            }
            if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                if (ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQAsia2016) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA"));
                return null;
            }
            if (ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA") == null) {
                return null;
            }
            ud.getCompetitions().remove((WorldCupQAsia) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA"));
            return null;
        }
        if (event.getName().equals("WC_QUALIFICATION_AFRICA")) {
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    if (event.getNumber() == 0) {
                        return ((WorldCupQAfrica2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA")).initGroupPhase();
                    }
                    if (event.getNumber() == 1) {
                        ((WorldCupQAfrica2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA")).initKnockoutPhase();
                        return null;
                    }
                    if (event.getNumber() == 2) {
                        ((WorldCupQAfrica2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA")).qualifyTeams(ud);
                        return null;
                    }
                    if (event.getNumber() == 3) {
                        return ((WorldCupQAfrica2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA")).initGroupPhase();
                    }
                    if (event.getNumber() != 4) {
                        return null;
                    }
                    ((WorldCupQAfrica2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA")).qualifyTeams(ud);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    WorldCupQAfrica2026 worldCupQAfrica2026 = new WorldCupQAfrica2026(ud.getTime().getYear());
                    worldCupQAfrica2026.draw(Zone.getZoneWithId(5, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2));
                    ud.getCompetitions().add(worldCupQAfrica2026);
                    return null;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY) {
                    return null;
                }
                if (event.getNumber() == 0) {
                    if (ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((WorldCupQAfrica2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA"));
                    return null;
                }
                if (event.getNumber() != 1 || ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQAfrica2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA"));
                return null;
            }
            if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    WorldCupQAfrica2016 worldCupQAfrica2016 = (WorldCupQAfrica2016) ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA");
                    if (worldCupQAfrica2016 == null) {
                        return null;
                    }
                    if (event.getNumber() == 0) {
                        worldCupQAfrica2016.initSecoundRound();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        return worldCupQAfrica2016.initGroupPhase();
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    worldCupQAfrica2016.qualifyTeams(ud);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    WorldCupQAfrica2016 worldCupQAfrica20162 = new WorldCupQAfrica2016(ud.getTime().getYear());
                    worldCupQAfrica20162.draw(Zone.getZoneWithId(5, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3));
                    ud.getCompetitions().add(worldCupQAfrica20162);
                    return null;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQAfrica2016) ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA"));
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                WorldCupQAfrica worldCupQAfrica = (WorldCupQAfrica) ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA");
                if (worldCupQAfrica == null) {
                    return null;
                }
                if (event.getNumber() == 0) {
                    return worldCupQAfrica.initGroupPhase();
                }
                if (event.getNumber() == 1) {
                    worldCupQAfrica.initKnockoutPhase();
                    return null;
                }
                if (event.getNumber() != 2) {
                    return null;
                }
                worldCupQAfrica.qualifyTeams(ud);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                WorldCupQAfrica worldCupQAfrica2 = new WorldCupQAfrica(ud.getTime().getYear());
                worldCupQAfrica2.draw(Zone.getZoneWithId(5, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3));
                ud.getCompetitions().add(worldCupQAfrica2);
                return null;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA") == null) {
                return null;
            }
            ud.getCompetitions().remove((WorldCupQAfrica) ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA"));
            return null;
        }
        if (event.getName().equals("WC_QUALIFICATION_NORTH_AMERICA")) {
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    if (event.getNumber() == 0) {
                        ((WorldCupQNorthAmerica2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA")).initKnockoutPhase();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        ((WorldCupQNorthAmerica2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA")).initSecondGroupPhase();
                        return null;
                    }
                    if (event.getNumber() == 2) {
                        WorldCupQNorthAmerica2021 worldCupQNorthAmerica2021 = (WorldCupQNorthAmerica2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA");
                        ud.setNorthAmericaWCQPlayoffTeam(worldCupQNorthAmerica2021.getTeamForPlayoff());
                        worldCupQNorthAmerica2021.qualifyTeams(ud);
                        return null;
                    }
                    if (event.getNumber() == 3) {
                        ((WorldCupQNorthAmerica2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA")).initSecondGroupPhase();
                        return null;
                    }
                    if (event.getNumber() != 4) {
                        return null;
                    }
                    WorldCupQNorthAmerica2026 worldCupQNorthAmerica2026 = (WorldCupQNorthAmerica2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA");
                    ud.setNorthAmericaWCQPlayoffTeam(worldCupQNorthAmerica2026.getTeamsForPlayoff().get(0));
                    worldCupQNorthAmerica2026.qualifyTeams(ud);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    WorldCupQNorthAmerica2026 worldCupQNorthAmerica20262 = new WorldCupQNorthAmerica2026(ud.getTime().getYear());
                    Draw drawFirstGroupPhase = worldCupQNorthAmerica20262.drawFirstGroupPhase(Zone.getZoneWithId(3, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2));
                    ud.getCompetitions().add(worldCupQNorthAmerica20262);
                    return drawFirstGroupPhase;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY) {
                    return null;
                }
                if (event.getNumber() == 0) {
                    if (ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((WorldCupQNorthAmerica2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA"));
                    return null;
                }
                if (event.getNumber() != 1 || ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQNorthAmerica2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA"));
                return null;
            }
            if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    WorldCupQNorthAmerica2016 worldCupQNorthAmerica2016 = (WorldCupQNorthAmerica2016) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA");
                    if (worldCupQNorthAmerica2016 == null) {
                        return null;
                    }
                    if (event.getNumber() == 0) {
                        worldCupQNorthAmerica2016.initSecondRound();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        worldCupQNorthAmerica2016.initThirdRound();
                        return null;
                    }
                    if (event.getNumber() == 2) {
                        worldCupQNorthAmerica2016.initSecondGroupPhase();
                        return null;
                    }
                    if (event.getNumber() == 3) {
                        worldCupQNorthAmerica2016.initThirdGroupPhase();
                        return null;
                    }
                    if (event.getNumber() != 4) {
                        return null;
                    }
                    ud.setNorthAmericaWCQPlayoffTeam(worldCupQNorthAmerica2016.getTeamForPlayoff());
                    worldCupQNorthAmerica2016.qualifyTeams(ud);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    WorldCupQNorthAmerica2016 worldCupQNorthAmerica20162 = new WorldCupQNorthAmerica2016(ud.getTime().getYear());
                    worldCupQNorthAmerica20162.draw(Zone.getZoneWithId(3, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3));
                    ud.getCompetitions().add(worldCupQNorthAmerica20162);
                    return null;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQNorthAmerica2016) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA"));
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                WorldCupQNorthAmerica worldCupQNorthAmerica = (WorldCupQNorthAmerica) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA");
                if (worldCupQNorthAmerica == null) {
                    return null;
                }
                if (event.getNumber() == 0) {
                    return worldCupQNorthAmerica.initFirstGroupPhase();
                }
                if (event.getNumber() == 1) {
                    return worldCupQNorthAmerica.initSecondGroupPhase();
                }
                if (event.getNumber() == 2) {
                    worldCupQNorthAmerica.initThirdGroupPhase();
                    return null;
                }
                if (event.getNumber() != 3) {
                    return null;
                }
                ud.setNorthAmericaWCQPlayoffTeam(worldCupQNorthAmerica.getTeamForPlayoff());
                worldCupQNorthAmerica.qualifyTeams(ud);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                WorldCupQNorthAmerica worldCupQNorthAmerica2 = new WorldCupQNorthAmerica(ud.getTime().getYear());
                worldCupQNorthAmerica2.draw(Zone.getZoneWithId(3, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3));
                ud.getCompetitions().add(worldCupQNorthAmerica2);
                return null;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA") == null) {
                return null;
            }
            ud.getCompetitions().remove((WorldCupQNorthAmerica) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA"));
            return null;
        }
        if (event.getName().equals("WC_QUALIFICATION_SOUTH_AMERICA")) {
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.DRAW) {
                    WorldCupQSouthAmerica2026 worldCupQSouthAmerica2026 = new WorldCupQSouthAmerica2026(ud.getTime().getYear());
                    worldCupQSouthAmerica2026.draw(Zone.getZoneWithId(2, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2));
                    ud.getCompetitions().add(worldCupQSouthAmerica2026);
                    return null;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (event.getNumber() == 0) {
                        if (ud.getCurrentCompetitionById("WC_QUALIFICATION_SOUTH_AMERICA") == null) {
                            return null;
                        }
                        ud.getCompetitions().remove((WorldCupQSouthAmerica2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_SOUTH_AMERICA"));
                        return null;
                    }
                    if (event.getNumber() != 1 || ud.getCurrentCompetitionById("WC_QUALIFICATION_SOUTH_AMERICA") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((WorldCupQSouthAmerica2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_SOUTH_AMERICA"));
                    return null;
                }
                if (event.getType() != EventType.UPDATE_COMPETITION) {
                    return null;
                }
                if (event.getNumber() == 0) {
                    WorldCupQSouthAmerica2021 worldCupQSouthAmerica2021 = (WorldCupQSouthAmerica2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_SOUTH_AMERICA");
                    ud.setSouthAmericaWCQPlayoffTeam(worldCupQSouthAmerica2021.getTeamForPlayoff());
                    worldCupQSouthAmerica2021.qualifyTeams(ud);
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                WorldCupQSouthAmerica2026 worldCupQSouthAmerica20262 = (WorldCupQSouthAmerica2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_SOUTH_AMERICA");
                ud.setSouthAmericaWCQPlayoffTeam(worldCupQSouthAmerica20262.getTeamsForPlayoff().get(0));
                worldCupQSouthAmerica20262.qualifyTeams(ud);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                WorldCupQSouthAmerica worldCupQSouthAmerica = new WorldCupQSouthAmerica(ud.getTime().getYear());
                worldCupQSouthAmerica.draw(Zone.getZoneWithId(2, ud.getZones()).getCountries(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3));
                ud.getCompetitions().add(worldCupQSouthAmerica);
                return null;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("WC_QUALIFICATION_SOUTH_AMERICA") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQSouthAmerica) ud.getCurrentCompetitionById("WC_QUALIFICATION_SOUTH_AMERICA"));
                return null;
            }
            if (event.getType() != EventType.UPDATE_COMPETITION || event.getNumber() != 0) {
                return null;
            }
            WorldCupQSouthAmerica worldCupQSouthAmerica2 = (WorldCupQSouthAmerica) ud.getCurrentCompetitionById("WC_QUALIFICATION_SOUTH_AMERICA");
            ud.setSouthAmericaWCQPlayoffTeam(worldCupQSouthAmerica2.getTeamForPlayoff());
            worldCupQSouthAmerica2.qualifyTeams(ud);
            return null;
        }
        if (event.getName().equals("WC_QUALIFICATION_PLAYOFFS")) {
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.DRAW) {
                    if (event.getNumber() == -1) {
                        WorldCupQPlayoffs2021 worldCupQPlayoffs2021 = new WorldCupQPlayoffs2021(ud.getTime().getYear());
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(((WorldCupQAsia2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA")).getTeamForPlayoff().getCountry());
                        arrayList3.add(((WorldCupQNorthAmerica2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA")).getTeamForPlayoff().getCountry());
                        arrayList3.add(((WorldCupQSouthAmerica2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_SOUTH_AMERICA")).getTeamForPlayoff().getCountry());
                        arrayList3.add(((WorldCupQOceania2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA")).getTeamForPlayoff().getCountry());
                        worldCupQPlayoffs2021.draw(arrayList3);
                        ud.getCompetitions().add(worldCupQPlayoffs2021);
                        return null;
                    }
                    if (event.getNumber() != -2) {
                        return null;
                    }
                    WorldCupQPlayoffs2026 worldCupQPlayoffs2026 = new WorldCupQPlayoffs2026(ud.getTime().getYear());
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.addAll(((WorldCupQEurope2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_EUROPE")).getTeamsForPlayoff());
                    arrayList4.addAll(((WorldCupQAsia2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA")).getTeamsForPlayoff());
                    arrayList4.addAll(((WorldCupQAfrica2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_AFRICA")).getTeamsForPlayoff());
                    arrayList4.addAll(((WorldCupQNorthAmerica2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_NORTH_AMERICA")).getTeamsForPlayoff());
                    arrayList4.addAll(((WorldCupQSouthAmerica2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_SOUTH_AMERICA")).getTeamsForPlayoff());
                    arrayList4.add(((WorldCupQOceania2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA")).getTeamForPlayoff());
                    worldCupQPlayoffs2026.draw(arrayList4);
                    ud.getCompetitions().add(worldCupQPlayoffs2026);
                    return null;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (event.getNumber() == 0) {
                        ud.getCompetitions().remove((WorldCupQPlayoffs2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_PLAYOFFS"));
                        return null;
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    ud.getCompetitions().remove((WorldCupQPlayoffs2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_PLAYOFFS"));
                    return null;
                }
                if (event.getType() != EventType.UPDATE_COMPETITION) {
                    return null;
                }
                if (event.getNumber() == 0) {
                    ((WorldCupQPlayoffs2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_PLAYOFFS")).qualifyTeams(ud, context);
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                ((WorldCupQPlayoffs2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_PLAYOFFS")).qualifyTeams(ud, context);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                WorldCupQPlayoffs worldCupQPlayoffs = new WorldCupQPlayoffs(ud.getTime().getYear());
                worldCupQPlayoffs.draw(ud.getTeamsForWCQPlayoffs());
                ud.getCompetitions().add(worldCupQPlayoffs);
                return null;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("WC_QUALIFICATION_PLAYOFFS") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQPlayoffs) ud.getCurrentCompetitionById("WC_QUALIFICATION_PLAYOFFS"));
                return null;
            }
            if (event.getType() != EventType.UPDATE_COMPETITION || event.getNumber() != 0) {
                return null;
            }
            ((WorldCupQPlayoffs) ud.getCurrentCompetitionById("WC_QUALIFICATION_PLAYOFFS")).qualifyTeams(ud, context);
            return null;
        }
        if (event.getName().equals("EC_QUALIFICATION")) {
            if (ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    EuropaCupQ2022 europaCupQ2022 = (EuropaCupQ2022) ud.getCurrentCompetitionById("EC_QUALIFICATION");
                    if (event.getNumber() == 0) {
                        europaCupQ2022.initPlayOffs(ud.getOrderFromLastNationsCup(), ud);
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        europaCupQ2022.initFinalMatches();
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    europaCupQ2022.qualifyTeamsFromPlayOffs(ud, context);
                    ud.setECQualifiedTeams(new ArrayList());
                    ud.getECQualifiedTeams().addAll(europaCupQ2022.getQualifiedTeams());
                    europaCupQ2022.setQualifiedTeams(new ArrayList());
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    EuropaCupQ2022 europaCupQ20222 = new EuropaCupQ2022(ud.getTime().getYear());
                    Draw draw20 = europaCupQ20222.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(europaCupQ20222);
                    return draw20;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("EC_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((EuropaCupQ2022) ud.getCurrentCompetitionById("EC_QUALIFICATION"));
                return null;
            }
            if (ud.getVersion().equals("4.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    EuropaCupQ2021 europaCupQ2021 = (EuropaCupQ2021) ud.getCurrentCompetitionById("EC_QUALIFICATION");
                    if (event.getNumber() == 0) {
                        europaCupQ2021.initPlayOffs(ud.getOrderFromLastNationsCup(), ud);
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        europaCupQ2021.initFinalMatches();
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    europaCupQ2021.qualifyTeamsFromPlayOffs(ud, context);
                    ud.setECQualifiedTeams(new ArrayList());
                    ud.getECQualifiedTeams().addAll(europaCupQ2021.getQualifiedTeams());
                    europaCupQ2021.setQualifiedTeams(new ArrayList());
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    EuropaCupQ2021 europaCupQ20212 = new EuropaCupQ2021(ud.getTime().getYear());
                    Draw draw21 = europaCupQ20212.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(europaCupQ20212);
                    return draw21;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("EC_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((EuropaCupQ2021) ud.getCurrentCompetitionById("EC_QUALIFICATION"));
                return null;
            }
            if (ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    EuropaCupQ2018 europaCupQ2018 = (EuropaCupQ2018) ud.getCurrentCompetitionById("EC_QUALIFICATION");
                    if (event.getNumber() == 0) {
                        europaCupQ2018.initPlayOffs(ud.getOrderFromLastNationsCup(), ud);
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        europaCupQ2018.initFinalMatches();
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    europaCupQ2018.qualifyTeamsFromPlayOffs(ud, context);
                    ud.setECQualifiedTeams(new ArrayList());
                    ud.getECQualifiedTeams().addAll(europaCupQ2018.getQualifiedTeams());
                    europaCupQ2018.setQualifiedTeams(new ArrayList());
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    EuropaCupQ2018 europaCupQ20182 = new EuropaCupQ2018(ud.getTime().getYear());
                    Draw draw22 = europaCupQ20182.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(europaCupQ20182);
                    return draw22;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("EC_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((EuropaCupQ2018) ud.getCurrentCompetitionById("EC_QUALIFICATION"));
                return null;
            }
            if (ud.getVersion().equals("2.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    EuropaCupQ2016 europaCupQ2016 = (EuropaCupQ2016) ud.getCurrentCompetitionById("EC_QUALIFICATION");
                    if (event.getNumber() == 0) {
                        europaCupQ2016.initPlayOffs();
                        return null;
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    europaCupQ2016.qualifyTeamsFromPlayOffs(ud, context);
                    ud.setECQualifiedTeams(new ArrayList());
                    ud.getECQualifiedTeams().addAll(europaCupQ2016.getQualifiedTeams());
                    europaCupQ2016.setQualifiedTeams(new ArrayList());
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    EuropaCupQ2016 europaCupQ20162 = new EuropaCupQ2016(ud.getTime().getYear());
                    Draw draw23 = europaCupQ20162.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(europaCupQ20162);
                    return draw23;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("EC_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((EuropaCupQ2016) ud.getCurrentCompetitionById("EC_QUALIFICATION"));
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                EuropaCupQ europaCupQ = (EuropaCupQ) ud.getCurrentCompetitionById("EC_QUALIFICATION");
                if (event.getNumber() == 0) {
                    europaCupQ.initPlayOffs();
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                europaCupQ.qualifyTeamsFromPlayOffs(ud, context);
                ud.setECQualifiedTeams(new ArrayList());
                ud.getECQualifiedTeams().addAll(europaCupQ.getQualifiedTeams());
                europaCupQ.setQualifiedTeams(new ArrayList());
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                EuropaCupQ europaCupQ2 = new EuropaCupQ(ud.getTime().getYear());
                Draw draw24 = europaCupQ2.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(europaCupQ2);
                return draw24;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("EC_QUALIFICATION") == null) {
                return null;
            }
            ud.getCompetitions().remove((EuropaCupQ) ud.getCurrentCompetitionById("EC_QUALIFICATION"));
            return null;
        }
        if (event.getName().equals("NATIONS_CUP")) {
            if (ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    if (event.getNumber() == 0) {
                        NationsCup2024 nationsCup2024 = (NationsCup2024) ud.getCurrentCompetitionById("NATIONS_CUP");
                        nationsCup2024.initPlayoffs(context);
                        nationsCup2024.initSemiFinals(context);
                        nationsCup2024.orderTeams(ud, context);
                        ud.updateNationsCupOrder(nationsCup2024);
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        NationsCup2024 nationsCup20242 = (NationsCup2024) ud.getCurrentCompetitionById("NATIONS_CUP");
                        nationsCup20242.init3rdPlaceMatch();
                        nationsCup20242.initFinalMatch();
                        return null;
                    }
                    if (event.getNumber() == 2) {
                        NationsCup2024 nationsCup20243 = (NationsCup2024) ud.getCurrentCompetitionById("NATIONS_CUP");
                        nationsCup20243.orderTeams(ud, context);
                        ud.updateNationsCupOrder(nationsCup20243);
                        return null;
                    }
                    if (event.getNumber() == 10) {
                        NationsCup2022 nationsCup2022 = (NationsCup2022) ud.getCurrentCompetitionById("NATIONS_CUP");
                        nationsCup2022.initPlayoffs(context);
                        nationsCup2022.initSemiFinals(context);
                        nationsCup2022.orderTeams(ud, context);
                        ud.updateNationsCupOrder(nationsCup2022);
                        return null;
                    }
                    if (event.getNumber() == 11) {
                        NationsCup2022 nationsCup20222 = (NationsCup2022) ud.getCurrentCompetitionById("NATIONS_CUP");
                        nationsCup20222.init3rdPlaceMatch();
                        nationsCup20222.initFinalMatch();
                        return null;
                    }
                    if (event.getNumber() != 12) {
                        return null;
                    }
                    NationsCup2022 nationsCup20223 = (NationsCup2022) ud.getCurrentCompetitionById("NATIONS_CUP");
                    nationsCup20223.orderTeams(ud, context);
                    ud.updateNationsCupOrder(nationsCup20223);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    if (event.getNumber() == -1) {
                        NationsCup2024 nationsCup20244 = new NationsCup2024(ud.getTime().getYear());
                        Draw draw25 = nationsCup20244.draw(ud, ud.getTime().getYear());
                        ud.getCompetitions().add(nationsCup20244);
                        return draw25;
                    }
                    if (event.getNumber() != -11) {
                        return null;
                    }
                    NationsCup2022 nationsCup20224 = new NationsCup2022(ud.getTime().getYear());
                    Draw draw26 = nationsCup20224.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(nationsCup20224);
                    return draw26;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY) {
                    return null;
                }
                if (event.getNumber() == 0) {
                    if (ud.getCurrentCompetitionById("NATIONS_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((NationsCup2024) ud.getCurrentCompetitionById("NATIONS_CUP"));
                    return null;
                }
                if (event.getNumber() != 10 || ud.getCurrentCompetitionById("NATIONS_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((NationsCup2022) ud.getCurrentCompetitionById("NATIONS_CUP"));
                return null;
            }
            if (ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    NationsCup nationsCup = (NationsCup) ud.getCurrentCompetitionById("NATIONS_CUP");
                    if (event.getNumber() == 0) {
                        nationsCup.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        nationsCup.init3rdPlaceMatch();
                        nationsCup.initFinalMatch();
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    nationsCup.orderTeams(ud, context);
                    ud.updateNationsCupOrder(nationsCup);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    NationsCup nationsCup2 = new NationsCup(ud.getTime().getYear());
                    Draw draw27 = nationsCup2.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(nationsCup2);
                    return draw27;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("NATIONS_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((NationsCup) ud.getCurrentCompetitionById("NATIONS_CUP"));
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                NationsCup2021 nationsCup2021 = (NationsCup2021) ud.getCurrentCompetitionById("NATIONS_CUP");
                if (event.getNumber() == 0 && nationsCup2021.getYear() > 2021) {
                    nationsCup2021.initPlayoffs(context);
                    nationsCup2021.initSemiFinals(context);
                    nationsCup2021.orderTeams(ud, context);
                    ud.updateNationsCupOrder(nationsCup2021);
                    return null;
                }
                if (event.getNumber() == 1) {
                    nationsCup2021.init3rdPlaceMatch();
                    nationsCup2021.initFinalMatch();
                    return null;
                }
                if (event.getNumber() != 2) {
                    return null;
                }
                nationsCup2021.orderTeams(ud, context);
                ud.updateNationsCupOrder(nationsCup2021);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                NationsCup2021 nationsCup20212 = new NationsCup2021(ud.getTime().getYear());
                Draw draw28 = nationsCup20212.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(nationsCup20212);
                return draw28;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("NATIONS_CUP") == null) {
                return null;
            }
            ud.getCompetitions().remove((NationsCup2021) ud.getCurrentCompetitionById("NATIONS_CUP"));
            return null;
        }
        if (event.getName().equals("AMERICA_NATIONS_CUP")) {
            if (ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    AmericaNationsCup2022 americaNationsCup2022 = (AmericaNationsCup2022) ud.getCurrentCompetitionById("AMERICA_NATIONS_CUP");
                    if (event.getNumber() == 0) {
                        americaNationsCup2022.initSemiFinals(context);
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        americaNationsCup2022.init3rdPlaceMatch();
                        americaNationsCup2022.initFinalMatch();
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    americaNationsCup2022.orderTeams(ud, context);
                    ud.updateAmericaNationsCupOrder(americaNationsCup2022);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    AmericaNationsCup2022 americaNationsCup20222 = new AmericaNationsCup2022(ud.getTime().getYear());
                    Draw draw29 = americaNationsCup20222.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(americaNationsCup20222);
                    return draw29;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("AMERICA_NATIONS_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((AmericaNationsCup2022) ud.getCurrentCompetitionById("AMERICA_NATIONS_CUP"));
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                AmericaNationsCup2021 americaNationsCup2021 = (AmericaNationsCup2021) ud.getCurrentCompetitionById("AMERICA_NATIONS_CUP");
                if (event.getNumber() == 0) {
                    americaNationsCup2021.initSemiFinals(context);
                    return null;
                }
                if (event.getNumber() == 1) {
                    americaNationsCup2021.init3rdPlaceMatch();
                    americaNationsCup2021.initFinalMatch();
                    return null;
                }
                if (event.getNumber() != 2) {
                    return null;
                }
                americaNationsCup2021.orderTeams(ud, context);
                ud.updateAmericaNationsCupOrder(americaNationsCup2021);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                AmericaNationsCup2021 americaNationsCup20212 = new AmericaNationsCup2021(ud.getTime().getYear());
                Draw draw30 = americaNationsCup20212.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(americaNationsCup20212);
                return draw30;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("AMERICA_NATIONS_CUP") == null) {
                return null;
            }
            ud.getCompetitions().remove((AmericaNationsCup2021) ud.getCurrentCompetitionById("AMERICA_NATIONS_CUP"));
            return null;
        }
        if (event.getName().equals("AC_QUALIFICATION")) {
            if (ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    AfricaCupQ2022 africaCupQ2022 = (AfricaCupQ2022) ud.getCurrentCompetitionById("AC_QUALIFICATION");
                    if (event.getNumber() == 0) {
                        return africaCupQ2022.draw(ud.getHost("AFRICA_CUP", ud.getTime().getYear() + 2), ud);
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    africaCupQ2022.qualifyTeams(ud, context);
                    ud.setACQualifiedTeams(new ArrayList());
                    ud.getACQualifiedTeams().addAll(africaCupQ2022.getQualifiedTeams());
                    africaCupQ2022.setQualifiedTeams(new ArrayList());
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    AfricaCupQ2022 africaCupQ20222 = new AfricaCupQ2022(ud.getTime().getYear(), ud.getHost("AFRICA_CUP", ud.getTime().getYear() + 2));
                    africaCupQ20222.drawFirstPhase(Zone.getZoneWithId(5, ud.getZones()).getCountries());
                    ud.getCompetitions().add(africaCupQ20222);
                    return null;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("AC_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((AfricaCupQ2022) ud.getCurrentCompetitionById("AC_QUALIFICATION"));
                return null;
            }
            if (ud.getVersion().equals("4.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    AfricaCupQ2021 africaCupQ2021 = (AfricaCupQ2021) ud.getCurrentCompetitionById("AC_QUALIFICATION");
                    if (event.getNumber() == 0) {
                        return africaCupQ2021.draw(ud.getHost("AFRICA_CUP", ud.getTime().getYear() + 2));
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    africaCupQ2021.qualifyTeams(ud, context);
                    ud.setACQualifiedTeams(new ArrayList());
                    ud.getACQualifiedTeams().addAll(africaCupQ2021.getQualifiedTeams());
                    africaCupQ2021.setQualifiedTeams(new ArrayList());
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    AfricaCupQ2021 africaCupQ20212 = new AfricaCupQ2021(ud.getTime().getYear());
                    africaCupQ20212.drawFirstPhase(Zone.getZoneWithId(5, ud.getZones()).getCountries(), ud.getHost("AFRICA_CUP", ud.getTime().getYear() + 2));
                    ud.getCompetitions().add(africaCupQ20212);
                    return null;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("AC_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((AfricaCupQ2021) ud.getCurrentCompetitionById("AC_QUALIFICATION"));
                return null;
            }
            if (ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    AfricaCupQ2018 africaCupQ2018 = (AfricaCupQ2018) ud.getCurrentCompetitionById("AC_QUALIFICATION");
                    if (event.getNumber() == 0) {
                        return africaCupQ2018.draw(ud.getHost("AFRICA_CUP", ud.getTime().getYear() + 2));
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    africaCupQ2018.qualifyTeams(ud, context);
                    ud.setACQualifiedTeams(new ArrayList());
                    ud.getACQualifiedTeams().addAll(africaCupQ2018.getQualifiedTeams());
                    africaCupQ2018.setQualifiedTeams(new ArrayList());
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    AfricaCupQ2018 africaCupQ20182 = new AfricaCupQ2018(ud.getTime().getYear());
                    africaCupQ20182.drawFirstPhase(Zone.getZoneWithId(5, ud.getZones()).getCountries(), ud.getHost("AFRICA_CUP", ud.getTime().getYear() + 2));
                    ud.getCompetitions().add(africaCupQ20182);
                    return null;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("AC_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((AfricaCupQ2018) ud.getCurrentCompetitionById("AC_QUALIFICATION"));
                return null;
            }
            if (ud.getVersion().equals("2.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    AfricaCupQ2016 africaCupQ2016 = (AfricaCupQ2016) ud.getCurrentCompetitionById("AC_QUALIFICATION");
                    if (event.getNumber() != 0) {
                        return null;
                    }
                    africaCupQ2016.qualifyTeams(ud, context);
                    ud.setACQualifiedTeams(new ArrayList());
                    ud.getACQualifiedTeams().addAll(africaCupQ2016.getQualifiedTeams());
                    africaCupQ2016.setQualifiedTeams(new ArrayList());
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    AfricaCupQ2016 africaCupQ20162 = new AfricaCupQ2016(ud.getTime().getYear());
                    Draw draw31 = africaCupQ20162.draw(Zone.getZoneWithId(5, ud.getZones()).getCountries(), ud.getHost("AFRICA_CUP", ud.getTime().getYear() + 2));
                    ud.getCompetitions().add(africaCupQ20162);
                    return draw31;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("AC_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((AfricaCupQ2016) ud.getCurrentCompetitionById("AC_QUALIFICATION"));
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                AfricaCupQ africaCupQ = (AfricaCupQ) ud.getCurrentCompetitionById("AC_QUALIFICATION");
                if (event.getNumber() == 0) {
                    africaCupQ.initSecoundRound();
                    return null;
                }
                if (event.getNumber() == 1) {
                    africaCupQ.initThirdRound();
                    return null;
                }
                if (event.getNumber() == 2) {
                    return africaCupQ.initGroupPhase();
                }
                if (event.getNumber() != 3) {
                    return null;
                }
                africaCupQ.qualifyTeams(ud, context);
                ud.setACQualifiedTeams(new ArrayList());
                ud.getACQualifiedTeams().addAll(africaCupQ.getQualifiedTeams());
                africaCupQ.setQualifiedTeams(new ArrayList());
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                AfricaCupQ africaCupQ2 = new AfricaCupQ(ud.getTime().getYear());
                africaCupQ2.draw(Zone.getZoneWithId(5, ud.getZones()).getCountries(), ud.getHost("AFRICA_CUP", ud.getTime().getYear() + 1));
                ud.getCompetitions().add(africaCupQ2);
                return null;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("AC_QUALIFICATION") == null) {
                return null;
            }
            ud.getCompetitions().remove((AfricaCupQ) ud.getCurrentCompetitionById("AC_QUALIFICATION"));
            return null;
        }
        if (event.getName().equals("CARRIBEAN_CUP_QUALIFICATION")) {
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                CarribeanCupQ carribeanCupQ = (CarribeanCupQ) ud.getCurrentCompetitionById("CARRIBEAN_CUP_QUALIFICATION");
                if (event.getNumber() == 0) {
                    return carribeanCupQ.initSecondGroupPhase();
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                carribeanCupQ.qualifyTeams();
                ud.setCarribeanCupQualifiedTeams(new ArrayList());
                ud.getCarribeanCupQualifiedTeams().addAll(carribeanCupQ.getQualifiedTeams());
                carribeanCupQ.setQualifiedTeams(new ArrayList());
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                CarribeanCupQ carribeanCupQ2 = new CarribeanCupQ(ud.getTime().getYear());
                if (ud.getTime().getYear() == 2014) {
                    ud.setCarribeanCupTitleHolders(Zone.getZoneWithId(11, ud.getZones()).getCountry("JAM").getNationalTeam());
                } else if (ud.getTime().getYear() == 2016 && ud.getVersion().equals("2.0")) {
                    ud.setCarribeanCupTitleHolders(Zone.getZoneWithId(11, ud.getZones()).getCountry("JAM").getNationalTeam());
                } else if (ud.getTime().getYear() == 2018 && ud.getVersion().equals("3.0")) {
                    ud.setCarribeanCupTitleHolders(Zone.getZoneWithId(11, ud.getZones()).getCountry("CUW").getNationalTeam());
                }
                Draw draw32 = carribeanCupQ2.draw(Zone.getZoneWithId(11, ud.getZones()).getCountries(), ud.getHost("CARRIBEAN_CUP", ud.getTime().getYear()), ud.getCarribeanCupTitleHolders().getCountry());
                ud.getCompetitions().add(carribeanCupQ2);
                return draw32;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("CARRIBEAN_CUP_QUALIFICATION") == null) {
                return null;
            }
            ud.getCompetitions().remove((CarribeanCupQ) ud.getCurrentCompetitionById("CARRIBEAN_CUP_QUALIFICATION"));
            return null;
        }
        if (event.getName().equals("CARRIBEAN_CUP")) {
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                CarribeanCup carribeanCup = (CarribeanCup) ud.getCurrentCompetitionById("CARRIBEAN_CUP");
                if (event.getNumber() == 0) {
                    carribeanCup.initSemiFinals();
                    ud.getAmericaCupQualifiedTeams().addAll(carribeanCup.getAmericaCupQualifiedTeams());
                    carribeanCup.setAmericaCupQualifiedTeams(new ArrayList());
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                carribeanCup.init3rdPlaceMatch();
                carribeanCup.initFinalMatch();
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                CarribeanCup carribeanCup2 = new CarribeanCup(ud.getTime().getYear(), ud.getHost("CARRIBEAN_CUP", ud.getTime().getYear()));
                Draw draw33 = carribeanCup2.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(carribeanCup2);
                return draw33;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("CARRIBEAN_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((CarribeanCup) ud.getCurrentCompetitionById("CARRIBEAN_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                CarribeanCup carribeanCup3 = (CarribeanCup) ud.getCurrentCompetitionById("CARRIBEAN_CUP");
                if (carribeanCup3.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return carribeanCup3;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((CarribeanCup) ud.getCurrentCompetitionById("CARRIBEAN_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("CENTRAL_AMERICA_CUP")) {
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                CentralAmericaCup centralAmericaCup = (CentralAmericaCup) ud.getCurrentCompetitionById("CENTRAL_AMERICA_CUP");
                if (event.getNumber() == 0) {
                    centralAmericaCup.init5thPlaceMatch();
                    centralAmericaCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                centralAmericaCup.init3rdPlaceMatch();
                centralAmericaCup.initFinalMatch();
                ud.getAmericaCupQualifiedTeams().addAll(centralAmericaCup.getAmericaCupQualifiedTeams());
                centralAmericaCup.setAmericaCupQualifiedTeams(new ArrayList());
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                CentralAmericaCup centralAmericaCup2 = new CentralAmericaCup(ud.getTime().getYear(), ud.getHost("CENTRAL_AMERICA_CUP", ud.getTime().getYear()));
                centralAmericaCup2.draw(ud.getTeamsForCentralAmericaCup(ud.getTime().getYear()));
                ud.getCompetitions().add(centralAmericaCup2);
                return null;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("CENTRAL_AMERICA_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((CentralAmericaCup) ud.getCurrentCompetitionById("CENTRAL_AMERICA_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                CentralAmericaCup centralAmericaCup3 = (CentralAmericaCup) ud.getCurrentCompetitionById("CENTRAL_AMERICA_CUP");
                if (centralAmericaCup3.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return centralAmericaCup3;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((CentralAmericaCup) ud.getCurrentCompetitionById("CENTRAL_AMERICA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("AMERICA_CUP")) {
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    AmericaCup2021 americaCup2021 = (AmericaCup2021) ud.getCurrentCompetitionById("AMERICA_CUP");
                    if (event.getNumber() == 0) {
                        americaCup2021.initQuarterFinals();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        americaCup2021.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    americaCup2021.initFinalMatch();
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    AmericaCup2021 americaCup20212 = new AmericaCup2021(ud.getTime().getYear(), ud.getHost("AMERICA_CUP", ud.getTime().getYear()));
                    Draw draw34 = americaCup20212.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(americaCup20212);
                    return draw34;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("AMERICA_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((AmericaCup2021) ud.getCurrentCompetitionById("AMERICA_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    AmericaCup2021 americaCup20213 = (AmericaCup2021) ud.getCurrentCompetitionById("AMERICA_CUP");
                    if (americaCup20213.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return americaCup20213;
                    }
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || !((AmericaCup2021) ud.getCurrentCompetitionById("AMERICA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                AmericaCup americaCup = (AmericaCup) ud.getCurrentCompetitionById("AMERICA_CUP");
                if (event.getNumber() == 0) {
                    americaCup.initQuarterFinals();
                    return null;
                }
                if (event.getNumber() == 1) {
                    americaCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 2) {
                    return null;
                }
                americaCup.initFinalMatch();
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                AmericaCup americaCup2 = new AmericaCup(ud.getTime().getYear(), ud.getHost("AMERICA_CUP", ud.getTime().getYear()));
                Draw draw35 = americaCup2.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(americaCup2);
                return draw35;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("AMERICA_CUP") == null) {
                    return null;
                }
                AmericaCup americaCup3 = (AmericaCup) ud.getCurrentCompetitionById("AMERICA_CUP");
                if (ud.getTime().getYear() % 4 == 3) {
                    Team advancedTeam13 = americaCup3.getKnockoutPhase1().get(2).getMatches().get(0).getAdvancedTeam(americaCup3.getKnockoutPhase1().get(2).getRule());
                    Team lostTeam12 = americaCup3.getKnockoutPhase1().get(2).getMatches().get(0).getLostTeam(americaCup3.getKnockoutPhase1().get(2).getRule());
                    Team lostTeam13 = americaCup3.getKnockoutPhase1().get(1).getMatches().get(0).getLostTeam(americaCup3.getKnockoutPhase1().get(1).getRule());
                    if (advancedTeam13.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && advancedTeam13 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedNorthAmericanTeam(advancedTeam13);
                    } else if (lostTeam12.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && lostTeam12 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedNorthAmericanTeam(lostTeam12);
                    } else {
                        ud.setIntercontinentalCupQualifiedNorthAmericanTeam(lostTeam13);
                    }
                }
                ud.getCompetitions().remove(americaCup3);
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                AmericaCup americaCup4 = (AmericaCup) ud.getCurrentCompetitionById("AMERICA_CUP");
                if (americaCup4.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return americaCup4;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((AmericaCup) ud.getCurrentCompetitionById("AMERICA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("AMERICA_CUP_QUALIFICATION")) {
            if (!ud.getVersion().equals("4.0") && !ud.getVersion().equals("5.0")) {
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                AmericaCupQ2021 americaCupQ2021 = (AmericaCupQ2021) ud.getCurrentCompetitionById("AMERICA_CUP_QUALIFICATION");
                if (event.getNumber() != 0) {
                    return null;
                }
                americaCupQ2021.initFinalRound();
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                AmericaCupQ2021 americaCupQ20212 = new AmericaCupQ2021(ud.getTime().getYear(), ud.getHost("AMERICA_CUP", ud.getTime().getYear()));
                List<Country> orderFromLastAmericaNationsCup = ud.getOrderFromLastAmericaNationsCup();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (int i = 8; i < 12; i++) {
                    arrayList5.add(orderFromLastAmericaNationsCup.get(i).getNationalTeam());
                }
                if (ud.getTime().getYear() == 2021) {
                    for (int i2 = 16; i2 < 18; i2++) {
                        arrayList5.add(orderFromLastAmericaNationsCup.get(i2).getNationalTeam());
                    }
                } else {
                    for (int i3 = 16; i3 < 18; i3++) {
                        arrayList6.add(orderFromLastAmericaNationsCup.get(i3).getNationalTeam());
                    }
                }
                for (int i4 = 18; i4 < 20; i4++) {
                    arrayList6.add(orderFromLastAmericaNationsCup.get(i4).getNationalTeam());
                }
                for (int i5 = 28; i5 < 32; i5++) {
                    arrayList6.add(orderFromLastAmericaNationsCup.get(i5).getNationalTeam());
                }
                americaCupQ20212.draw(arrayList5, arrayList6, ud, ud.getTime().getYear());
                ud.getCompetitions().add(americaCupQ20212);
                return null;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("AMERICA_CUP_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((AmericaCupQ2021) ud.getCurrentCompetitionById("AMERICA_CUP_QUALIFICATION"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                AmericaCupQ2021 americaCupQ20213 = (AmericaCupQ2021) ud.getCurrentCompetitionById("AMERICA_CUP_QUALIFICATION");
                if (americaCupQ20213.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return americaCupQ20213;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION) {
                return null;
            }
            AmericaCupQ2021 americaCupQ20214 = (AmericaCupQ2021) ud.getCurrentCompetitionById("AMERICA_CUP_QUALIFICATION");
            if (americaCupQ20214.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                ud.setSelectionsMade(false);
            }
            americaCupQ20214.qualifyTeams(ud, context);
            return null;
        }
        if (event.getName().equals("ASIAN_CHALLENGE_CUP")) {
            if (ud.getVersion().equals("3.0") || ud.getVersion().equals("2.0")) {
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                AsianChallengeCup asianChallengeCup = (AsianChallengeCup) ud.getCurrentCompetitionById("ASIAN_CHALLENGE_CUP");
                if (event.getNumber() == 0) {
                    asianChallengeCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() == 1) {
                    asianChallengeCup.init3rdPlaceMatch();
                    asianChallengeCup.initFinalMatch();
                    return null;
                }
                if (event.getNumber() != 2) {
                    return null;
                }
                asianChallengeCup.qualifyTeams(ud);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                AsianChallengeCup asianChallengeCup2 = new AsianChallengeCup(ud.getTime().getYear(), ud.getHost("ASIAN_CHALLENGE_CUP", ud.getTime().getYear()));
                Draw draw36 = asianChallengeCup2.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(asianChallengeCup2);
                return draw36;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("ASIAN_CHALLENGE_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((AsianChallengeCup) ud.getCurrentCompetitionById("ASIAN_CHALLENGE_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                AsianChallengeCup asianChallengeCup3 = (AsianChallengeCup) ud.getCurrentCompetitionById("ASIAN_CHALLENGE_CUP");
                if (asianChallengeCup3.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return asianChallengeCup3;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((AsianChallengeCup) ud.getCurrentCompetitionById("ASIAN_CHALLENGE_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("ASIAN_COMMUNITY_CUP")) {
            if (ud.getVersion().equals("3.0") || ud.getVersion().equals("2.0")) {
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                AsianCommunityCup asianCommunityCup = (AsianCommunityCup) ud.getCurrentCompetitionById("ASIAN_COMMUNITY_CUP");
                if (event.getNumber() == 0) {
                    asianCommunityCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                asianCommunityCup.init3rdPlaceMatch();
                asianCommunityCup.initFinalMatch();
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                AsianCommunityCup asianCommunityCup2 = new AsianCommunityCup(ud.getTime().getYear(), ud.getHost("ASIAN_COMMUNITY_CUP", ud.getTime().getYear()));
                Draw draw37 = asianCommunityCup2.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(asianCommunityCup2);
                return draw37;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("ASIAN_COMMUNITY_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((AsianCommunityCup) ud.getCurrentCompetitionById("ASIAN_COMMUNITY_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                AsianCommunityCup asianCommunityCup3 = (AsianCommunityCup) ud.getCurrentCompetitionById("ASIAN_COMMUNITY_CUP");
                if (asianCommunityCup3.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return asianCommunityCup3;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((AsianCommunityCup) ud.getCurrentCompetitionById("ASIAN_COMMUNITY_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("SOUTH_EAST_ASIA_CUP_QUALIFICATION")) {
            if (ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.DRAW) {
                    SouthEastAsiaCupQ2022 southEastAsiaCupQ2022 = new SouthEastAsiaCupQ2022(ud.getTime().getYear());
                    southEastAsiaCupQ2022.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(southEastAsiaCupQ2022);
                    return null;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((SouthEastAsiaCupQ2022) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION"));
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION) {
                    return null;
                }
                SouthEastAsiaCupQ2022 southEastAsiaCupQ20222 = (SouthEastAsiaCupQ2022) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION");
                if (southEastAsiaCupQ20222.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    ud.setSelectionsMade(false);
                }
                southEastAsiaCupQ20222.qualifyTeams(ud);
                return null;
            }
            if (ud.getVersion().equals("4.0")) {
                if (event.getType() == EventType.DRAW) {
                    SouthEastAsiaCupQ2021 southEastAsiaCupQ2021 = new SouthEastAsiaCupQ2021(ud.getTime().getYear());
                    southEastAsiaCupQ2021.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(southEastAsiaCupQ2021);
                    return null;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((SouthEastAsiaCupQ2021) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    SouthEastAsiaCupQ2021 southEastAsiaCupQ20212 = (SouthEastAsiaCupQ2021) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION");
                    if (southEastAsiaCupQ20212.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return southEastAsiaCupQ20212;
                    }
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION) {
                    return null;
                }
                SouthEastAsiaCupQ2021 southEastAsiaCupQ20213 = (SouthEastAsiaCupQ2021) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION");
                if (southEastAsiaCupQ20213.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    ud.setSelectionsMade(false);
                }
                southEastAsiaCupQ20213.qualifyTeams(ud);
                return null;
            }
            if (ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.DRAW) {
                    SouthEastAsiaCupQ2018 southEastAsiaCupQ2018 = new SouthEastAsiaCupQ2018(ud.getTime().getYear());
                    southEastAsiaCupQ2018.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(southEastAsiaCupQ2018);
                    return null;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((SouthEastAsiaCupQ2018) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    SouthEastAsiaCupQ2018 southEastAsiaCupQ20182 = (SouthEastAsiaCupQ2018) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION");
                    if (southEastAsiaCupQ20182.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return southEastAsiaCupQ20182;
                    }
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION) {
                    return null;
                }
                SouthEastAsiaCupQ2018 southEastAsiaCupQ20183 = (SouthEastAsiaCupQ2018) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION");
                if (southEastAsiaCupQ20183.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    ud.setSelectionsMade(false);
                }
                southEastAsiaCupQ20183.qualifyTeams(ud);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                SouthEastAsiaCupQ southEastAsiaCupQ = new SouthEastAsiaCupQ(ud.getTime().getYear());
                southEastAsiaCupQ.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(southEastAsiaCupQ);
                return null;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((SouthEastAsiaCupQ) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                SouthEastAsiaCupQ southEastAsiaCupQ2 = (SouthEastAsiaCupQ) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION");
                if (southEastAsiaCupQ2.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return southEastAsiaCupQ2;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION) {
                return null;
            }
            SouthEastAsiaCupQ southEastAsiaCupQ3 = (SouthEastAsiaCupQ) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION");
            if (southEastAsiaCupQ3.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                ud.setSelectionsMade(false);
            }
            southEastAsiaCupQ3.qualifyTeams(ud);
            return null;
        }
        if (event.getName().equals("SOUTH_EAST_ASIA_CUP")) {
            if (ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.DRAW) {
                    SouthEastAsiaCup2022 southEastAsiaCup2022 = new SouthEastAsiaCup2022(ud.getTime().getYear(), ud.getSouthEasiaCupHost(ud.getTime().getYear(), ud));
                    southEastAsiaCup2022.draw(ud, ud.getTime().getYear(), ((SouthEastAsiaCupQ2022) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION")).getQualifiedTeams());
                    ud.getCompetitions().add(southEastAsiaCup2022);
                    return null;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((SouthEastAsiaCup2022) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    SouthEastAsiaCup2022 southEastAsiaCup20222 = (SouthEastAsiaCup2022) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP");
                    if (southEastAsiaCup20222.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return southEastAsiaCup20222;
                    }
                    return null;
                }
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    SouthEastAsiaCup2022 southEastAsiaCup20223 = (SouthEastAsiaCup2022) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP");
                    if (event.getNumber() == 0) {
                        southEastAsiaCup20223.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    southEastAsiaCup20223.initFinalMatches();
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || !((SouthEastAsiaCup2022) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (ud.getVersion().equals("4.0")) {
                if (event.getType() == EventType.DRAW) {
                    SouthEastAsiaCup2021 southEastAsiaCup2021 = new SouthEastAsiaCup2021(ud.getTime().getYear(), ud.getSouthEasiaCupHost(ud.getTime().getYear(), ud));
                    southEastAsiaCup2021.draw(ud, ud.getTime().getYear(), ((SouthEastAsiaCupQ2021) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION")).getQualifiedTeams());
                    ud.getCompetitions().add(southEastAsiaCup2021);
                    return null;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((SouthEastAsiaCup2021) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    SouthEastAsiaCup2021 southEastAsiaCup20212 = (SouthEastAsiaCup2021) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP");
                    if (southEastAsiaCup20212.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return southEastAsiaCup20212;
                    }
                    return null;
                }
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    SouthEastAsiaCup2021 southEastAsiaCup20213 = (SouthEastAsiaCup2021) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP");
                    if (event.getNumber() == 0) {
                        southEastAsiaCup20213.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    southEastAsiaCup20213.initFinalMatches();
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || !((SouthEastAsiaCup2021) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.DRAW) {
                    SouthEastAsiaCup2018 southEastAsiaCup2018 = new SouthEastAsiaCup2018(ud.getTime().getYear(), ud.getSouthEasiaCupHost(ud.getTime().getYear(), ud));
                    southEastAsiaCup2018.draw(ud, ud.getTime().getYear(), ((SouthEastAsiaCupQ2018) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION")).getQualifiedTeams());
                    ud.getCompetitions().add(southEastAsiaCup2018);
                    return null;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((SouthEastAsiaCup2018) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    SouthEastAsiaCup2018 southEastAsiaCup20182 = (SouthEastAsiaCup2018) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP");
                    if (southEastAsiaCup20182.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return southEastAsiaCup20182;
                    }
                    return null;
                }
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    SouthEastAsiaCup2018 southEastAsiaCup20183 = (SouthEastAsiaCup2018) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP");
                    if (event.getNumber() == 0) {
                        southEastAsiaCup20183.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    southEastAsiaCup20183.initFinalMatches();
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || !((SouthEastAsiaCup2018) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                SouthEastAsiaCup southEastAsiaCup = new SouthEastAsiaCup(ud.getTime().getYear(), ud.getSouthEasiaCupHost(ud.getTime().getYear(), ud));
                southEastAsiaCup.draw(ud, ud.getTime().getYear(), ((SouthEastAsiaCupQ) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP_QUALIFICATION")).getQualifiedTeams());
                ud.getCompetitions().add(southEastAsiaCup);
                return null;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((SouthEastAsiaCup) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                SouthEastAsiaCup southEastAsiaCup2 = (SouthEastAsiaCup) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP");
                if (southEastAsiaCup2.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return southEastAsiaCup2;
                }
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                SouthEastAsiaCup southEastAsiaCup3 = (SouthEastAsiaCup) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP");
                if (event.getNumber() == 0) {
                    southEastAsiaCup3.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                southEastAsiaCup3.initFinalMatches();
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((SouthEastAsiaCup) ud.getCurrentCompetitionById("SOUTH_EAST_ASIA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("EAST_ASIA_CUP_QUALIFICATION")) {
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.DRAW) {
                    EastAsiaCupQ2021 eastAsiaCupQ2021 = new EastAsiaCupQ2021(ud.getTime().getYear());
                    eastAsiaCupQ2021.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(eastAsiaCupQ2021);
                    return null;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((EastAsiaCupQ2021) ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION"));
                    return null;
                }
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    ((EastAsiaCupQ2021) ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION")).initSecondGroupPhase();
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION) {
                    return null;
                }
                EastAsiaCupQ2021 eastAsiaCupQ20212 = (EastAsiaCupQ2021) ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION");
                if (eastAsiaCupQ20212.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    ud.setSelectionsMade(false);
                }
                eastAsiaCupQ20212.qualifyTeams(ud);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                EastAsiaCupQ eastAsiaCupQ = new EastAsiaCupQ(ud.getTime().getYear());
                eastAsiaCupQ.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(eastAsiaCupQ);
                return null;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((EastAsiaCupQ) ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION"));
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                ((EastAsiaCupQ) ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION")).initSecondGroupPhase();
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION) {
                return null;
            }
            EastAsiaCupQ eastAsiaCupQ2 = (EastAsiaCupQ) ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION");
            if (eastAsiaCupQ2.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                ud.setSelectionsMade(false);
            }
            eastAsiaCupQ2.qualifyTeams(ud);
            return null;
        }
        if (event.getName().equals("SOUTH_ASIA_CUP")) {
            if (event.getType() == EventType.DRAW) {
                SouthAsiaCup southAsiaCup = new SouthAsiaCup(ud.getTime().getYear(), ud.getSouthAsiaCupHost(ud.getTime().getYear(), ud));
                southAsiaCup.draw(ud, ud.getTime().getYear(), Zone.getZoneWithId(15, ud.getZones()).getCountries());
                ud.getCompetitions().add(southAsiaCup);
                return null;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("SOUTH_ASIA_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((SouthAsiaCup) ud.getCurrentCompetitionById("SOUTH_ASIA_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                SouthAsiaCup southAsiaCup2 = (SouthAsiaCup) ud.getCurrentCompetitionById("SOUTH_ASIA_CUP");
                if (southAsiaCup2.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return southAsiaCup2;
                }
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                SouthAsiaCup southAsiaCup3 = (SouthAsiaCup) ud.getCurrentCompetitionById("SOUTH_ASIA_CUP");
                if (event.getNumber() == 0) {
                    southAsiaCup3.initSemifinals();
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                southAsiaCup3.initFinalMatch();
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((SouthAsiaCup) ud.getCurrentCompetitionById("SOUTH_ASIA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("WEST_ASIA_CUP")) {
            if (event.getType() == EventType.DRAW) {
                WestAsiaCup westAsiaCup = new WestAsiaCup(ud.getTime().getYear(), ud.getSouthAsiaCupHost(ud.getTime().getYear(), ud));
                westAsiaCup.draw(ud, ud.getTime().getYear(), Zone.getZoneWithId(16, ud.getZones()).getCountries());
                ud.getCompetitions().add(westAsiaCup);
                return null;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("WEST_ASIA_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WestAsiaCup) ud.getCurrentCompetitionById("WEST_ASIA_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                WestAsiaCup westAsiaCup2 = (WestAsiaCup) ud.getCurrentCompetitionById("WEST_ASIA_CUP");
                if (westAsiaCup2.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return westAsiaCup2;
                }
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                WestAsiaCup westAsiaCup3 = (WestAsiaCup) ud.getCurrentCompetitionById("WEST_ASIA_CUP");
                if (event.getNumber() == 0) {
                    westAsiaCup3.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                westAsiaCup3.initFinalMatch();
                westAsiaCup3.init3rdPlaceMatch();
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((WestAsiaCup) ud.getCurrentCompetitionById("WEST_ASIA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("EAST_ASIA_CUP")) {
            if (ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.DRAW) {
                    EastAsiaCup2022 eastAsiaCup20222 = new EastAsiaCup2022(ud.getTime().getYear(), ud.getEastAsiaCupHost(ud.getTime().getYear(), ud));
                    eastAsiaCup20222.draw(ud, ud.getTime().getYear(), ((EastAsiaCupQ2021) ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION")).getQualifiedTeams());
                    ud.getCompetitions().add(eastAsiaCup20222);
                    return null;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("EAST_ASIA_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((EastAsiaCup2022) ud.getCurrentCompetitionById("EAST_ASIA_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    EastAsiaCup2022 eastAsiaCup20223 = (EastAsiaCup2022) ud.getCurrentCompetitionById("EAST_ASIA_CUP");
                    if (eastAsiaCup20223.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return eastAsiaCup20223;
                    }
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || (eastAsiaCup2022 = (EastAsiaCup2022) ud.getCurrentCompetitionById("EAST_ASIA_CUP")) == null || !eastAsiaCup2022.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (ud.getVersion().equals("4.0")) {
                if (event.getType() == EventType.DRAW) {
                    EastAsiaCup2021 eastAsiaCup2021 = new EastAsiaCup2021(ud.getTime().getYear(), ud.getEastAsiaCupHost(ud.getTime().getYear(), ud));
                    eastAsiaCup2021.draw(ud, ud.getTime().getYear(), ((EastAsiaCupQ2021) ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION")).getQualifiedTeams());
                    ud.getCompetitions().add(eastAsiaCup2021);
                    return null;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("EAST_ASIA_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((EastAsiaCup2021) ud.getCurrentCompetitionById("EAST_ASIA_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    EastAsiaCup2021 eastAsiaCup20212 = (EastAsiaCup2021) ud.getCurrentCompetitionById("EAST_ASIA_CUP");
                    if (eastAsiaCup20212.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return eastAsiaCup20212;
                    }
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || !((EastAsiaCup2021) ud.getCurrentCompetitionById("EAST_ASIA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                EastAsiaCup eastAsiaCup = new EastAsiaCup(ud.getTime().getYear(), ud.getEastAsiaCupHost(ud.getTime().getYear(), ud));
                eastAsiaCup.draw(ud, ud.getTime().getYear(), ((EastAsiaCupQ) ud.getCurrentCompetitionById("EAST_ASIA_CUP_QUALIFICATION")).getQualifiedTeams());
                ud.getCompetitions().add(eastAsiaCup);
                return null;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("EAST_ASIA_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((EastAsiaCup) ud.getCurrentCompetitionById("EAST_ASIA_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                EastAsiaCup eastAsiaCup2 = (EastAsiaCup) ud.getCurrentCompetitionById("EAST_ASIA_CUP");
                if (eastAsiaCup2.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return eastAsiaCup2;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((EastAsiaCup) ud.getCurrentCompetitionById("EAST_ASIA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("ASIAN_CHALLENGE_CUP_QUALIFICATION")) {
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                AsianChallengeCupQ asianChallengeCupQ = (AsianChallengeCupQ) ud.getCurrentCompetitionById("ASIAN_CHALLENGE_CUP_QUALIFICATION");
                if (event.getNumber() != 0) {
                    return null;
                }
                asianChallengeCupQ.qualifyTeams(ud);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                AsianChallengeCupQ asianChallengeCupQ2 = new AsianChallengeCupQ(ud.getTime().getYear());
                Draw draw38 = asianChallengeCupQ2.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(asianChallengeCupQ2);
                return draw38;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("ASIAN_CHALLENGE_CUP_QUALIFICATION") == null) {
                return null;
            }
            ud.getCompetitions().remove((AsianChallengeCupQ) ud.getCurrentCompetitionById("ASIAN_CHALLENGE_CUP_QUALIFICATION"));
            return null;
        }
        if (event.getName().equals("ASIAN_CUP_QUALIFICATION")) {
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION && ud.getTime().getYear() != 2014) {
                    AsianCupQ2021 asianCupQ2021 = (AsianCupQ2021) ud.getCurrentCompetitionById("ASIAN_CUP_QUALIFICATION");
                    if (asianCupQ2021 == null) {
                        return null;
                    }
                    if (event.getNumber() == 0) {
                        asianCupQ2021.initSecondKnockout(ud, context);
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        asianCupQ2021.initGroupPhase(ud, context);
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    asianCupQ2021.qualifyTeams(ud, context);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    if (ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA") instanceof WorldCupQAsia2021) {
                        WorldCupQAsia2021 worldCupQAsia20212 = (WorldCupQAsia2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA");
                        AsianCupQ2021 asianCupQ20212 = new AsianCupQ2021(ud.getTime().getYear(), worldCupQAsia20212.getAsianCupQualifiersPlayoffRoundTeams(), worldCupQAsia20212.getAsianCupQualifiersThirdRoundTeams());
                        asianCupQ20212.draw(ud, ud.getTime().getYear());
                        ud.getCompetitions().add(asianCupQ20212);
                        return null;
                    }
                    if (!(ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA") instanceof WorldCupQAsia2026)) {
                        return null;
                    }
                    WorldCupQAsia2026 worldCupQAsia20263 = (WorldCupQAsia2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA");
                    AsianCupQ2021 asianCupQ20213 = new AsianCupQ2021(ud.getTime().getYear(), worldCupQAsia20263.getAsianCupQualifiersPlayoffRoundTeams(), worldCupQAsia20263.getAsianCupQualifiersThirdRoundTeams());
                    asianCupQ20213.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(asianCupQ20213);
                    return null;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getTime().getYear() == 2014 || ud.getCurrentCompetitionById("ASIAN_CUP_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((AsianCupQ2021) ud.getCurrentCompetitionById("ASIAN_CUP_QUALIFICATION"));
                return null;
            }
            if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION && ud.getTime().getYear() != 2014) {
                    AsianCupQ2016 asianCupQ2016 = (AsianCupQ2016) ud.getCurrentCompetitionById("ASIAN_CUP_QUALIFICATION");
                    if (asianCupQ2016 == null) {
                        return null;
                    }
                    if (event.getNumber() == 0) {
                        asianCupQ2016.initSecondKnockout(ud, context);
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        asianCupQ2016.initGroupPhase(ud, context);
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    asianCupQ2016.qualifyTeams(ud, context);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    WorldCupQAsia2016 worldCupQAsia20163 = (WorldCupQAsia2016) ud.getCurrentCompetitionById("WC_QUALIFICATION_ASIA");
                    AsianCupQ2016 asianCupQ20162 = new AsianCupQ2016(ud.getTime().getYear(), worldCupQAsia20163.getAsianCupQualifiersPlayoffRoundTeams(), worldCupQAsia20163.getAsianCupQualifiersThirdRoundTeams());
                    asianCupQ20162.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(asianCupQ20162);
                    return null;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getTime().getYear() == 2014 || ud.getCurrentCompetitionById("ASIAN_CUP_QUALIFICATION") == null) {
                    return null;
                }
                ud.getCompetitions().remove((AsianCupQ2016) ud.getCurrentCompetitionById("ASIAN_CUP_QUALIFICATION"));
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION && ud.getTime().getYear() != 2014) {
                AsianCupQ asianCupQ = (AsianCupQ) ud.getCurrentCompetitionById("ASIAN_CUP_QUALIFICATION");
                if (event.getNumber() != 0) {
                    return null;
                }
                asianCupQ.qualifyTeams(ud, context);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                AsianCupQ asianCupQ2 = new AsianCupQ(ud.getTime().getYear());
                Draw draw39 = asianCupQ2.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(asianCupQ2);
                return draw39;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getTime().getYear() == 2014 || ud.getCurrentCompetitionById("ASIAN_CUP_QUALIFICATION") == null) {
                return null;
            }
            ud.getCompetitions().remove((AsianCupQ) ud.getCurrentCompetitionById("ASIAN_CUP_QUALIFICATION"));
            return null;
        }
        if (event.getName().equals("DIVIDE_ASIAN_TEAMS")) {
            ud.divideAsianTeams(ud.getTime().getYear());
            return null;
        }
        if (event.getName().equals("ASIAN_CUP")) {
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    AsianCup2021 asianCup20212 = (AsianCup2021) ud.getCurrentCompetitionById("ASIAN_CUP");
                    if (asianCup20212 != null && event.getNumber() == 0) {
                        asianCup20212.initRoundOf16();
                        return null;
                    }
                    if (asianCup20212 != null && event.getNumber() == 1) {
                        asianCup20212.initQuarterFinals();
                        return null;
                    }
                    if (asianCup20212 != null && event.getNumber() == 2) {
                        asianCup20212.initSemiFinals();
                        return null;
                    }
                    if (asianCup20212 == null || event.getNumber() != 3) {
                        return null;
                    }
                    asianCup20212.init3rdPlaceMatch();
                    asianCup20212.initFinalMatch();
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    AsianCup2021 asianCup20213 = new AsianCup2021(ud.getTime().getYear(), ud.getHost("ASIAN_CUP", ud.getTime().getYear()));
                    Draw draw40 = asianCup20213.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(asianCup20213);
                    return draw40;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("ASIAN_CUP") == null) {
                        return null;
                    }
                    AsianCup2021 asianCup20214 = (AsianCup2021) ud.getCurrentCompetitionById("ASIAN_CUP");
                    Team advancedTeam14 = asianCup20214.getKnockoutPhase1().get(4).getMatches().get(0).getAdvancedTeam(asianCup20214.getKnockoutPhase1().get(4).getRule());
                    Team lostTeam14 = asianCup20214.getKnockoutPhase1().get(4).getMatches().get(0).getLostTeam(asianCup20214.getKnockoutPhase1().get(4).getRule());
                    Team advancedTeam15 = asianCup20214.getKnockoutPhase1().get(3).getMatches().get(0).getAdvancedTeam(asianCup20214.getKnockoutPhase1().get(3).getRule());
                    if (advancedTeam14.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && advancedTeam14 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedAsianTeam(advancedTeam14);
                    } else if (lostTeam14.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && lostTeam14 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedAsianTeam(lostTeam14);
                    } else {
                        ud.setIntercontinentalCupQualifiedAsianTeam(advancedTeam15);
                    }
                    ud.getCompetitions().remove(asianCup20214);
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    AsianCup2021 asianCup20215 = (AsianCup2021) ud.getCurrentCompetitionById("ASIAN_CUP");
                    if (asianCup20215 == null || !asianCup20215.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return null;
                    }
                    return asianCup20215;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || (asianCup2021 = (AsianCup2021) ud.getCurrentCompetitionById("ASIAN_CUP")) == null || !asianCup2021.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    AsianCup2016 asianCup20162 = (AsianCup2016) ud.getCurrentCompetitionById("ASIAN_CUP");
                    if (asianCup20162 != null && event.getNumber() == 0) {
                        asianCup20162.initRoundOf16();
                        return null;
                    }
                    if (asianCup20162 != null && event.getNumber() == 1) {
                        asianCup20162.initQuarterFinals();
                        return null;
                    }
                    if (asianCup20162 != null && event.getNumber() == 2) {
                        asianCup20162.initSemiFinals();
                        return null;
                    }
                    if (asianCup20162 == null || event.getNumber() != 3) {
                        return null;
                    }
                    asianCup20162.init3rdPlaceMatch();
                    asianCup20162.initFinalMatch();
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    AsianCup2016 asianCup20163 = new AsianCup2016(ud.getTime().getYear() + 1, ud.getHost("ASIAN_CUP", ud.getTime().getYear() + 1));
                    Draw draw41 = asianCup20163.draw(ud, ud.getTime().getYear() + 1);
                    ud.getCompetitions().add(asianCup20163);
                    return draw41;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("ASIAN_CUP") == null) {
                        return null;
                    }
                    AsianCup2016 asianCup20164 = (AsianCup2016) ud.getCurrentCompetitionById("ASIAN_CUP");
                    Team advancedTeam16 = asianCup20164.getKnockoutPhase1().get(4).getMatches().get(0).getAdvancedTeam(asianCup20164.getKnockoutPhase1().get(4).getRule());
                    Team lostTeam15 = asianCup20164.getKnockoutPhase1().get(4).getMatches().get(0).getLostTeam(asianCup20164.getKnockoutPhase1().get(4).getRule());
                    Team advancedTeam17 = asianCup20164.getKnockoutPhase1().get(3).getMatches().get(0).getAdvancedTeam(asianCup20164.getKnockoutPhase1().get(3).getRule());
                    if (advancedTeam16.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && advancedTeam16 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedAsianTeam(advancedTeam16);
                    } else if (lostTeam15.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && lostTeam15 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                        ud.setIntercontinentalCupQualifiedAsianTeam(lostTeam15);
                    } else {
                        ud.setIntercontinentalCupQualifiedAsianTeam(advancedTeam17);
                    }
                    ud.getCompetitions().remove(asianCup20164);
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    AsianCup2016 asianCup20165 = (AsianCup2016) ud.getCurrentCompetitionById("ASIAN_CUP");
                    if (asianCup20165 == null || !asianCup20165.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return null;
                    }
                    return asianCup20165;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || (asianCup2016 = (AsianCup2016) ud.getCurrentCompetitionById("ASIAN_CUP")) == null || !asianCup2016.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                AsianCup asianCup = (AsianCup) ud.getCurrentCompetitionById("ASIAN_CUP");
                if (event.getNumber() == 0) {
                    asianCup.initQuarterFinals();
                    return null;
                }
                if (event.getNumber() == 1) {
                    asianCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 2) {
                    return null;
                }
                asianCup.init3rdPlaceMatch();
                asianCup.initFinalMatch();
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                AsianCup asianCup2 = new AsianCup(ud.getTime().getYear() + 1, ud.getHost("ASIAN_CUP", ud.getTime().getYear() + 1));
                Draw draw42 = asianCup2.draw(ud, ud.getTime().getYear() + 1);
                ud.getCompetitions().add(asianCup2);
                return draw42;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("ASIAN_CUP") == null) {
                    return null;
                }
                AsianCup asianCup3 = (AsianCup) ud.getCurrentCompetitionById("ASIAN_CUP");
                Team advancedTeam18 = asianCup3.getKnockoutPhase1().get(3).getMatches().get(0).getAdvancedTeam(asianCup3.getKnockoutPhase1().get(3).getRule());
                Team lostTeam16 = asianCup3.getKnockoutPhase1().get(3).getMatches().get(0).getLostTeam(asianCup3.getKnockoutPhase1().get(3).getRule());
                Team advancedTeam19 = asianCup3.getKnockoutPhase1().get(2).getMatches().get(0).getAdvancedTeam(asianCup3.getKnockoutPhase1().get(2).getRule());
                if (advancedTeam18.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && advancedTeam18 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                    ud.setIntercontinentalCupQualifiedAsianTeam(advancedTeam18);
                } else if (lostTeam16.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 3) && lostTeam16 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                    ud.setIntercontinentalCupQualifiedAsianTeam(lostTeam16);
                } else {
                    ud.setIntercontinentalCupQualifiedAsianTeam(advancedTeam19);
                }
                ud.getCompetitions().remove(asianCup3);
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                AsianCup asianCup4 = (AsianCup) ud.getCurrentCompetitionById("ASIAN_CUP");
                if (asianCup4.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return asianCup4;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((AsianCup) ud.getCurrentCompetitionById("ASIAN_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("EAST_CENTRAL_AFRICA_CUP")) {
            if (event.getType() == EventType.UPDATE_COMPETITION && ud.getTime().getYear() != 2013) {
                EastCentralAfricaCup eastCentralAfricaCup = (EastCentralAfricaCup) ud.getCurrentCompetitionById("EAST_CENTRAL_AFRICA_CUP");
                if (event.getNumber() == 0) {
                    eastCentralAfricaCup.initQuarterFinals();
                    return null;
                }
                if (event.getNumber() == 1) {
                    eastCentralAfricaCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 2) {
                    return null;
                }
                eastCentralAfricaCup.init3rdPlaceMatch();
                eastCentralAfricaCup.initFinalMatch();
                return null;
            }
            if (event.getType() == EventType.DRAW && ud.getTime().getYear() != 2013) {
                EastCentralAfricaCup eastCentralAfricaCup2 = new EastCentralAfricaCup(ud.getTime().getYear(), ud.getHost("EAST_CENTRAL_AFRICA_CUP", ud.getTime().getYear()));
                Draw draw43 = eastCentralAfricaCup2.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(eastCentralAfricaCup2);
                return draw43;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY && ud.getTime().getYear() != 2013) {
                if (ud.getCurrentCompetitionById("EAST_CENTRAL_AFRICA_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((EastCentralAfricaCup) ud.getCurrentCompetitionById("EAST_CENTRAL_AFRICA_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS && ud.getTime().getYear() != 2013) {
                EastCentralAfricaCup eastCentralAfricaCup3 = (EastCentralAfricaCup) ud.getCurrentCompetitionById("EAST_CENTRAL_AFRICA_CUP");
                if (eastCentralAfricaCup3.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return eastCentralAfricaCup3;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || ud.getTime().getYear() == 2013 || !((EastCentralAfricaCup) ud.getCurrentCompetitionById("EAST_CENTRAL_AFRICA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("WEST_AFRICA_CUP")) {
            if (ud.getVersion().equals("3.0") || ud.getVersion().equals("4.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    WestAfricaCup2018 westAfricaCup2018 = (WestAfricaCup2018) ud.getCurrentCompetitionById("WEST_AFRICA_CUP");
                    if (event.getNumber() != 0) {
                        return null;
                    }
                    westAfricaCup2018.init3rdPlaceMatch();
                    westAfricaCup2018.initFinalMatch();
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    WestAfricaCup2018 westAfricaCup20182 = new WestAfricaCup2018(ud.getTime().getYear(), ud.getHost("WEST_AFRICA_CUP", ud.getTime().getYear()));
                    Draw draw44 = westAfricaCup20182.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(westAfricaCup20182);
                    return draw44;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("WEST_AFRICA_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((WestAfricaCup2018) ud.getCurrentCompetitionById("WEST_AFRICA_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    WestAfricaCup2018 westAfricaCup20183 = (WestAfricaCup2018) ud.getCurrentCompetitionById("WEST_AFRICA_CUP");
                    if (westAfricaCup20183.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return westAfricaCup20183;
                    }
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || !((WestAfricaCup2018) ud.getCurrentCompetitionById("WEST_AFRICA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION && ud.getTime().getYear() != 2013) {
                WestAfricaCup westAfricaCup = (WestAfricaCup) ud.getCurrentCompetitionById("WEST_AFRICA_CUP");
                if (event.getNumber() != 0) {
                    return null;
                }
                westAfricaCup.init3rdPlaceMatch();
                westAfricaCup.initFinalMatch();
                return null;
            }
            if (event.getType() == EventType.DRAW && ud.getTime().getYear() != 2013) {
                WestAfricaCup westAfricaCup2 = new WestAfricaCup(ud.getTime().getYear(), ud.getHost("WEST_AFRICA_CUP", ud.getTime().getYear()));
                Draw draw45 = westAfricaCup2.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(westAfricaCup2);
                return draw45;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY && ud.getTime().getYear() != 2013) {
                if (ud.getCurrentCompetitionById("WEST_AFRICA_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WestAfricaCup) ud.getCurrentCompetitionById("WEST_AFRICA_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS && ud.getTime().getYear() != 2013) {
                WestAfricaCup westAfricaCup3 = (WestAfricaCup) ud.getCurrentCompetitionById("WEST_AFRICA_CUP");
                if (westAfricaCup3.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return westAfricaCup3;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || ud.getTime().getYear() == 2013 || !((WestAfricaCup) ud.getCurrentCompetitionById("WEST_AFRICA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("SOUTH_AFRICA_CUP")) {
            if (ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    SouthAfricaCup2022 southAfricaCup2022 = (SouthAfricaCup2022) ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP");
                    if (event.getNumber() == 0) {
                        southAfricaCup2022.initQuarterFinals();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        southAfricaCup2022.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    southAfricaCup2022.init3rdPlaceMatch();
                    southAfricaCup2022.initFinalMatch();
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    SouthAfricaCup2022 southAfricaCup20222 = new SouthAfricaCup2022(ud.getTime().getYear(), ud.getHost("SOUTH_AFRICA_CUP", ud.getTime().getYear()));
                    Draw draw46 = southAfricaCup20222.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(southAfricaCup20222);
                    return draw46;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((SouthAfricaCup2022) ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    SouthAfricaCup2022 southAfricaCup20223 = (SouthAfricaCup2022) ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP");
                    if (southAfricaCup20223.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return southAfricaCup20223;
                    }
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || !((SouthAfricaCup2022) ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (ud.getVersion().equals("3.0") || ud.getVersion().equals("4.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION && ud.getTime().getYear() != 2013) {
                    SouthAfricaCup2018 southAfricaCup2018 = (SouthAfricaCup2018) ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP");
                    if (event.getNumber() == 0) {
                        southAfricaCup2018.initQuarterFinals();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        southAfricaCup2018.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    southAfricaCup2018.init3rdPlaceMatch();
                    southAfricaCup2018.initFinalMatch();
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    SouthAfricaCup2018 southAfricaCup20182 = new SouthAfricaCup2018(ud.getTime().getYear(), ud.getHost("SOUTH_AFRICA_CUP", ud.getTime().getYear()));
                    Draw draw47 = southAfricaCup20182.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(southAfricaCup20182);
                    return draw47;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((SouthAfricaCup2018) ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    SouthAfricaCup2018 southAfricaCup20183 = (SouthAfricaCup2018) ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP");
                    if (southAfricaCup20183.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return southAfricaCup20183;
                    }
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || !((SouthAfricaCup2018) ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION && ud.getTime().getYear() != 2013) {
                SouthAfricaCup southAfricaCup = (SouthAfricaCup) ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP");
                if (event.getNumber() == 0) {
                    southAfricaCup.initQuarterFinals();
                    return null;
                }
                if (event.getNumber() == 1) {
                    southAfricaCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 2) {
                    return null;
                }
                southAfricaCup.init3rdPlaceMatch();
                southAfricaCup.initFinalMatch();
                return null;
            }
            if (event.getType() == EventType.DRAW && ud.getTime().getYear() != 2013) {
                SouthAfricaCup southAfricaCup2 = new SouthAfricaCup(ud.getTime().getYear(), ud.getHost("SOUTH_AFRICA_CUP", ud.getTime().getYear()));
                Draw draw48 = southAfricaCup2.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(southAfricaCup2);
                return draw48;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY && ud.getTime().getYear() != 2013) {
                if (ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((SouthAfricaCup) ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS && ud.getTime().getYear() != 2013) {
                SouthAfricaCup southAfricaCup3 = (SouthAfricaCup) ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP");
                if (southAfricaCup3.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return southAfricaCup3;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || ud.getTime().getYear() == 2013 || !((SouthAfricaCup) ud.getCurrentCompetitionById("SOUTH_AFRICA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("OCEANIA_CUP_QUALIFICATION")) {
            if (!ud.getVersion().equals("4.0") && !ud.getVersion().equals("5.0")) {
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                OceaniaCupQ2021 oceaniaCupQ2021 = new OceaniaCupQ2021(ud.getTime().getYear());
                oceaniaCupQ2021.draw(Zone.getZoneWithId(6, ud.getZones()).getCountries());
                ud.getCompetitions().add(oceaniaCupQ2021);
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                OceaniaCupQ2021 oceaniaCupQ20212 = (OceaniaCupQ2021) ud.getCurrentCompetitionById("OCEANIA_CUP_QUALIFICATION");
                if (oceaniaCupQ20212.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return oceaniaCupQ20212;
                }
                return null;
            }
            if (event.getType() == EventType.FINISH_COMPETITION) {
                if (!((OceaniaCupQ2021) ud.getCurrentCompetitionById("OCEANIA_CUP_QUALIFICATION")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("OCEANIA_CUP_QUALIFICATION") == null) {
                return null;
            }
            ud.getCompetitions().remove((OceaniaCupQ2021) ud.getCurrentCompetitionById("OCEANIA_CUP_QUALIFICATION"));
            return null;
        }
        if (event.getName().equals("OCEANIA_CUP")) {
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    OceaniaCup2021 oceaniaCup2021 = (OceaniaCup2021) ud.getCurrentCompetitionById("OCEANIA_CUP");
                    if (event.getNumber() == 0) {
                        oceaniaCup2021.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    oceaniaCup2021.init3rdPlaceMatch();
                    oceaniaCup2021.initFinalMatch();
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    OceaniaCup2021 oceaniaCup20212 = new OceaniaCup2021(ud.getTime().getYear(), ud.getHost("OCEANIA_CUP", ud.getTime().getYear()));
                    Draw draw49 = oceaniaCup20212.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(oceaniaCup20212);
                    return draw49;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    OceaniaCup2021 oceaniaCup20213 = (OceaniaCup2021) ud.getCurrentCompetitionById("OCEANIA_CUP");
                    if (oceaniaCup20213.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return oceaniaCup20213;
                    }
                    return null;
                }
                if (event.getType() == EventType.FINISH_COMPETITION) {
                    if (!((OceaniaCup2021) ud.getCurrentCompetitionById("OCEANIA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return null;
                    }
                    ud.setSelectionsMade(false);
                    return null;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("OCEANIA_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((OceaniaCup2021) ud.getCurrentCompetitionById("OCEANIA_CUP"));
                return null;
            }
            if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    OceaniaCup2016 oceaniaCup2016 = (OceaniaCup2016) ud.getCurrentCompetitionById("OCEANIA_CUP");
                    if (event.getNumber() == 0) {
                        oceaniaCup2016.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        oceaniaCup2016.init3rdPlaceMatch();
                        oceaniaCup2016.initFinalMatch();
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    oceaniaCup2016.qualifyTeams(ud);
                    ((WorldCupQOceania2016) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA")).initSecondGroupPhase(ud);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    OceaniaCup2016 oceaniaCup20162 = new OceaniaCup2016(ud.getTime().getYear() + 1, ud.getHost("OCEANIA_CUP", ud.getTime().getYear() + 1));
                    Draw draw50 = oceaniaCup20162.draw(ud, ud.getTime().getYear() + 1);
                    ud.getCompetitions().add(oceaniaCup20162);
                    return draw50;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    OceaniaCup2016 oceaniaCup20163 = (OceaniaCup2016) ud.getCurrentCompetitionById("OCEANIA_CUP");
                    if (oceaniaCup20163.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return oceaniaCup20163;
                    }
                    return null;
                }
                if (event.getType() == EventType.FINISH_COMPETITION) {
                    if (!((OceaniaCup2016) ud.getCurrentCompetitionById("OCEANIA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return null;
                    }
                    ud.setSelectionsMade(false);
                    return null;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("OCEANIA_CUP") == null) {
                    return null;
                }
                OceaniaCup2016 oceaniaCup20164 = (OceaniaCup2016) ud.getCurrentCompetitionById("OCEANIA_CUP");
                Team advancedTeam20 = oceaniaCup20164.getKnockoutPhase1().get(2).getMatches().get(0).getAdvancedTeam(oceaniaCup20164.getKnockoutPhase1().get(2).getRule());
                Team lostTeam17 = oceaniaCup20164.getKnockoutPhase1().get(2).getMatches().get(0).getLostTeam(oceaniaCup20164.getKnockoutPhase1().get(2).getRule());
                Team advancedTeam21 = oceaniaCup20164.getKnockoutPhase1().get(1).getMatches().get(0).getAdvancedTeam(oceaniaCup20164.getKnockoutPhase1().get(1).getRule());
                if (advancedTeam20.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && advancedTeam20 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                    ud.setIntercontinentalCupQualifiedOceanianTeam(advancedTeam20);
                } else if (lostTeam17.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && lostTeam17 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                    ud.setIntercontinentalCupQualifiedOceanianTeam(lostTeam17);
                } else {
                    ud.setIntercontinentalCupQualifiedOceanianTeam(advancedTeam21);
                }
                ud.getCompetitions().remove(oceaniaCup20164);
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                OceaniaCup oceaniaCup = (OceaniaCup) ud.getCurrentCompetitionById("OCEANIA_CUP");
                if (event.getNumber() == 0) {
                    oceaniaCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() == 1) {
                    oceaniaCup.init3rdPlaceMatch();
                    oceaniaCup.initFinalMatch();
                    return null;
                }
                if (event.getNumber() != 2) {
                    return null;
                }
                oceaniaCup.qualifyTeams(ud);
                ((WorldCupQOceania) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA")).initSecondGroupPhase(ud);
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                OceaniaCup oceaniaCup2 = new OceaniaCup(ud.getTime().getYear() + 1, ud.getHost("OCEANIA_CUP", ud.getTime().getYear() + 1));
                Draw draw51 = oceaniaCup2.draw(ud, ud.getTime().getYear() + 1);
                ud.getCompetitions().add(oceaniaCup2);
                return draw51;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                OceaniaCup oceaniaCup3 = (OceaniaCup) ud.getCurrentCompetitionById("OCEANIA_CUP");
                if (oceaniaCup3.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return oceaniaCup3;
                }
                return null;
            }
            if (event.getType() == EventType.FINISH_COMPETITION) {
                if (!((OceaniaCup) ud.getCurrentCompetitionById("OCEANIA_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("OCEANIA_CUP") == null) {
                return null;
            }
            OceaniaCup oceaniaCup4 = (OceaniaCup) ud.getCurrentCompetitionById("OCEANIA_CUP");
            Team advancedTeam22 = oceaniaCup4.getKnockoutPhase1().get(2).getMatches().get(0).getAdvancedTeam(oceaniaCup4.getKnockoutPhase1().get(2).getRule());
            Team lostTeam18 = oceaniaCup4.getKnockoutPhase1().get(2).getMatches().get(0).getLostTeam(oceaniaCup4.getKnockoutPhase1().get(2).getRule());
            Team advancedTeam23 = oceaniaCup4.getKnockoutPhase1().get(1).getMatches().get(0).getAdvancedTeam(oceaniaCup4.getKnockoutPhase1().get(1).getRule());
            if (advancedTeam22.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && advancedTeam22 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                ud.setIntercontinentalCupQualifiedOceanianTeam(advancedTeam22);
            } else if (lostTeam18.getCountry() != ud.getHost("WORLD_CUP", ud.getTime().getYear() + 2) && lostTeam18 != ud.getIntercontinentalCupQualifiedTeamFromWorldCup()) {
                ud.setIntercontinentalCupQualifiedOceanianTeam(lostTeam18);
            } else {
                ud.setIntercontinentalCupQualifiedOceanianTeam(advancedTeam23);
            }
            ud.getCompetitions().remove(oceaniaCup4);
            return null;
        }
        if (event.getName().equals("AMERICA_CENTURY_CUP") && ud.getTime().getYear() == 2016) {
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                AmericaCenturyCup americaCenturyCup = (AmericaCenturyCup) ud.getCurrentCompetitionById("AMERICA_CENTURY_CUP");
                if (event.getNumber() == 0) {
                    americaCenturyCup.initQuarterFinals();
                    return null;
                }
                if (event.getNumber() == 1) {
                    americaCenturyCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 2) {
                    return null;
                }
                americaCenturyCup.init3rdPlaceMatch();
                americaCenturyCup.initFinalMatch();
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                AmericaCenturyCup americaCenturyCup2 = new AmericaCenturyCup(ud.getTime().getYear(), ud.getHost("AMERICA_CENTURY_CUP", ud.getTime().getYear()));
                Draw draw52 = americaCenturyCup2.draw(ud, ud.getTime().getYear() + 1);
                ud.getCompetitions().add(americaCenturyCup2);
                return draw52;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("AMERICA_CENTURY_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((AmericaCenturyCup) ud.getCurrentCompetitionById("AMERICA_CENTURY_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                AmericaCenturyCup americaCenturyCup3 = (AmericaCenturyCup) ud.getCurrentCompetitionById("AMERICA_CENTURY_CUP");
                if (americaCenturyCup3.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return americaCenturyCup3;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((AmericaCenturyCup) ud.getCurrentCompetitionById("AMERICA_CENTURY_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (event.getName().equals("WC_QUALIFICATION_OCEANIA")) {
            if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    if (event.getNumber() == 0) {
                        ((WorldCupQOceania2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA")).initKnockoutPhase();
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        ((WorldCupQOceania2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA")).initFinalGame();
                        return null;
                    }
                    if (event.getNumber() == 2) {
                        return null;
                    }
                    if (event.getNumber() == 3) {
                        ((WorldCupQOceania2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA")).initKnockoutPhase();
                        return null;
                    }
                    if (event.getNumber() == 4) {
                        ((WorldCupQOceania2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA")).initFinalGame();
                        return null;
                    }
                    if (event.getNumber() != 5) {
                        return null;
                    }
                    ((WorldCupQOceania2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA")).qualifyTeams(ud);
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    WorldCupQOceania2026 worldCupQOceania2026 = new WorldCupQOceania2026(ud.getTime().getYear());
                    worldCupQOceania2026.draw(Zone.getZoneWithId(6, ud.getZones()).getCountries());
                    ud.getCompetitions().add(worldCupQOceania2026);
                    return null;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY) {
                    return null;
                }
                if (event.getNumber() == 0) {
                    if (ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((WorldCupQOceania2021) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA"));
                    return null;
                }
                if (event.getNumber() != 1 || ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQOceania2026) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA"));
                return null;
            }
            if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    WorldCupQOceania2016 worldCupQOceania2016 = (WorldCupQOceania2016) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA");
                    if (event.getNumber() == 0) {
                        ud.setOceaniaCupQualifiedTeam(worldCupQOceania2016.getTeamForOceaniaCup());
                        return null;
                    }
                    if (event.getNumber() == 1) {
                        worldCupQOceania2016.initPlayoff();
                        return null;
                    }
                    if (event.getNumber() != 2) {
                        return null;
                    }
                    ud.setOceaniaWCQPlayoffTeam(worldCupQOceania2016.getTeamForPlayoff());
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    WorldCupQOceania2016 worldCupQOceania20162 = new WorldCupQOceania2016(ud.getTime().getYear());
                    worldCupQOceania20162.draw(Zone.getZoneWithId(6, ud.getZones()).getCountries());
                    ud.getCompetitions().add(worldCupQOceania20162);
                    return null;
                }
                if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA") == null) {
                    return null;
                }
                ud.getCompetitions().remove((WorldCupQOceania2016) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA"));
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                WorldCupQOceania worldCupQOceania = (WorldCupQOceania) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA");
                if (event.getNumber() == 0) {
                    ud.setOceaniaCupQualifiedTeam(worldCupQOceania.getTeamForOceaniaCup());
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                ud.setOceaniaWCQPlayoffTeam(worldCupQOceania.getTeamForPlayoff());
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                WorldCupQOceania worldCupQOceania2 = new WorldCupQOceania(ud.getTime().getYear());
                worldCupQOceania2.draw(Zone.getZoneWithId(6, ud.getZones()).getCountries());
                ud.getCompetitions().add(worldCupQOceania2);
                return null;
            }
            if (event.getType() != EventType.MOVE_TO_HISTORY || ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA") == null) {
                return null;
            }
            ud.getCompetitions().remove((WorldCupQOceania) ud.getCurrentCompetitionById("WC_QUALIFICATION_OCEANIA"));
            return null;
        }
        if (event.getName().equals("INTERCONTINENTAL_CUP")) {
            if (ud.getVersion().equals("5.0")) {
                if (event.getType() == EventType.DRAW) {
                    IntercontinentalCup2022 intercontinentalCup2022 = new IntercontinentalCup2022(ud.getTime().getYear());
                    intercontinentalCup2022.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(intercontinentalCup2022);
                    return null;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("INTERCONTINENTAL_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((IntercontinentalCup2022) ud.getCurrentCompetitionById("INTERCONTINENTAL_CUP"));
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION) {
                    return null;
                }
                return null;
            }
            if (ud.getVersion().equals("3.0")) {
                if (event.getType() == EventType.UPDATE_COMPETITION) {
                    IntercontinentalCup2018 intercontinentalCup2018 = (IntercontinentalCup2018) ud.getCurrentCompetitionById("INTERCONTINENTAL_CUP");
                    if (event.getNumber() == 0) {
                        intercontinentalCup2018.initSemiFinals();
                        return null;
                    }
                    if (event.getNumber() != 1) {
                        return null;
                    }
                    intercontinentalCup2018.init3rdPlaceMatch();
                    intercontinentalCup2018.initFinalMatch();
                    return null;
                }
                if (event.getType() == EventType.DRAW) {
                    IntercontinentalCup2018 intercontinentalCup20182 = new IntercontinentalCup2018(ud.getTime().getYear(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1));
                    Draw draw53 = intercontinentalCup20182.draw(ud, ud.getTime().getYear());
                    ud.getCompetitions().add(intercontinentalCup20182);
                    return draw53;
                }
                if (event.getType() == EventType.MOVE_TO_HISTORY) {
                    if (ud.getCurrentCompetitionById("INTERCONTINENTAL_CUP") == null) {
                        return null;
                    }
                    ud.getCompetitions().remove((IntercontinentalCup2018) ud.getCurrentCompetitionById("INTERCONTINENTAL_CUP"));
                    return null;
                }
                if (event.getType() == EventType.MAKE_CALL_UPS) {
                    IntercontinentalCup2018 intercontinentalCup20183 = (IntercontinentalCup2018) ud.getCurrentCompetitionById("INTERCONTINENTAL_CUP");
                    if (intercontinentalCup20183.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                        return intercontinentalCup20183;
                    }
                    return null;
                }
                if (event.getType() != EventType.FINISH_COMPETITION || !((IntercontinentalCup2018) ud.getCurrentCompetitionById("INTERCONTINENTAL_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return null;
                }
                ud.setSelectionsMade(false);
                return null;
            }
            if (event.getType() == EventType.UPDATE_COMPETITION) {
                IntercontinentalCup intercontinentalCup = (IntercontinentalCup) ud.getCurrentCompetitionById("INTERCONTINENTAL_CUP");
                if (event.getNumber() == 0) {
                    intercontinentalCup.initSemiFinals();
                    return null;
                }
                if (event.getNumber() != 1) {
                    return null;
                }
                intercontinentalCup.init3rdPlaceMatch();
                intercontinentalCup.initFinalMatch();
                return null;
            }
            if (event.getType() == EventType.DRAW) {
                IntercontinentalCup intercontinentalCup2 = new IntercontinentalCup(ud.getTime().getYear(), ud.getHost("WORLD_CUP", ud.getTime().getYear() + 1));
                Draw draw54 = intercontinentalCup2.draw(ud, ud.getTime().getYear());
                ud.getCompetitions().add(intercontinentalCup2);
                return draw54;
            }
            if (event.getType() == EventType.MOVE_TO_HISTORY) {
                if (ud.getCurrentCompetitionById("INTERCONTINENTAL_CUP") == null) {
                    return null;
                }
                ud.getCompetitions().remove((IntercontinentalCup) ud.getCurrentCompetitionById("INTERCONTINENTAL_CUP"));
                return null;
            }
            if (event.getType() == EventType.MAKE_CALL_UPS) {
                IntercontinentalCup intercontinentalCup3 = (IntercontinentalCup) ud.getCurrentCompetitionById("INTERCONTINENTAL_CUP");
                if (intercontinentalCup3.doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                    return intercontinentalCup3;
                }
                return null;
            }
            if (event.getType() != EventType.FINISH_COMPETITION || !((IntercontinentalCup) ud.getCurrentCompetitionById("INTERCONTINENTAL_CUP")).doesTeamCompete(ud.getChosenCountry().getNationalTeam())) {
                return null;
            }
            ud.setSelectionsMade(false);
            return null;
        }
        if (!event.getName().equals("ARRANGE_FRIENDLY") || event.getType() != EventType.ARRANGE_FRIENDLY) {
            return null;
        }
        if (ud.getVersion().equals("4.0") || ud.getVersion().equals("5.0")) {
            arrangeFriendlies(event.getNumber(), event.getDayOfWeek(), event.getWeekOfYear(), ud, context);
            return null;
        }
        if (ud.getTime().getYear() == 2014 && (event.getNumber() == 0 || event.getNumber() == 1)) {
            return null;
        }
        arrangeFriendlies(event.getNumber(), ud, context);
        return null;
    }

    public static void arrangeFriendlies(int eventNumber, int day, int week, UserData ud, Context context) {
        int i;
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        while (i4 < 6) {
            arrayList.add(new ArrayList());
            int i5 = i4 + 1;
            arrayList.set(i4, Zone.getZoneWithId(i5, ud.getZones()).getCountries());
            Collections.sort((List) arrayList.get(i4), new Comparator() { // from class: pl.mkrstudio.truefootballnm.helpers.EventLauncher.1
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
            i4 = i5;
        }
        byte b = (byte) (eventNumber - 10);
        boolean z = (b & 1) == 1;
        boolean z2 = (b & 2) == 2;
        boolean z3 = (b & 4) == 4;
        boolean z4 = (b & 8) == 8;
        boolean z5 = (b & 16) == 16;
        boolean z6 = (b & 32) == 32;
        ArrayList arrayList2 = new ArrayList();
        for (int i6 = 0; i6 < 8; i6++) {
            arrayList2.add(new ArrayList());
        }
        if (z) {
            int i7 = 0;
            while (true) {
                i2 = 20;
                if (i7 >= 20) {
                    break;
                }
                ((List) arrayList2.get(0)).add((Country) ((List) arrayList.get(0)).get(i7));
                i7++;
            }
            while (true) {
                if (i2 >= 48) {
                    break;
                }
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList.get(0)).get(i2));
                i2++;
            }
            for (i3 = 48; i3 < 54; i3++) {
                ((List) arrayList2.get(7)).add((Country) ((List) arrayList.get(0)).get(i3));
            }
        }
        if (z2) {
            for (int i8 = 0; i8 < 4; i8++) {
                ((List) arrayList2.get(0)).add((Country) ((List) arrayList.get(1)).get(i8));
            }
            for (int i9 = 4; i9 < 8; i9++) {
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList.get(1)).get(i9));
            }
            for (int i10 = 8; i10 < 10; i10++) {
                ((List) arrayList2.get(2)).add((Country) ((List) arrayList.get(1)).get(i10));
            }
        }
        if (z3) {
            for (int i11 = 0; i11 < 2; i11++) {
                ((List) arrayList2.get(0)).add((Country) ((List) arrayList.get(2)).get(i11));
            }
            for (int i12 = 2; i12 < 6; i12++) {
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList.get(2)).get(i12));
            }
            int i13 = 2;
            int i14 = 6;
            int i15 = 16;
            while (i14 < i15) {
                ((List) arrayList2.get(i13)).add((Country) ((List) arrayList.get(i13)).get(i14));
                i14++;
                i15 = 16;
                i13 = 2;
            }
            for (int i16 = 16; i16 < 34; i16++) {
                ((List) arrayList2.get(3)).add((Country) ((List) arrayList.get(2)).get(i16));
            }
        }
        if (z4) {
            for (int i17 = 0; i17 < 4; i17++) {
                ((List) arrayList2.get(0)).add((Country) ((List) arrayList.get(3)).get(i17));
            }
            for (int i18 = 4; i18 < 10; i18++) {
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList.get(3)).get(i18));
            }
            for (int i19 = 10; i19 < 16; i19++) {
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList.get(3)).get(i19));
            }
            for (int i20 = 16; i20 < 46; i20++) {
                ((List) arrayList2.get(6)).add((Country) ((List) arrayList.get(3)).get(i20));
            }
        }
        if (z5) {
            for (int i21 = 0; i21 < 10; i21++) {
                ((List) arrayList2.get(0)).add((Country) ((List) arrayList.get(4)).get(i21));
            }
            int i22 = 10;
            while (true) {
                if (i22 >= 14) {
                    break;
                }
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList.get(4)).get(i22));
                i22++;
            }
            for (i = 14; i < 54; i++) {
                ((List) arrayList2.get(4)).add((Country) ((List) arrayList.get(4)).get(i));
            }
        }
        if (z6) {
            for (int i23 = 0; i23 < 2; i23++) {
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList.get(5)).get(i23));
            }
            for (int i24 = 2; i24 < 10; i24++) {
                ((List) arrayList2.get(5)).add((Country) ((List) arrayList.get(5)).get(i24));
            }
        }
        addFriendlies(ud, day, (byte) (week > 3 ? week + 6 : week + 5), ud.getTime().getYear(), arrayList2, context);
    }

    public static void arrangeFriendlies(int eventNumber, UserData ud, Context context) {
        int i = 14;
        int i2 = 8;
        if (eventNumber == 0) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (int i4 = 6; i3 < i4; i4 = 6) {
                arrayList.add(new ArrayList());
                int i5 = i3 + 1;
                arrayList.set(i3, Zone.getZoneWithId(i5, ud.getZones()).getCountries());
                Collections.sort((List) arrayList.get(i3), new Comparator() { // from class: pl.mkrstudio.truefootballnm.helpers.EventLauncher.2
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
                i3 = i5;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new ArrayList());
            int i6 = 0;
            for (int i7 = 20; i6 < i7; i7 = 20) {
                ((List) arrayList2.get(0)).add((Country) ((List) arrayList.get(0)).get(i6));
                i6++;
            }
            for (int i8 = 0; i8 < 4; i8++) {
                ((List) arrayList2.get(0)).add((Country) ((List) arrayList.get(1)).get(i8));
            }
            for (int i9 = 0; i9 < 10; i9++) {
                ((List) arrayList2.get(0)).add((Country) ((List) arrayList.get(4)).get(i9));
            }
            arrayList2.add(new ArrayList());
            for (int i10 = 20; i10 < 54; i10++) {
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList.get(0)).get(i10));
            }
            for (int i11 = 4; i11 < 8; i11++) {
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList.get(1)).get(i11));
            }
            for (int i12 = 0; i12 < 3; i12++) {
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList.get(2)).get(i12));
            }
            for (int i13 = 10; i13 < 14; i13++) {
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList.get(4)).get(i13));
            }
            for (int i14 = 0; i14 < 1; i14++) {
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList.get(5)).get(i14));
            }
            arrayList2.add(new ArrayList());
            while (i2 < 10) {
                ((List) arrayList2.get(2)).add((Country) ((List) arrayList.get(1)).get(i2));
                i2++;
            }
            for (int i15 = 3; i15 < 15; i15++) {
                ((List) arrayList2.get(2)).add((Country) ((List) arrayList.get(2)).get(i15));
            }
            arrayList2.add(new ArrayList());
            for (int i16 = 15; i16 < 35; i16++) {
                ((List) arrayList2.get(3)).add((Country) ((List) arrayList.get(2)).get(i16));
            }
            arrayList2.add(new ArrayList());
            while (i < 54) {
                ((List) arrayList2.get(4)).add((Country) ((List) arrayList.get(4)).get(i));
                i++;
            }
            arrayList2.add(new ArrayList());
            for (int i17 = 1; i17 < 11; i17++) {
                ((List) arrayList2.get(5)).add((Country) ((List) arrayList.get(5)).get(i17));
            }
            Collections.shuffle((List) arrayList2.get(0));
            for (int i18 = 0; i18 < 10; i18++) {
                ((List) arrayList2.get(1)).add((Country) ((List) arrayList2.get(0)).get(0));
                ((List) arrayList2.get(0)).remove(0);
            }
            if (ud.getTime().getYear() % 4 == 2) {
                addFriendlies(ud, 4, (byte) 10, ud.getTime().getYear(), arrayList2, context);
                return;
            }
            if (ud.getTime().getYear() % 4 == 3) {
                addFriendlies(ud, 3, (byte) 13, ud.getTime().getYear(), arrayList2, context);
                return;
            }
            if (ud.getTime().getYear() % 4 == 0) {
                addFriendlies(ud, 4, (byte) 12, ud.getTime().getYear(), arrayList2, context);
                return;
            } else {
                if (ud.getTime().getYear() % 4 == 1) {
                    addFriendlies(ud, 6, (byte) 12, ud.getTime().getYear(), arrayList2, context);
                    addFriendlies(ud, 2, (byte) 13, ud.getTime().getYear(), arrayList2, context);
                    return;
                }
                return;
            }
        }
        if (eventNumber == 1) {
            List<Country> countries = Zone.getZoneWithId(4, ud.getZones()).getCountries();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new ArrayList());
            for (int i19 = 0; i19 < countries.size(); i19++) {
                if (ud.getVersion().equals("2.0") || ud.getVersion().equals("3.0")) {
                    ((List) arrayList3.get(0)).add(countries.get(i19));
                } else if (!ud.getAsianEmergingCountries().contains(countries.get(i19).getNationalTeam())) {
                    ((List) arrayList3.get(0)).add(countries.get(i19));
                }
            }
            if (ud.getTime().getYear() % 4 == 2) {
                addFriendlies(ud, 4, (byte) 10, ud.getTime().getYear(), arrayList3, context);
                return;
            }
            if (ud.getTime().getYear() % 4 == 3) {
                addFriendlies(ud, 3, (byte) 13, ud.getTime().getYear(), arrayList3, context);
                return;
            }
            if (ud.getTime().getYear() % 4 == 0) {
                addFriendlies(ud, 4, (byte) 12, ud.getTime().getYear(), arrayList3, context);
                return;
            } else {
                if (ud.getTime().getYear() % 4 == 1) {
                    addFriendlies(ud, 6, (byte) 12, ud.getTime().getYear(), arrayList3, context);
                    addFriendlies(ud, 2, (byte) 13, ud.getTime().getYear(), arrayList3, context);
                    return;
                }
                return;
            }
        }
        int i20 = 12;
        if (eventNumber == 2) {
            ArrayList arrayList4 = new ArrayList();
            int i21 = 0;
            while (i21 < 6) {
                arrayList4.add(new ArrayList());
                int i22 = i21 + 1;
                arrayList4.set(i21, Zone.getZoneWithId(i22, ud.getZones()).getCountries());
                Collections.sort((List) arrayList4.get(i21), new Comparator() { // from class: pl.mkrstudio.truefootballnm.helpers.EventLauncher.3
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
                i21 = i22;
            }
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(new ArrayList());
            for (int i23 = 0; i23 < 20; i23++) {
                ((List) arrayList5.get(0)).add((Country) ((List) arrayList4.get(0)).get(i23));
            }
            for (int i24 = 0; i24 < 4; i24++) {
                ((List) arrayList5.get(0)).add((Country) ((List) arrayList4.get(1)).get(i24));
            }
            if (ud.getTime().getYear() % 4 != 3) {
                for (int i25 = 0; i25 < 4; i25++) {
                    ((List) arrayList5.get(0)).add((Country) ((List) arrayList4.get(3)).get(i25));
                }
            }
            if (ud.getTime().getYear() % 4 != 2) {
                for (int i26 = 0; i26 < 10; i26++) {
                    ((List) arrayList5.get(0)).add((Country) ((List) arrayList4.get(4)).get(i26));
                }
            }
            arrayList5.add(new ArrayList());
            for (int i27 = 20; i27 < 54; i27++) {
                ((List) arrayList5.get(1)).add((Country) ((List) arrayList4.get(0)).get(i27));
            }
            for (int i28 = 4; i28 < 8; i28++) {
                ((List) arrayList5.get(1)).add((Country) ((List) arrayList4.get(1)).get(i28));
            }
            if (ud.getTime().getYear() % 4 != 0 && ud.getTime().getYear() % 3 != 0) {
                for (int i29 = 0; i29 < 3; i29++) {
                    ((List) arrayList5.get(1)).add((Country) ((List) arrayList4.get(2)).get(i29));
                }
            }
            if (ud.getTime().getYear() % 4 != 3) {
                for (int i30 = 4; i30 < 12; i30++) {
                    ((List) arrayList5.get(1)).add((Country) ((List) arrayList4.get(3)).get(i30));
                }
            }
            if (ud.getTime().getYear() % 4 != 2) {
                for (int i31 = 10; i31 < 14; i31++) {
                    ((List) arrayList5.get(1)).add((Country) ((List) arrayList4.get(4)).get(i31));
                }
            }
            for (int i32 = 0; i32 < 1; i32++) {
                ((List) arrayList5.get(1)).add((Country) ((List) arrayList4.get(5)).get(i32));
            }
            arrayList5.add(new ArrayList());
            while (i2 < 10) {
                ((List) arrayList5.get(2)).add((Country) ((List) arrayList4.get(1)).get(i2));
                i2++;
            }
            if (ud.getTime().getYear() % 4 != 0 && ud.getTime().getYear() % 3 != 0) {
                for (int i33 = 3; i33 < 15; i33++) {
                    ((List) arrayList5.get(2)).add((Country) ((List) arrayList4.get(2)).get(i33));
                }
            }
            arrayList5.add(new ArrayList());
            if (ud.getTime().getYear() % 4 != 0 && ud.getTime().getYear() % 3 != 0) {
                int i34 = 15;
                for (int i35 = 35; i34 < i35; i35 = 35) {
                    ((List) arrayList5.get(3)).add((Country) ((List) arrayList4.get(2)).get(i34));
                    i34++;
                }
            }
            arrayList5.add(new ArrayList());
            if (ud.getTime().getYear() % 4 != 2) {
                while (i < 54) {
                    ((List) arrayList5.get(4)).add((Country) ((List) arrayList4.get(4)).get(i));
                    i++;
                }
            }
            arrayList5.add(new ArrayList());
            for (int i36 = 1; i36 < 11; i36++) {
                ((List) arrayList5.get(5)).add((Country) ((List) arrayList4.get(5)).get(i36));
            }
            arrayList5.add(new ArrayList());
            if (ud.getTime().getYear() % 4 != 3) {
                while (i20 < 46) {
                    ((List) arrayList5.get(6)).add((Country) ((List) arrayList4.get(3)).get(i20));
                    i20++;
                }
            }
            Collections.shuffle((List) arrayList5.get(0));
            for (int i37 = 0; i37 < 10; i37++) {
                ((List) arrayList5.get(1)).add((Country) ((List) arrayList5.get(0)).get(0));
                ((List) arrayList5.get(0)).remove(0);
            }
            if (ud.getTime().getYear() % 4 == 2) {
                addFriendlies(ud, 4, (byte) 36, ud.getTime().getYear(), arrayList5, context);
                addFriendlies(ud, 1, (byte) 36, ud.getTime().getYear(), arrayList5, context);
                return;
            }
            if (ud.getTime().getYear() % 4 == 3) {
                addFriendlies(ud, 4, (byte) 36, ud.getTime().getYear(), arrayList5, context);
                addFriendlies(ud, 1, (byte) 36, ud.getTime().getYear(), arrayList5, context);
                return;
            } else if (ud.getTime().getYear() % 4 == 0) {
                addFriendlies(ud, 6, (byte) 36, ud.getTime().getYear(), arrayList5, context);
                addFriendlies(ud, 3, (byte) 37, ud.getTime().getYear(), arrayList5, context);
                return;
            } else {
                if (ud.getTime().getYear() % 4 == 1) {
                    addFriendlies(ud, 7, (byte) 36, ud.getTime().getYear(), arrayList5, context);
                    addFriendlies(ud, 3, (byte) 37, ud.getTime().getYear(), arrayList5, context);
                    return;
                }
                return;
            }
        }
        if (eventNumber == 3) {
            ArrayList arrayList6 = new ArrayList();
            int i38 = 0;
            while (i38 < 6) {
                arrayList6.add(new ArrayList());
                int i39 = i38 + 1;
                arrayList6.set(i38, Zone.getZoneWithId(i39, ud.getZones()).getCountries());
                Collections.sort((List) arrayList6.get(i38), new Comparator() { // from class: pl.mkrstudio.truefootballnm.helpers.EventLauncher.4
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
                i38 = i39;
            }
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(new ArrayList());
            for (int i40 = 0; i40 < 20; i40++) {
                ((List) arrayList7.get(0)).add((Country) ((List) arrayList6.get(0)).get(i40));
            }
            if (ud.getTime().getYear() % 4 != 3) {
                for (int i41 = 0; i41 < 4; i41++) {
                    ((List) arrayList7.get(0)).add((Country) ((List) arrayList6.get(1)).get(i41));
                }
            }
            for (int i42 = 0; i42 < 4; i42++) {
                ((List) arrayList7.get(0)).add((Country) ((List) arrayList6.get(3)).get(i42));
            }
            for (int i43 = 0; i43 < 10; i43++) {
                ((List) arrayList7.get(0)).add((Country) ((List) arrayList6.get(4)).get(i43));
            }
            arrayList7.add(new ArrayList());
            for (int i44 = 20; i44 < 54; i44++) {
                ((List) arrayList7.get(1)).add((Country) ((List) arrayList6.get(0)).get(i44));
            }
            if (ud.getTime().getYear() % 4 != 3) {
                for (int i45 = 4; i45 < 8; i45++) {
                    ((List) arrayList7.get(1)).add((Country) ((List) arrayList6.get(1)).get(i45));
                }
            }
            for (int i46 = 0; i46 < 3; i46++) {
                ((List) arrayList7.get(1)).add((Country) ((List) arrayList6.get(2)).get(i46));
            }
            for (int i47 = 4; i47 < 12; i47++) {
                ((List) arrayList7.get(1)).add((Country) ((List) arrayList6.get(3)).get(i47));
            }
            for (int i48 = 10; i48 < 14; i48++) {
                ((List) arrayList7.get(1)).add((Country) ((List) arrayList6.get(4)).get(i48));
            }
            for (int i49 = 0; i49 < 1; i49++) {
                ((List) arrayList7.get(1)).add((Country) ((List) arrayList6.get(5)).get(i49));
            }
            arrayList7.add(new ArrayList());
            if (ud.getTime().getYear() % 4 != 3) {
                while (i2 < 10) {
                    ((List) arrayList7.get(2)).add((Country) ((List) arrayList6.get(1)).get(i2));
                    i2++;
                }
            }
            for (int i50 = 3; i50 < 15; i50++) {
                ((List) arrayList7.get(2)).add((Country) ((List) arrayList6.get(2)).get(i50));
            }
            arrayList7.add(new ArrayList());
            int i51 = 15;
            for (int i52 = 35; i51 < i52; i52 = 35) {
                ((List) arrayList7.get(3)).add((Country) ((List) arrayList6.get(2)).get(i51));
                i51++;
            }
            arrayList7.add(new ArrayList());
            while (i < 54) {
                ((List) arrayList7.get(4)).add((Country) ((List) arrayList6.get(4)).get(i));
                i++;
            }
            arrayList7.add(new ArrayList());
            for (int i53 = 1; i53 < 11; i53++) {
                ((List) arrayList7.get(5)).add((Country) ((List) arrayList6.get(5)).get(i53));
            }
            arrayList7.add(new ArrayList());
            while (i20 < 46) {
                ((List) arrayList7.get(6)).add((Country) ((List) arrayList6.get(3)).get(i20));
                i20++;
            }
            Collections.shuffle((List) arrayList7.get(0));
            for (int i54 = 0; i54 < 10; i54++) {
                ((List) arrayList7.get(1)).add((Country) ((List) arrayList7.get(0)).get(0));
                ((List) arrayList7.get(0)).remove(0);
            }
            if (ud.getTime().getYear() % 4 == 2) {
                addFriendlies(ud, 6, (byte) 41, ud.getTime().getYear(), arrayList7, context);
                addFriendlies(ud, 3, (byte) 42, ud.getTime().getYear(), arrayList7, context);
                return;
            }
            if (ud.getTime().getYear() % 4 == 3) {
                addFriendlies(ud, 4, (byte) 41, ud.getTime().getYear(), arrayList7, context);
                addFriendlies(ud, 1, (byte) 41, ud.getTime().getYear(), arrayList7, context);
                return;
            } else if (ud.getTime().getYear() % 4 == 0) {
                addFriendlies(ud, 6, (byte) 41, ud.getTime().getYear(), arrayList7, context);
                return;
            } else {
                if (ud.getTime().getYear() % 4 == 1) {
                    addFriendlies(ud, 6, (byte) 41, ud.getTime().getYear(), arrayList7, context);
                    addFriendlies(ud, 3, (byte) 42, ud.getTime().getYear(), arrayList7, context);
                    return;
                }
                return;
            }
        }
        if (eventNumber != 4) {
            if (eventNumber == 5) {
                ArrayList arrayList8 = new ArrayList();
                int i55 = 0;
                while (i55 < 6) {
                    arrayList8.add(new ArrayList());
                    int i56 = i55 + 1;
                    arrayList8.set(i55, Zone.getZoneWithId(i56, ud.getZones()).getCountries());
                    Collections.sort((List) arrayList8.get(i55), new Comparator() { // from class: pl.mkrstudio.truefootballnm.helpers.EventLauncher.6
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
                    i55 = i56;
                }
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(new ArrayList());
                for (int i57 = 0; i57 < 20; i57++) {
                    ((List) arrayList9.get(0)).add((Country) ((List) arrayList8.get(0)).get(i57));
                }
                for (int i58 = 0; i58 < 4; i58++) {
                    ((List) arrayList9.get(0)).add((Country) ((List) arrayList8.get(1)).get(i58));
                }
                for (int i59 = 0; i59 < 4; i59++) {
                    ((List) arrayList9.get(0)).add((Country) ((List) arrayList8.get(3)).get(i59));
                }
                for (int i60 = 0; i60 < 10; i60++) {
                    ((List) arrayList9.get(0)).add((Country) ((List) arrayList8.get(4)).get(i60));
                }
                arrayList9.add(new ArrayList());
                for (int i61 = 20; i61 < 54; i61++) {
                    ((List) arrayList9.get(1)).add((Country) ((List) arrayList8.get(0)).get(i61));
                }
                for (int i62 = 4; i62 < 8; i62++) {
                    ((List) arrayList9.get(1)).add((Country) ((List) arrayList8.get(1)).get(i62));
                }
                for (int i63 = 0; i63 < 3; i63++) {
                    ((List) arrayList9.get(1)).add((Country) ((List) arrayList8.get(2)).get(i63));
                }
                for (int i64 = 4; i64 < 12; i64++) {
                    ((List) arrayList9.get(1)).add((Country) ((List) arrayList8.get(3)).get(i64));
                }
                for (int i65 = 10; i65 < 14; i65++) {
                    ((List) arrayList9.get(1)).add((Country) ((List) arrayList8.get(4)).get(i65));
                }
                for (int i66 = 0; i66 < 1; i66++) {
                    ((List) arrayList9.get(1)).add((Country) ((List) arrayList8.get(5)).get(i66));
                }
                arrayList9.add(new ArrayList());
                while (i2 < 10) {
                    ((List) arrayList9.get(2)).add((Country) ((List) arrayList8.get(1)).get(i2));
                    i2++;
                }
                for (int i67 = 3; i67 < 15; i67++) {
                    ((List) arrayList9.get(2)).add((Country) ((List) arrayList8.get(2)).get(i67));
                }
                arrayList9.add(new ArrayList());
                for (int i68 = 15; i68 < 35; i68++) {
                    ((List) arrayList9.get(3)).add((Country) ((List) arrayList8.get(2)).get(i68));
                }
                arrayList9.add(new ArrayList());
                while (i < 54) {
                    ((List) arrayList9.get(4)).add((Country) ((List) arrayList8.get(4)).get(i));
                    i++;
                }
                arrayList9.add(new ArrayList());
                for (int i69 = 1; i69 < 11; i69++) {
                    ((List) arrayList9.get(5)).add((Country) ((List) arrayList8.get(5)).get(i69));
                }
                arrayList9.add(new ArrayList());
                while (i20 < 46) {
                    ((List) arrayList9.get(6)).add((Country) ((List) arrayList8.get(3)).get(i20));
                    i20++;
                }
                Collections.shuffle((List) arrayList9.get(0));
                for (int i70 = 0; i70 < 10; i70++) {
                    ((List) arrayList9.get(1)).add((Country) ((List) arrayList9.get(0)).get(0));
                    ((List) arrayList9.get(0)).remove(0);
                }
                if (ud.getTime().getYear() % 4 == 3) {
                    addFriendlies(ud, 3, (byte) 24, ud.getTime().getYear(), arrayList9, context);
                    return;
                } else {
                    if (ud.getTime().getYear() % 4 == 1) {
                        addFriendlies(ud, 3, (byte) 23, ud.getTime().getYear(), arrayList9, context);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ArrayList arrayList10 = new ArrayList();
        int i71 = 0;
        while (i71 < 6) {
            arrayList10.add(new ArrayList());
            int i72 = i71 + 1;
            arrayList10.set(i71, Zone.getZoneWithId(i72, ud.getZones()).getCountries());
            Collections.sort((List) arrayList10.get(i71), new Comparator() { // from class: pl.mkrstudio.truefootballnm.helpers.EventLauncher.5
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
            i71 = i72;
        }
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(new ArrayList());
        for (int i73 = 0; i73 < 20; i73++) {
            ((List) arrayList11.get(0)).add((Country) ((List) arrayList10.get(0)).get(i73));
        }
        for (int i74 = 0; i74 < 4; i74++) {
            ((List) arrayList11.get(0)).add((Country) ((List) arrayList10.get(1)).get(i74));
        }
        for (int i75 = 0; i75 < 4; i75++) {
            ((List) arrayList11.get(0)).add((Country) ((List) arrayList10.get(3)).get(i75));
        }
        for (int i76 = 0; i76 < 10; i76++) {
            ((List) arrayList11.get(0)).add((Country) ((List) arrayList10.get(4)).get(i76));
        }
        arrayList11.add(new ArrayList());
        for (int i77 = 20; i77 < 54; i77++) {
            ((List) arrayList11.get(1)).add((Country) ((List) arrayList10.get(0)).get(i77));
        }
        for (int i78 = 4; i78 < 8; i78++) {
            ((List) arrayList11.get(1)).add((Country) ((List) arrayList10.get(1)).get(i78));
        }
        if (ud.getTime().getYear() % 4 != 2 && ud.getTime().getYear() % 4 != 0) {
            for (int i79 = 0; i79 < 3; i79++) {
                ((List) arrayList11.get(1)).add((Country) ((List) arrayList10.get(2)).get(i79));
            }
        }
        for (int i80 = 4; i80 < 12; i80++) {
            ((List) arrayList11.get(1)).add((Country) ((List) arrayList10.get(3)).get(i80));
        }
        for (int i81 = 10; i81 < 14; i81++) {
            ((List) arrayList11.get(1)).add((Country) ((List) arrayList10.get(4)).get(i81));
        }
        for (int i82 = 0; i82 < 1; i82++) {
            ((List) arrayList11.get(1)).add((Country) ((List) arrayList10.get(5)).get(i82));
        }
        arrayList11.add(new ArrayList());
        while (i2 < 10) {
            ((List) arrayList11.get(2)).add((Country) ((List) arrayList10.get(1)).get(i2));
            i2++;
        }
        if (ud.getTime().getYear() % 4 != 2 && ud.getTime().getYear() % 4 != 0) {
            for (int i83 = 3; i83 < 15; i83++) {
                ((List) arrayList11.get(2)).add((Country) ((List) arrayList10.get(2)).get(i83));
            }
        }
        arrayList11.add(new ArrayList());
        if (ud.getTime().getYear() % 4 != 2 && ud.getTime().getYear() % 4 != 0) {
            int i84 = 15;
            for (int i85 = 35; i84 < i85; i85 = 35) {
                ((List) arrayList11.get(3)).add((Country) ((List) arrayList10.get(2)).get(i84));
                i84++;
            }
        }
        arrayList11.add(new ArrayList());
        while (i < 54) {
            ((List) arrayList11.get(4)).add((Country) ((List) arrayList10.get(4)).get(i));
            i++;
        }
        arrayList11.add(new ArrayList());
        for (int i86 = 1; i86 < 11; i86++) {
            ((List) arrayList11.get(5)).add((Country) ((List) arrayList10.get(5)).get(i86));
        }
        arrayList11.add(new ArrayList());
        while (i20 < 46) {
            ((List) arrayList11.get(6)).add((Country) ((List) arrayList10.get(3)).get(i20));
            i20++;
        }
        Collections.shuffle((List) arrayList11.get(0));
        for (int i87 = 0; i87 < 10; i87++) {
            ((List) arrayList11.get(1)).add((Country) ((List) arrayList11.get(0)).get(0));
            ((List) arrayList11.get(0)).remove(0);
        }
        if (ud.getTime().getYear() % 4 == 2) {
            addFriendlies(ud, 4, (byte) 47, ud.getTime().getYear(), arrayList11, context);
            return;
        }
        if (ud.getTime().getYear() % 4 == 3) {
            addFriendlies(ud, 3, (byte) 46, ud.getTime().getYear(), arrayList11, context);
            return;
        }
        if (ud.getTime().getYear() % 4 == 0) {
            addFriendlies(ud, 7, (byte) 46, ud.getTime().getYear(), arrayList11, context);
            addFriendlies(ud, 4, (byte) 47, ud.getTime().getYear(), arrayList11, context);
        } else if (ud.getTime().getYear() % 4 == 1) {
            addFriendlies(ud, 7, (byte) 45, ud.getTime().getYear(), arrayList11, context);
        }
    }

    static void addFriendlies(UserData ud, int day, byte week, int year, List<List<Country>> groups, Context context) {
        Random random = new Random();
        for (int i = 0; i < groups.size(); i++) {
            ArrayList arrayList = new ArrayList();
            for (Country country : groups.get(i)) {
                if (ud.dateCollides(day, week, year, country.getNationalTeam())) {
                    arrayList.add(country);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                groups.get(i).remove((Country) it.next());
            }
            Collections.shuffle(groups.get(i));
            while (groups.get(i).size() > 1) {
                int nextInt = random.nextInt(groups.get(i).size());
                groups.get(i).remove(nextInt);
                int nextInt2 = random.nextInt(groups.get(i).size());
                Team[] teamArr = {groups.get(i).get(nextInt).getNationalTeam(), groups.get(i).get(nextInt2).getNationalTeam()};
                groups.get(i).remove(nextInt2);
                Match match = new Match(teamArr[0], teamArr[1], null);
                match.setDayWeekAndYear(day, week, year);
                match.setVenue(match.getHomeTeam().getCountry().getStadiumForFriendlyMatch(match.getAwayTeam()));
                ud.getFriendlies().add(match);
                if (match.getHomeTeam() == ud.getChosenCountry().getNationalTeam() || match.getAwayTeam() == ud.getChosenCountry().getNationalTeam()) {
                    ud.getMessages().add(MessageHelper.buildFriendlyMatchArticle(ud.getTime().getDateString(), match, context));
                }
            }
        }
    }
}
