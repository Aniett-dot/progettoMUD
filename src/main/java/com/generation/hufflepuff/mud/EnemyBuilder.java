package com.generation.hufflepuff.mud;

public interface EnemyBuilder {

    default Enemy createWolf(){
        return new Enemy("Lupo", "Molto grande e morbido", 100, 6, 10, 100);
    }

    default Enemy createBandit(){
        return new Enemy("Bandito", "Senza un occhio e sembra avere cattive intenzioni", 130, 10, 10, 90);
    }

    default Enemy createAssassin(){
        if (Math.random()<0.01){
            return new Enemy("Velociraptor","Roaaaaaaaaaar ha delle nike, guarda quanto e' fresco",300,70, 15, 5000);
        }
        return new Enemy("Assassino","Ha una lama celata e delle nike, guarda quanto e' fresco",90,15,8,200);
    }


}
