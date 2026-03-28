package pl.mkrstudio.truefootballnm.objects.schedules;

import java.lang.reflect.Array;

/* loaded from: classes2.dex */
public class For4Teams2RoundsC2 extends Schedule {
    public For4Teams2RoundsC2() {
        this.schedule = (byte[][][]) Array.newInstance((Class<?>) byte.class, 6, 2, 2);
        addToSchedule(0, 0, 3, 2);
        addToSchedule(0, 1, 0, 1);
        addToSchedule(1, 0, 3, 0);
        addToSchedule(1, 1, 2, 1);
        addToSchedule(2, 0, 1, 3);
        addToSchedule(2, 1, 2, 0);
        addToSchedule(3, 0, 0, 3);
        addToSchedule(3, 1, 1, 2);
        addToSchedule(4, 0, 0, 2);
        addToSchedule(4, 1, 3, 1);
        addToSchedule(5, 0, 1, 0);
        addToSchedule(5, 1, 2, 3);
    }
}
