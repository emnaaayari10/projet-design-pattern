package decorators;

import component.Mario;
import interfaces.PowerUp;

public abstract class PowerUpDecorator extends Mario {

    private Mario mario;

    public PowerUpDecorator(Mario mario) {
        this.mario = mario;
    }

    public void move() {
        mario.move();
    }

    public void jump() {
        mario.jump();
    }

    public void attack() {
        mario.attack();
    }

    public void takeDamage() {
        mario.takeDamage();
    }

    public void collectPowerUp(PowerUp powerUp) {
        mario.collectPowerUp(powerUp);
    }

    public String getCurrentState() {
        return mario.getCurrentState();
    }
}
