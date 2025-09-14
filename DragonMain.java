public class DragonMain {
    public static void main(String[] args) {
        Dragon d1 = new Dragon();
        Dragon d2 = new Dragon();

        d1.x = 0;
        d1.y = 0;
        d1.direction = 1;

        d2.x = 5;
        d2.y = 5;
        d2.direction = 2;

        d1.printStatus();
        d2.printStatus();

        d1.move(3);
        d1.printStatus();

        d2.changeDirection(3);
        d2.move(2);
        d2.printStatus();
    }
}
