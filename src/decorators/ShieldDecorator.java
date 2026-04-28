package decorators;

import component.Mario;

public class ShieldDecorator extends PowerUpDecorator {

    private Mario mario;

    public ShieldDecorator(Mario mario) {
        super(mario);
        super.addPowerUp("Shield PowerUp");
    }

    @Override
    public void takeDamage() {
        mario.removePowerUp("Shield PowerUp");
    }
}
