// Bolt at (5, 7) facing north
// Bolt at (-5, 7) facing west
// 12
// 17

public class TestRobot {
    public static void main(String args[]) {
        Robot r = new Robot("Bolt", 2, 3);
        r.forward(4);
        r.turnRight();
        r.forward(3);
        r.turnRight();
        r.turnRight();
        r.turnRight();
        System.out.println(r);
        r.turnLeft();
        r.forward(10);
        Robot s = new Robot("Volt", 0, 0);
        System.out.println(r);
        System.out.println(r.distanceTo(s));
        System.out.println(r.getDistanceTravelled());
        
        moveTo(r, -4, 7);
        System.out.println(r);
        
        moveTo(r, 0, 0);
        System.out.println(r);
        
        int i = 1;
        while(s.distanceTo(r) <= 20){
			s.forward(i);
			s.turnRight();
			i++;
		}
		System.out.println(s);
		System.out.println("Moves: " + (i - 1));
		System.out.println(s.getDistanceTravelled());
    }
    public static void moveTo(Robot r, int targetX, int targetY) {
        if (targetX > r.getX()) {
            rotateTo(r, "E");
            r.forward(targetX - r.getX());
        }

        if (targetX < r.getX()) {
            rotateTo(r, "W");
            r.forward(r.getX() - targetX);
        }
        if (targetY > r.getY()) {
            rotateTo(r, "N");
            r.forward(targetY - r.getY());
        }
        if (targetY < r.getY()) {
            rotateTo(r, "S");
            r.forward(r.getY() - targetY);
        }
    }

    public static void rotateTo(Robot r, String d) {
        while (!r.getHeading().equals(d)) {
            r.turnRight();
        }
    }
}
