package decorators;

import component.Mario;

public class SpeedBoostDecorator  extends PowerUpDecorator {

    private int duration;

    private Mario mario;


    public SpeedBoostDecorator(Mario mario, int duration) {
        super(mario);
        this.duration = duration;
        this.mario = mario;
        super.setSpeed(mario.getSpeed() * 2);
        super.addPowerUp("Speed Power Up");
    }

    @Override
    public void move() {
        duration--;
        mario.move();
    }
}
