package com.generation.hufflepuff.mud;

public interface WeaponBuilder {

    default Weapon createSword(){
        return new Weapon("Spada", "Una spada molto figa", 10, 3, 100, 10);
    }

    default Weapon createMace(){
        return new Weapon("Mazza", "Una mazza gigantesca", 10, 5, 100, 13);
    }
}
