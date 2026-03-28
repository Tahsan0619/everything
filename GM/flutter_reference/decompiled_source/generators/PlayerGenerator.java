package pl.mkrstudio.truefootballnm.generators;

import android.content.Context;
import com.shaded.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import pl.mkrstudio.truefootballnm.enums.Faces;
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.enums.Shape;
import pl.mkrstudio.truefootballnm.enums.Skill;
import pl.mkrstudio.truefootballnm.helpers.DataBaseHelper;
import pl.mkrstudio.truefootballnm.objects.Club;
import pl.mkrstudio.truefootballnm.objects.CompletePlayer;
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.EditedData;
import pl.mkrstudio.truefootballnm.objects.Journalist;
import pl.mkrstudio.truefootballnm.objects.Name;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.PlayerStub;
import pl.mkrstudio.truefootballnm.objects.Zone;

/* loaded from: classes.dex */
public class PlayerGenerator {
    public static void generatePlayersForCountry(DataBaseHelper dbh, Country country, Context context, int howMany, Skill skill, List<Zone> zones, boolean completePlayers, EditedData ed, boolean randomNames) {
        boolean z;
        List<Name> firstNamesForCountry = dbh.getFirstNamesForCountry(country.getCode());
        List<String> lastNamesForCountry = dbh.getLastNamesForCountry(country.getCode());
        List<PlayerStub> arrayList = new ArrayList<>();
        if (!randomNames && ed.getEditedPlayers().get(country.getCode()) != null) {
            if (skill == Skill.TOP) {
                arrayList = ed.getEditedPlayers().get(country.getCode());
            }
        }
        List<PlayerStub> list = arrayList;
        for (int i = 0; i < howMany; i++) {
            country.getPlayers().add(generatePlayer(country, firstNamesForCountry, lastNamesForCountry, skill, zones, completePlayers));
        }
        Collections.sort(country.getPlayers(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.generators.PlayerGenerator.1
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Player player = (Player) o1;
                Player player2 = (Player) o2;
                if (player.getSkill() > player2.getSkill()) {
                    return -1;
                }
                return player.getSkill() < player2.getSkill() ? 1 : 0;
            }
        });
        if (list != null) {
            for (PlayerStub playerStub : list) {
                Iterator<Player> it = country.getPlayers().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Player next = it.next();
                    if (!next.isEdited()) {
                        country.getPlayers().set(country.getPlayers().indexOf(next), generateCustomPlayer(playerStub, country, completePlayers, zones));
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    country.getPlayers().add(generateCustomPlayer(playerStub, country, completePlayers, zones));
                }
            }
        }
    }

    static Player generateCustomPlayer(PlayerStub ps, Country c, boolean completePlayer, List<Zone> zones) {
        Random random = new Random();
        if (completePlayer) {
            CompletePlayer completePlayer2 = new CompletePlayer();
            completePlayer2.setEdited(true);
            completePlayer2.setNationality(c);
            completePlayer2.setSkill(ps.getSkill());
            completePlayer2.setAge(ps.getAge());
            completePlayer2.setFirstPosition(ps.getPosition());
            completePlayer2.setSecondPosition(null);
            completePlayer2.setExperience(calculateExperience(completePlayer2.getAge(), completePlayer2.getSkill(), c.getSkill()));
            completePlayer2.setCaps(ps.getCaps());
            completePlayer2.setGoals(ps.getGoals());
            completePlayer2.setName(ps.getName());
            completePlayer2.setCharisma(calculateCharisma());
            completePlayer2.setAgility(completePlayer2.calculateAgility(random));
            completePlayer2.setCrossing(completePlayer2.calculateCrossing(random));
            completePlayer2.setGoalkeeping(completePlayer2.calculateGoalkeeping(random));
            completePlayer2.setHeading(completePlayer2.calculateHeading(random));
            completePlayer2.setPassing(completePlayer2.calculatePassing(random));
            completePlayer2.setShooting(completePlayer2.calculateShooting(random));
            completePlayer2.setStrength(completePlayer2.calculateStrength(random));
            completePlayer2.setTackling(completePlayer2.calculateTackling(random));
            completePlayer2.setTechnique(completePlayer2.calculateTechnique(random));
            completePlayer2.setClub(findClub(ps.getTeam(), zones));
            if (completePlayer2.getClub() != null) {
                completePlayer2.getClub().setPlayerCount(completePlayer2.getClub().getPlayerCount() + 1);
            }
            completePlayer2.calculateValue(completePlayer2.getSkill());
            completePlayer2.setShape(generateShape());
            return completePlayer2;
        }
        Player player = new Player();
        player.setEdited(true);
        player.setNationality(c);
        player.setSkill(ps.getSkill());
        player.setAge(ps.getAge());
        player.setFirstPosition(ps.getPosition());
        player.setSecondPosition(null);
        player.setName(ps.getName());
        player.setCaps(ps.getCaps());
        player.setGoals(ps.getGoals());
        player.calculateValue(player.getSkill());
        player.setShape(generateShape());
        return player;
    }

    static Player generatePlayer(Country nationality, List<Name> firstNames, List<String> lastNames, Skill skill, List<Zone> zones, boolean completePlayer) {
        String randomFirstName = getRandomFirstName(firstNames);
        String randomLastName = getRandomLastName(lastNames);
        while (randomLastName.equals(randomFirstName)) {
            randomLastName = getRandomLastName(lastNames);
        }
        Random random = new Random();
        byte nextInt = (byte) (random.nextInt(22) + 16);
        boolean z = (nationality.getCode().equals("ENG") || nationality.getCode().equals("ITA")) ? false : true;
        System.out.println("GENERATING PLAYER NATIONALITY " + nationality.getCode());
        if (completePlayer) {
            CompletePlayer completePlayer2 = new CompletePlayer();
            completePlayer2.setSkill(calculateSkill(nationality.getSkill(), skill));
            completePlayer2.setAge(nextInt);
            completePlayer2.setFirstPosition(getRandomPosition(z));
            completePlayer2.setSecondPosition(getRandomSecondPosition(completePlayer2.getFirstPosition()));
            completePlayer2.setNationality(nationality);
            completePlayer2.setExperience(calculateExperience(completePlayer2.getAge(), completePlayer2.getSkill(), nationality.getSkill()));
            completePlayer2.setCaps(calculateCaps(completePlayer2.getSkill(), nationality.getSkill(), completePlayer2.getExperience()));
            if (nationality.getCode().equals("KOS")) {
                completePlayer2.setCaps(completePlayer2.getCaps() % 7);
            }
            completePlayer2.setGoals(calculateGoals(completePlayer2.getSkill(), completePlayer2.getFirstPosition(), completePlayer2.getCaps()));
            completePlayer2.setName(randomFirstName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + randomLastName);
            completePlayer2.setCharisma(calculateCharisma());
            completePlayer2.setAgility(completePlayer2.calculateAgility(random));
            completePlayer2.setCrossing(completePlayer2.calculateCrossing(random));
            completePlayer2.setGoalkeeping(completePlayer2.calculateGoalkeeping(random));
            completePlayer2.setHeading(completePlayer2.calculateHeading(random));
            completePlayer2.setPassing(completePlayer2.calculatePassing(random));
            completePlayer2.setShooting(completePlayer2.calculateShooting(random));
            completePlayer2.setStrength(completePlayer2.calculateStrength(random));
            completePlayer2.setTackling(completePlayer2.calculateTackling(random));
            completePlayer2.setTechnique(completePlayer2.calculateTechnique(random));
            completePlayer2.setClub(chooseClub(nationality, completePlayer2, zones));
            if (completePlayer2.getClub() != null) {
                completePlayer2.getClub().setPlayerCount(completePlayer2.getClub().getPlayerCount() + 1);
            }
            completePlayer2.calculateValue(completePlayer2.getSkill());
            completePlayer2.setShape(generateShape());
            return completePlayer2;
        }
        Player player = new Player();
        player.setSkill(calculateSkill(nationality.getSkill(), skill));
        player.setAge(nextInt);
        player.setFirstPosition(getRandomPosition(z));
        player.setSecondPosition(getRandomSecondPosition(player.getFirstPosition()));
        player.setName(randomFirstName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + randomLastName);
        player.setNationality(nationality);
        player.setCaps(calculateCaps(player.getSkill(), nationality.getSkill(), player.getExperience()));
        player.setGoals(calculateGoals(player.getSkill(), player.getFirstPosition(), player.getCaps()));
        player.calculateValue(player.getSkill());
        player.setShape(generateShape());
        return player;
    }

    static Shape generateShape() {
        int nextInt = new Random().nextInt(5);
        if (nextInt == 0) {
            return Shape.VERY_GOOD;
        }
        if (nextInt == 1) {
            return Shape.GOOD;
        }
        if (nextInt == 2) {
            return Shape.AVERAGE;
        }
        if (nextInt == 3) {
            return Shape.BAD;
        }
        if (nextInt == 4) {
            return Shape.VERY_BAD;
        }
        return Shape.UNKNOWN;
    }

    static boolean addPotentialClubs(List<Club> potentialClubs, List<Club> clubs, Player player) {
        Random random = new Random();
        boolean z = true;
        for (Club club : clubs) {
            if (club.canPlay(player)) {
                if (club.getSkill() * 10.0f < player.getSkill() + 5 + random.nextInt(12) && club.getSkill() * 10.0f > (player.getSkill() - 5) - random.nextInt(12)) {
                    potentialClubs.add(club);
                } else if (club.getSkill() * 10.0f < player.getSkill() + 3 + random.nextInt(5)) {
                    z = false;
                }
            }
        }
        return z;
    }

    static Club findClub(String club, List<Zone> zones) {
        Iterator<Zone> it = zones.iterator();
        while (it.hasNext()) {
            Iterator<Country> it2 = it.next().getCountries().iterator();
            while (it2.hasNext()) {
                for (Club club2 : it2.next().getClubs()) {
                    if (club2.getName().equals(club)) {
                        return club2;
                    }
                }
            }
        }
        return null;
    }

    public static Club chooseClubPreferringDomestic(Random random, Country nationality, Player player, List<Zone> zones) {
        ArrayList arrayList = new ArrayList();
        boolean addPotentialClubs = addPotentialClubs(arrayList, nationality.getClubs(), player);
        if (arrayList.size() > 0) {
            return (Club) arrayList.get(random.nextInt(arrayList.size()));
        }
        if (!addPotentialClubs) {
            Iterator<Country> it = nationality.getContinent().getCountries().iterator();
            while (it.hasNext()) {
                if (!addPotentialClubs(arrayList, it.next().getClubs(), player)) {
                    addPotentialClubs = false;
                }
            }
        }
        if (arrayList.size() > 0) {
            return (Club) arrayList.get(random.nextInt(arrayList.size()));
        }
        if (!addPotentialClubs) {
            Iterator<Zone> it2 = zones.iterator();
            while (it2.hasNext()) {
                Iterator<Country> it3 = it2.next().getCountries().iterator();
                while (it3.hasNext()) {
                    addPotentialClubs(arrayList, it3.next().getClubs(), player);
                }
            }
        }
        if (arrayList.size() > 0) {
            return (Club) arrayList.get(random.nextInt(arrayList.size()));
        }
        return null;
    }

    public static Club chooseClubPreferringEuropean(Random random, Country nationality, Player player, List<Zone> zones) {
        ArrayList arrayList = new ArrayList();
        Iterator<Country> it = Zone.getZoneWithId(1, zones).getCountries().iterator();
        while (it.hasNext()) {
            addPotentialClubs(arrayList, it.next().getClubs(), player);
        }
        if (arrayList.size() > 0) {
            return (Club) arrayList.get(random.nextInt(arrayList.size()));
        }
        boolean addPotentialClubs = addPotentialClubs(arrayList, nationality.getClubs(), player);
        if (arrayList.size() > 0) {
            return (Club) arrayList.get(random.nextInt(arrayList.size()));
        }
        if (!addPotentialClubs) {
            Iterator<Zone> it2 = zones.iterator();
            while (it2.hasNext()) {
                Iterator<Country> it3 = it2.next().getCountries().iterator();
                while (it3.hasNext()) {
                    addPotentialClubs(arrayList, it3.next().getClubs(), player);
                }
            }
        }
        if (arrayList.size() > 0) {
            return (Club) arrayList.get(random.nextInt(arrayList.size()));
        }
        return null;
    }

    public static Club chooseClub(Country nationality, Player player, List<Zone> zones) {
        Random random = new Random();
        int nextInt = random.nextInt(4);
        if (nationality.getContinent().getId() == 2) {
            if (nextInt > 0) {
                return chooseClubPreferringEuropean(random, nationality, player, zones);
            }
            return chooseClubPreferringDomestic(random, nationality, player, zones);
        }
        if (nationality.getContinent().getId() != 1 && nextInt == 0 && nationality.getSkill() > 2.5d) {
            return chooseClubPreferringEuropean(random, nationality, player, zones);
        }
        return chooseClubPreferringDomestic(random, nationality, player, zones);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int calculateGoals(byte playerSkill, Position position, int caps) {
        int i;
        float nextInt;
        float f;
        if (caps > 0) {
            Random random = new Random();
            if (position == Position.LB || position == Position.RB || position == Position.DM) {
                nextInt = (playerSkill - 10) + random.nextInt(20);
                f = 900.0f;
            } else if (position == Position.SW || position == Position.CB) {
                nextInt = (playerSkill - 10) + random.nextInt(20);
                f = 750.0f;
            } else if (position == Position.LWB || position == Position.RWB) {
                nextInt = (playerSkill - 10) + random.nextInt(20);
                f = 600.0f;
            } else if (position == Position.CM || position == Position.LM || position == Position.RM) {
                nextInt = (playerSkill - 10) + random.nextInt(20);
                f = 400.0f;
            } else if (position == Position.LW || position == Position.AM || position == Position.RW) {
                nextInt = (playerSkill - 10) + random.nextInt(20);
                f = 300.0f;
            } else if (position == Position.CF) {
                nextInt = (playerSkill - 10) + random.nextInt(20);
                f = 225.0f;
            }
            i = (int) ((nextInt / f) * caps);
            if (i >= 0) {
                return 0;
            }
            return i;
        }
        i = 0;
        if (i >= 0) {
        }
    }

    static int calculateCaps(byte playerSkill, float teamSkill, byte experience) {
        Random random = new Random();
        float f = 10.0f * teamSkill;
        if (playerSkill > ((byte) (f - 7.0f))) {
            if (experience > 95) {
                return random.nextInt(30) + 50;
            }
            if (experience > 90) {
                return random.nextInt(20) + 40;
            }
            if (experience > 80) {
                return random.nextInt(20) + 15;
            }
            if (experience > 70) {
                return random.nextInt(15) + 15;
            }
            if (experience > 60) {
                return random.nextInt(15) + 10;
            }
            if (experience > 40) {
                return random.nextInt(10) + 10;
            }
            if (experience > 30) {
                return random.nextInt(10) + 5;
            }
            if (experience > 20) {
                return random.nextInt(5) + 5;
            }
            if (experience > 10) {
                return random.nextInt(10);
            }
            if (experience > 5) {
                return random.nextInt(5);
            }
        }
        if (playerSkill > ((byte) (f - 16.0f))) {
            if (experience > 80) {
                return random.nextInt(10);
            }
            if (experience > 60) {
                return random.nextInt(5);
            }
            if (experience > 40) {
                return random.nextInt(2);
            }
        }
        if (playerSkill <= ((byte) (f - 25.0f)) || teamSkill <= 4.0d || experience <= 50) {
            return 0;
        }
        return random.nextInt(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static byte calculateSkill(float countrySkill, Skill level) {
        byte b;
        float f;
        int nextInt;
        float f2;
        int nextInt2;
        float f3;
        Random random = new Random();
        int nextInt3 = random.nextInt(100);
        System.out.println("SKILL: " + level);
        byte b2 = 95;
        byte b3 = 5;
        if (level == Skill.TOP) {
            if (nextInt3 > 90) {
                f2 = (countrySkill * 10.0f) + 20.0f;
                nextInt2 = random.nextInt(10);
            } else if (nextInt3 > 90) {
                f2 = (countrySkill * 10.0f) + 10.0f;
                nextInt2 = random.nextInt(20);
            } else if (nextInt3 > 80) {
                f2 = countrySkill * 10.0f;
                nextInt2 = random.nextInt(30);
            } else if (nextInt3 > 60) {
                f2 = countrySkill * 10.0f;
                nextInt2 = random.nextInt(10);
            } else if (nextInt3 > 40) {
                f2 = countrySkill * 10.0f;
                nextInt2 = random.nextInt(5);
            } else if (nextInt3 > 15) {
                f2 = (countrySkill * 10.0f) - 5.0f;
                nextInt2 = random.nextInt(5);
            } else {
                f = countrySkill * 10.0f;
                nextInt = random.nextInt(5);
                f3 = f - nextInt;
            }
            f3 = f2 + nextInt2;
        } else {
            if (level == Skill.MEDIUM) {
                if (nextInt3 > 95) {
                    f2 = countrySkill * 10.0f;
                    nextInt2 = random.nextInt(5);
                } else if (nextInt3 > 85) {
                    f2 = (countrySkill * 10.0f) - 15.0f;
                    nextInt2 = random.nextInt(10);
                } else if (nextInt3 > 50) {
                    f = (countrySkill * 10.0f) - 5.0f;
                    nextInt = random.nextInt(10);
                } else if (nextInt3 > 25) {
                    f = (countrySkill * 10.0f) - 10.0f;
                    nextInt = random.nextInt(10);
                } else {
                    f = (countrySkill * 10.0f) - 15.0f;
                    nextInt = random.nextInt(10);
                }
                f3 = f2 + nextInt2;
            } else {
                if (level != Skill.WEAK) {
                    b = 0;
                    if (b > 99) {
                        b = 99;
                    }
                    if (b <= 95) {
                        int nextInt4 = random.nextInt(100);
                        if (nextInt4 == 0) {
                            b2 = 99;
                        } else if (nextInt4 < 5) {
                            b2 = 98;
                        } else if (nextInt4 < 15) {
                            b2 = 97;
                        } else if (nextInt4 < 40) {
                            b2 = 96;
                        }
                    } else {
                        b2 = b;
                    }
                    if (b2 < 1) {
                        b2 = 1;
                    }
                    if (b2 >= 6) {
                        int nextInt5 = random.nextInt(100);
                        if (nextInt5 == 0) {
                            b3 = 1;
                        } else if (nextInt5 < 5) {
                            b3 = 2;
                        } else if (nextInt5 < 15) {
                            b3 = 3;
                        } else if (nextInt5 < 40) {
                            b3 = 4;
                        }
                    } else {
                        b3 = b2;
                    }
                    System.out.println("RETURNING SKILL: " + ((int) b3));
                    return b3;
                }
                if (nextInt3 > 75) {
                    f = (countrySkill * 10.0f) - 10.0f;
                    nextInt = random.nextInt(10);
                } else if (nextInt3 > 50) {
                    f = (countrySkill * 10.0f) - 15.0f;
                    nextInt = random.nextInt(10);
                } else if (nextInt3 > 25) {
                    f = (countrySkill * 10.0f) - 20.0f;
                    nextInt = random.nextInt(10);
                } else {
                    f = (countrySkill * 10.0f) - 25.0f;
                    nextInt = random.nextInt(10);
                }
            }
            f3 = f - nextInt;
        }
        b = (byte) f3;
        if (b > 99) {
        }
        if (b <= 95) {
        }
        if (b2 < 1) {
        }
        if (b2 >= 6) {
        }
        System.out.println("RETURNING SKILL: " + ((int) b3));
        return b3;
    }

    static Position getRandomSecondPosition(Position firstPosition) {
        Random random = new Random();
        Position[] positionArr = null;
        if (random.nextInt(5) > 2 || firstPosition == Position.GK) {
            return null;
        }
        if (firstPosition == Position.SW) {
            return Position.CB;
        }
        if (firstPosition == Position.LWB) {
            positionArr = new Position[]{Position.LB, Position.CB};
        } else if (firstPosition == Position.LB) {
            positionArr = new Position[]{Position.LWB, Position.CB};
        } else if (firstPosition == Position.CB) {
            positionArr = new Position[]{Position.SW, Position.LB, Position.RB};
        } else if (firstPosition == Position.RB) {
            positionArr = new Position[]{Position.RWB, Position.CB};
        } else if (firstPosition == Position.RWB) {
            positionArr = new Position[]{Position.RB, Position.CB};
        } else if (firstPosition == Position.DM) {
            positionArr = new Position[]{Position.CB, Position.CM};
        } else if (firstPosition == Position.LM) {
            positionArr = new Position[]{Position.LWB, Position.LW, Position.RM};
        } else if (firstPosition == Position.CM) {
            positionArr = new Position[]{Position.DM, Position.AM};
        } else if (firstPosition == Position.RM) {
            positionArr = new Position[]{Position.RWB, Position.RW, Position.LM};
        } else if (firstPosition == Position.AM) {
            positionArr = new Position[]{Position.CM, Position.CF, Position.LW, Position.RW};
        } else if (firstPosition == Position.LW) {
            positionArr = new Position[]{Position.LM, Position.CF, Position.AM, Position.RW};
        } else if (firstPosition == Position.CF) {
            positionArr = new Position[]{Position.AM, Position.LW, Position.RW};
        } else if (firstPosition == Position.RW) {
            positionArr = new Position[]{Position.RM, Position.CF, Position.AM, Position.LW};
        }
        return positionArr[random.nextInt(positionArr.length)];
    }

    static Position getRandomPosition(boolean f451) {
        Random random = new Random();
        if (f451) {
            Position[] positionArr = {Position.SW, Position.LWB, Position.RWB, Position.LM, Position.RM, Position.CM};
            return new Position[]{Position.GK, Position.GK, Position.GK, Position.LB, Position.LB, Position.CB, Position.CB, Position.CB, Position.CB, Position.RB, Position.RB, Position.DM, Position.DM, Position.AM, Position.AM, Position.LW, Position.LW, Position.RW, Position.RW, Position.CF, Position.CF, Position.CF, Position.CF, positionArr[random.nextInt(6)], positionArr[random.nextInt(6)], positionArr[random.nextInt(6)], positionArr[random.nextInt(6)]}[random.nextInt(27)];
        }
        Position[] positionArr2 = {Position.SW, Position.LWB, Position.RWB, Position.LM, Position.RM, Position.DM, Position.AM};
        return new Position[]{Position.GK, Position.GK, Position.GK, Position.LB, Position.LB, Position.CB, Position.CB, Position.CB, Position.CB, Position.RB, Position.RB, Position.CM, Position.CM, Position.CM, Position.CM, Position.LW, Position.LW, Position.RW, Position.RW, Position.CF, Position.CF, Position.CF, Position.CF, positionArr2[random.nextInt(7)], positionArr2[random.nextInt(7)], positionArr2[random.nextInt(7)], positionArr2[random.nextInt(7)]}[random.nextInt(27)];
    }

    static String getRandomFirstName(List<Name> firstNames) {
        Iterator<Name> it = firstNames.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            i2 += it.next().getChance();
        }
        if (i2 <= 0) {
            return "";
        }
        int nextInt = new Random().nextInt(i2);
        for (Name name : firstNames) {
            i += name.getChance();
            if (nextInt < i) {
                return name.getName();
            }
        }
        return "";
    }

    static String getRandomLastName(List<String> lastNames) {
        int size = lastNames.size();
        if (size <= 0) {
            return "";
        }
        int nextInt = new Random().nextInt(size);
        int i = 0;
        for (String str : lastNames) {
            i++;
            if (nextInt < i) {
                return str;
            }
        }
        return "";
    }

    public static List<String> getFaces(Country country) {
        ArrayList arrayList = new ArrayList();
        if (country.getFaces() == Faces.AFRICAN) {
            for (int i = 1; i < 11; i++) {
                arrayList.add("face_african_" + i);
            }
        } else if (country.getFaces() == Faces.ARABIC) {
            for (int i2 = 1; i2 < 11; i2++) {
                arrayList.add("face_arabic_" + i2);
            }
        } else if (country.getFaces() == Faces.EUROPEAN) {
            for (int i3 = 1; i3 < 14; i3++) {
                arrayList.add("face_european_" + i3);
            }
            arrayList.add("face_european_british_3");
        } else if (country.getFaces() == Faces.EUROPEAN_BRITISH) {
            arrayList.add("face_european_1");
            arrayList.add("face_european_2");
            arrayList.add("face_european_3");
            arrayList.add("face_european_8");
            arrayList.add("face_european_9");
            arrayList.add("face_european_12");
            for (int i4 = 1; i4 < 7; i4++) {
                arrayList.add("face_european_british_" + i4);
            }
        } else if (country.getFaces() == Faces.EUROPEAN_NORTHERN) {
            arrayList.add("face_european_2");
            arrayList.add("face_european_5");
            arrayList.add("face_european_6");
            arrayList.add("face_european_7");
            arrayList.add("face_european_8");
            arrayList.add("face_european_10");
            arrayList.add("face_european_11");
            arrayList.add("face_european_british_3");
            arrayList.add("face_european_british_5");
            for (int i5 = 1; i5 < 3; i5++) {
                arrayList.add("face_european_northern_" + i5);
            }
        } else if (country.getFaces() == Faces.EUROPEAN_SOUTHERN) {
            arrayList.add("face_european_3");
            arrayList.add("face_european_5");
            arrayList.add("face_european_8");
            arrayList.add("face_european_10");
            arrayList.add("face_latin_1");
            arrayList.add("face_latin_2");
            arrayList.add("face_latin_5");
            arrayList.add("face_latin_6");
            arrayList.add("face_latin_7");
            arrayList.add("face_latin_8");
            for (int i6 = 1; i6 < 5; i6++) {
                arrayList.add("face_european_southern_" + i6);
            }
        } else if (country.getFaces() == Faces.ORIENTAL) {
            for (int i7 = 1; i7 < 11; i7++) {
                arrayList.add("face_oriental_" + i7);
            }
        } else if (country.getFaces() == Faces.LATIN) {
            for (int i8 = 1; i8 < 13; i8++) {
                arrayList.add("face_latin_" + i8);
            }
        } else if (country.getFaces() == Faces.AMERICAN) {
            arrayList.add("face_african_1");
            arrayList.add("face_european_1");
            arrayList.add("face_european_2");
            arrayList.add("face_european_3");
            arrayList.add("face_european_7");
            arrayList.add("face_european_8");
            arrayList.add("face_european_9");
            arrayList.add("face_european_10");
            arrayList.add("face_european_11");
            arrayList.add("face_european_12");
            arrayList.add("face_european_british_1");
            arrayList.add("face_latin_6");
            arrayList.add("face_european_british_3");
            arrayList.add("face_european_british_5");
            arrayList.add("face_african_10");
        } else if (country.getFaces() == Faces.OCEANIAN) {
            arrayList.add("face_african_1");
            arrayList.add("face_african_3");
            arrayList.add("face_african_5");
            arrayList.add("face_african_7");
            arrayList.add("face_african_9");
            arrayList.add("face_african_10");
            arrayList.add("face_arabic_5");
            arrayList.add("face_arabic_10");
            arrayList.add("face_latin_3");
            arrayList.add("face_latin_4");
            arrayList.add("face_latin_8");
            arrayList.add("face_carribean_1");
        } else if (country.getFaces() == Faces.CARRIBEAN) {
            arrayList.add("face_african_1");
            arrayList.add("face_african_3");
            arrayList.add("face_african_4");
            arrayList.add("face_african_5");
            arrayList.add("face_african_6");
            arrayList.add("face_african_9");
            arrayList.add("face_african_10");
            arrayList.add("face_latin_3");
            arrayList.add("face_carribean_1");
        } else if (country.getFaces() == Faces.CAUCASIAN) {
            arrayList.add("face_arabic_1");
            arrayList.add("face_arabic_3");
            arrayList.add("face_arabic_5");
            arrayList.add("face_arabic_6");
            arrayList.add("face_arabic_8");
            arrayList.add("face_arabic_9");
            arrayList.add("face_arabic_10");
            arrayList.add("face_european_3");
            arrayList.add("face_latin_5");
            arrayList.add("face_latin_6");
            arrayList.add("face_latin_7");
            arrayList.add("face_latin_8");
            arrayList.add("face_latin_9");
            arrayList.add("face_european_southern_3");
            arrayList.add("face_european_southern_4");
        } else if (country.getFaces() == Faces.INDIAN) {
            arrayList.add("face_arabic_4");
            arrayList.add("face_arabic_6");
            arrayList.add("face_arabic_7");
            arrayList.add("face_arabic_8");
            arrayList.add("face_arabic_9");
            arrayList.add("face_arabic_10");
            arrayList.add("face_latin_3");
            arrayList.add("face_latin_7");
            arrayList.add("face_carribean_1");
        }
        return arrayList;
    }

    public static Journalist generateJournalist(DataBaseHelper dbh, Country country, Context context) {
        List<Name> firstNamesForCountry = dbh.getFirstNamesForCountry(country.getCode());
        List<String> lastNamesForCountry = dbh.getLastNamesForCountry(country.getCode());
        List<String> faces = getFaces(country);
        Random random = new Random();
        String randomFirstName = getRandomFirstName(firstNamesForCountry);
        String randomLastName = getRandomLastName(lastNamesForCountry);
        while (randomLastName.equals(randomFirstName)) {
            randomLastName = getRandomLastName(lastNamesForCountry);
        }
        return new Journalist(randomFirstName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + randomLastName, faces.remove(random.nextInt(faces.size())), 50);
    }

    public static List<Journalist> generateJournalists(DataBaseHelper dbh, Country country, Context context, int howMany) {
        ArrayList arrayList = new ArrayList();
        List<Name> firstNamesForCountry = dbh.getFirstNamesForCountry(country.getCode());
        List<String> lastNamesForCountry = dbh.getLastNamesForCountry(country.getCode());
        List<String> faces = getFaces(country);
        Random random = new Random();
        for (int i = 0; i < howMany; i++) {
            String randomFirstName = getRandomFirstName(firstNamesForCountry);
            String randomLastName = getRandomLastName(lastNamesForCountry);
            while (randomLastName.equals(randomFirstName)) {
                randomLastName = getRandomLastName(lastNamesForCountry);
            }
            arrayList.add(new Journalist(randomFirstName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + randomLastName, faces.remove(random.nextInt(faces.size())), 50));
        }
        return arrayList;
    }

    public static List<Object> generatePlayerToNaturalize(DataBaseHelper dbh, Country chosenCountry, List<Country> countries, List<Zone> zones) {
        Country country;
        Skill skill;
        Random random = new Random();
        if (random.nextInt(6) == 0) {
            ArrayList arrayList = new ArrayList();
            for (Zone zone : zones) {
                if (zone.getId() != chosenCountry.getContinent().getId()) {
                    for (Country country2 : zone.getCountries()) {
                        if (country2.getSkill() > 5.0d) {
                            arrayList.add(country2);
                        }
                    }
                }
            }
            country = (Country) arrayList.get(random.nextInt(arrayList.size()));
        } else {
            Country country3 = countries.get(random.nextInt(countries.size()));
            while (country3 == chosenCountry) {
                country3 = countries.get(random.nextInt(countries.size()));
            }
            country = country3;
        }
        List<Name> firstNamesForCountry = dbh.getFirstNamesForCountry(chosenCountry.getCode());
        List<Name> firstNamesForCountry2 = dbh.getFirstNamesForCountry(country.getCode());
        List<String> lastNamesForCountry = dbh.getLastNamesForCountry(chosenCountry.getCode());
        List<String> lastNamesForCountry2 = dbh.getLastNamesForCountry(country.getCode());
        boolean nextBoolean = random.nextBoolean();
        String randomFirstName = nextBoolean ? getRandomFirstName(firstNamesForCountry) : getRandomFirstName(firstNamesForCountry2);
        String randomLastName = nextBoolean ? getRandomLastName(lastNamesForCountry2) : getRandomLastName(lastNamesForCountry);
        while (randomLastName.equals(randomFirstName)) {
            randomLastName = nextBoolean ? getRandomLastName(lastNamesForCountry2) : getRandomLastName(lastNamesForCountry);
        }
        byte nextInt = (byte) (random.nextInt(10) + 16);
        CompletePlayer completePlayer = new CompletePlayer();
        int nextInt2 = random.nextInt(10);
        if (nextInt2 <= 2) {
            skill = Skill.TOP;
        } else if (nextInt2 <= 6) {
            skill = Skill.MEDIUM;
        } else {
            skill = Skill.WEAK;
        }
        boolean z = (chosenCountry.getCode().equals("ENG") || chosenCountry.getCode().equals("ITA")) ? false : true;
        completePlayer.setSkill(calculateSkill(country.getSkill(), skill));
        completePlayer.setAge(nextInt);
        completePlayer.setFirstPosition(getRandomPosition(z));
        completePlayer.setSecondPosition(getRandomSecondPosition(completePlayer.getFirstPosition()));
        completePlayer.setNationality(chosenCountry);
        completePlayer.setExperience(calculateExperience(completePlayer.getAge(), completePlayer.getSkill(), country.getSkill()));
        completePlayer.setCaps(0);
        completePlayer.setGoals(0);
        completePlayer.setName(randomFirstName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + randomLastName);
        completePlayer.setCharisma(calculateCharisma());
        completePlayer.setAgility(completePlayer.calculateAgility(random));
        completePlayer.setCrossing(completePlayer.calculateCrossing(random));
        completePlayer.setGoalkeeping(completePlayer.calculateGoalkeeping(random));
        completePlayer.setHeading(completePlayer.calculateHeading(random));
        completePlayer.setPassing(completePlayer.calculatePassing(random));
        completePlayer.setShooting(completePlayer.calculateShooting(random));
        completePlayer.setStrength(completePlayer.calculateStrength(random));
        completePlayer.setTackling(completePlayer.calculateTackling(random));
        completePlayer.setTechnique(completePlayer.calculateTechnique(random));
        completePlayer.setClub(chooseClub(country, completePlayer, zones));
        if (completePlayer.getClub() != null) {
            completePlayer.getClub().setPlayerCount(completePlayer.getClub().getPlayerCount() + 1);
        }
        completePlayer.calculateValue(completePlayer.getSkill());
        completePlayer.setShape(generateShape());
        completePlayer.setNaturalized(true);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(completePlayer);
        arrayList2.add(country);
        return arrayList2;
    }

    public static Player generateU21Player(DataBaseHelper dbh, Position position, Country chosenCountry, byte age, byte minSkill, List<Zone> zones) {
        Random random = new Random();
        List<Name> firstNamesForCountry = dbh.getFirstNamesForCountry(chosenCountry.getCode());
        List<String> lastNamesForCountry = dbh.getLastNamesForCountry(chosenCountry.getCode());
        String randomFirstName = getRandomFirstName(firstNamesForCountry);
        String randomLastName = getRandomLastName(lastNamesForCountry);
        while (randomLastName.equals(randomFirstName)) {
            randomLastName = getRandomLastName(lastNamesForCountry);
        }
        CompletePlayer completePlayer = new CompletePlayer();
        completePlayer.setSkill(minSkill);
        completePlayer.setAge(age);
        completePlayer.setFirstPosition(position);
        completePlayer.setSecondPosition(getRandomSecondPosition(completePlayer.getFirstPosition()));
        completePlayer.setNationality(chosenCountry);
        completePlayer.setExperience(calculateExperience(completePlayer.getAge(), completePlayer.getSkill(), chosenCountry.getSkill()));
        completePlayer.setCaps(0);
        completePlayer.setGoals(0);
        completePlayer.setName(randomFirstName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + randomLastName);
        completePlayer.setCharisma(calculateCharisma());
        completePlayer.setAgility(completePlayer.calculateAgility(random));
        completePlayer.setCrossing(completePlayer.calculateCrossing(random));
        completePlayer.setGoalkeeping(completePlayer.calculateGoalkeeping(random));
        completePlayer.setHeading(completePlayer.calculateHeading(random));
        completePlayer.setPassing(completePlayer.calculatePassing(random));
        completePlayer.setShooting(completePlayer.calculateShooting(random));
        completePlayer.setStrength(completePlayer.calculateStrength(random));
        completePlayer.setTackling(completePlayer.calculateTackling(random));
        completePlayer.setTechnique(completePlayer.calculateTechnique(random));
        completePlayer.setClub(chooseClub(chosenCountry, completePlayer, zones));
        if (completePlayer.getClub() != null) {
            completePlayer.getClub().setPlayerCount(completePlayer.getClub().getPlayerCount() + 1);
        }
        completePlayer.calculateValue(completePlayer.getSkill());
        completePlayer.setShape(generateShape());
        completePlayer.setNaturalized(true);
        return completePlayer;
    }

    public static Player replaceWithPlayer(DataBaseHelper dbh, Player p, List<Zone> zones, boolean completePlayer, int baseAge, int bound) {
        Skill skill;
        List<Name> firstNamesForCountry = dbh.getFirstNamesForCountry(p.getNationality().getCode());
        List<String> lastNamesForCountry = dbh.getLastNamesForCountry(p.getNationality().getCode());
        String randomFirstName = getRandomFirstName(firstNamesForCountry);
        String randomLastName = getRandomLastName(lastNamesForCountry);
        while (randomLastName.equals(randomFirstName)) {
            randomLastName = getRandomLastName(lastNamesForCountry);
        }
        Random random = new Random();
        byte nextInt = (byte) (random.nextInt(bound) + baseAge);
        int nextInt2 = random.nextInt(15);
        if (nextInt2 <= 0) {
            skill = Skill.TOP;
        } else if (nextInt2 <= 8) {
            skill = Skill.MEDIUM;
        } else {
            skill = Skill.WEAK;
        }
        if (!p.getNationality().getCode().equals("ENG")) {
            p.getNationality().getCode().equals("ITA");
        }
        System.out.println("GENERATING PLAYER NATIONALITY " + p.getNationality().getCode());
        if (completePlayer) {
            CompletePlayer completePlayer2 = new CompletePlayer();
            completePlayer2.setSkill(calculateSkill(p.getNationality().getSkill(), skill));
            completePlayer2.setAge(nextInt);
            completePlayer2.setFirstPosition(p.getFirstPosition());
            completePlayer2.setSecondPosition(getRandomSecondPosition(completePlayer2.getFirstPosition()));
            completePlayer2.setNationality(p.getNationality());
            completePlayer2.setExperience(calculateExperience(completePlayer2.getAge(), completePlayer2.getSkill(), p.getNationality().getSkill()));
            completePlayer2.setCaps(0);
            completePlayer2.setGoals(0);
            completePlayer2.setName(randomFirstName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + randomLastName);
            completePlayer2.setCharisma(calculateCharisma());
            completePlayer2.setAgility(completePlayer2.calculateAgility(random));
            completePlayer2.setCrossing(completePlayer2.calculateCrossing(random));
            completePlayer2.setGoalkeeping(completePlayer2.calculateGoalkeeping(random));
            completePlayer2.setHeading(completePlayer2.calculateHeading(random));
            completePlayer2.setPassing(completePlayer2.calculatePassing(random));
            completePlayer2.setShooting(completePlayer2.calculateShooting(random));
            completePlayer2.setStrength(completePlayer2.calculateStrength(random));
            completePlayer2.setTackling(completePlayer2.calculateTackling(random));
            completePlayer2.setTechnique(completePlayer2.calculateTechnique(random));
            completePlayer2.setClub(chooseClub(p.getNationality(), completePlayer2, zones));
            if (completePlayer2.getClub() != null) {
                completePlayer2.getClub().setPlayerCount(completePlayer2.getClub().getPlayerCount() + 1);
            }
            completePlayer2.calculateValue(completePlayer2.getSkill());
            completePlayer2.setShape(generateShape());
            return completePlayer2;
        }
        Player player = new Player();
        player.setSkill(calculateSkill(p.getNationality().getSkill(), skill));
        player.setAge(nextInt);
        player.setFirstPosition(p.getFirstPosition());
        player.setSecondPosition(getRandomSecondPosition(player.getFirstPosition()));
        player.setName(randomFirstName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + randomLastName);
        player.setNationality(p.getNationality());
        player.setCaps(0);
        player.setGoals(0);
        player.calculateValue(player.getSkill());
        player.setShape(generateShape());
        return player;
    }

    public static CompletePlayer convertToCompletePlayer(Player p, List<Zone> zones) {
        Random random = new Random();
        CompletePlayer completePlayer = new CompletePlayer();
        completePlayer.setName(p.getName());
        completePlayer.setNationality(p.getNationality());
        completePlayer.setAge(p.getAge());
        completePlayer.setCondition(p.getCondition());
        completePlayer.setSkill(p.getSkill());
        completePlayer.setCaps(p.getCaps());
        completePlayer.setGoals(p.getGoals());
        completePlayer.setFirstPosition(p.getFirstPosition());
        completePlayer.setSecondPosition(p.getSecondPosition());
        completePlayer.setShape(p.getShape());
        completePlayer.setSelection(p.getSelection());
        completePlayer.setInjury(p.getInjury());
        completePlayer.setSuspension(p.getSuspension());
        completePlayer.setUnavailable(p.isUnavailable());
        completePlayer.setEdited(p.isEdited());
        completePlayer.setExperience(calculateExperience(p.getAge(), p.getSkill(), p.getNationality().getSkill()));
        completePlayer.setCharisma(calculateCharisma());
        completePlayer.setAgility(completePlayer.calculateAgility(random));
        completePlayer.setCrossing(completePlayer.calculateCrossing(random));
        completePlayer.setGoalkeeping(completePlayer.calculateGoalkeeping(random));
        completePlayer.setHeading(completePlayer.calculateHeading(random));
        completePlayer.setPassing(completePlayer.calculatePassing(random));
        completePlayer.setShooting(completePlayer.calculateShooting(random));
        completePlayer.setStrength(completePlayer.calculateStrength(random));
        completePlayer.setTackling(completePlayer.calculateTackling(random));
        completePlayer.setTechnique(completePlayer.calculateTechnique(random));
        completePlayer.setClub(chooseClub(p.getNationality(), p, zones));
        if (completePlayer.getClub() != null) {
            completePlayer.getClub().setPlayerCount(completePlayer.getClub().getPlayerCount() + 1);
        }
        completePlayer.calculateValue(p.getSkill());
        return completePlayer;
    }

    public static Player convertToPlayer(CompletePlayer cp) {
        Player player = new Player();
        player.setName(cp.getName());
        player.setNationality(cp.getNationality());
        player.setAge(cp.getAge());
        player.setCondition(cp.getCondition());
        player.setSkill(cp.getSkill());
        player.setCaps(cp.getCaps());
        player.setGoals(cp.getGoals());
        player.setFirstPosition(cp.getFirstPosition());
        player.setSecondPosition(cp.getSecondPosition());
        player.setShape(cp.getShape());
        player.setSelection(cp.getSelection());
        player.setInjury(cp.getInjury());
        player.setSuspension(cp.getSuspension());
        player.setUnavailable(cp.isUnavailable());
        player.setEdited(cp.isEdited());
        return player;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00bb A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static byte calculateExperience(byte age, byte playerSkill, float teamSkill) {
        double d;
        double d2;
        byte nextInt = (byte) ((((age - 16) * 3) - 5) + new Random().nextInt(10));
        if (playerSkill >= ((byte) (teamSkill * 10.0f))) {
            d = nextInt;
            d2 = 2.0d;
            Double.isNaN(d);
        } else if (playerSkill >= ((byte) (r4 - 5.0f))) {
            d = nextInt;
            d2 = 1.8d;
            Double.isNaN(d);
        } else if (playerSkill >= ((byte) (r4 - 10.0f))) {
            d = nextInt;
            d2 = 1.6d;
            Double.isNaN(d);
        } else if (playerSkill >= ((byte) (r4 - 15.0f))) {
            d = nextInt;
            d2 = 1.2d;
            Double.isNaN(d);
        } else if (playerSkill >= ((byte) (r4 - 20.0f))) {
            d = nextInt;
            d2 = 1.0d;
            Double.isNaN(d);
        } else if (playerSkill >= ((byte) (r4 - 25.0f))) {
            d = nextInt;
            d2 = 0.8d;
            Double.isNaN(d);
        } else if (playerSkill >= ((byte) (r4 - 30.0f))) {
            d = nextInt;
            d2 = 0.6d;
            Double.isNaN(d);
        } else {
            if (playerSkill < ((byte) (r4 - 35.0f))) {
                if (playerSkill >= ((byte) (r4 - 40.0f))) {
                    d = nextInt;
                    d2 = 0.2d;
                    Double.isNaN(d);
                }
                if (nextInt > 99) {
                    nextInt = 99;
                }
                if (nextInt >= 1) {
                    return (byte) 1;
                }
                return nextInt;
            }
            d = nextInt;
            d2 = 0.4d;
            Double.isNaN(d);
        }
        nextInt = (byte) (d * d2);
        if (nextInt > 99) {
        }
        if (nextInt >= 1) {
        }
    }

    static byte calculateCharisma() {
        Random random = new Random();
        int nextInt = random.nextInt(30) + 35;
        int nextInt2 = random.nextInt(100);
        int i = nextInt2 > 95 ? nextInt + 35 : nextInt2 > 80 ? nextInt + 20 : nextInt2 > 50 ? nextInt + 10 : nextInt2 > 20 ? nextInt - 10 : nextInt2 > 5 ? nextInt - 20 : nextInt - 35;
        if (i > 99) {
            i = 99;
        }
        if (i < 1) {
            i = 1;
        }
        return (byte) i;
    }
}
