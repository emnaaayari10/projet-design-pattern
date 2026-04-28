package component;

import interfaces.MarioState;
import interfaces.PowerUp;
import states.SmallMario;

import java.util.ArrayList;
import java.util.List;

public class Mario  {

    private MarioState state;
    private double speed = 1.0;
    private double strength = 1.0;
    private int health = 3;
    private List<String> activePowerUps = new ArrayList<>();


    public Mario() {
        this.state = new SmallMario(this);
    }

    public void changeState(MarioState state) {
        this.state = state;
    }

    public MarioState getState() {
        return state;
    }

    public void move() {
        state.move();
    }

    public void jump() {
        state.jump();
    }

    public void attack() {
        state.attack();
    }

    public void takeDamage() {
        state.takeDamage();
    }

    public void collectPowerUp(PowerUp powerUp) {
        state.collectPowerUp(powerUp);
    }

    public String getCurrentState() {
        return state.getCurrentState();
    }

    public double getSpeed() {
        return speed;
    }

    public double getStrength() {
        return strength;
    }

    public int getHealth() {
        return health;
    }

    public List<String> getActivePowerUps() {
        return activePowerUps;
    }

    public void setState(MarioState state) {
        this.state = state;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public void setStrength(double strength) {
        this.strength = strength;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void addPowerUp(String powerUp) {
        if (!activePowerUps.contains(powerUp)) {
            activePowerUps.add(powerUp);
        }
    }

    public void removePowerUp(String powerUp) {
        activePowerUps.remove(powerUp);
    }
}
