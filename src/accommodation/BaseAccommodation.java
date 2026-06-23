package accommodation;

public abstract class BaseAccommodation {
    private final String roomNumber;
    private final String bookingType;

    protected BaseAccommodation(String roomNumber, String bookingType) {
        this.roomNumber = roomNumber;
        this.bookingType = bookingType;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getBookingType() {
        return bookingType;
    }

    public String getRoomSummary() {
        return bookingType + " - Room " + roomNumber;
    }

    public abstract double computeCost(int days);
}

