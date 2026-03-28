package pl.mkrstudio.truefootballnm.objects;

import android.content.Context;
import android.content.res.Resources;
import com.shaded.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.Serializable;
import java.util.Random;
import org.shaded.apache.http.HttpStatus;
import pl.mkrstudio.truefootballnm.enums.CompetitionType;
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.enums.Shape;
import pl.mkrstudio.truefootballnm.enums.SuspensionType;
import pl.mkrstudio.truefootballnm.helpers.MessageHelper;
import pl.mkrstudio.truefootballnm.helpers.PositionHelper;

/* loaded from: classes.dex */
public class Player implements Serializable {
    private static final long serialVersionUID = -413147498768425662L;
    byte age;
    boolean edited;
    Position firstPosition;
    private Injury injury;
    String name;
    Country nationality;
    Position secondPosition;
    byte skill;
    private Suspension suspension;
    byte condition = 100;
    int caps = 0;
    int goals = 0;
    Shape shape = Shape.AVERAGE;
    byte selection = -1;
    private boolean unavailable = false;

    public boolean isSuspended(CompetitionType cType) {
        Suspension suspension = this.suspension;
        if (suspension == null) {
            return false;
        }
        if (suspension.getType() == SuspensionType.CONTINENTAL_CHAMPIONSHIP && cType == CompetitionType.CONTINENTAL_CHAMPIONSHIP) {
            return true;
        }
        if (this.suspension.getType() == SuspensionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION && cType == CompetitionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION) {
            return true;
        }
        if (this.suspension.getType() == SuspensionType.WORLD_CUP && cType == CompetitionType.WORLD_CUP) {
            return true;
        }
        return this.suspension.getType() == SuspensionType.WORLD_CUP_QUALIFICATION && cType == CompetitionType.WORLD_CUP_QUALIFICATION;
    }

    public boolean isSuspended() {
        return this.suspension != null;
    }

    public boolean isInjured() {
        return this.injury != null;
    }

    public void heal() {
        this.injury.setDaysLeft(r0.getDaysLeft() - 1);
        if (this.injury.getDaysLeft() == 0) {
            this.injury = null;
        }
    }

    public void recover(int howMuch, Random random, byte recoveryLevel) {
        if (howMuch == -1) {
            switch (recoveryLevel) {
                case 1:
                    howMuch = 10;
                    break;
                case 2:
                    howMuch = 12;
                    break;
                case 3:
                    howMuch = 15;
                    break;
                case 4:
                    howMuch = 18;
                    break;
                case 5:
                    howMuch = 21;
                    break;
                case 6:
                    howMuch = 25;
                    break;
                case 7:
                    howMuch = 29;
                    break;
                case 8:
                    howMuch = 33;
                    break;
                case 9:
                    howMuch = 37;
                    break;
                case 10:
                    howMuch = 42;
                    break;
            }
        }
        setCondition((byte) Math.min(100, getCondition() + howMuch + random.nextInt(3)));
    }

    public void possiblyInjure(byte medicalServicesLevel, Random random, Context context, UserData userData, boolean message) {
        if (userData.isSelectionsMade()) {
            return;
        }
        double d = medicalServicesLevel;
        Double.isNaN(d);
        double d2 = ((d * 0.1d) + 0.5d) * 3000.0d;
        if (d2 < 1000.0d) {
            d2 = 1000.0d;
        }
        if (random.nextInt((int) d2) == 0) {
            injure(context, medicalServicesLevel, userData, message);
        }
    }

    private void injure(Context context, byte medicalServicesLevel, UserData userData, boolean makeMessage) {
        this.injury = new Injury(medicalServicesLevel);
        if (makeMessage) {
            userData.getMessages().add(MessageHelper.buildInjuryMessage(userData.getTime().getDateString(), true, getName(), this.injury));
        }
    }

    public void improve() {
        if (this instanceof CompletePlayer) {
            ((CompletePlayer) this).improve();
            return;
        }
        byte b = (byte) (this.skill + 1);
        this.skill = b;
        if (b > 99) {
            this.skill = (byte) 99;
        }
    }

    public void worsen() {
        if (this instanceof CompletePlayer) {
            ((CompletePlayer) this).worsen();
            return;
        }
        byte b = (byte) (this.skill - 1);
        this.skill = b;
        if (b < 1) {
            this.skill = (byte) 1;
        }
    }

    public void updateShape() {
        Random random = new Random();
        if (this.shape == Shape.VERY_BAD) {
            int nextInt = random.nextInt(2);
            if (nextInt == 0) {
                this.shape = Shape.VERY_BAD;
            }
            if (nextInt == 1) {
                this.shape = Shape.BAD;
                return;
            }
            return;
        }
        if (this.shape == Shape.BAD) {
            int nextInt2 = random.nextInt(3);
            if (nextInt2 == 0) {
                this.shape = Shape.VERY_BAD;
            }
            if (nextInt2 == 1) {
                this.shape = Shape.BAD;
            }
            if (nextInt2 == 2) {
                this.shape = Shape.AVERAGE;
                return;
            }
            return;
        }
        if (this.shape == Shape.AVERAGE) {
            int nextInt3 = random.nextInt(3);
            if (nextInt3 == 0) {
                this.shape = Shape.BAD;
            }
            if (nextInt3 == 1) {
                this.shape = Shape.AVERAGE;
            }
            if (nextInt3 == 2) {
                this.shape = Shape.GOOD;
                return;
            }
            return;
        }
        if (this.shape == Shape.GOOD) {
            int nextInt4 = random.nextInt(3);
            if (nextInt4 == 0) {
                this.shape = Shape.AVERAGE;
            }
            if (nextInt4 == 1) {
                this.shape = Shape.GOOD;
            }
            if (nextInt4 == 2) {
                this.shape = Shape.VERY_GOOD;
                return;
            }
            return;
        }
        if (this.shape == Shape.VERY_GOOD) {
            int nextInt5 = random.nextInt(2);
            if (nextInt5 == 0) {
                this.shape = Shape.GOOD;
            }
            if (nextInt5 == 1) {
                this.shape = Shape.VERY_GOOD;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int calculateValue(int baseSkill) {
        int i;
        int i2;
        double d;
        double d2;
        double d3;
        if (baseSkill < 10) {
            double d4 = baseSkill;
            Double.isNaN(d4);
            d2 = d4 * 0.3d;
            d3 = 1.0d;
        } else if (baseSkill < 15) {
            double d5 = baseSkill;
            Double.isNaN(d5);
            d2 = d5 * 0.6d;
            d3 = 5.0d;
        } else if (baseSkill < 20) {
            double d6 = baseSkill;
            Double.isNaN(d6);
            d2 = d6 * 0.9d;
            d3 = 10.0d;
        } else {
            if (baseSkill < 25) {
                double d7 = baseSkill;
                Double.isNaN(d7);
                d = (d7 * 1.2d) - 15.0d;
            } else if (baseSkill < 30) {
                double d8 = baseSkill;
                Double.isNaN(d8);
                d2 = d8 * 1.5d;
                d3 = 20.0d;
            } else if (baseSkill < 35) {
                double d9 = baseSkill;
                Double.isNaN(d9);
                d2 = d9 * 1.8d;
                d3 = 25.0d;
            } else if (baseSkill < 40) {
                double d10 = baseSkill;
                Double.isNaN(d10);
                d2 = d10 * 2.1d;
                d3 = 30.0d;
            } else if (baseSkill < 45) {
                double d11 = baseSkill;
                Double.isNaN(d11);
                d2 = d11 * 2.5d;
                d3 = 35.0d;
            } else if (baseSkill < 50) {
                double d12 = baseSkill;
                Double.isNaN(d12);
                d2 = d12 * 2.9d;
                d3 = 40.0d;
            } else if (baseSkill < 55) {
                double d13 = baseSkill;
                Double.isNaN(d13);
                d2 = d13 * 3.3d;
                d3 = 45.0d;
            } else {
                if (baseSkill < 60) {
                    i = (baseSkill * 4) - 30;
                } else {
                    if (baseSkill < 65) {
                        i2 = baseSkill * 7;
                    } else if (baseSkill < 70) {
                        i2 = baseSkill * 15;
                    } else {
                        i = baseSkill < 75 ? (baseSkill * 80) - 2500 : baseSkill < 80 ? (baseSkill * 200) - 3000 : baseSkill < 85 ? (baseSkill * HttpStatus.SC_BAD_REQUEST) - 3500 : baseSkill < 90 ? (baseSkill * 700) - 4000 : baseSkill < 95 ? (baseSkill * 1400) - 4500 : (baseSkill * 2500) - 5000;
                    }
                    i = i2 - 15;
                }
                d = i;
            }
            double d14 = this.age - 18;
            Double.isNaN(d14);
            double d15 = d - ((d14 * 0.03d) * d);
            if (this.secondPosition != null) {
                d15 *= 1.2d;
            }
            return (int) d15;
        }
        d = d2 - d3;
        double d142 = this.age - 18;
        Double.isNaN(d142);
        double d152 = d - ((d142 * 0.03d) * d);
        if (this.secondPosition != null) {
        }
        return (int) d152;
    }

    /* renamed from: pl.mkrstudio.truefootballnm.objects.Player$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$pl$mkrstudio$truefootballnm$enums$Shape;

        static {
            int[] iArr = new int[Shape.values().length];
            $SwitchMap$pl$mkrstudio$truefootballnm$enums$Shape = iArr;
            try {
                iArr[Shape.VERY_BAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$pl$mkrstudio$truefootballnm$enums$Shape[Shape.BAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$pl$mkrstudio$truefootballnm$enums$Shape[Shape.AVERAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$pl$mkrstudio$truefootballnm$enums$Shape[Shape.GOOD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$pl$mkrstudio$truefootballnm$enums$Shape[Shape.VERY_GOOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$pl$mkrstudio$truefootballnm$enums$Shape[Shape.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public int getDrawableForShape(Shape shape, Resources res, String pac) {
        int i = AnonymousClass1.$SwitchMap$pl$mkrstudio$truefootballnm$enums$Shape[shape.ordinal()];
        if (i == 1) {
            return res.getIdentifier("shape0", "drawable", pac);
        }
        if (i == 2) {
            return res.getIdentifier("shape1", "drawable", pac);
        }
        if (i == 3) {
            return res.getIdentifier("shape2", "drawable", pac);
        }
        if (i == 4) {
            return res.getIdentifier("shape3", "drawable", pac);
        }
        if (i != 5) {
            return 0;
        }
        return res.getIdentifier("shape4", "drawable", pac);
    }

    long hash(String str) {
        long j = 0;
        for (int i = 0; i < str.length(); i++) {
            j += str.codePointAt(i);
        }
        return j;
    }

    int getRandomNumber(Random random, int range) {
        if (range == 0) {
            return 1;
        }
        if (random == null) {
            return ((int) (hash(this.name) * 9999)) % range;
        }
        if (range < 1) {
            return 1;
        }
        return random.nextInt(range);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte calculateExperience(Random random) {
        double d;
        double d2;
        float skill = getNationality().getSkill();
        byte randomNumber = (byte) ((((this.age - 16) * 3) - 5) + getRandomNumber(random, 10));
        byte b = this.skill;
        if (b >= ((byte) (skill * 10.0f))) {
            d = randomNumber;
            d2 = 2.0d;
            Double.isNaN(d);
        } else if (b >= ((byte) (r0 - 5.0f))) {
            d = randomNumber;
            d2 = 1.8d;
            Double.isNaN(d);
        } else if (b >= ((byte) (r0 - 10.0f))) {
            d = randomNumber;
            d2 = 1.6d;
            Double.isNaN(d);
        } else if (b >= ((byte) (r0 - 15.0f))) {
            d = randomNumber;
            d2 = 1.2d;
            Double.isNaN(d);
        } else if (b >= ((byte) (r0 - 20.0f))) {
            d = randomNumber;
            d2 = 1.0d;
            Double.isNaN(d);
        } else if (b >= ((byte) (r0 - 25.0f))) {
            d = randomNumber;
            d2 = 0.8d;
            Double.isNaN(d);
        } else if (b >= ((byte) (r0 - 30.0f))) {
            d = randomNumber;
            d2 = 0.6d;
            Double.isNaN(d);
        } else {
            if (b < ((byte) (r0 - 35.0f))) {
                if (b >= ((byte) (r0 - 40.0f))) {
                    d = randomNumber;
                    d2 = 0.2d;
                    Double.isNaN(d);
                }
                if (randomNumber > 99) {
                    randomNumber = 99;
                }
                if (randomNumber >= 1) {
                    return (byte) 1;
                }
                return randomNumber;
            }
            d = randomNumber;
            d2 = 0.4d;
            Double.isNaN(d);
        }
        randomNumber = (byte) (d * d2);
        if (randomNumber > 99) {
        }
        if (randomNumber >= 1) {
        }
    }

    public byte getExperience() {
        return calculateExperience(null);
    }

    public byte calculateCharisma(Random random) {
        return (byte) getRandomNumber(random, 99);
    }

    public byte getCharisma() {
        return calculateCharisma(null);
    }

    public byte calculateMorale(Random random) {
        return (byte) getRandomNumber(random, 99);
    }

    public byte getMorale() {
        return calculateMorale(null);
    }

    public byte getMorale(int param) {
        Double.isNaN(param);
        return (byte) (((float) ((r0 * (-0.05d)) + 1.25d)) * calculateMorale(null));
    }

    public byte calculateGoalkeeping(Random random) {
        byte randomNumber;
        if (this.firstPosition == Position.GK) {
            randomNumber = (byte) ((this.skill - 3) + getRandomNumber(random, 6));
        } else {
            randomNumber = (byte) getRandomNumber(random, this.skill / 7);
        }
        if (randomNumber > 99) {
            randomNumber = 99;
        }
        if (randomNumber < 1) {
            return (byte) 1;
        }
        return randomNumber;
    }

    public byte getGoalkeeping() {
        return calculateGoalkeeping(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bf A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte calculateTackling(Random random) {
        double d;
        double d2;
        int i;
        byte b;
        double d3;
        byte randomNumber = (byte) ((this.skill - 10) + getRandomNumber(random, 20));
        if (this.firstPosition == Position.SW || this.firstPosition == Position.CB) {
            d = 1.1d;
            d2 = randomNumber;
            Double.isNaN(d2);
        } else if (this.firstPosition == Position.LB || this.firstPosition == Position.RB || this.firstPosition == Position.DM) {
            d = 1.05d;
            d2 = randomNumber;
            Double.isNaN(d2);
        } else {
            double d4 = 0.85d;
            if (this.firstPosition == Position.LWB || this.firstPosition == Position.RWB) {
                d3 = randomNumber;
                Double.isNaN(d3);
            } else if (this.firstPosition == Position.CM) {
                d3 = randomNumber;
                Double.isNaN(d3);
            } else if (this.firstPosition == Position.LM || this.firstPosition == Position.RM || this.firstPosition == Position.AM) {
                d = 0.75d;
                d2 = randomNumber;
                Double.isNaN(d2);
            } else if (this.firstPosition == Position.RW || this.firstPosition == Position.LW || this.firstPosition == Position.CF) {
                d = 0.7d;
                d2 = randomNumber;
                Double.isNaN(d2);
            } else {
                d4 = 0.6d;
                if (this.firstPosition == Position.GK) {
                    d3 = randomNumber;
                    Double.isNaN(d3);
                } else {
                    d3 = randomNumber;
                    Double.isNaN(d3);
                }
            }
            i = (int) (d3 * d4);
            b = (byte) i;
            if (b > 99) {
                b = 99;
            }
            if (b >= 1) {
                return (byte) 1;
            }
            return b;
        }
        i = (int) (d2 * d);
        b = (byte) i;
        if (b > 99) {
        }
        if (b >= 1) {
        }
    }

    public byte getTackling() {
        return calculateTackling(null);
    }

    public byte calculateStrength(Random random) {
        double d;
        double d2;
        byte randomNumber = (byte) ((this.skill - 15) + getRandomNumber(random, 30));
        if (this.firstPosition == Position.SW || this.firstPosition == Position.CB) {
            d = 1.1d;
            d2 = randomNumber;
            Double.isNaN(d2);
        } else if (this.firstPosition == Position.DM) {
            d = 1.05d;
            d2 = randomNumber;
            Double.isNaN(d2);
        } else if (this.firstPosition == Position.LB || this.firstPosition == Position.RB || this.firstPosition == Position.CF) {
            d = 0.9d;
            d2 = randomNumber;
            Double.isNaN(d2);
        } else if (this.firstPosition == Position.LWB || this.firstPosition == Position.RWB) {
            d = 0.8d;
            d2 = randomNumber;
            Double.isNaN(d2);
        } else if (this.firstPosition == Position.CM) {
            d = 0.95d;
            d2 = randomNumber;
            Double.isNaN(d2);
        } else if (this.firstPosition == Position.LM || this.firstPosition == Position.RM || this.firstPosition == Position.AM || this.firstPosition == Position.RW || this.firstPosition == Position.LW) {
            d = 0.75d;
            d2 = randomNumber;
            Double.isNaN(d2);
        } else if (this.firstPosition == Position.GK) {
            d = 0.7d;
            d2 = randomNumber;
            Double.isNaN(d2);
        } else {
            d = 0.55d;
            d2 = randomNumber;
            Double.isNaN(d2);
        }
        byte b = (byte) (d2 * d);
        if (b > 99) {
            b = 99;
        }
        if (b < 1) {
            return (byte) 1;
        }
        return b;
    }

    public byte getStrength() {
        return calculateStrength(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e1 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte calculateHeading(Random random) {
        double d;
        double d2;
        int i;
        byte b;
        double d3;
        double d4;
        double d5;
        byte randomNumber = (byte) ((this.skill - 18) + getRandomNumber(random, 36));
        if (this.firstPosition == Position.SW || this.firstPosition == Position.CB) {
            d = 1.05d;
            d2 = randomNumber;
            Double.isNaN(d2);
        } else {
            if (this.firstPosition == Position.DM) {
                d5 = randomNumber;
                Double.isNaN(d5);
            } else if (this.firstPosition == Position.LB || this.firstPosition == Position.RB) {
                d = 0.8d;
                d2 = randomNumber;
                Double.isNaN(d2);
            } else {
                if (this.firstPosition == Position.LWB || this.firstPosition == Position.RWB) {
                    d3 = randomNumber;
                    Double.isNaN(d3);
                } else if (this.firstPosition == Position.CM) {
                    d = 0.85d;
                    d2 = randomNumber;
                    Double.isNaN(d2);
                } else if (this.firstPosition == Position.AM) {
                    d = 0.7d;
                    d2 = randomNumber;
                    Double.isNaN(d2);
                } else if (this.firstPosition == Position.LM || this.firstPosition == Position.RM) {
                    d3 = randomNumber;
                    Double.isNaN(d3);
                } else if (this.firstPosition == Position.LW || this.firstPosition == Position.RW) {
                    d3 = randomNumber;
                    Double.isNaN(d3);
                } else if (this.firstPosition == Position.CF) {
                    d5 = randomNumber;
                    Double.isNaN(d5);
                } else if (this.firstPosition == Position.GK) {
                    d = 0.3d;
                    d2 = randomNumber;
                    Double.isNaN(d2);
                } else {
                    d = 0.55d;
                    d2 = randomNumber;
                    Double.isNaN(d2);
                }
                d4 = d3 * 0.65d;
                i = (int) d4;
                b = (byte) i;
                if (b > 99) {
                    b = 99;
                }
                if (b < 1) {
                    return (byte) 1;
                }
                return b;
            }
            d4 = d5 * 0.9d;
            i = (int) d4;
            b = (byte) i;
            if (b > 99) {
            }
            if (b < 1) {
            }
        }
        i = (int) (d2 * d);
        b = (byte) i;
        if (b > 99) {
        }
        if (b < 1) {
        }
    }

    public byte getHeading() {
        return calculateHeading(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d9 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte calculatePassing(Random random) {
        double d;
        double d2;
        int i;
        byte b;
        double d3;
        double d4;
        double d5;
        byte randomNumber = (byte) ((this.skill - 16) + getRandomNumber(random, 32));
        double d6 = 0.75d;
        if (this.firstPosition == Position.SW || this.firstPosition == Position.CB) {
            d = randomNumber;
            Double.isNaN(d);
        } else {
            if (this.firstPosition == Position.DM) {
                d5 = randomNumber;
                Double.isNaN(d5);
            } else {
                if (this.firstPosition == Position.LB || this.firstPosition == Position.RB) {
                    d3 = 0.7d;
                    d4 = randomNumber;
                    Double.isNaN(d4);
                } else if (this.firstPosition == Position.LWB || this.firstPosition == Position.RWB) {
                    d = randomNumber;
                    Double.isNaN(d);
                } else if (this.firstPosition == Position.CM) {
                    d3 = 1.05d;
                    d4 = randomNumber;
                    Double.isNaN(d4);
                } else if (this.firstPosition == Position.AM) {
                    d3 = 1.1d;
                    d4 = randomNumber;
                    Double.isNaN(d4);
                } else {
                    d6 = 0.85d;
                    if (this.firstPosition == Position.LM || this.firstPosition == Position.RM) {
                        d = randomNumber;
                        Double.isNaN(d);
                    } else if (this.firstPosition == Position.LW || this.firstPosition == Position.RW) {
                        d5 = randomNumber;
                        Double.isNaN(d5);
                    } else if (this.firstPosition == Position.CF) {
                        d = randomNumber;
                        Double.isNaN(d);
                    } else {
                        d6 = 0.6d;
                        if (this.firstPosition == Position.GK) {
                            d = randomNumber;
                            Double.isNaN(d);
                        } else {
                            d = randomNumber;
                            Double.isNaN(d);
                        }
                    }
                }
                i = (int) (d4 * d3);
                b = (byte) i;
                if (b > 99) {
                    b = 99;
                }
                if (b < 1) {
                    return (byte) 1;
                }
                return b;
            }
            d2 = d5 * 0.9d;
            i = (int) d2;
            b = (byte) i;
            if (b > 99) {
            }
            if (b < 1) {
            }
        }
        d2 = d * d6;
        i = (int) d2;
        b = (byte) i;
        if (b > 99) {
        }
        if (b < 1) {
        }
    }

    public byte getPassing() {
        return calculatePassing(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00dd A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte calculateCrossing(Random random) {
        double d;
        int i;
        byte b;
        double d2;
        double d3;
        double d4;
        double d5;
        byte randomNumber = (byte) ((this.skill - 20) + getRandomNumber(random, 40));
        if (this.firstPosition == Position.SW || this.firstPosition == Position.CB) {
            d = randomNumber;
            Double.isNaN(d);
        } else if (this.firstPosition == Position.DM) {
            d = randomNumber;
            Double.isNaN(d);
        } else {
            if (this.firstPosition == Position.LB || this.firstPosition == Position.RB) {
                d3 = randomNumber;
                Double.isNaN(d3);
            } else {
                if (this.firstPosition == Position.LWB || this.firstPosition == Position.RWB) {
                    d4 = 0.95d;
                    d5 = randomNumber;
                    Double.isNaN(d5);
                } else if (this.firstPosition == Position.CM) {
                    d4 = 0.6d;
                    d5 = randomNumber;
                    Double.isNaN(d5);
                } else if (this.firstPosition == Position.AM) {
                    d4 = 0.8d;
                    d5 = randomNumber;
                    Double.isNaN(d5);
                } else if (this.firstPosition == Position.LM || this.firstPosition == Position.RM) {
                    d3 = randomNumber;
                    Double.isNaN(d3);
                } else if (this.firstPosition == Position.LW || this.firstPosition == Position.RW) {
                    d4 = 1.1d;
                    d5 = randomNumber;
                    Double.isNaN(d5);
                } else if (this.firstPosition == Position.CF) {
                    d4 = 0.7d;
                    d5 = randomNumber;
                    Double.isNaN(d5);
                } else if (this.firstPosition == Position.GK) {
                    d4 = 0.2d;
                    d5 = randomNumber;
                    Double.isNaN(d5);
                } else {
                    d = randomNumber;
                    Double.isNaN(d);
                }
                i = (int) (d5 * d4);
                b = (byte) i;
                if (b > 99) {
                    b = 99;
                }
                if (b < 1) {
                    return (byte) 1;
                }
                return b;
            }
            d2 = d3 * 0.9d;
            i = (int) d2;
            b = (byte) i;
            if (b > 99) {
            }
            if (b < 1) {
            }
        }
        d2 = d * 0.5d;
        i = (int) d2;
        b = (byte) i;
        if (b > 99) {
        }
        if (b < 1) {
        }
    }

    public byte getCrossing() {
        return calculateCrossing(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00df A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte calculateTechnique(Random random) {
        double d;
        double d2;
        int i;
        byte b;
        double d3;
        byte randomNumber = (byte) ((this.skill - 20) + getRandomNumber(random, 40));
        if (this.firstPosition == Position.SW || this.firstPosition == Position.CB) {
            d = 0.4d;
            d2 = randomNumber;
            Double.isNaN(d2);
        } else {
            double d4 = 0.7d;
            if (this.firstPosition == Position.DM) {
                d3 = randomNumber;
                Double.isNaN(d3);
            } else if (this.firstPosition == Position.LB || this.firstPosition == Position.RB) {
                d3 = randomNumber;
                Double.isNaN(d3);
            } else if (this.firstPosition == Position.LWB || this.firstPosition == Position.RWB) {
                d = 0.75d;
                d2 = randomNumber;
                Double.isNaN(d2);
            } else if (this.firstPosition == Position.CM) {
                d = 0.8d;
                d2 = randomNumber;
                Double.isNaN(d2);
            } else {
                d4 = 1.1d;
                if (this.firstPosition == Position.AM) {
                    d3 = randomNumber;
                    Double.isNaN(d3);
                } else if (this.firstPosition == Position.LM || this.firstPosition == Position.RM) {
                    d = 0.9d;
                    d2 = randomNumber;
                    Double.isNaN(d2);
                } else if (this.firstPosition == Position.LW || this.firstPosition == Position.RW) {
                    d3 = randomNumber;
                    Double.isNaN(d3);
                } else if (this.firstPosition == Position.CF) {
                    d = 0.95d;
                    d2 = randomNumber;
                    Double.isNaN(d2);
                } else if (this.firstPosition == Position.GK) {
                    d = 0.1d;
                    d2 = randomNumber;
                    Double.isNaN(d2);
                } else {
                    d = 0.5d;
                    d2 = randomNumber;
                    Double.isNaN(d2);
                }
            }
            i = (int) (d3 * d4);
            b = (byte) i;
            if (b > 99) {
                b = 99;
            }
            if (b >= 1) {
                return (byte) 1;
            }
            return b;
        }
        i = (int) (d2 * d);
        b = (byte) i;
        if (b > 99) {
        }
        if (b >= 1) {
        }
    }

    public byte getTechnique() {
        return calculateTechnique(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00db A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte calculateAgility(Random random) {
        double d;
        int i;
        byte b;
        double d2;
        double d3;
        double d4;
        double d5;
        byte randomNumber = (byte) ((this.skill - 20) + getRandomNumber(random, 40));
        if (this.firstPosition == Position.SW || this.firstPosition == Position.CB) {
            d = randomNumber;
            Double.isNaN(d);
        } else if (this.firstPosition == Position.DM) {
            d = randomNumber;
            Double.isNaN(d);
        } else {
            double d6 = 0.8d;
            if (this.firstPosition == Position.LB || this.firstPosition == Position.RB) {
                d3 = randomNumber;
                Double.isNaN(d3);
            } else {
                if (this.firstPosition == Position.LWB || this.firstPosition == Position.RWB) {
                    d4 = 0.85d;
                    d5 = randomNumber;
                    Double.isNaN(d5);
                } else if (this.firstPosition == Position.CM) {
                    d3 = randomNumber;
                    Double.isNaN(d3);
                } else {
                    d6 = 0.9d;
                    if (this.firstPosition == Position.AM) {
                        d3 = randomNumber;
                        Double.isNaN(d3);
                    } else if (this.firstPosition == Position.LM || this.firstPosition == Position.RM) {
                        d3 = randomNumber;
                        Double.isNaN(d3);
                    } else if (this.firstPosition == Position.LW || this.firstPosition == Position.RW) {
                        d4 = 1.1d;
                        d5 = randomNumber;
                        Double.isNaN(d5);
                    } else if (this.firstPosition == Position.CF) {
                        d4 = 0.95d;
                        d5 = randomNumber;
                        Double.isNaN(d5);
                    } else if (this.firstPosition == Position.GK) {
                        d4 = 0.1d;
                        d5 = randomNumber;
                        Double.isNaN(d5);
                    } else {
                        d = randomNumber;
                        Double.isNaN(d);
                    }
                }
                i = (int) (d5 * d4);
                b = (byte) i;
                if (b > 99) {
                    b = 99;
                }
                if (b < 1) {
                    return (byte) 1;
                }
                return b;
            }
            d2 = d3 * d6;
            i = (int) d2;
            b = (byte) i;
            if (b > 99) {
            }
            if (b < 1) {
            }
        }
        d2 = d * 0.6d;
        i = (int) d2;
        b = (byte) i;
        if (b > 99) {
        }
        if (b < 1) {
        }
    }

    public byte getAgility() {
        return calculateAgility(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00e5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte calculateShooting(Random random) {
        double d;
        double d2;
        int i;
        byte b;
        double d3;
        double d4;
        double d5;
        byte randomNumber = (byte) ((this.skill - 20) + getRandomNumber(random, 40));
        if (this.firstPosition == Position.SW || this.firstPosition == Position.CB) {
            d = randomNumber;
            Double.isNaN(d);
        } else {
            if (this.firstPosition == Position.DM) {
                d3 = 0.75d;
                d4 = randomNumber;
                Double.isNaN(d4);
            } else if (this.firstPosition == Position.LB || this.firstPosition == Position.RB) {
                d3 = 0.65d;
                d4 = randomNumber;
                Double.isNaN(d4);
            } else if (this.firstPosition == Position.LWB || this.firstPosition == Position.RWB) {
                d3 = 0.7d;
                d4 = randomNumber;
                Double.isNaN(d4);
            } else if (this.firstPosition == Position.CM) {
                d3 = 0.9d;
                d4 = randomNumber;
                Double.isNaN(d4);
            } else {
                if (this.firstPosition == Position.AM) {
                    d5 = randomNumber;
                    Double.isNaN(d5);
                } else if (this.firstPosition == Position.LM || this.firstPosition == Position.RM) {
                    d3 = 0.8d;
                    d4 = randomNumber;
                    Double.isNaN(d4);
                } else if (this.firstPosition == Position.LW || this.firstPosition == Position.RW) {
                    d5 = randomNumber;
                    Double.isNaN(d5);
                } else if (this.firstPosition == Position.CF) {
                    d3 = 1.1d;
                    d4 = randomNumber;
                    Double.isNaN(d4);
                } else if (this.firstPosition == Position.GK) {
                    d3 = 0.2d;
                    d4 = randomNumber;
                    Double.isNaN(d4);
                } else {
                    d = randomNumber;
                    Double.isNaN(d);
                }
                d2 = d5 * 0.95d;
                i = (int) d2;
                b = (byte) i;
                if (b > 99) {
                    b = 99;
                }
                if (b < 1) {
                    return (byte) 1;
                }
                return b;
            }
            i = (int) (d4 * d3);
            b = (byte) i;
            if (b > 99) {
            }
            if (b < 1) {
            }
        }
        d2 = d * 0.6d;
        i = (int) d2;
        b = (byte) i;
        if (b > 99) {
        }
        if (b < 1) {
        }
    }

    public void lowerSuspension(CompetitionType cType) {
        if ((cType == CompetitionType.WORLD_CUP && this.suspension.getType() == SuspensionType.WORLD_CUP) || ((cType == CompetitionType.CONTINENTAL_CHAMPIONSHIP && this.suspension.getType() == SuspensionType.CONTINENTAL_CHAMPIONSHIP) || ((cType == CompetitionType.WORLD_CUP_QUALIFICATION && this.suspension.getType() == SuspensionType.WORLD_CUP_QUALIFICATION) || (cType == CompetitionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION && this.suspension.getType() == SuspensionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION)))) {
            this.suspension.setMatchesLeft((byte) (r3.getMatchesLeft() - 1));
            if (this.suspension.getMatchesLeft() == 0) {
                this.suspension = null;
            }
        }
    }

    public byte getShooting() {
        return calculateShooting(null);
    }

    public String getFirstName() {
        if (this.name.contains(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            String str = this.name;
            return str.substring(0, str.indexOf(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR));
        }
        return this.name;
    }

    public String getLastName() {
        if (this.name.contains(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            String str = this.name;
            return str.substring(str.indexOf(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR) + 1);
        }
        return this.name;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Country getNationality() {
        return this.nationality;
    }

    public void setNationality(Country nationality) {
        this.nationality = nationality;
    }

    public byte getSkill() {
        return this.skill;
    }

    public byte getSkill(Position position) {
        long min;
        int min2;
        if (this.firstPosition == position) {
            return this.skill;
        }
        if (this.secondPosition == position) {
            min = Math.min(this.skill, ((byte) ((r12 / 10.0f) * 9.0f)) + (hash(this.name) % 5));
        } else {
            if (position == Position.GK && this.firstPosition != Position.GK) {
                min2 = Math.min((int) ((byte) ((hash(this.name) % 8) + 1)), (int) ((byte) Math.max(1, this.skill - 5)));
                return (byte) min2;
            }
            if (this.firstPosition != Position.GK) {
                byte arePositionsSimilar = PositionHelper.arePositionsSimilar(this.firstPosition, position);
                if (arePositionsSimilar == 4) {
                    byte b = this.skill;
                    min = Math.min(b, Math.max(b - ((hash(this.name) % 4) + 1), 1L));
                } else if (arePositionsSimilar == 3) {
                    min = Math.min(this.skill, ((byte) ((r12 / 10.0f) * 9.0f)) + (hash(this.name) % 5));
                } else if (arePositionsSimilar == 2) {
                    min = Math.min(this.skill, ((byte) ((r12 / 4.0f) * 3.0f)) + (hash(this.name) % 5));
                } else if (arePositionsSimilar == 1) {
                    min = Math.min(this.skill, ((byte) ((r12 / 10.0f) * 7.0f)) + (hash(this.name) % 5));
                } else {
                    min = Math.min(this.skill, (r12 / 2) + (hash(this.name) % 5));
                }
            } else {
                min = Math.min((hash(this.name) % 3) + 5, (byte) Math.max(1, this.skill - 5));
            }
        }
        min2 = (int) min;
        return (byte) min2;
    }

    public void setSkill(byte skill) {
        this.skill = skill;
    }

    public Position getFirstPosition() {
        return this.firstPosition;
    }

    public void setFirstPosition(Position firstPosition) {
        this.firstPosition = firstPosition;
    }

    public Position getSecondPosition() {
        return this.secondPosition;
    }

    public void setSecondPosition(Position secondPosition) {
        this.secondPosition = secondPosition;
    }

    public byte getAge() {
        return this.age;
    }

    public void setAge(byte age) {
        this.age = age;
    }

    public int getCaps() {
        return this.caps;
    }

    public void setCaps(int caps) {
        this.caps = caps;
    }

    public int getGoals() {
        return this.goals;
    }

    public void setGoals(int goals) {
        this.goals = goals;
    }

    public long getValue(double modifier) {
        double calculateValue = calculateValue(this.skill);
        Double.isNaN(calculateValue);
        return (long) (calculateValue * modifier);
    }

    public Shape getShape() {
        return this.shape;
    }

    public void setShape(Shape shape) {
        this.shape = shape;
    }

    public byte getCondition() {
        return this.condition;
    }

    public void setCondition(byte condition) {
        this.condition = condition;
    }

    public byte getSelection() {
        return this.selection;
    }

    public void setSelection(byte selection) {
        this.selection = selection;
    }

    public boolean isUnavailable() {
        return this.unavailable;
    }

    public void setUnavailable(boolean unavailable) {
        this.unavailable = unavailable;
    }

    public Injury getInjury() {
        return this.injury;
    }

    public void setInjury(Injury injury) {
        this.injury = injury;
    }

    public Suspension getSuspension() {
        return this.suspension;
    }

    public void setSuspension(Suspension suspension) {
        this.suspension = suspension;
    }

    public boolean isEdited() {
        return this.edited;
    }

    public void setEdited(boolean edited) {
        this.edited = edited;
    }
}
