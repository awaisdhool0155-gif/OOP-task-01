public class BikeRide extends Ride {               // hierarchical: child 1 of Ride

    public BikeRide(String rider, int km) {
        super(rider, km);
        if (showTrace) System.out.println("  [BikeRide] helmet ready");
    }

    public void offerHelmet() {                    // only BikeRide has this
        System.out.println("Helmet offered to " + getRider());
    }

    @Override
    public String getType() { return "Bike"; }

    @Override
    public int fare() { return 20 + 12 * getKm(); }
}
