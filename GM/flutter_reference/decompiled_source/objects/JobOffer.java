package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;

/* loaded from: classes.dex */
public class JobOffer implements Serializable {
    Country country;
    byte daysLeft;

    public JobOffer(Country country, byte daysLeft) {
        this.country = country;
        this.daysLeft = daysLeft;
    }

    public JobOffer() {
    }

    public Country getCountry() {
        return this.country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public byte getDaysLeft() {
        return this.daysLeft;
    }

    public void setDaysLeft(byte daysLeft) {
        this.daysLeft = daysLeft;
    }
}
