package com.sbsolutions.square.models;

public class LocationData {
    private String locationId;
    private String name;
    private String address;
    private String timezone;
    private String phoneNumber;

    public LocationData(String locationId, String name, String address, String timezone, String phoneNumber) {
        this.locationId = locationId;
        this.name = name;
        this.address = address;
        this.timezone = timezone;
        this.phoneNumber = phoneNumber;
    }

    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "LocationData{" +
                "locationId='" + locationId + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", timezone='" + timezone + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
