package com.restassured.demo.tests;

import com.restassured.demo.models.AddPlaceRequest;
import com.restassured.demo.models.AddPlaceResponse;
import com.restassured.demo.models.Location;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.*;

public class AddPlaceAPITest {
    public static String placeID;

    @Test
    public void AddPlace() {

        RequestSpecification add = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON)
                .build();

        AddPlaceRequest AddReq = new AddPlaceRequest();
        AddReq.setAccuracy("30");
        AddReq.setName("John");
        AddReq.setPhone_number("(+91) 983 893 3937");
        AddReq.setWebsite("www.rahul.com");
        AddReq.setLanguage("English");
        List<String> myList = new ArrayList<String>();
        myList.add("shoe park");
        myList.add("shop");
        AddReq.setTypes(myList);
        Location l = new Location();
        l.setLat(-38.383494);
        l.setLng(33.427362);

        AddReq.setLocation(l);
        AddPlaceResponse res = given().spec(add)
                .queryParam("key", "qaclick123")
                .body(AddReq).when().post("maps/api/place/add/json")
                .then().statusCode(200).extract().response()
                .as(AddPlaceResponse.class);
        placeID = res.getPlace_id();
        String Status = res.getStatus();
        String Scope = res.getScope();
        String Id = res.getId();

        Assert.assertEquals(Status, "OK");
        Assert.assertEquals(Scope, "APP");
        System.out.println("Response values are validated successfully");


    }
}
