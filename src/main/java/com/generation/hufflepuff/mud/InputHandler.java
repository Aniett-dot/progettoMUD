package com.generation.hufflepuff.mud;

import java.util.Scanner;

public class InputHandler {
    static private Player p;
    static Scanner scanner = new Scanner(System.in);

    public InputHandler(Player p){
        this.p = p; //inizializzato per avere un player solo nel selectPlayerAction
    }

    public static String readInput(){
        System.out.print("-> "); //solo decorazione, far capire che è il momento di mettere input
        return scanner.nextLine();
    }

    //diversi input
    public static void selectPlayerAction(String input){
        String[] splitInput = input.split(" ");
        //divide la stringa inserita in input in stringhe ogni volta che riconosce uno spazio
        switch (splitInput[0].toUpperCase()){
            case "M":  //m di move
                p.changeRoom(splitInput[1].toUpperCase());
        }


    }
}
