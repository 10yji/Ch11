public class RobotDriver {
    public static void main(String[] args) {
        System.out.println(B2b());
        Robot robot1 = new Robot("hi", 1, 1);
        Robot robot2 = new Robot("hey", -4, 7);
        Robot robot3 = new Robot("origin", 0, 0);
        moveTo(robot1, -4, 7);
        System.out.println(robot1.sameSpot(robot2));
        moveTo(robot1, 0, 0);
        System.out.println(robot1.sameSpot(robot3));
        System.out.println(B2d());
    }

    public static String B2b() {
        Robot r = new Robot("Pingu", 0, 0);
        for (int i = 0; i < 4; i++) {
            r.forward(5);
            r.turnRight();
        }
        return r.toString() + r.getDistanceTravelled();
    }

    public static void moveTo(Robot r, int targetX, int targetY) {
        while (r.getX() != targetX) {
            if (r.getX() < targetX) {
                while (!r.getHeading().equals("E")) {
                    r.turnRight();
                }
                r.forward(1);
            } else {
                while (!r.getHeading().equals("W")) {
                    r.turnRight();
                }
                r.forward(1);
            }
        }
        while (r.getY() != targetY) {
            if (r.getY() < targetY) {
                while (!r.getHeading().equals("N")) {
                    r.turnRight();
                }
                r.forward(1);
            } else {
                while (!r.getHeading().equals("S")) {
                    r.turnRight();
                }
                r.forward(1);
            }
        }
    }

    public static String B2d() {
        Robot robot = new Robot("Pingu", 0, 0);
        int go = 1;
        int numMoves=0;
        while (robot.getDistanceTravelled() <= 20) {
            robot.forward(go);
            robot.turnRight();
            go++;
            numMoves++;
        }
        return robot.toString() + ", moves made: " + numMoves +", distance travelled: " + robot.getDistanceTravelled();

    }
}
