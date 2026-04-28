package decorators;

import component.Mario;

public class IcePowerDecorator  extends PowerUpDecorator {

    private Mario mario;

    public IcePowerDecorator(Mario mario) {
        super(mario);
        this.mario = mario;
        super.addPowerUp("Ice Power Up");
    }


    @Override
    public void attack() {
        mario.attack();
    }
}
