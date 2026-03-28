package pl.mkrstudio.truefootballnm.objects.schedules;

import java.lang.reflect.Array;

/* loaded from: classes2.dex */
public class For10Teams2Rounds extends Schedule {
    public For10Teams2Rounds() {
        this.schedule = (byte[][][]) Array.newInstance((Class<?>) byte.class, 18, 5, 2);
        addToSchedule(0, 0, 0, 1);
        addToSchedule(0, 1, 2, 3);
        addToSchedule(0, 2, 4, 5);
        addToSchedule(0, 3, 6, 7);
        addToSchedule(0, 4, 8, 9);
        addToSchedule(1, 0, 3, 4);
        addToSchedule(1, 1, 5, 0);
        addToSchedule(1, 2, 1, 6);
        addToSchedule(1, 3, 7, 8);
        addToSchedule(1, 4, 9, 2);
        addToSchedule(2, 0, 6, 3);
        addToSchedule(2, 1, 1, 5);
        addToSchedule(2, 2, 7, 9);
        addToSchedule(2, 3, 8, 4);
        addToSchedule(2, 4, 0, 2);
        addToSchedule(3, 0, 1, 4);
        addToSchedule(3, 1, 3, 0);
        addToSchedule(3, 2, 9, 6);
        addToSchedule(3, 3, 5, 7);
        addToSchedule(3, 4, 2, 8);
        addToSchedule(4, 0, 7, 1);
        addToSchedule(4, 1, 6, 5);
        addToSchedule(4, 2, 4, 2);
        addToSchedule(4, 3, 0, 9);
        addToSchedule(4, 4, 8, 3);
        addToSchedule(5, 0, 4, 7);
        addToSchedule(5, 1, 3, 5);
        addToSchedule(5, 2, 8, 0);
        addToSchedule(5, 3, 2, 6);
        addToSchedule(5, 4, 9, 1);
        addToSchedule(6, 0, 7, 2);
        addToSchedule(6, 1, 1, 3);
        addToSchedule(6, 2, 0, 4);
        addToSchedule(6, 3, 6, 8);
        addToSchedule(6, 4, 5, 9);
        addToSchedule(7, 0, 2, 1);
        addToSchedule(7, 1, 0, 6);
        addToSchedule(7, 2, 8, 5);
        addToSchedule(7, 3, 3, 7);
        addToSchedule(7, 4, 4, 9);
        addToSchedule(8, 0, 7, 0);
        addToSchedule(8, 1, 5, 2);
        addToSchedule(8, 2, 9, 3);
        addToSchedule(8, 3, 6, 4);
        addToSchedule(8, 4, 1, 8);
        for (int i = 0; i < 9; i++) {
            for (int i2 = 0; i2 < 5; i2++) {
                this.schedule[i + 9][i2] = new byte[]{this.schedule[i][i2][1], this.schedule[i][i2][0]};
            }
        }
    }
}
