package com.restassured.demo.tests;

import com.restassured.demo.models.GetPlaceResponse;
import com.restassured.demo.models.ResponseLocation;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetPlaceAPITest {
    @Test(dependsOnMethods = "com.restassured.demo.tests.AddPlaceAPITest.AddPlace")
    public void GetPlaceAPI() {

        String placeID = AddPlaceAPITest.placeID;

        RequestSpecification getReq = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addQueryParam("key", "qaclick123")
                .addQueryParam("place_id", placeID).build();

        GetPlaceResponse GetRes = given().spec(getReq)
                .when().get("maps/api/place/get/json")
                .then().statusCode(200)
                .extract().as(GetPlaceResponse.class);

        double Lat = GetRes.getLocation().getLatitude();
        double Lng = GetRes.getLocation().getLongitude();
        String Accuracy = GetRes.getAccuracy();
        String Name = GetRes.getName();
        String PhoneNumber = GetRes.getPhone_number();
        String Type = GetRes.getTypes();
        String Address = GetRes.getAddress();
        String WebSite = GetRes.getWebsite();
        String Language = GetRes.getLanguage();

        Assert.assertEquals(Lat, -38.383494);
        Assert.assertEquals(Lng, 33.427362);
        Assert.assertEquals(Accuracy, "30");
        Assert.assertEquals(Name, "John");
        Assert.assertEquals(PhoneNumber, "(+91) 983 893 3937");
        Assert.assertEquals(Type, "shoe park,shop");
        Assert.assertEquals(WebSite, "www.rahul.com");
        Assert.assertEquals(Language, "English");

        System.out.println("Get Place API Response validated successfully");


    }
}
