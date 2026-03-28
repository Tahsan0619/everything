package pl.mkrstudio.truefootballnm.objects.schedules;

import java.lang.reflect.Array;

/* loaded from: classes2.dex */
public class For3Teams1Round extends Schedule {
    public For3Teams1Round() {
        this.schedule = (byte[][][]) Array.newInstance((Class<?>) byte.class, 3, 1, 2);
        addToSchedule(0, 0, 0, 1);
        addToSchedule(1, 0, 0, 2);
        addToSchedule(2, 0, 1, 2);
    }
}
