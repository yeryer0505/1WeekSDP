public class Reservation {
    private final String reservationId;
    private final String passengerName;
    private final String flightNumber;
    private final String seatNumber;
    private final boolean extraBaggage;
    private final String mealPreference;

    private Reservation(Builder builder) {
        this.reservationId = builder.reservationId;
        this.passengerName = builder.passengerName;
        this.flightNumber = builder.flightNumber;
        this.seatNumber = builder.seatNumber;
        this.extraBaggage = builder.extraBaggage;
        this.mealPreference = builder.mealPreference;
    }

    @Override
    public String toString() {
        return "Reservation " + reservationId +
                " | Passenger: " + passengerName +
                " | Flight: " + flightNumber +
                " | Seat: " + seatNumber +
                " | Meal: " + mealPreference +
                " | Extra baggage: " + (extraBaggage ? "Yes" : "No");
    }

    // === Builder ===
    public static class Builder {
        private String reservationId;
        private String passengerName;
        private String flightNumber;

        private String seatNumber = "Unassigned";
        private boolean extraBaggage = false;
        private String mealPreference = "Standard";

        public Builder(String reservationId, String passengerName, String flightNumber) {
            this.reservationId = reservationId;
            this.passengerName = passengerName;
            this.flightNumber = flightNumber;
        }

        public Builder seatNumber(String seatNumber) {
            this.seatNumber = seatNumber;
            return this;
        }

        public Builder extraBaggage(boolean extraBaggage) {
            this.extraBaggage = extraBaggage;
            return this;
        }

        public Builder mealPreference(String mealPreference) {
            this.mealPreference = mealPreference;
            return this;
        }

        public Reservation build() {
            return new Reservation(this);
        }
    }
}
