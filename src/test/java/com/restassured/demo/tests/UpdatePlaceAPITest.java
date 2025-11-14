package com.restassured.demo.tests;

import com.restassured.demo.models.UpdatePlaceRequest;
import com.restassured.demo.models.UpdatePlaceResponse;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;


public class UpdatePlaceAPITest {

    @Test(dependsOnMethods = "com.restassured.demo.tests.AddPlaceAPITest.AddPlace")
    public void updatePlace() {
        String placeID = AddPlaceAPITest.placeID;
        RequestSpecification req = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON)
                .addQueryParam("key", "qaclick123")
                .addQueryParam("place_id", placeID).build();


        UpdatePlaceRequest updateRes = new UpdatePlaceRequest();
        updateRes.setPlace_id(placeID);
        updateRes.setKey("qaclick123");
        updateRes.setAddress("82 winter walk, USA");
        UpdatePlaceResponse res = given().spec(req).body(updateRes)
                .when().put("maps/api/place/update/json")
                .then().statusCode(200).extract().as(UpdatePlaceResponse.class);

        String msg = res.getMsg();
        Assert.assertEquals(msg, "Address successfully updated");
        System.out.println("Update API response validated successfully");

    }
}