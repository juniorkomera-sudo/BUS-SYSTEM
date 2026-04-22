package corestructure;

public class Passenger {
    private String id, name, phone, email;

    public Passenger(String id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    @Override
    public String toString() {
        return name + " (" + id + ")";
    }


}