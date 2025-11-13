package com.restassured.demo.models;

public class GetPlaceResponse {
    String accuracy;
    String name;
    String phone_number;
    String address;
    String types;
    String website;
    String language;
    ResponseLocation location;

    public String getAccuracy() {
        return accuracy;
    }

    public String getName() {
        return name;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public String getAddress() {
        return address;
    }

    public String getTypes() {
        return types;
    }

    public String getWebsite() {
        return website;
    }

    public String getLanguage() {
        return language;
    }

    public ResponseLocation getLocation() {
        return location;
    }
}
