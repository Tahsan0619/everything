package pl.mkrstudio.truefootballnm.objects.schedules;

import java.io.Serializable;

/* loaded from: classes2.dex */
public abstract class Schedule implements Serializable {
    byte[][][] schedule;

    void addToSchedule(int x, int y, int a, int b) {
        this.schedule[x][y] = new byte[]{(byte) a, (byte) b};
    }

    public byte[][][] getSchedule() {
        return this.schedule;
    }

    public void setSchedule(byte[][][] schedule) {
        this.schedule = schedule;
    }
}
