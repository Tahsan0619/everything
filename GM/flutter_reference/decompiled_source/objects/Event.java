package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import pl.mkrstudio.truefootballnm.enums.EventType;
import pl.mkrstudio.truefootballnm.enums.Frequency;

/* loaded from: classes.dex */
public class Event implements Serializable {
    int dayOfWeek;
    Frequency frequency;
    String name;
    byte number;
    EventType type;
    byte weekOfYear;

    public Event(byte weekOfYear, int dayOfWeek, String name, byte number, EventType type, Frequency frequency) {
        this.weekOfYear = weekOfYear;
        this.dayOfWeek = dayOfWeek;
        this.name = name;
        this.number = number;
        this.type = type;
        this.frequency = frequency;
    }

    public byte getWeekOfYear() {
        return this.weekOfYear;
    }

    public void setWeekOfYear(byte weekOfYear) {
        this.weekOfYear = weekOfYear;
    }

    public int getDayOfWeek() {
        return this.dayOfWeek;
    }

    public void setDayOfWeek(int dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public byte getNumber() {
        return this.number;
    }

    public void setNumber(byte number) {
        this.number = number;
    }

    public EventType getType() {
        return this.type;
    }

    public void setType(EventType type) {
        this.type = type;
    }

    public Frequency getFrequency() {
        return this.frequency;
    }

    public void setFrequency(Frequency frequency) {
        this.frequency = frequency;
    }
}
