package org.example;

import jakarta.persistence.*;

import java.util.Arrays;
import java.util.Date;

@Entity  //table mapping
@Table(name="student_address")  //table name
public class Address {

    @Id  //primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Autoincrement
    private int addressId;

    @Column(length = 50, name="STREET")  //c
    private String street;

    @Column(length = 100,name="CITY")
    private String city;

    @Column(name="is_open")
    private boolean is_open;

    @Transient
    private double x;

    @Column(name = "added_date")
    @Temporal(TemporalType.DATE)
    private Date date;

    @Lob
    private byte[] image;

    public Address(int addressId, String street, String city, boolean is_open, double x, Date date, byte[] image) {
        this.addressId = addressId;
        this.street = street;
        this.city = city;
        this.is_open = is_open;
        this.x = x;
        this.date = date;
        this.image = image;
    }

    public Address() {
    }

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public boolean isIs_open() {
        return is_open;
    }

    public void setIs_open(boolean is_open) {
        this.is_open = is_open;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    @Override
    public String toString() {
        return "Address{" +
                "addressId=" + addressId +
                ", street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", is_open=" + is_open +
                ", x=" + x +
                ", date=" + date +
                ", image=" + Arrays.toString(image) +
                '}';
    }
}
