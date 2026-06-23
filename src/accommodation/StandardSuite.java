package accommodation;

public class StandardSuite extends BaseAccommodation {
    private static final double RATE_PER_DAY = 500.0;

    public StandardSuite(String roomNumber) {
        super(roomNumber, "Standard Suite");
    }

    @Override
    public double computeCost(int days) {
        return RATE_PER_DAY * days;
    }
}

