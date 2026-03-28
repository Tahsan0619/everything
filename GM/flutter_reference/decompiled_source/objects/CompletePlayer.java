package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.Random;

/* loaded from: classes.dex */
public class CompletePlayer extends Player implements Serializable {
    private static final long serialVersionUID = -8291990878478655310L;
    byte agility;
    byte charisma;
    Club club;
    byte crossing;
    byte experience;
    byte goalkeeping;
    byte heading;
    byte passing;
    byte shooting;
    byte strength;
    byte tackling;
    byte technique;
    byte morale = 50;
    boolean askedToChangeClub = false;
    boolean naturalized = false;
    boolean unhappyMessageSent = false;
    byte daysToNextCall = 0;

    public int getClubStatus() {
        if (this.club == null) {
            return -1;
        }
        if (r0.getSkill() >= 9.5d) {
            if (((int) (this.club.getSkill() * 10.0f)) < this.skill) {
                return 6;
            }
            if (((int) (this.club.getSkill() * 10.0f)) - 5 < this.skill) {
                return 5;
            }
            if (((int) (this.club.getSkill() * 10.0f)) - 10 < this.skill) {
                return 4;
            }
            if (((int) (this.club.getSkill() * 10.0f)) - 18 < this.skill) {
                return 3;
            }
            return ((int) (this.club.getSkill() * 10.0f)) + (-27) < this.skill ? 2 : 1;
        }
        if (this.club.getSkill() >= 7.0d) {
            if (((int) (this.club.getSkill() * 10.0f)) + 5 < this.skill) {
                return 6;
            }
            if (((int) (this.club.getSkill() * 10.0f)) < this.skill) {
                return 5;
            }
            if (((int) (this.club.getSkill() * 10.0f)) - 5 < this.skill) {
                return 4;
            }
            if (((int) (this.club.getSkill() * 10.0f)) - 12 < this.skill) {
                return 3;
            }
            return ((int) (this.club.getSkill() * 10.0f)) + (-20) < this.skill ? 2 : 1;
        }
        if (((int) (this.club.getSkill() * 10.0f)) + 10 < this.skill) {
            return 6;
        }
        if (((int) (this.club.getSkill() * 10.0f)) + 4 < this.skill) {
            return 5;
        }
        if (((int) (this.club.getSkill() * 10.0f)) - 3 < this.skill) {
            return 4;
        }
        if (((int) (this.club.getSkill() * 10.0f)) - 10 < this.skill) {
            return 3;
        }
        return ((int) (this.club.getSkill() * 10.0f)) + (-20) < this.skill ? 2 : 1;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public void improve() {
        this.skill = (byte) (this.skill + 1);
        if (this.skill > 99) {
            this.skill = (byte) 99;
        }
        Random random = new Random();
        setAgility(calculateAgility(random));
        setCrossing(calculateCrossing(random));
        setGoalkeeping(calculateGoalkeeping(random));
        setHeading(calculateHeading(random));
        setPassing(calculatePassing(random));
        setShooting(calculateShooting(random));
        setStrength(calculateStrength(random));
        setTackling(calculateTackling(random));
        setTechnique(calculateTechnique(random));
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public void worsen() {
        this.skill = (byte) (this.skill - 1);
        if (this.skill < 1) {
            this.skill = (byte) 1;
        }
        Random random = new Random();
        setAgility(calculateAgility(random));
        setCrossing(calculateCrossing(random));
        setGoalkeeping(calculateGoalkeeping(random));
        setHeading(calculateHeading(random));
        setPassing(calculatePassing(random));
        setShooting(calculateShooting(random));
        setStrength(calculateStrength(random));
        setTackling(calculateTackling(random));
        setTechnique(calculateTechnique(random));
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public byte getMorale() {
        return this.morale;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void changeMorale(byte howMuch) {
        double d;
        double d2;
        byte b;
        byte b2 = this.morale;
        if (b2 > 90 || b2 < 10) {
            d = howMuch;
            d2 = 2.5d;
            Double.isNaN(d);
        } else if (b2 > 80 || b2 < 20) {
            d = howMuch;
            d2 = 2.0d;
            Double.isNaN(d);
        } else {
            if (b2 > 70 || b2 < 30) {
                d = howMuch;
                d2 = 1.5d;
                Double.isNaN(d);
            }
            b = (byte) (b2 + howMuch);
            this.morale = b;
            if (b <= 99) {
                this.morale = (byte) 99;
                return;
            }
            if (b < -25) {
                this.morale = (byte) 0;
                return;
            }
            if (b <= 0) {
                Random random = new Random();
                this.morale = (byte) 2;
                if (random.nextInt(5) == 0) {
                    this.morale = (byte) 1;
                    return;
                }
                return;
            }
            return;
        }
        howMuch = (byte) (d / d2);
        b = (byte) (b2 + howMuch);
        this.morale = b;
        if (b <= 99) {
        }
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public byte getExperience() {
        return this.experience;
    }

    public void setExperience(byte experience) {
        this.experience = experience;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public byte getCharisma() {
        return this.charisma;
    }

    public void setCharisma(byte charisma) {
        this.charisma = charisma;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public byte getGoalkeeping() {
        return this.goalkeeping;
    }

    public void setGoalkeeping(byte goalkeeping) {
        this.goalkeeping = goalkeeping;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public byte getTackling() {
        return this.tackling;
    }

    public void setTackling(byte tackling) {
        this.tackling = tackling;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public byte getStrength() {
        return this.strength;
    }

    public void setStrength(byte strength) {
        this.strength = strength;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public byte getHeading() {
        return this.heading;
    }

    public void setHeading(byte heading) {
        this.heading = heading;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public byte getPassing() {
        return this.passing;
    }

    public void setPassing(byte passing) {
        this.passing = passing;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public byte getCrossing() {
        return this.crossing;
    }

    public void setCrossing(byte crossing) {
        this.crossing = crossing;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public byte getTechnique() {
        return this.technique;
    }

    public void setTechnique(byte technique) {
        this.technique = technique;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public byte getAgility() {
        return this.agility;
    }

    public void setAgility(byte agility) {
        this.agility = agility;
    }

    @Override // pl.mkrstudio.truefootballnm.objects.Player
    public byte getShooting() {
        return this.shooting;
    }

    public void setShooting(byte shooting) {
        this.shooting = shooting;
    }

    public boolean isNaturalized() {
        return this.naturalized;
    }

    public void setNaturalized(boolean naturalized) {
        this.naturalized = naturalized;
    }

    public boolean isAskedToChangeClub() {
        return this.askedToChangeClub;
    }

    public void setAskedToChangeClub(boolean askedToChangeClub) {
        this.askedToChangeClub = askedToChangeClub;
    }

    public byte getDaysToNextCall() {
        return this.daysToNextCall;
    }

    public void setDaysToNextCall(byte daysToNextCall) {
        this.daysToNextCall = daysToNextCall;
    }

    public boolean isUnhappyMessageSent() {
        return this.unhappyMessageSent;
    }

    public void setUnhappyMessageSent(boolean unhappyMessageSent) {
        this.unhappyMessageSent = unhappyMessageSent;
    }

    public Club getClub() {
        return this.club;
    }

    public void setClub(Club club) {
        this.club = club;
    }
}
