package pl.mkrstudio.truefootballnm.objects.schedules;

import java.lang.reflect.Array;

/* loaded from: classes2.dex */
public class For4Teams1RoundC extends Schedule {
    public For4Teams1RoundC() {
        this.schedule = (byte[][][]) Array.newInstance((Class<?>) byte.class, 3, 2, 2);
        addToSchedule(0, 0, 0, 2);
        addToSchedule(0, 1, 1, 3);
        addToSchedule(1, 0, 3, 2);
        addToSchedule(1, 1, 1, 0);
        addToSchedule(2, 0, 2, 1);
        addToSchedule(2, 1, 3, 0);
    }
}
