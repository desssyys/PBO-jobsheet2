public class Dragon {
    int x;
    int y;
    int direction;

    public void changeDirection(int newDirection){
        if (newDirection >= 1 && newDirection <= 4) {
            direction = newDirection;
        } else {
            System.out.println("Arah tidak valid! (1=atas, 2=kanan, 3=bawah, 4=kiri)");
        }
    }

    public void move(int steps){
        if (direction == 1) {
            y += steps;
        } else if (direction == 2) {
            x += steps;
        } else if (direction == 3) {
            y -= steps;
        } else if (direction == 4) {
            x -= steps;
        }
    }

    public void printStatus() {
        String arah = "";
        if (direction == 1) arah = "Atas"; 
        else if (direction == 2) arah = "Kanan";
        else if (direction == 3) arah = "Bawah";
        else if (direction == 4) arah = "Kiri";

         System.out.println("Posisi Dragon: (" + x + ", " + y + ") | Arah: " + arah);
    }
}
