package states;

import interfaces.MarioState;
import interfaces.PowerUp;
import component.Mario;

public class SmallMario extends MarioState {

    private Mario mario;

    public SmallMario(Mario mario) {
        super(mario);
        this.mario = mario;
    }

    @Override
    public void move() {
        System.out.println( getCurrentState() + " is moving");
    }

    @Override
    public void jump() {
        System.out.println(getCurrentState() +" jumps");
    }

    @Override
    public void attack() {
        System.out.println(getCurrentState() +" attack");
    }

    @Override
    public void takeDamage() {
        System.out.println("Small Mario is dead");
    }

    @Override
    public void collectPowerUp(PowerUp powerUp) {
        powerUp.apply(mario);
    }

    @Override
    public String getCurrentState() {
        return "Small Mario";
    }
}
