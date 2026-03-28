package pl.mkrstudio.truefootballnm.objects;

/* loaded from: classes2.dex */
public class Name {
    int chance;
    String name;

    public Name(String name, int chance) {
        this.name = name;
        this.chance = chance;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getChance() {
        return this.chance;
    }

    public void setChance(int chance) {
        this.chance = chance;
    }
}
