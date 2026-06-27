package HotelReservationSystem.Entity;

public class Reservations {

    private int reservation_id;

    private String guest_name;

    private int room_number;

    private String contact;

    public Reservations(String guest_name, int room_number, String contact) {
        //this.reservation_id = reservation_id;
        this.guest_name = guest_name;
        this.room_number = room_number;
        this.contact = contact;
    }

    public int getReservation_id() {
        return reservation_id;
    }

    public void setReservation_id(int reservation_id) {
        this.reservation_id = reservation_id;
    }

    public String getGuest_name() {
        return guest_name;
    }

    public void setGuest_name(String guest_name) {
        this.guest_name = guest_name;
    }

    public int getRoom_number() {
        return room_number;
    }

    public void setRoom_number(int room_number) {
        this.room_number = room_number;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return "Reservations{" +
                "reservation_id=" + reservation_id +
                ", guest_name='" + guest_name + '\'' +
                ", room_number=" + room_number +
                ", contact='" + contact + '\'' +
                '}';
    }
}
