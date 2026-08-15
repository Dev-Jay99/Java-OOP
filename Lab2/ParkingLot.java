class ParkingLot {
    private int twoWheelers, fourWheelers;
    private final int twoCap, fourCap;
    private static long revenue = 0;

    public ParkingLot(int twoCap, int fourCap) {
        this.twoCap = twoCap;
        this.fourCap = fourCap;
    }

    public boolean park(String type) {
        if (type.equalsIgnoreCase("two")) {
            if (twoWheelers < twoCap) {
                twoWheelers++;
                revenue += 20;
                return true;
            } else {
                System.out.println("Full");
                return false;
            }
        } else if (type.equalsIgnoreCase("four")) {
            if (fourWheelers < fourCap) {
                fourWheelers++;
                revenue += 40;
                return true;
            } else {
                System.out.println("Full");
                return false;
            }
        } else {
            System.out.println("Invalid vehicle type");
            return false;
        }
    }

    public void leave(String type) {
        if (type.equalsIgnoreCase("two")) {
            if (twoWheelers > 0) {
                twoWheelers--;
            }
        } else if (type.equalsIgnoreCase("four")) {
            if (fourWheelers > 0) {
                fourWheelers--;
            }
        } else {
            System.out.println("Invalid vehicle type");
        }
    }

    public void printStatus() {
        System.out.println("Two-wheelers parked: " + twoWheelers);
        System.out.println("Four-wheelers parked: " + fourWheelers);
        System.out.println("Revenue: " + revenue);
    }

    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(2, 2);

        System.out.println("Park two: " + lot.park("two"));
        System.out.println("Park two: " + lot.park("four"));
        System.out.println("Park four: " + lot.park("four"));
        System.out.println("Park four: " + lot.park("four"));
        System.out.println("Park two: " + lot.park("two"));
        System.out.println("Park four: " + lot.park("four"));

        lot.leave("two");
        lot.leave("four");

        lot.printStatus();
    }
}