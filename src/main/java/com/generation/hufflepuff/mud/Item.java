package com.generation.hufflepuff.mud;

public class Item {
    protected String name, description;
    //consumabili, equipaggiamento
    protected int moneyValue;

    public Item(String name, String description, int moneyValue){
        this.name = name;
        this.description = description;
        this.moneyValue = moneyValue;
    }

    //metodo drop, take
}
