package com.generation.hufflepuff.mud;

public class Item {
    protected String name, description;
    //consumabili, equipaggiamento
    protected int moneyValue;
    protected int weight;

    public Item(String name, String description, int moneyValue, int weight) {
        this.name = name;
        this.description = description;
        this.moneyValue = moneyValue;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return name;
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }
    //metodo drop, take
}
