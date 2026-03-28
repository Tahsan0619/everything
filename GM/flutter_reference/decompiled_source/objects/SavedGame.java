package pl.mkrstudio.truefootballnm.objects;

import java.io.File;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class SavedGame implements Serializable {
    File binFile;
    long dateTime;
    File infoFile;
    boolean sdCard;
    String teamName;

    public SavedGame(File binFile, File infoFile, String teamName, long dateTime, boolean sdCard) {
        this.binFile = binFile;
        this.infoFile = infoFile;
        this.teamName = teamName;
        this.dateTime = dateTime;
        this.sdCard = sdCard;
    }

    public String getTeamName() {
        return this.teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public long getDateTime() {
        return this.dateTime;
    }

    public void setDateTime(long dateTime) {
        this.dateTime = dateTime;
    }

    public boolean isSdCard() {
        return this.sdCard;
    }

    public void setSdCard(boolean sdCard) {
        this.sdCard = sdCard;
    }

    public File getBinFile() {
        return this.binFile;
    }

    public void setBinFile(File binFile) {
        this.binFile = binFile;
    }

    public File getInfoFile() {
        return this.infoFile;
    }

    public void setInfoFile(File infoFile) {
        this.infoFile = infoFile;
    }
}
