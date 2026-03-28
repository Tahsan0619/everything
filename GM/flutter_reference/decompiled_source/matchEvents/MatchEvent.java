package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import pl.mkrstudio.truefootballnm.enums.ActionType;
import pl.mkrstudio.truefootballnm.enums.CloseFreeKicks;
import pl.mkrstudio.truefootballnm.enums.CornerKicks;
import pl.mkrstudio.truefootballnm.enums.Diving;
import pl.mkrstudio.truefootballnm.enums.FarFreeKicks;
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.enums.Tackling;
import pl.mkrstudio.truefootballnm.helpers.TeamHelper;
import pl.mkrstudio.truefootballnm.objects.IndividualOrders;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class MatchEvent implements Runnable {
    Context context;
    int delay;
    Player player;
    Team team;

    @Override // java.lang.Runnable
    public void run() {
    }

    public void simulate() {
    }

    Player getPlayerForAction(Position[] availablePositions, Player previous) {
        ArrayList arrayList = new ArrayList();
        List<Player> startingLineup = this.team.getStartingLineup();
        for (int i = 0; i < startingLineup.size(); i++) {
            if (!startingLineup.get(i).isInjured() && !startingLineup.get(i).isUnavailable() && startingLineup.get(i) != previous) {
                for (Position position : availablePositions) {
                    if (position == this.team.getTactics().getFormation().getPositions()[i]) {
                        arrayList.add(startingLineup.get(i));
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            Random random = new Random();
            Object obj = arrayList.get(random.nextInt(arrayList.size()));
            while (true) {
                Player player = (Player) obj;
                if (!player.isInjured() && !player.isUnavailable() && player != previous) {
                    return player;
                }
                obj = arrayList.get(random.nextInt(arrayList.size()));
            }
        } else {
            return getRandomPlayer(this.team);
        }
    }

    Player getPlayerForAction(Player previous, byte side, boolean offensive) {
        if (offensive && new Random().nextInt(3) < 2) {
            Player goalScorer = getGoalScorer(this.team);
            while (goalScorer == previous) {
                goalScorer = getGoalScorer(this.team);
            }
            return goalScorer;
        }
        ArrayList arrayList = new ArrayList();
        List<Player> startingLineup = this.team.getStartingLineup();
        for (int i = 0; i < startingLineup.size(); i++) {
            if (!startingLineup.get(i).isInjured() && !startingLineup.get(i).isUnavailable() && startingLineup.get(i) != previous) {
                if (side == -1) {
                    if (this.team.getTactics().getFormation().getPositions()[i] == Position.LB || this.team.getTactics().getFormation().getPositions()[i] == Position.LM || this.team.getTactics().getFormation().getPositions()[i] == Position.LW || this.team.getTactics().getFormation().getPositions()[i] == Position.LWB) {
                        arrayList.add(startingLineup.get(i));
                    }
                } else if (side == 0) {
                    if (this.team.getTactics().getFormation().getPositions()[i] == Position.DM || this.team.getTactics().getFormation().getPositions()[i] == Position.AM || this.team.getTactics().getFormation().getPositions()[i] == Position.CM || this.team.getTactics().getFormation().getPositions()[i] == Position.CF) {
                        arrayList.add(startingLineup.get(i));
                    }
                } else if (side == 1 && (this.team.getTactics().getFormation().getPositions()[i] == Position.RB || this.team.getTactics().getFormation().getPositions()[i] == Position.RM || this.team.getTactics().getFormation().getPositions()[i] == Position.RW || this.team.getTactics().getFormation().getPositions()[i] == Position.RWB)) {
                    arrayList.add(startingLineup.get(i));
                }
            }
        }
        if (arrayList.size() > 0) {
            Random random = new Random();
            Object obj = arrayList.get(random.nextInt(arrayList.size()));
            while (true) {
                Player player = (Player) obj;
                if (!player.isInjured() && !player.isUnavailable() && player != previous) {
                    return player;
                }
                obj = arrayList.get(random.nextInt(arrayList.size()));
            }
        } else {
            return getPlayerForAction(previous, offensive);
        }
    }

    Player getPlayerForAction(Player previous, boolean offensive) {
        if (offensive && new Random().nextInt(3) < 2) {
            Player goalScorer = getGoalScorer(this.team);
            while (goalScorer == previous) {
                goalScorer = getGoalScorer(this.team);
            }
            return goalScorer;
        }
        List<Player> startingLineup = this.team.getStartingLineup();
        Random random = new Random();
        Player player = startingLineup.get(random.nextInt(10) + 1);
        while (true) {
            Player player2 = player;
            if (!player2.isInjured() && !player2.isUnavailable() && player2 != previous) {
                return player2;
            }
            player = startingLineup.get(random.nextInt(10) + 1);
        }
    }

    Player getPlayerForTackle() {
        List<Player> startingLineup = this.team.getStartingLineup();
        int i = 0;
        int i2 = 0;
        for (Player player : startingLineup) {
            if (!player.isInjured() && !player.isUnavailable() && player.getSelection() != 0) {
                i2 += player.getTackling() + player.getStrength();
                if (this.team.getTactics().getIndividualOrders()[startingLineup.indexOf(player)].getTackling() == Tackling.AGGRESIVE) {
                    i2 += 20;
                }
                if (this.team.getTactics().getIndividualOrders()[startingLineup.indexOf(player)].getTackling() == Tackling.LIGHT) {
                    i2 -= 20;
                }
                if (i2 < 1) {
                    i2 = 1;
                }
            }
        }
        int nextInt = new Random().nextInt(i2);
        for (Player player2 : startingLineup) {
            if (!player2.isInjured() && !player2.isUnavailable() && player2.getSelection() != 0) {
                i += player2.getTackling() + player2.getStrength();
                if (this.team.getTactics().getIndividualOrders()[startingLineup.indexOf(player2)].getTackling() == Tackling.AGGRESIVE) {
                    i += 20;
                }
                if (this.team.getTactics().getIndividualOrders()[startingLineup.indexOf(player2)].getTackling() == Tackling.LIGHT) {
                    i -= 20;
                }
                if (i < 1) {
                    i = 1;
                }
                if (nextInt < i) {
                    return player2;
                }
            }
        }
        return null;
    }

    Player getGoalkeeper(Team defendingTeam) {
        return defendingTeam.getStartingLineup().get(0);
    }

    public Player getGoalScorer(Team attackingTeam) {
        List<Player> startingLineup = attackingTeam.getStartingLineup();
        int i = 0;
        int i2 = 0;
        for (Player player : startingLineup) {
            if (!player.isInjured() && !player.isUnavailable() && player.getSelection() != 0) {
                i2 += TeamHelper.isPositionOffensive(attackingTeam.getTactics().getFormation().getPositions()[player.getSelection()]);
            }
        }
        int nextInt = new Random().nextInt(i2);
        for (Player player2 : startingLineup) {
            if (!player2.isInjured() && !player2.isUnavailable() && player2.getSelection() != 0 && nextInt < (i = i + TeamHelper.isPositionOffensive(attackingTeam.getTactics().getFormation().getPositions()[player2.getSelection()]))) {
                return player2;
            }
        }
        return null;
    }

    public Player getOwnGoalScorer(Team defendingTeam) {
        List<Player> startingLineup = defendingTeam.getStartingLineup();
        int i = 0;
        int i2 = 0;
        for (Player player : startingLineup) {
            if (!player.isInjured() && !player.isUnavailable() && player.getSelection() != 0) {
                i2 += 9 - TeamHelper.isPositionOffensive(defendingTeam.getTactics().getFormation().getPositions()[player.getSelection()]);
            }
        }
        int nextInt = new Random().nextInt(i2);
        for (Player player2 : startingLineup) {
            if (!player2.isInjured() && !player2.isUnavailable() && player2.getSelection() != 0 && nextInt < (i = i + (9 - TeamHelper.isPositionOffensive(defendingTeam.getTactics().getFormation().getPositions()[player2.getSelection()])))) {
                return player2;
            }
        }
        return null;
    }

    public float getTacklingAverage(Team team) {
        List<Player> startingLineup = team.getStartingLineup();
        int i = 0;
        for (int i2 = 0; i2 < startingLineup.size(); i2++) {
            Player player = startingLineup.get(i2);
            if (!player.isInjured() && !player.isUnavailable() && player.getSelection() != 0) {
                i += player.getTackling();
                if (team.getTactics().getIndividualOrders()[i2].getTackling() == Tackling.AGGRESIVE) {
                    i += 20;
                }
                if (team.getTactics().getIndividualOrders()[i2].getTackling() == Tackling.LIGHT) {
                    i -= 20;
                }
            }
        }
        if (i < 2) {
            i = 2;
        }
        return i / 11;
    }

    public float getStrengthAverageOfPlayersInPenaltyArea(Team attackingTeam, ActionType at) {
        List<Player> startingLineup = attackingTeam.getStartingLineup();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (at == ActionType.CORNER_KICK) {
            for (int i2 = 0; i2 < 11; i2++) {
                if (!startingLineup.get(i2).isUnavailable() && !startingLineup.get(i2).isInjured() && attackingTeam.getTactics().getIndividualOrders()[i2].getCornerKicks() == CornerKicks.PENALTY_AREA) {
                    arrayList.add(startingLineup.get(i2));
                }
            }
        } else if (at == ActionType.FAR_FREE_KICK) {
            for (int i3 = 0; i3 < 11; i3++) {
                if (!startingLineup.get(i3).isUnavailable() && !startingLineup.get(i3).isInjured() && attackingTeam.getTactics().getIndividualOrders()[i3].getFarFreeKicks() == FarFreeKicks.PENALTY_AREA) {
                    arrayList.add(startingLineup.get(i3));
                }
            }
        } else if (at == ActionType.CLOSE_FREE_KICK) {
            for (int i4 = 0; i4 < 11; i4++) {
                if (!startingLineup.get(i4).isUnavailable() && !startingLineup.get(i4).isInjured() && attackingTeam.getTactics().getIndividualOrders()[i4].getCloseFreeKicks() == CloseFreeKicks.PENALTY_AREA) {
                    arrayList.add(startingLineup.get(i4));
                }
            }
        } else {
            for (int i5 = 0; i5 < 11; i5++) {
                if (!startingLineup.get(i5).isUnavailable() && !startingLineup.get(i5).isInjured() && (attackingTeam.getTactics().getFormation().getPositions()[i5] == Position.AM || attackingTeam.getTactics().getFormation().getPositions()[i5] == Position.CF || attackingTeam.getTactics().getFormation().getPositions()[i5] == Position.LW || attackingTeam.getTactics().getFormation().getPositions()[i5] == Position.RW)) {
                    arrayList.add(startingLineup.get(i5));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return 0.0f;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i += ((Player) it.next()).getStrength();
        }
        return i / arrayList.size();
    }

    public IndividualOrders getIndividualOrders(Team team, Player player) {
        List<Player> startingLineup = team.getStartingLineup();
        for (int i = 0; i < startingLineup.size(); i++) {
            if (player == startingLineup.get(i)) {
                return team.getTactics().getIndividualOrders()[i];
            }
        }
        return null;
    }

    public Player getRandomPlayer(Team team) {
        List<Player> startingLineup = team.getStartingLineup();
        int i = 0;
        int i2 = 0;
        for (Player player : startingLineup) {
            if (!player.isInjured() && !player.isUnavailable() && player.getSelection() != 0) {
                i2++;
            }
        }
        int nextInt = new Random().nextInt(i2);
        for (Player player2 : startingLineup) {
            if (!player2.isInjured() && !player2.isUnavailable() && player2.getSelection() != 0 && nextInt < (i = i + 1)) {
                return player2;
            }
        }
        return null;
    }

    Player getBenchedPlayer(Team team, Position position) {
        Iterator<Player> it = team.getBench().iterator();
        byte b = 0;
        Player player = null;
        while (it.hasNext()) {
            Player next = it.next();
            if (!next.isInjured() && !next.isUnavailable() && next.getSelection() != 0) {
                if (player == null) {
                    b = next.getSkill(position);
                } else if (b < next.getSkill(position)) {
                    b = next.getSkill(position);
                }
                player = next;
            }
        }
        return player;
    }

    Player getRandomBenchedPlayer(Team team) {
        ArrayList<Player> bench = team.getBench();
        Iterator<Player> it = bench.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            Player next = it.next();
            if (!next.isInjured() && !next.isUnavailable() && next.getSelection() != 0) {
                i2++;
            }
        }
        int nextInt = new Random().nextInt(i2);
        Iterator<Player> it2 = bench.iterator();
        while (it2.hasNext()) {
            Player next2 = it2.next();
            if (!next2.isInjured() && !next2.isUnavailable() && next2.getSelection() != 0 && nextInt < (i = i + 1)) {
                return next2;
            }
        }
        return null;
    }

    Player getPlayerForCard(Team foulingTeam) {
        List<Player> startingLineup = foulingTeam.getStartingLineup();
        Iterator<Player> it = startingLineup.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Player next = it.next();
            if (!next.isInjured() && !next.isUnavailable() && next.getSelection() != 0) {
                int i3 = foulingTeam.getTactics().getIndividualOrders()[startingLineup.indexOf(next)].getTackling() != Tackling.AGGRESIVE ? 5 : 10;
                if (foulingTeam.getTactics().getIndividualOrders()[startingLineup.indexOf(next)].getTackling() == Tackling.LIGHT) {
                    i3 -= 3;
                }
                if (foulingTeam.getTactics().getIndividualOrders()[startingLineup.indexOf(next)].getDiving() == Diving.OFTEN) {
                    i3 += 5;
                }
                if (foulingTeam.getTactics().getIndividualOrders()[startingLineup.indexOf(next)].getDiving() == Diving.SOMETIMES) {
                    i3 += 3;
                }
                i2 += i3;
            }
        }
        int nextInt = new Random().nextInt(i2);
        for (Player player : startingLineup) {
            if (!player.isInjured() && !player.isUnavailable() && player.getSelection() != 0) {
                int i4 = foulingTeam.getTactics().getIndividualOrders()[startingLineup.indexOf(player)].getTackling() == Tackling.AGGRESIVE ? 10 : 5;
                if (foulingTeam.getTactics().getIndividualOrders()[startingLineup.indexOf(player)].getTackling() == Tackling.LIGHT) {
                    i4 -= 3;
                }
                if (foulingTeam.getTactics().getIndividualOrders()[startingLineup.indexOf(player)].getDiving() == Diving.OFTEN) {
                    i4 += 5;
                }
                if (foulingTeam.getTactics().getIndividualOrders()[startingLineup.indexOf(player)].getDiving() == Diving.SOMETIMES) {
                    i4 += 3;
                }
                i += i4;
                if (nextInt < i) {
                    return player;
                }
            }
        }
        return null;
    }

    public int getDelay() {
        return this.delay;
    }

    public void setDelay(int delay) {
        this.delay = delay;
    }

    public Player getPlayer() {
        return this.player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Team getTeam() {
        return this.team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }
}
