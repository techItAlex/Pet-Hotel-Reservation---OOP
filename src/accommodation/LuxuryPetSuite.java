package accommodation;

public class LuxuryPetSuite extends BaseAccommodation {
    private static final double RATE_PER_DAY = 1200.0;
    private final String[] amenities = {"Premium bedding", "Daily grooming", "Extra playtime"};

    public LuxuryPetSuite(String roomNumber) {
        super(roomNumber, "Luxury Pet Suite");
    }

    public String[] getAmenities() {
        return amenities.clone();
    }

    @Override
    public double computeCost(int days) {
        return RATE_PER_DAY * days;
    }
}

