public class Main {
    public static void main(String[] args) {
        Reservation reservation = new Reservation.Builder("R001", "Yerkin Yerassyl", "KC123")
                .seatNumber("12A")
                .extraBaggage(true)
                .mealPreference("Standard")
                .build();

        Reservation reservation1 = new Reservation.Builder("R002", "Abdrasilova Aigul", "KC123")
                .seatNumber("12B")
                .extraBaggage(false)
                .mealPreference("Vegetarian")
                .build();

        System.out.println(reservation);
        System.out.println(reservation1);
    }
}
