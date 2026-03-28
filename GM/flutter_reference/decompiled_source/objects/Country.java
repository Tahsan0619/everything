package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import pl.mkrstudio.truefootballnm.enums.Color;
import pl.mkrstudio.truefootballnm.enums.Faces;

/* loaded from: classes.dex */
public class Country implements Serializable {
    String code;
    Zone continent;
    Faces faces;
    byte nationalStadiumPercentage;
    Team nationalTeam;
    Color primaryColor;
    int rankingPoints;
    Color secondaryColor;
    float skill;
    List<Stadium> stadiums = new ArrayList();
    List<Stadium> futureStadiums = new ArrayList();
    List<Club> clubs = new ArrayList();
    List<Player> players = new ArrayList();
    byte generationStage = 0;

    public Country(String code, Zone continent, Zone secondZone, Zone thirdZone, float skill, int ranking, byte nationalStadiumPercentage, String primaryColor, String secondaryColor, String faces) {
        this.code = code;
        this.continent = continent;
        this.skill = skill;
        this.rankingPoints = 2000 - (ranking * 5);
        this.nationalStadiumPercentage = nationalStadiumPercentage;
        if (continent != null) {
            continent.getCountries().add(this);
        }
        if (secondZone != null) {
            secondZone.getCountries().add(this);
        }
        if (thirdZone != null) {
            thirdZone.getCountries().add(this);
        }
        this.nationalTeam = new Team(this);
        if (primaryColor.equals("black")) {
            this.primaryColor = Color.BLACK;
        } else if (primaryColor.equals("blue")) {
            this.primaryColor = Color.BLUE;
        } else if (primaryColor.equals("green")) {
            this.primaryColor = Color.GREEN;
        } else if (primaryColor.equals("orange")) {
            this.primaryColor = Color.ORANGE;
        } else if (primaryColor.equals("red")) {
            this.primaryColor = Color.RED;
        } else if (primaryColor.equals("white")) {
            this.primaryColor = Color.WHITE;
        } else if (primaryColor.equals("yellow")) {
            this.primaryColor = Color.YELLOW;
        }
        if (secondaryColor.equals("black")) {
            this.secondaryColor = Color.BLACK;
        } else if (secondaryColor.equals("blue")) {
            this.secondaryColor = Color.BLUE;
        } else if (secondaryColor.equals("green")) {
            this.secondaryColor = Color.GREEN;
        } else if (secondaryColor.equals("orange")) {
            this.secondaryColor = Color.ORANGE;
        } else if (secondaryColor.equals("red")) {
            this.secondaryColor = Color.RED;
        } else if (secondaryColor.equals("white")) {
            this.secondaryColor = Color.WHITE;
        } else if (secondaryColor.equals("yellow")) {
            this.secondaryColor = Color.YELLOW;
        }
        if (faces.equals("african")) {
            this.faces = Faces.AFRICAN;
            return;
        }
        if (faces.equals("american")) {
            this.faces = Faces.AMERICAN;
            return;
        }
        if (faces.equals("arabic")) {
            this.faces = Faces.ARABIC;
            return;
        }
        if (faces.equals("carribean")) {
            this.faces = Faces.CARRIBEAN;
            return;
        }
        if (faces.equals("caucasian")) {
            this.faces = Faces.CAUCASIAN;
            return;
        }
        if (faces.equals("european")) {
            this.faces = Faces.EUROPEAN;
            return;
        }
        if (faces.equals("european_british")) {
            this.faces = Faces.EUROPEAN_BRITISH;
            return;
        }
        if (faces.equals("european_northern")) {
            this.faces = Faces.EUROPEAN_NORTHERN;
            return;
        }
        if (faces.equals("european_southern")) {
            this.faces = Faces.EUROPEAN_SOUTHERN;
            return;
        }
        if (faces.equals("indian")) {
            this.faces = Faces.INDIAN;
            return;
        }
        if (faces.equals("latin")) {
            this.faces = Faces.LATIN;
        } else if (faces.equals("oceanian")) {
            this.faces = Faces.OCEANIAN;
        } else if (faces.equals("oriental")) {
            this.faces = Faces.ORIENTAL;
        }
    }

    public List<Stadium> getSortedStadiums() {
        Collections.sort(this.stadiums, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.Country.1
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Stadium stadium = (Stadium) o1;
                Stadium stadium2 = (Stadium) o2;
                if (stadium.getImportance() < stadium2.getImportance()) {
                    return -1;
                }
                if (stadium.getImportance() > stadium2.getImportance()) {
                    return 1;
                }
                if (stadium.getCapacity() > stadium2.getCapacity()) {
                    return -1;
                }
                return stadium.getCapacity() < stadium2.getCapacity() ? 1 : 0;
            }
        });
        return this.stadiums;
    }

    public Stadium getStadiumForFriendlyMatch(Team rival) {
        int i = 0;
        if (this.stadiums.size() == 1) {
            return this.stadiums.get(0);
        }
        Random random = new Random();
        int i2 = this.nationalStadiumPercentage;
        double skill = rival.getCountry().getSkill();
        double d = this.skill;
        Double.isNaN(d);
        if (skill > d + 3.0d) {
            i2 += 10;
        } else {
            double skill2 = rival.getCountry().getSkill();
            double d2 = this.skill;
            Double.isNaN(d2);
            if (skill2 > d2 + 1.5d) {
                i2 += 5;
            }
        }
        double skill3 = rival.getCountry().getSkill();
        Double.isNaN(skill3);
        if (skill3 + 3.0d < this.skill) {
            i2 -= 30;
        } else {
            double skill4 = rival.getCountry().getSkill();
            Double.isNaN(skill4);
            if (skill4 + 1.5d < this.skill) {
                i2 -= 15;
            }
        }
        if (i2 > 100) {
            i2 = 100;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (random.nextInt(100) < i2) {
            return getNationalStadium();
        }
        int i3 = 0;
        for (Stadium stadium : this.stadiums) {
            if (stadium.getImportance() == 2) {
                i3 += 10;
            }
            if (stadium.getImportance() == 3) {
                i3 += 5;
            }
            if (stadium.getImportance() == 4) {
                i3 += 2;
            }
            if (stadium.getImportance() == 5) {
                i3++;
            }
        }
        int nextInt = random.nextInt(i3);
        for (Stadium stadium2 : this.stadiums) {
            if (stadium2.getImportance() == 2) {
                i += 10;
            }
            if (stadium2.getImportance() == 3) {
                i += 5;
            }
            if (stadium2.getImportance() == 4) {
                i += 2;
            }
            if (stadium2.getImportance() == 5) {
                i++;
            }
            if (i > nextInt) {
                return stadium2;
            }
        }
        return getNationalStadium();
    }

    public Stadium getStadiumForQualifierMatch(Team rival) {
        int i = 0;
        if (this.stadiums.size() == 1) {
            return this.stadiums.get(0);
        }
        Random random = new Random();
        int i2 = this.nationalStadiumPercentage;
        double skill = rival.getCountry().getSkill();
        double d = this.skill;
        Double.isNaN(d);
        if (skill > d + 3.0d) {
            i2 += 30;
        } else {
            double skill2 = rival.getCountry().getSkill();
            double d2 = this.skill;
            Double.isNaN(d2);
            if (skill2 > d2 + 1.5d) {
                i2 += 15;
            }
        }
        double skill3 = rival.getCountry().getSkill();
        Double.isNaN(skill3);
        if (skill3 + 3.0d < this.skill) {
            i2 -= 10;
        } else {
            double skill4 = rival.getCountry().getSkill();
            Double.isNaN(skill4);
            if (skill4 + 1.5d < this.skill) {
                i2 -= 5;
            }
        }
        if (i2 > 100) {
            i2 = 100;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (random.nextInt(100) < i2) {
            return getNationalStadium();
        }
        int i3 = 0;
        for (Stadium stadium : this.stadiums) {
            if (stadium.getImportance() == 2) {
                i3 += 10;
            }
            if (stadium.getImportance() == 3) {
                i3 += 5;
            }
            if (stadium.getImportance() == 4) {
                i3 += 2;
            }
            if (stadium.getImportance() == 5) {
                i3++;
            }
        }
        int nextInt = random.nextInt(i3);
        for (Stadium stadium2 : this.stadiums) {
            if (stadium2.getImportance() == 2) {
                i += 10;
            }
            if (stadium2.getImportance() == 3) {
                i += 5;
            }
            if (stadium2.getImportance() == 4) {
                i += 2;
            }
            if (stadium2.getImportance() == 5) {
                i++;
            }
            if (i > nextInt) {
                return stadium2;
            }
        }
        return getNationalStadium();
    }

    public Stadium getStadium(String city) {
        Stadium stadium = null;
        for (Stadium stadium2 : this.stadiums) {
            if (stadium2.getCity().equals(city) && (stadium == null || stadium.getCapacity() < stadium2.getCapacity())) {
                stadium = stadium2;
            }
        }
        return stadium;
    }

    public Stadium getNationalStadium() {
        for (Stadium stadium : this.stadiums) {
            if (stadium.getImportance() == 1) {
                return stadium;
            }
        }
        return null;
    }

    public void addStadium(Stadium stadium) {
        boolean z;
        Iterator<Stadium> it = this.stadiums.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            Stadium next = it.next();
            if (next.getCity().equals(stadium.getCity()) && next.getCapacity() == stadium.getCapacity()) {
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        this.stadiums.add(stadium);
    }

    public void addFutureStadium(Stadium stadium) {
        boolean z;
        Iterator<Stadium> it = this.futureStadiums.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            Stadium next = it.next();
            if (next.getCity().equals(stadium.getCity()) && next.getCapacity() == stadium.getCapacity()) {
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        this.futureStadiums.add(stadium);
    }

    public void addClub(Club club) {
        boolean z;
        Iterator<Club> it = this.clubs.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (it.next().getName().equals(club.getName())) {
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        this.clubs.add(club);
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Team getNationalTeam() {
        return this.nationalTeam;
    }

    public void setNationalTeam(Team nationalTeam) {
        this.nationalTeam = nationalTeam;
    }

    public List<Stadium> getStadiums() {
        return this.stadiums;
    }

    public void setStadiums(List<Stadium> stadiums) {
        this.stadiums = stadiums;
    }

    public byte getNationalStadiumPercentage() {
        return this.nationalStadiumPercentage;
    }

    public void setNationalStadiumPercentage(byte nationalStadiumPercentage) {
        this.nationalStadiumPercentage = nationalStadiumPercentage;
    }

    public int getRankingPoints() {
        return this.rankingPoints;
    }

    public void setRankingPoints(int rankingPoints) {
        this.rankingPoints = rankingPoints;
    }

    public float getSkill() {
        return this.skill;
    }

    public void setSkill(float skill) {
        this.skill = skill;
    }

    public List<Club> getClubs() {
        return this.clubs;
    }

    public void setClubs(List<Club> clubs) {
        this.clubs = clubs;
    }

    public List<Player> getPlayers() {
        return this.players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public byte getGenerationStage() {
        return this.generationStage;
    }

    public void setGenerationStage(byte generationStage) {
        this.generationStage = generationStage;
    }

    public List<Stadium> getFutureStadiums() {
        return this.futureStadiums;
    }

    public void setFutureStadiums(List<Stadium> futureStadiums) {
        this.futureStadiums = futureStadiums;
    }

    public Zone getContinent() {
        return this.continent;
    }

    public void setContinent(Zone continent) {
        this.continent = continent;
    }

    public Faces getFaces() {
        return this.faces;
    }

    public void setFaces(Faces faces) {
        this.faces = faces;
    }

    public Color getPrimaryColor() {
        return this.primaryColor;
    }

    public void setPrimaryColor(Color primaryColor) {
        this.primaryColor = primaryColor;
    }

    public Color getSecondaryColor() {
        return this.secondaryColor;
    }

    public void setSecondaryColor(Color secondaryColor) {
        this.secondaryColor = secondaryColor;
    }
}
