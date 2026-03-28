package pl.mkrstudio.truefootballnm.objects.schedules;

import java.lang.reflect.Array;

/* loaded from: classes2.dex */
public class For8Teams2Rounds extends Schedule {
    public For8Teams2Rounds() {
        this.schedule = (byte[][][]) Array.newInstance((Class<?>) byte.class, 14, 4, 2);
        addToSchedule(0, 0, 0, 1);
        addToSchedule(0, 1, 2, 3);
        addToSchedule(0, 2, 4, 5);
        addToSchedule(0, 3, 6, 7);
        addToSchedule(1, 0, 3, 4);
        addToSchedule(1, 1, 5, 0);
        addToSchedule(1, 2, 1, 6);
        addToSchedule(1, 3, 7, 2);
        addToSchedule(2, 0, 6, 3);
        addToSchedule(2, 1, 5, 1);
        addToSchedule(2, 2, 0, 2);
        addToSchedule(2, 3, 4, 7);
        addToSchedule(3, 0, 6, 4);
        addToSchedule(3, 1, 3, 0);
        addToSchedule(3, 2, 2, 5);
        addToSchedule(3, 3, 7, 1);
        addToSchedule(4, 0, 1, 3);
        addToSchedule(4, 1, 6, 0);
        addToSchedule(4, 2, 4, 2);
        addToSchedule(4, 3, 7, 5);
        addToSchedule(5, 0, 4, 1);
        addToSchedule(5, 1, 3, 5);
        addToSchedule(5, 2, 2, 6);
        addToSchedule(5, 3, 0, 7);
        addToSchedule(6, 0, 5, 6);
        addToSchedule(6, 1, 1, 2);
        addToSchedule(6, 2, 0, 4);
        addToSchedule(6, 3, 7, 3);
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 4; i2++) {
                this.schedule[i + 7][i2] = new byte[]{this.schedule[i][i2][1], this.schedule[i][i2][0]};
            }
        }
    }
}
