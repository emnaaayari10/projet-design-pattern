package UI;

import component.Mario;

public class MarioUI {

    public static void displayStatus(Mario mario) {
        System.out.println("\n*** MARIO STATUS ***");
        System.out.println("Current State: " + mario.getState());
        System.out.println("Health: " + mario.getHealth());
        System.out.println("Speed: " + mario.getSpeed());
        System.out.println("Strength: " + mario.getStrength());
        System.out.println("Active Power-ups: " + mario.getActivePowerUps());
        System.out.println("*********************\n");
    }
}
