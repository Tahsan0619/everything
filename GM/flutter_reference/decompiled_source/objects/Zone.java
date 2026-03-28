package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class Zone implements Serializable {
    List<Country> countries = new ArrayList();
    int id;
    String name;

    public Zone(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public static Zone getZoneWithId(int id, List<Zone> zones) {
        for (Zone zone : zones) {
            if (id == zone.getId()) {
                return zone;
            }
        }
        return null;
    }

    public Country getCountry(String code) {
        for (Country country : this.countries) {
            if (country.getCode().equals(code)) {
                return country;
            }
        }
        return null;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Country> getCountries() {
        return this.countries;
    }

    public void setCountries(List<Country> countries) {
        this.countries = countries;
    }
}
