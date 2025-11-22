package pkg29076.q4;

import pkg29076.entit.Entity;

public class Hotel extends Entity {
    private String hotelName, address, email;
    private String phone;

    public Hotel() {
    }

    public Hotel(int id, String c, String u, String n, String a, String p, String e) {
        super(id, c, u);
        setHotelName(n);
        setAddress(a);
        setHotelPhone(p);
        setHotelEmail(e);
    }

    public void setHotelName(String name) {
        this.hotelName = name;
    }

    public String getHotelName() {
        return this.hotelName;
    }

    public void setAddress(String a) {
        this.address = a;
    }

    public String getAddress() {
        return this.address;
    }

    public void setHotelPhone(String p) {
        if (digCount(p) == 10)
            this.phone = p;
    }

    public String getHotelPhone() {
        return this.phone;
    }

    public void setHotelEmail(String e) {
        if (e.endsWith("@gmail.com"))
            this.email = e;
    }

    public String getHotelEmail() {
        return this.email;
    }
}