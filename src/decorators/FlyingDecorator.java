package decorators;

import component.Mario;

public class FlyingDecorator extends PowerUpDecorator {

    private Mario mario;


    public FlyingDecorator(Mario mario) {
        super(mario);
        this.mario = mario;
        super.addPowerUp("Flying PowerUp");
    }

    @Override
    public void move() {
        mario.move();
    }
}
