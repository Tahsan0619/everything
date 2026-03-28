package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.Random;
import org.shaded.apache.http.HttpStatus;

/* loaded from: classes2.dex */
public class Injury implements Serializable {
    private int daysLeft;
    private int daysToRecover;
    private String description;

    public Injury() {
    }

    public Injury(byte medicalServicesLevel) {
        int nextInt = new Random().nextInt(HttpStatus.SC_MULTIPLE_CHOICES) + 20;
        this.daysToRecover = nextInt;
        if (medicalServicesLevel > 0) {
            this.daysToRecover = Math.max(8, nextInt / medicalServicesLevel);
        }
        this.daysLeft = this.daysToRecover;
    }

    public int getDaysToRecover() {
        return this.daysToRecover;
    }

    public void setDaysToRecover(int daysToRecover) {
        this.daysToRecover = daysToRecover;
    }

    public int getDaysLeft() {
        return this.daysLeft;
    }

    public void setDaysLeft(int daysLeft) {
        this.daysLeft = daysLeft;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
