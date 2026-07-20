class CinemaShow {
    private String title;
    private int seatsAvailable;
    private final int capacity;
    private static int totalBooked = 0;

    public CinemaShow(String title, int capacity) {
        this.title = title;
        this.capacity = capacity;
        seatsAvailable = capacity;
    }

    public CinemaShow(String title) {
        this(title, 100);
    }

    public boolean book(int n) {
        if (n <= seatsAvailable) {
            seatsAvailable = seatsAvailable - n;
            totalBooked = totalBooked + n;
            return true;
        } else {
            return false;
        }
    }

    public void cancel(int n) {
        if (seatsAvailable + n <= capacity) {
            seatsAvailable = seatsAvailable + n;
        } else {
            seatsAvailable = capacity;
        }
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    public static int getTotalBooked() {
        return totalBooked;
    }

    public static void main(String[] args) {
        CinemaShow show = new CinemaShow("Avengers End Game", 50);

        System.out.println("Book 10: " + show.book(10));
        System.out.println("Seats after booking: " + show.getSeatsAvailable());

        System.out.println("Book 25: " + show.book(25));
        System.out.println("Seats after booking: " + show.getSeatsAvailable());

        System.out.println("Book 9: " + show.book(9));
        System.out.println("Seats after booking: " + show.getSeatsAvailable());

        show.cancel(5);
        System.out.println("Seats after cancel: " + show.getSeatsAvailable());

        System.out.println("Total booked: " + CinemaShow.getTotalBooked());
    }
}