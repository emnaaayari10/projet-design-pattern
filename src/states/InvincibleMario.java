package states;

import component.Mario;
import interfaces.MarioState;
import interfaces.PowerUp;

public class InvincibleMario extends MarioState {

    private final Mario mario;
    private final MarioState previousState;
    private int duration; // Duration in frames or seconds

    public InvincibleMario(Mario mario, MarioState previousState, int duration) {
        super(mario);
        this.mario = mario;
        this.previousState = previousState;
        this.duration = duration;
    }

    @Override
    public void move() {
        System.out.println( getCurrentState() + " is moving");
        duration--;
        if (duration <= 0) {
            mario.setState(previousState);
        }
    }

    @Override
    public void jump() {
        System.out.println(getCurrentState() +" jumps");
        duration--;
        if (duration <= 0) {
            mario.setState(previousState);
        }
    }

    @Override
    public void attack() {
        System.out.println(getCurrentState() +" attacks");
        duration--;
        if (duration <= 0) {
            mario.setState(previousState);
        }
    }

    @Override
    public void takeDamage() {
        System.out.println("Invincible Mario is unstoppable");
    }

    @Override
    public void collectPowerUp(PowerUp powerUp) {
        powerUp.apply(mario);
    }

    @Override
    public String getCurrentState() {
        return "Invincible Mario";
    }
}
