package com.restassured.demo.models;

public class AddPlaceResponse {
    String status;
    String place_id;
    String scope;
    String reference;
    String id;

    public String getStatus() {
        return status;
    }

    public String getPlace_id() {
        return place_id;
    }

    public String getScope() {
        return scope;
    }

    public String getReference() {
        return reference;
    }

    public String getId() {
        return id;
    }
}
