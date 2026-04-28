package interfaces;

import component.Mario;

public abstract class MarioState {
    Mario mario;

   public MarioState(Mario mario) {
        this.mario = mario;
    }

    public abstract void move();
    public abstract void jump();
    public abstract void attack();
    public abstract void takeDamage();
    public abstract void collectPowerUp(PowerUp powerUp);
    public abstract String getCurrentState();
}
