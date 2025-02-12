package edu.hse.sd.entity.animal;

public abstract class Herbo extends Animal {
    public int kindness;

    public Herbo(int food, int health, int kindness) {
        super(food, health);
        if (kindness > 10) {
            kindness = 10;
        }
        this.kindness = kindness;
    }

    public int getKindness() {
        return kindness;
    }

    public void setKindness(int kindness) {
        if (kindness > 10) {
            kindness = 10;
        }
        this.kindness = kindness;
    }
}
