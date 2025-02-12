package edu.hse.sd.entity.inventory;

import edu.hse.sd.entity.IInventory;

public class Thing implements IInventory {
    private int number;

    public Thing(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}
