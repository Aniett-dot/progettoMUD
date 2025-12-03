package com.generation.hufflepuff.mud;

public class Consumable extends Item {
    protected int amountInInventory; //cambia tra cibo e pozioni, non nel costruttore perché dovrei inizializzarlo
    public Consumable(String name, String description, int moneyValue) {
        super(name, description, moneyValue);
    }

    //cibi, pozioni per buff
    //metodo use
}
