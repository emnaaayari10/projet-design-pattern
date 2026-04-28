import UI.MarioUI;
import component.Mario;
import decorators.ShieldDecorator;
import decorators.SpeedBoostDecorator;

public class Main {
    public static void main(String[] args) {


        Mario mario = new Mario();

        mario = new SpeedBoostDecorator(mario, 10);
        MarioUI.displayStatus(mario);

        mario = new ShieldDecorator(mario);
        MarioUI.displayStatus(mario);

        mario.move();
        mario.jump();
        mario.attack();


        MarioUI.displayStatus(mario);
    }
}