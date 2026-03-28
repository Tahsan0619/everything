package pl.mkrstudio.truefootballnm.objects.schedules;

import java.lang.reflect.Array;

/* loaded from: classes2.dex */
public class For5Teams1Round extends Schedule {
    public For5Teams1Round() {
        this.schedule = (byte[][][]) Array.newInstance((Class<?>) byte.class, 5, 2, 2);
        addToSchedule(0, 0, 0, 1);
        addToSchedule(0, 1, 2, 3);
        addToSchedule(1, 0, 1, 4);
        addToSchedule(1, 1, 3, 0);
        addToSchedule(2, 0, 0, 2);
        addToSchedule(2, 1, 4, 3);
        addToSchedule(3, 0, 2, 1);
        addToSchedule(3, 1, 4, 0);
        addToSchedule(4, 0, 3, 1);
        addToSchedule(4, 1, 2, 4);
    }
}
