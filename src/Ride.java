public class Ride {

    public static boolean showTrace = true;    // set to false to hide constructor lines

    private final String rider;
    private final int km;

    public Ride(String rider, int km) {
        this.rider = rider;
        this.km = km;
        if (showTrace) System.out.println("  [Ride] created for " + rider);
    }

    public String getRider() { return rider; }
    public int getKm()       { return km; }

    // Subclasses override these two methods
    public String getType() { return "Ride"; }
    public int fare()       { return 50 + 25 * km; }

    public void showReceipt() {
        System.out.println(getType() + " | " + rider + " | " + km + " km | Rs. " + fare());
    }
}
