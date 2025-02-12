package edu.hse.sd.entity.animal;

import edu.hse.sd.entity.IAlive;

public abstract class Animal implements IAlive {
    private int food;
    private int health;

    public Animal(int food, int health) {
        this.food = food;
        this.health = health;
    }

    public int getFood() {
        return food;
    }

    public void setFood(int food) {
        this.food = food;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }
}
