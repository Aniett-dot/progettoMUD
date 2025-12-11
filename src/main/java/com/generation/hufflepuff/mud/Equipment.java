package com.generation.hufflepuff.mud;

public class Equipment extends Item {
    protected int durability;

    //probabilità di drop in base al mostro?
    public Equipment(String name, String description, int moneyValue, int weight) {
        super(name, description, moneyValue, weight);
    }
    //metodo equip, break, repair (enhance?)
}
