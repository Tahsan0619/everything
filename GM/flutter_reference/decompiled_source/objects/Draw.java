package pl.mkrstudio.truefootballnm.objects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class Draw {
    String competitionId;
    Team[][] groups;
    Country host;
    List<List<Country>> pots;
    int year;

    public Draw() {
        this.competitionId = "";
    }

    public Draw(String competitionId, int year, Country host, List<List<Country>> pots, Team[][] groups) {
        this.competitionId = "";
        this.competitionId = competitionId;
        this.year = year;
        this.host = host;
        this.pots = pots;
        this.groups = groups;
    }

    public List<Country> getRivals(Country c) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.groups.length; i++) {
            int i2 = 0;
            while (true) {
                Team[][] teamArr = this.groups;
                if (i2 < teamArr[i].length) {
                    if (c == teamArr[i][i2].getCountry()) {
                        int i3 = 0;
                        while (true) {
                            Team[][] teamArr2 = this.groups;
                            if (i3 < teamArr2[i].length) {
                                if (teamArr2[i][i3].getCountry() != c) {
                                    arrayList.add(this.groups[i][i3].getCountry());
                                }
                                i3++;
                            }
                        }
                    }
                    i2++;
                }
            }
        }
        return arrayList;
    }

    public String getCompetitionId() {
        return this.competitionId;
    }

    public void setCompetitionId(String competitionId) {
        this.competitionId = competitionId;
    }

    public int getYear() {
        return this.year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Country getHost() {
        return this.host;
    }

    public void setHost(Country host) {
        this.host = host;
    }

    public List<List<Country>> getPots() {
        return this.pots;
    }

    public void setPotsDontSort(List<List<Country>> pots) {
        this.pots = pots;
    }

    public void setPots(List<List<Country>> pots2) {
        this.pots = new ArrayList();
        boolean z = false;
        for (int i = 0; i < pots2.size(); i++) {
            List<Country> list = pots2.get(i);
            if (list.contains(this.host) && i == 0) {
                z = true;
            }
            this.pots.add(new ArrayList());
            for (int i2 = 0; i2 < list.size(); i2++) {
                this.pots.get(i).add(list.get(i2));
            }
            if (!z || i != 0) {
                Collections.sort(this.pots.get(i), new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.Draw.1
                    @Override // java.util.Comparator
                    public int compare(Object o1, Object o2) {
                        Country country = (Country) o1;
                        Country country2 = (Country) o2;
                        if (country.getRankingPoints() > country2.getRankingPoints()) {
                            return -1;
                        }
                        return country.getRankingPoints() < country2.getRankingPoints() ? 1 : 0;
                    }
                });
            } else if (z && i == 0) {
                this.pots.get(i).remove(this.host);
                Collections.sort(this.pots.get(i), new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.Draw.2
                    @Override // java.util.Comparator
                    public int compare(Object o1, Object o2) {
                        Country country = (Country) o1;
                        Country country2 = (Country) o2;
                        if (country.getRankingPoints() > country2.getRankingPoints()) {
                            return -1;
                        }
                        return country.getRankingPoints() < country2.getRankingPoints() ? 1 : 0;
                    }
                });
                this.pots.get(i).add(0, this.host);
            }
        }
    }

    public Team[][] getGroups() {
        return this.groups;
    }

    public void setGroups(Team[][] groups) {
        this.groups = groups;
    }
}
