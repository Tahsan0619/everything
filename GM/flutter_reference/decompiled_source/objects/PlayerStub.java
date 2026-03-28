package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import pl.mkrstudio.truefootballnm.enums.Position;

/* loaded from: classes2.dex */
public class PlayerStub implements Serializable {
    byte age;
    int caps;
    int goals;
    String name;
    String nationality;
    Position position;
    byte skill;
    String team;

    public PlayerStub() {
    }

    public PlayerStub(String name, byte age, String nationality, String team, Position position, byte skill, int caps, int goals) {
        this.name = name;
        this.age = age;
        this.nationality = nationality;
        this.team = team;
        this.position = position;
        this.skill = skill;
        this.caps = caps;
        this.goals = goals;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Position getPosition() {
        return this.position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public byte getAge() {
        return this.age;
    }

    public void setAge(byte age) {
        this.age = age;
    }

    public String getNationality() {
        return this.nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public byte getSkill() {
        return this.skill;
    }

    public void setSkill(byte skill) {
        this.skill = skill;
    }

    public int getCaps() {
        return this.caps;
    }

    public void setCaps(int caps) {
        this.caps = caps;
    }

    public int getGoals() {
        return this.goals;
    }

    public void setGoals(int goals) {
        this.goals = goals;
    }

    public String getTeam() {
        return this.team;
    }

    public void setTeam(String team) {
        this.team = team;
    }
}
