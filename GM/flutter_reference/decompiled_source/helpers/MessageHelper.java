package pl.mkrstudio.truefootballnm.helpers;

import android.content.Context;
import com.shaded.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import pl.mkrstudio.truefootballnm.enums.CompetitionGoal;
import pl.mkrstudio.truefootballnm.enums.MatchGoal;
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.objects.Club;
import pl.mkrstudio.truefootballnm.objects.CompletePlayer;
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.Draw;
import pl.mkrstudio.truefootballnm.objects.Injury;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.Message;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Stadium;

/* loaded from: classes.dex */
public class MessageHelper {
    public static Message buildInjuryMessage(String date, boolean training, String name, Injury injury) {
        Message message = new Message(date, false);
        message.setAuthorId("assistant");
        message.getTitleIds().add("playerInjuredTitle");
        if (training) {
            message.getContentIds().add("playerInjuredTrainingContent");
        } else {
            message.getContentIds().add("playerInjuredMatchContent");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(name);
        message.getTitleParams().add(arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(name);
        arrayList2.add(((injury.getDaysToRecover() / 7) + 1) + "");
        message.getContentParams().add(arrayList2);
        return message;
    }

    public static Message buildChairmanStartingMessage(String date) {
        Message message = new Message(date, false);
        message.setAuthorId("chairman");
        message.getTitleIds().add("chairmanStartingMessageTitle");
        message.getContentIds().add("chairmanStartingMessageContent");
        message.getTitleParams().add(new ArrayList());
        message.getContentParams().add(new ArrayList());
        return message;
    }

    public static Message buildGameOverMessage(String date) {
        Message message = new Message(date, false);
        message.setAuthorId("chairman");
        message.getTitleIds().add("gameOverTitle");
        message.getContentIds().add("gameOverContent");
        message.getTitleParams().add(new ArrayList());
        message.getContentParams().add(new ArrayList());
        return message;
    }

    public static Message buildTournamentGoalMessage(String date, String competitionId, CompetitionGoal currentCompetitionGoal) {
        Message message = new Message(date, false);
        message.setAuthorId("chairman");
        message.getTitleIds().add("tournamentGoalTitle");
        message.getContentIds().add("tournamentGoalContent1");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(competitionId);
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(competitionId);
        if (currentCompetitionGoal == CompetitionGoal.TROPHY) {
            message.getContentIds().add("tournamentGoalContent2a");
            message.getContentParams().add(new ArrayList());
        } else if (currentCompetitionGoal == CompetitionGoal.TOP4) {
            message.getContentIds().add("tournamentGoalContent2b");
            message.getContentParams().add(new ArrayList());
        } else if (currentCompetitionGoal == CompetitionGoal.PLAYOFF) {
            message.getContentIds().add("tournamentGoalContent2c");
            message.getContentParams().add(new ArrayList());
        }
        return message;
    }

    public static Message buildNewStadiumArticle(String date, Stadium stadium) {
        Message message = new Message(date, true);
        message.getTitleIds().add("newStadiumArticleTitle");
        message.getContentIds().add("newStadiumArticleContent");
        if (stadium.getCapacity() >= 40000) {
            message.getContentIds().add("newStadiumArticleContent1b");
        } else {
            message.getContentIds().add("newStadiumArticleContent1a");
        }
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(stadium.getCity());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(stadium.getCity());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(1).add(stadium.getCapacity() + "");
        return message;
    }

    public static Message buildFriendlyMatchArticle(String date, Match match, Context context) {
        Message message = new Message(date, true);
        message.getTitleIds().add("friendlyMatchArticleTitle");
        message.getContentIds().add("friendlyMatchArticleContent");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(match.getHomeTeam().getCountry().getCode());
        message.getTitleParams().get(0).add(match.getAwayTeam().getCountry().getCode());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(match.getHomeTeam().getCountry().getCode());
        message.getContentParams().get(0).add(match.getAwayTeam().getCountry().getCode());
        message.getContentParams().get(0).add(match.getDate());
        message.getContentParams().get(0).add(match.getVenue().getCity());
        return message;
    }

    public static Message buildFriendlyProposalRejectedArticle(String date, Country rival, Country player, Context context) {
        Message message = new Message(date, true);
        message.getTitleIds().add("friendlyProposalRejectedArticleTitle");
        message.getContentIds().add("friendlyProposalRejectedArticleContent");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(rival.getCode());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(rival.getCode());
        message.getContentParams().get(0).add(player.getNationalTeam().getName(context));
        return message;
    }

    public static Message buildGroupRivalsKnownArticle(String date, Draw draw, Context context, Country chosenCountry) {
        String str;
        Message message = new Message(date, true);
        message.getTitleIds().add("groupRivalsKnownArticleTitle");
        message.getContentIds().add("groupRivalsKnownArticleContent");
        if (!draw.getCompetitionId().equals("NATIONS_CUP") && !draw.getCompetitionId().equals("AMERICA_NATIONS_CUP")) {
            if (draw.getCompetitionId().contains("QUALIFICATION")) {
                message.getContentIds().add("groupRivalsKnownArticleContent1b");
            } else {
                message.getContentIds().add("groupRivalsKnownArticleContent1a");
            }
        }
        String str2 = new String("");
        String str3 = new String("");
        List<Country> rivals = draw.getRivals(chosenCountry);
        int i = 0;
        while (i < rivals.size()) {
            int i2 = i + 1;
            if (i2 < rivals.size()) {
                String str4 = str2 + context.getString(context.getResources().getIdentifier(rivals.get(i).getCode().toUpperCase(new Locale("en")), "string", context.getPackageName()));
                if (i + 2 < rivals.size()) {
                    str = str4 + ", ";
                } else {
                    str = str4 + "";
                }
                str2 = str;
            } else {
                str3 = str3 + context.getString(context.getResources().getIdentifier(rivals.get(i).getCode().toUpperCase(new Locale("en")), "string", context.getPackageName()));
            }
            i = i2;
        }
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(context.getString(context.getResources().getIdentifier(draw.getCompetitionId().toLowerCase(new Locale("en")), "string", context.getPackageName())));
        message.getTitleParams().get(0).add(context.getString(context.getResources().getIdentifier(chosenCountry.getCode().toUpperCase(new Locale("en")), "string", context.getPackageName())));
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(str2);
        message.getContentParams().get(0).add(str3);
        message.getContentParams().get(0).add(context.getString(context.getResources().getIdentifier(chosenCountry.getCode().toUpperCase(new Locale("en")), "string", context.getPackageName())));
        message.getContentParams().get(0).add(context.getString(context.getResources().getIdentifier(draw.getCompetitionId().toLowerCase(new Locale("en")), "string", context.getPackageName())));
        if (!draw.getCompetitionId().equals("NATIONS_CUP") && !draw.getCompetitionId().equals("AMERICA_NATIONS_CUP")) {
            message.getContentParams().add(new ArrayList());
            message.getContentParams().get(1).add(draw.getYear() + "");
            message.getContentParams().get(1).add(context.getString(context.getResources().getIdentifier(draw.getHost().getCode().toUpperCase(new Locale("en")), "string", context.getPackageName())));
        }
        return message;
    }

    public static Message buildNewRankingArticle(String date, Country firstCountry, Country chosenCountry, int userPlace, Context context) {
        Message message = new Message(date, true);
        message.getTitleIds().add("newRankingArticleTitle");
        message.getContentIds().add("newRankingArticleContent");
        if (firstCountry == chosenCountry) {
            message.getContentIds().add("newRankingArticleContent1b");
        } else {
            message.getContentIds().add("newRankingArticleContent1a");
        }
        message.getTitleParams().add(new ArrayList());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(1).add(firstCountry.getCode());
        if (firstCountry != chosenCountry) {
            message.getContentParams().get(1).add(chosenCountry.getCode());
            message.getContentParams().get(1).add(userPlace + "");
        }
        return message;
    }

    public static Message buildCallUpsMadeArticle(String date, List<Player> players, byte type, String m) {
        Message message = new Message(date, true);
        message.getTitleIds().add("callUpsMadeArticleTitle");
        if (type == 0) {
            message.getContentIds().add("callUpsMadeArticleContent1a");
        } else if (type == 1) {
            message.getContentIds().add("callUpsMadeArticleContent1b");
        } else if (type == 2) {
            message.getContentIds().add("callUpsMadeArticleContent1c");
        }
        message.getContentIds().add("callUpsMadeArticleContent2");
        message.getContentIds().add("callUpsMadeArticleContent3");
        message.getContentIds().add("callUpsMadeArticleContent4");
        message.getContentIds().add("callUpsMadeArticleContent5");
        message.getTitleParams().add(new ArrayList());
        int i = 0;
        message.getTitleParams().get(0).add("" + players.size());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add("" + m);
        String str = "";
        String str2 = str;
        String str3 = str2;
        String str4 = str3;
        for (Player player : players) {
            if (player.getFirstPosition() == Position.GK) {
                CompletePlayer completePlayer = (CompletePlayer) player;
                str = completePlayer.getClub() == null ? str + player.getName() + " (" + player.getCaps() + "A/" + player.getGoals() + ")\n" : str + player.getName() + " (" + completePlayer.getClub().getName() + ", " + player.getCaps() + "A/" + player.getGoals() + ")\n";
            }
            if (player.getFirstPosition() == Position.SW || player.getFirstPosition() == Position.CB || player.getFirstPosition() == Position.LB || player.getFirstPosition() == Position.RB || player.getFirstPosition() == Position.LWB || player.getFirstPosition() == Position.RWB) {
                CompletePlayer completePlayer2 = (CompletePlayer) player;
                str2 = completePlayer2.getClub() == null ? str2 + player.getName() + " (" + player.getCaps() + "A/" + player.getGoals() + ")\n" : str2 + player.getName() + " (" + completePlayer2.getClub().getName() + ", " + player.getCaps() + "A/" + player.getGoals() + ")\n";
            }
            if (player.getFirstPosition() == Position.LM || player.getFirstPosition() == Position.DM || player.getFirstPosition() == Position.CM || player.getFirstPosition() == Position.AM || player.getFirstPosition() == Position.RM || player.getFirstPosition() == Position.LW || player.getFirstPosition() == Position.RW) {
                CompletePlayer completePlayer3 = (CompletePlayer) player;
                str3 = completePlayer3.getClub() == null ? str3 + player.getName() + " (" + player.getCaps() + "A/" + player.getGoals() + ")\n" : str3 + player.getName() + " (" + completePlayer3.getClub().getName() + ", " + player.getCaps() + "A/" + player.getGoals() + ")\n";
            }
            if (player.getFirstPosition() == Position.CF) {
                CompletePlayer completePlayer4 = (CompletePlayer) player;
                str4 = completePlayer4.getClub() == null ? str4 + player.getName() + " (" + player.getCaps() + "A/" + player.getGoals() + ")\n" : str4 + player.getName() + " (" + completePlayer4.getClub().getName() + ", " + player.getCaps() + "A/" + player.getGoals() + ")\n";
            }
            if (player.getCaps() == 0) {
                i++;
            }
        }
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(1).add("" + str);
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(2).add("" + str2);
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(3).add("" + str3);
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(4).add("" + str4);
        if (i > 1) {
            message.getContentIds().add("callUpsMadeArticleContent6");
            message.getContentParams().add(new ArrayList());
            message.getContentParams().get(5).add("" + i);
        }
        return message;
    }

    public static Message buildPlayerUnhappyNotCalledUpArticle(String date, Player p, Player p2, Player p3) {
        Message message = new Message(date, true);
        Random random = new Random();
        message.getTitleIds().add("playerUnhappyNotCalledUpArticleTitle");
        message.getContentIds().add("playerUnhappyNotCalledUpArticleContent1");
        int nextInt = random.nextInt(4);
        if (nextInt == 0) {
            message.getContentIds().add("playerUnhappyNotCalledUpArticleContent1a");
        } else if (nextInt == 1) {
            message.getContentIds().add("playerUnhappyNotCalledUpArticleContent1b");
        } else if (nextInt == 2 && p2 != null && p3 != null) {
            message.getContentIds().add("playerUnhappyNotCalledUpArticleContent1c");
        } else if (nextInt == 3 && p2 != null) {
            message.getContentIds().add("playerUnhappyNotCalledUpArticleContent1d");
        } else {
            message.getContentIds().add("playerUnhappyNotCalledUpArticleContent1a");
            nextInt = 0;
        }
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(p.getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(p.getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(1).add(p.getLastName());
        if (nextInt == 2) {
            message.getContentParams().get(1).add(p2.getName());
            message.getContentParams().get(1).add(p3.getName());
        }
        if (nextInt == 3) {
            message.getContentParams().get(1).add(p2.getName());
        }
        return message;
    }

    public static Message buildPlayerThankfulForTrustArticle(String date, Player p, String countryCode) {
        Message message = new Message(date, true);
        Random random = new Random();
        message.getTitleIds().add("playerThankfulForTrustArticleTitle");
        message.getContentIds().add("playerThankfulForTrustArticleContent1");
        int nextInt = random.nextInt(3);
        if (nextInt == 0) {
            message.getContentIds().add("playerThankfulForTrustArticleContent1a");
        }
        if (nextInt == 1) {
            message.getContentIds().add("playerThankfulForTrustArticleContent1b");
        }
        if (nextInt == 2) {
            message.getContentIds().add("playerThankfulForTrustArticleContent1c");
        }
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(p.getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(p.getName());
        message.getContentParams().get(0).add(countryCode);
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(1).add(p.getLastName());
        return message;
    }

    public static Message buildPlayerLookingForDebutArticle(String date, Player p, int importance, String competitionId) {
        Message message = new Message(date, true);
        Random random = new Random();
        message.getTitleIds().add("playerLookingForDebutArticleTitle");
        if (competitionId.equals("")) {
            message.getContentIds().add("playerLookingForDebutArticleContent1");
            if (importance == 0) {
                int nextInt = random.nextInt(3);
                if (nextInt == 0) {
                    message.getContentIds().add("playerLookingForDebutArticleContent1a");
                }
                if (nextInt == 1) {
                    message.getContentIds().add("playerLookingForDebutArticleContent1b");
                }
                if (nextInt == 2) {
                    message.getContentIds().add("playerLookingForDebutArticleContent1c");
                }
            } else {
                int nextInt2 = random.nextInt(2);
                if (nextInt2 == 0) {
                    message.getContentIds().add("playerLookingForDebutArticleContent1a");
                }
                if (nextInt2 == 1) {
                    message.getContentIds().add("playerLookingForDebutArticleContent1c");
                }
            }
        } else {
            message.getContentIds().add("playerLookingForDebutArticleContent2");
            int nextInt3 = random.nextInt(3);
            if (nextInt3 == 0) {
                message.getContentIds().add("playerLookingForDebutArticleContent2a");
            }
            if (nextInt3 == 1) {
                message.getContentIds().add("playerLookingForDebutArticleContent2b");
            }
            if (nextInt3 == 2) {
                message.getContentIds().add("playerLookingForDebutArticleContent2c");
            }
        }
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(p.getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(p.getName());
        message.getContentParams().add(new ArrayList());
        if (p.getName().contains(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            message.getContentParams().get(1).add(p.getName().substring(0, p.getName().indexOf(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)));
        } else {
            message.getContentParams().get(1).add(p.getName());
        }
        return message;
    }

    public static Message buildPlayersUnhappyLackOfPlayerArticle(String date, Player p) {
        Message message = new Message(date, true);
        Random random = new Random();
        message.getTitleIds().add("playersUnhappyLackOfPlayerArticleTitle");
        message.getContentIds().add("playersUnhappyLackOfPlayerArticleContent1");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(p.getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(p.getName());
        message.getContentParams().add(new ArrayList());
        int nextInt = random.nextInt(3);
        if (nextInt == 0) {
            message.getContentIds().add("playersUnhappyLackOfPlayerArticleContent1a");
            message.getContentParams().get(1).add(p.getFirstName());
        }
        if (nextInt == 1) {
            message.getContentIds().add("playersUnhappyLackOfPlayerArticleContent1b");
        }
        if (nextInt == 2) {
            message.getContentIds().add("playersUnhappyLackOfPlayerArticleContent1c");
            message.getContentParams().get(1).add(p.getFirstName());
        }
        return message;
    }

    public static Message buildNextMatchGoalArticle(String date, String homeTeamId, String awayTeamId, boolean home, MatchGoal currentMatchGoal, Match match) {
        Message message = new Message(date, true);
        message.setAuthorId("chairman");
        if (currentMatchGoal == MatchGoal.BIG_WIN) {
            message.getTitleIds().add("nextMatchArticleTitle1a");
        } else if (currentMatchGoal == MatchGoal.WIN) {
            message.getTitleIds().add("nextMatchArticleTitle1b");
        } else if (currentMatchGoal == MatchGoal.DRAW) {
            message.getTitleIds().add("nextMatchArticleTitle1c");
        } else if (currentMatchGoal == MatchGoal.SMALL_LOSS) {
            message.getTitleIds().add("nextMatchArticleTitle1d");
        }
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(homeTeamId);
        message.getTitleParams().get(0).add(awayTeamId);
        if (currentMatchGoal == MatchGoal.WIN) {
            message.getTitleParams().get(0).add(home ? homeTeamId : awayTeamId);
        }
        if (currentMatchGoal == MatchGoal.BIG_WIN) {
            message.getContentIds().add("nextMatchArticleContent1a");
        } else if (currentMatchGoal == MatchGoal.WIN) {
            message.getContentIds().add("nextMatchArticleContent1b");
        } else if (currentMatchGoal == MatchGoal.DRAW) {
            message.getContentIds().add("nextMatchArticleContent1c");
        } else if (currentMatchGoal == MatchGoal.SMALL_LOSS) {
            message.getContentIds().add("nextMatchArticleContent1d");
        }
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(home ? homeTeamId : awayTeamId);
        List<String> list = message.getContentParams().get(0);
        if (home) {
            homeTeamId = awayTeamId;
        }
        list.add(homeTeamId);
        message.getContentIds().add("nextMatchArticleContent2");
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(1).add(match.getDate());
        message.getContentParams().get(1).add(match.getVenue().getCity());
        return message;
    }

    public static Message buildPlayerNaturalizedArticle(String dateString, CompletePlayer cp, String secondCountryId, Context context) {
        Message message = new Message(dateString, true);
        message.getTitleIds().add("playerNaturalizedArticleTitle");
        message.getContentIds().add("playerNaturalizedArticleContent1");
        message.getContentIds().add("playerNaturalizedArticleContent2");
        message.getContentIds().add("playerNaturalizedArticleContent3");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(cp.getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(cp.getName());
        message.getContentParams().get(0).add(((int) cp.getAge()) + "");
        message.getContentParams().get(0).add(secondCountryId);
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(1).add(cp.getNationality().getNationalTeam().getName(context));
        message.getContentParams().get(1).add(cp.getLastName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(2).add(cp.getName());
        return message;
    }

    public static Message buildPlayerNotNaturalizedArticle(String dateString, CompletePlayer cp, String secondCountryId, Context context) {
        Message message = new Message(dateString, true);
        message.getTitleIds().add("playerNotNaturalizedArticleTitle");
        message.getContentIds().add("playerNotNaturalizedArticleContent1");
        message.getContentIds().add("playerNotNaturalizedArticleContent2");
        message.getContentIds().add("playerNotNaturalizedArticleContent3");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(secondCountryId);
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(cp.getName());
        message.getContentParams().get(0).add(((int) cp.getAge()) + "");
        message.getContentParams().get(0).add(secondCountryId);
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(1).add(cp.getNationality().getNationalTeam().getName(context));
        message.getContentParams().get(1).add(cp.getLastName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(2).add(cp.getName());
        return message;
    }

    public static Message buildPlayerTransferredArticle(String dateString, Player p, Club oldClub, Club newClub, String currency) {
        Random random = new Random();
        Message message = new Message(dateString, true);
        message.getTitleIds().add("playerTransferredArticleTitle");
        message.getContentIds().add("playerTransferredArticleContent1");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(p.getName());
        message.getTitleParams().get(0).add(newClub.getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(p.getName());
        message.getContentParams().get(0).add("" + (random.nextInt(3) + 2));
        message.getContentParams().get(0).add(newClub.getName());
        if (oldClub != null) {
            message.getContentIds().add("playerTransferredArticleContent2");
            message.getContentParams().add(new ArrayList());
            message.getContentParams().get(1).add(oldClub.getName());
            message.getContentParams().get(1).add(MoneyHelper.format(p.getValue(1.0d), currency));
        }
        return message;
    }

    public static Message buildPlayerGettingBetterArticle(String dateString, Player p) {
        Message message = new Message(dateString, true);
        message.getTitleIds().add("playerGettingBetterArticleTitle");
        message.getContentIds().add("playerGettingBetterArticleContent1");
        message.getContentIds().add("playerGettingBetterArticleContent2");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(p.getName());
        CompletePlayer completePlayer = (CompletePlayer) p;
        message.getTitleParams().get(0).add(completePlayer.getClub().getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(p.getName());
        message.getContentParams().get(0).add(completePlayer.getClub().getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(1).add(p.getFirstName());
        message.getContentParams().get(1).add(completePlayer.getClub().getName());
        return message;
    }

    public static Message buildPlayerBecomesStarArticle(String dateString, Player p) {
        Message message = new Message(dateString, true);
        message.getTitleIds().add("playerBecomesStarArticleTitle");
        message.getContentIds().add("playerBecomesStarArticleContent1");
        message.getContentIds().add("playerBecomesStarArticleContent2");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(p.getName());
        CompletePlayer completePlayer = (CompletePlayer) p;
        message.getTitleParams().get(0).add(completePlayer.getClub().getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(p.getName());
        message.getContentParams().get(0).add(completePlayer.getClub().getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(1).add(p.getFirstName());
        message.getContentParams().get(1).add(completePlayer.getClub().getName());
        return message;
    }

    public static Message buildPlayerDoingWorseArticle(String dateString, Player p) {
        Message message = new Message(dateString, true);
        message.getTitleIds().add("playerDoingWorseArticleTitle");
        message.getContentIds().add("playerDoingWorseArticleContent1");
        message.getContentIds().add("playerDoingWorseArticleContent2");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(p.getName());
        CompletePlayer completePlayer = (CompletePlayer) p;
        message.getTitleParams().get(0).add(completePlayer.getClub().getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(p.getName());
        message.getContentParams().get(0).add(completePlayer.getClub().getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(1).add(p.getFirstName());
        message.getContentParams().get(1).add(completePlayer.getClub().getName());
        return message;
    }

    public static Message buildPlayerUnhappyMessage(String date, Player p) {
        Message message = new Message(date, false);
        message.setAuthorId("assistant");
        message.getTitleIds().add("playerUnhappyTitle");
        message.getContentIds().add("playerUnhappyContent");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(p.getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(p.getName());
        return message;
    }

    public static Message buildPlayerRetiredFromNationalTeamArticle(String date, Player p) {
        Message message = new Message(date, true);
        message.getTitleIds().add("playerRetiredFromNationalTeamArticleTitle");
        message.getContentIds().add("playerRetiredFromNationalTeamArticleContent1");
        message.getContentIds().add("playerRetiredFromNationalTeamArticleContent2");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(p.getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(p.getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(1).add(p.getLastName());
        return message;
    }

    public static Message buildEndOfCareerArticle(String date, Player p) {
        Message message = new Message(date, true);
        message.getTitleIds().add("endOfCareerTitle");
        message.getContentIds().add("endOfCareerContent");
        message.getTitleParams().add(new ArrayList());
        message.getTitleParams().get(0).add(p.getName());
        message.getContentParams().add(new ArrayList());
        message.getContentParams().get(0).add(p.getName());
        message.getContentParams().get(0).add("" + ((int) p.getAge()) + ", " + p.getCaps() + "A/" + p.getGoals());
        return message;
    }
}
