package pl.mkrstudio.truefootballnm.helpers;

import java.util.ArrayList;
import java.util.List;
import pl.mkrstudio.truefootballnm.enums.Parameter;
import pl.mkrstudio.truefootballnm.enums.Position;

/* loaded from: classes.dex */
public class PositionHelper {
    public static List<Parameter> getImportantParameter(Position pos) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (pos == Position.GK) {
            for (int i2 = 0; i2 < 10; i2++) {
                arrayList.add(Parameter.GOALKEEPING);
            }
            for (int i3 = 0; i3 < 2; i3++) {
                arrayList.add(Parameter.PASSING);
            }
            while (i < 1) {
                arrayList.add(Parameter.STRENGTH);
                i++;
            }
        } else if (pos == Position.SW || pos == Position.CB) {
            for (int i4 = 0; i4 < 12; i4++) {
                arrayList.add(Parameter.TACKLING);
            }
            for (int i5 = 0; i5 < 12; i5++) {
                arrayList.add(Parameter.STRENGTH);
            }
            for (int i6 = 0; i6 < 7; i6++) {
                arrayList.add(Parameter.HEADING);
            }
            for (int i7 = 0; i7 < 6; i7++) {
                arrayList.add(Parameter.PASSING);
            }
            for (int i8 = 0; i8 < 1; i8++) {
                arrayList.add(Parameter.CROSSING);
            }
            for (int i9 = 0; i9 < 1; i9++) {
                arrayList.add(Parameter.TECHNIQUE);
            }
            for (int i10 = 0; i10 < 1; i10++) {
                arrayList.add(Parameter.AGILITY);
            }
            while (i < 1) {
                arrayList.add(Parameter.SHOOTING);
                i++;
            }
        } else if (pos == Position.LB || pos == Position.RB || pos == Position.LWB || pos == Position.RWB) {
            for (int i11 = 0; i11 < 10; i11++) {
                arrayList.add(Parameter.TACKLING);
            }
            for (int i12 = 0; i12 < 10; i12++) {
                arrayList.add(Parameter.STRENGTH);
            }
            for (int i13 = 0; i13 < 2; i13++) {
                arrayList.add(Parameter.HEADING);
            }
            for (int i14 = 0; i14 < 7; i14++) {
                arrayList.add(Parameter.PASSING);
            }
            for (int i15 = 0; i15 < 4; i15++) {
                arrayList.add(Parameter.CROSSING);
            }
            for (int i16 = 0; i16 < 2; i16++) {
                arrayList.add(Parameter.TECHNIQUE);
            }
            for (int i17 = 0; i17 < 3; i17++) {
                arrayList.add(Parameter.AGILITY);
            }
            while (i < 1) {
                arrayList.add(Parameter.SHOOTING);
                i++;
            }
        } else if (pos == Position.DM) {
            for (int i18 = 0; i18 < 12; i18++) {
                arrayList.add(Parameter.TACKLING);
            }
            for (int i19 = 0; i19 < 10; i19++) {
                arrayList.add(Parameter.STRENGTH);
            }
            for (int i20 = 0; i20 < 8; i20++) {
                arrayList.add(Parameter.HEADING);
            }
            for (int i21 = 0; i21 < 8; i21++) {
                arrayList.add(Parameter.PASSING);
            }
            for (int i22 = 0; i22 < 1; i22++) {
                arrayList.add(Parameter.CROSSING);
            }
            for (int i23 = 0; i23 < 2; i23++) {
                arrayList.add(Parameter.TECHNIQUE);
            }
            for (int i24 = 0; i24 < 2; i24++) {
                arrayList.add(Parameter.AGILITY);
            }
            while (i < 4) {
                arrayList.add(Parameter.SHOOTING);
                i++;
            }
        } else if (pos == Position.LM || pos == Position.RM) {
            for (int i25 = 0; i25 < 2; i25++) {
                arrayList.add(Parameter.TACKLING);
            }
            for (int i26 = 0; i26 < 1; i26++) {
                arrayList.add(Parameter.STRENGTH);
            }
            for (int i27 = 0; i27 < 2; i27++) {
                arrayList.add(Parameter.HEADING);
            }
            for (int i28 = 0; i28 < 8; i28++) {
                arrayList.add(Parameter.PASSING);
            }
            for (int i29 = 0; i29 < 12; i29++) {
                arrayList.add(Parameter.CROSSING);
            }
            for (int i30 = 0; i30 < 3; i30++) {
                arrayList.add(Parameter.TECHNIQUE);
            }
            for (int i31 = 0; i31 < 6; i31++) {
                arrayList.add(Parameter.AGILITY);
            }
            while (i < 5) {
                arrayList.add(Parameter.SHOOTING);
                i++;
            }
        } else if (pos == Position.CM) {
            for (int i32 = 0; i32 < 5; i32++) {
                arrayList.add(Parameter.TACKLING);
            }
            for (int i33 = 0; i33 < 5; i33++) {
                arrayList.add(Parameter.STRENGTH);
            }
            for (int i34 = 0; i34 < 4; i34++) {
                arrayList.add(Parameter.HEADING);
            }
            for (int i35 = 0; i35 < 7; i35++) {
                arrayList.add(Parameter.PASSING);
            }
            for (int i36 = 0; i36 < 1; i36++) {
                arrayList.add(Parameter.CROSSING);
            }
            for (int i37 = 0; i37 < 3; i37++) {
                arrayList.add(Parameter.TECHNIQUE);
            }
            for (int i38 = 0; i38 < 2; i38++) {
                arrayList.add(Parameter.AGILITY);
            }
            while (i < 5) {
                arrayList.add(Parameter.SHOOTING);
                i++;
            }
        } else if (pos == Position.LW || pos == Position.RW) {
            for (int i39 = 0; i39 < 1; i39++) {
                arrayList.add(Parameter.TACKLING);
            }
            for (int i40 = 0; i40 < 2; i40++) {
                arrayList.add(Parameter.STRENGTH);
            }
            for (int i41 = 0; i41 < 2; i41++) {
                arrayList.add(Parameter.HEADING);
            }
            for (int i42 = 0; i42 < 3; i42++) {
                arrayList.add(Parameter.PASSING);
            }
            for (int i43 = 0; i43 < 5; i43++) {
                arrayList.add(Parameter.CROSSING);
            }
            for (int i44 = 0; i44 < 5; i44++) {
                arrayList.add(Parameter.TECHNIQUE);
            }
            for (int i45 = 0; i45 < 5; i45++) {
                arrayList.add(Parameter.AGILITY);
            }
            while (i < 5) {
                arrayList.add(Parameter.SHOOTING);
                i++;
            }
        } else if (pos == Position.AM) {
            for (int i46 = 0; i46 < 1; i46++) {
                arrayList.add(Parameter.TACKLING);
            }
            for (int i47 = 0; i47 < 2; i47++) {
                arrayList.add(Parameter.STRENGTH);
            }
            for (int i48 = 0; i48 < 2; i48++) {
                arrayList.add(Parameter.HEADING);
            }
            for (int i49 = 0; i49 < 5; i49++) {
                arrayList.add(Parameter.PASSING);
            }
            for (int i50 = 0; i50 < 3; i50++) {
                arrayList.add(Parameter.CROSSING);
            }
            for (int i51 = 0; i51 < 5; i51++) {
                arrayList.add(Parameter.TECHNIQUE);
            }
            for (int i52 = 0; i52 < 5; i52++) {
                arrayList.add(Parameter.AGILITY);
            }
            while (i < 5) {
                arrayList.add(Parameter.SHOOTING);
                i++;
            }
        } else if (pos == Position.CF) {
            for (int i53 = 0; i53 < 1; i53++) {
                arrayList.add(Parameter.TACKLING);
            }
            for (int i54 = 0; i54 < 2; i54++) {
                arrayList.add(Parameter.STRENGTH);
            }
            for (int i55 = 0; i55 < 5; i55++) {
                arrayList.add(Parameter.HEADING);
            }
            for (int i56 = 0; i56 < 2; i56++) {
                arrayList.add(Parameter.PASSING);
            }
            for (int i57 = 0; i57 < 2; i57++) {
                arrayList.add(Parameter.CROSSING);
            }
            for (int i58 = 0; i58 < 5; i58++) {
                arrayList.add(Parameter.TECHNIQUE);
            }
            for (int i59 = 0; i59 < 5; i59++) {
                arrayList.add(Parameter.AGILITY);
            }
            while (i < 5) {
                arrayList.add(Parameter.SHOOTING);
                i++;
            }
        }
        return arrayList;
    }

    public static List<Position> getAllPositions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Position.GK);
        arrayList.add(Position.SW);
        arrayList.add(Position.LB);
        arrayList.add(Position.CB);
        arrayList.add(Position.RB);
        arrayList.add(Position.LWB);
        arrayList.add(Position.RWB);
        arrayList.add(Position.LM);
        arrayList.add(Position.DM);
        arrayList.add(Position.CM);
        arrayList.add(Position.AM);
        arrayList.add(Position.RM);
        arrayList.add(Position.LW);
        arrayList.add(Position.RW);
        arrayList.add(Position.CF);
        return arrayList;
    }

    public static byte arePositionsSimilar(Position p1, Position p2) {
        if ((p1 == Position.SW && p2 == Position.CB) || (p1 == Position.CB && p2 == Position.SW)) {
            return (byte) 4;
        }
        if ((p1 == Position.CB && p2 == Position.DM) || (p1 == Position.DM && p2 == Position.CB)) {
            return (byte) 3;
        }
        if ((p1 == Position.CB && p2 == Position.RB) || (p1 == Position.RB && p2 == Position.CB)) {
            return (byte) 1;
        }
        if ((p1 == Position.CB && p2 == Position.CM) || (p1 == Position.CM && p2 == Position.CB)) {
            return (byte) 1;
        }
        if ((p1 == Position.LB && p2 == Position.LWB) || (p1 == Position.LWB && p2 == Position.LB)) {
            return (byte) 4;
        }
        if ((p1 == Position.LB && p2 == Position.LM) || (p1 == Position.LM && p2 == Position.LB)) {
            return (byte) 2;
        }
        if ((p1 == Position.LB && p2 == Position.CB) || (p1 == Position.CB && p2 == Position.LB)) {
            return (byte) 1;
        }
        if ((p1 == Position.LB && p2 == Position.RB) || (p1 == Position.RB && p2 == Position.LB)) {
            return (byte) 1;
        }
        if ((p1 == Position.RB && p2 == Position.RWB) || (p1 == Position.RWB && p2 == Position.RB)) {
            return (byte) 4;
        }
        if ((p1 == Position.RB && p2 == Position.RM) || (p1 == Position.RM && p2 == Position.RB)) {
            return (byte) 2;
        }
        if ((p1 == Position.LWB && p2 == Position.LM) || (p1 == Position.LM && p2 == Position.LWB)) {
            return (byte) 4;
        }
        if ((p1 == Position.LWB && p2 == Position.LW) || (p1 == Position.LW && p2 == Position.LWB)) {
            return (byte) 3;
        }
        if ((p1 == Position.LWB && p2 == Position.RWB) || (p1 == Position.RWB && p2 == Position.LWB)) {
            return (byte) 1;
        }
        if ((p1 == Position.RWB && p2 == Position.RM) || (p1 == Position.RM && p2 == Position.RWB)) {
            return (byte) 4;
        }
        if ((p1 == Position.RWB && p2 == Position.RW) || (p1 == Position.RW && p2 == Position.RWB)) {
            return (byte) 3;
        }
        if ((p1 == Position.LM && p2 == Position.LW) || (p1 == Position.LW && p2 == Position.LM)) {
            return (byte) 3;
        }
        if ((p1 == Position.LM && p2 == Position.CM) || (p1 == Position.CM && p2 == Position.LM)) {
            return (byte) 1;
        }
        if ((p1 == Position.LM && p2 == Position.RM) || (p1 == Position.RM && p2 == Position.LM)) {
            return (byte) 1;
        }
        if ((p1 == Position.DM && p2 == Position.CM) || (p1 == Position.CM && p2 == Position.DM)) {
            return (byte) 4;
        }
        if ((p1 == Position.DM && p2 == Position.AM) || (p1 == Position.AM && p2 == Position.DM)) {
            return (byte) 1;
        }
        if ((p1 == Position.CM && p2 == Position.AM) || (p1 == Position.AM && p2 == Position.CM)) {
            return (byte) 3;
        }
        if ((p1 == Position.CM && p2 == Position.RM) || (p1 == Position.RM && p2 == Position.CM)) {
            return (byte) 1;
        }
        if ((p1 == Position.CM && p2 == Position.CF) || (p1 == Position.CF && p2 == Position.CM)) {
            return (byte) 1;
        }
        if ((p1 == Position.LW && p2 == Position.AM) || (p1 == Position.AM && p2 == Position.LW)) {
            return (byte) 2;
        }
        if ((p1 == Position.LW && p2 == Position.CF) || (p1 == Position.CF && p2 == Position.LW)) {
            return (byte) 2;
        }
        if ((p1 == Position.LW && p2 == Position.RW) || (p1 == Position.RW && p2 == Position.LW)) {
            return (byte) 1;
        }
        if ((p1 == Position.AM && p2 == Position.CF) || (p1 == Position.CF && p2 == Position.AM)) {
            return (byte) 3;
        }
        if ((p1 == Position.AM && p2 == Position.RW) || (p1 == Position.RW && p2 == Position.AM)) {
            return (byte) 2;
        }
        if ((p1 == Position.RM && p2 == Position.RW) || (p1 == Position.RW && p2 == Position.RM)) {
            return (byte) 3;
        }
        return ((p1 == Position.CF && p2 == Position.RW) || (p1 == Position.RW && p2 == Position.CF)) ? (byte) 2 : (byte) 0;
    }
}
