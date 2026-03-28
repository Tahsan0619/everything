package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;

/* loaded from: classes.dex */
public class Stadium implements Serializable {
    int capacity;
    String city;
    Country country;
    byte importance;
    int year;

    public Stadium(Country country, String city, int capacity, byte importance, int year) {
        this.country = country;
        this.city = city;
        this.capacity = capacity;
        this.importance = importance;
        this.year = year;
    }

    public Country getCountry() {
        return this.country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public String getCity() {
        return this.city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getCapacity() {
        return this.capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public byte getImportance() {
        return this.importance;
    }

    public void setImportance(byte importance) {
        this.importance = importance;
    }

    public int getYear() {
        return this.year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
