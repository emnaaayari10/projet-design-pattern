package decorators;

import component.Mario;

public class DoubleJumpDecorator  extends PowerUpDecorator {

    private Mario mario;


    public DoubleJumpDecorator(Mario mario) {
        super(mario);
        this.mario = mario;
        super.addPowerUp("DoubleJump");
    }

    @Override
    public void jump() {
        mario.jump();
    }
}
