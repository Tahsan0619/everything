package pl.mkrstudio.truefootballnm.objects.schedules;

import java.lang.reflect.Array;

/* loaded from: classes2.dex */
public class For6Teams2Rounds extends Schedule {
    public For6Teams2Rounds() {
        this.schedule = (byte[][][]) Array.newInstance((Class<?>) byte.class, 10, 3, 2);
        addToSchedule(0, 0, 0, 1);
        addToSchedule(0, 1, 2, 3);
        addToSchedule(0, 2, 4, 5);
        addToSchedule(1, 0, 1, 4);
        addToSchedule(1, 1, 3, 0);
        addToSchedule(1, 2, 5, 2);
        addToSchedule(2, 0, 2, 1);
        addToSchedule(2, 1, 4, 0);
        addToSchedule(2, 2, 5, 3);
        addToSchedule(3, 0, 0, 5);
        addToSchedule(3, 1, 2, 4);
        addToSchedule(3, 2, 3, 1);
        addToSchedule(4, 0, 0, 2);
        addToSchedule(4, 1, 3, 4);
        addToSchedule(4, 2, 1, 5);
        for (int i = 0; i < 5; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                this.schedule[i + 5][i2] = new byte[]{this.schedule[i][i2][1], this.schedule[i][i2][0]};
            }
        }
    }
}
