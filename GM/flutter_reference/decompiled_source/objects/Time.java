package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

/* loaded from: classes.dex */
public class Time implements Serializable {
    GregorianCalendar calendar;
    EventCalendar eventCalendar;

    public void init(boolean asian) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(2022, 8, 1);
        this.calendar = gregorianCalendar;
        gregorianCalendar.setFirstDayOfWeek(2);
        this.calendar.setMinimalDaysInFirstWeek(4);
        EventCalendar eventCalendar = new EventCalendar();
        this.eventCalendar = eventCalendar;
        eventCalendar.init();
    }

    public int getYear() {
        return this.calendar.get(1);
    }

    public List<Event> getTodayEvents() {
        return this.eventCalendar.getEvents((byte) this.calendar.get(3), (byte) this.calendar.get(7), this.calendar.get(1));
    }

    public void nextDay() {
        this.calendar.add(6, 1);
    }

    public String getDateString() {
        StringBuilder sb;
        StringBuilder sb2;
        if (this.calendar == null) {
            return "";
        }
        String str = "" + this.calendar.get(1);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        if (this.calendar.get(2) < 9) {
            sb = new StringBuilder();
            sb.append(".0");
        } else {
            sb = new StringBuilder();
            sb.append(".");
        }
        sb.append(this.calendar.get(2) + 1);
        sb3.append(sb.toString());
        String sb4 = sb3.toString();
        StringBuilder sb5 = new StringBuilder();
        sb5.append(sb4);
        if (this.calendar.get(5) < 10) {
            sb2 = new StringBuilder();
            sb2.append(".0");
        } else {
            sb2 = new StringBuilder();
            sb2.append(".");
        }
        sb2.append(this.calendar.get(5));
        sb5.append(sb2.toString());
        return sb5.toString();
    }

    public GregorianCalendar getCalendar() {
        return this.calendar;
    }

    public void setCalendar(GregorianCalendar calendar) {
        this.calendar = calendar;
    }

    public static Calendar getCalendar(int day, byte week, int year) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(year, 1, 1);
        gregorianCalendar.setFirstDayOfWeek(2);
        gregorianCalendar.setMinimalDaysInFirstWeek(4);
        gregorianCalendar.set(3, week);
        gregorianCalendar.set(7, day);
        return gregorianCalendar;
    }

    public static String getDate(Calendar gc) {
        StringBuilder sb;
        StringBuilder sb2;
        if (gc == null) {
            return "";
        }
        String str = "" + gc.get(1);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        if (gc.get(2) < 9) {
            sb = new StringBuilder();
            sb.append(".0");
        } else {
            sb = new StringBuilder();
            sb.append(".");
        }
        sb.append(gc.get(2) + 1);
        sb3.append(sb.toString());
        String sb4 = sb3.toString();
        StringBuilder sb5 = new StringBuilder();
        sb5.append(sb4);
        if (gc.get(5) < 10) {
            sb2 = new StringBuilder();
            sb2.append(".0");
        } else {
            sb2 = new StringBuilder();
            sb2.append(".");
        }
        sb2.append(gc.get(5));
        sb5.append(sb2.toString());
        return sb5.toString();
    }

    public static String getDate(int day, byte week, int year) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(year, 1, 1);
        gregorianCalendar.setFirstDayOfWeek(2);
        gregorianCalendar.setMinimalDaysInFirstWeek(4);
        gregorianCalendar.set(3, week);
        gregorianCalendar.set(7, day);
        return getDate(gregorianCalendar);
    }

    public Calendar copyCalendar() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.calendar.get(1), 1, 1);
        gregorianCalendar.setFirstDayOfWeek(2);
        gregorianCalendar.setMinimalDaysInFirstWeek(4);
        gregorianCalendar.set(6, this.calendar.get(6));
        return gregorianCalendar;
    }
}
