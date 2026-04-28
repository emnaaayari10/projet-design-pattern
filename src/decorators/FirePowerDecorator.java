package decorators;

import component.Mario;

public class FirePowerDecorator extends PowerUpDecorator {

    private Mario mario;


    public FirePowerDecorator(Mario mario) {
        super(mario);
        this.mario = mario;
        super.addPowerUp("Fire Power Up");
    }

    @Override
    public void attack() {
        mario.attack();
    }
}
