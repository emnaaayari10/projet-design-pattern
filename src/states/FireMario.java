package states;

import component.Mario;
import interfaces.MarioState;
import interfaces.PowerUp;

public class FireMario extends MarioState {

    private final Mario mario;

    public FireMario(Mario mario) {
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
        System.out.println(getCurrentState() +" throws fire");
    }

    @Override
    public void takeDamage() {
        System.out.println(getCurrentState() +" takes damage");
        mario.setState(new SmallMario(mario));
    }

    @Override
    public void collectPowerUp(PowerUp powerUp) {
        powerUp.apply(mario);
    }

    @Override
    public String getCurrentState() {
        return "Fire Mario";
    }
}
