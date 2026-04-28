package decorators;

import component.Mario;

public class SuperPowerDecorator extends PowerUpDecorator {

    public SuperPowerDecorator(Mario mario) {
        super(mario);
        super.setHealth(mario.getHealth() + 1);
        super.setStrength(mario.getStrength() * 2);
        super.addPowerUp("Super Power Up");
    }
}
