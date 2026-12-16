 class CarRide extends Ride {                // hierarchical: child 2 of Ride

    private final int seats;

    public CarRide(String rider, int km, int seats) {
        super(rider, km);
        this.seats = seats;
        if (showTrace) System.out.println("  [CarRide] seats: " + seats);
    }

    public int getSeats() { return seats; }        // only CarRide (and its children) have this

    @Override
    public String getType() { return "Car"; }

    @Override
    public int fare() { return 80 + 35 * getKm(); }
}
