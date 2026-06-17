package com.api.testing;

import com.data.User;
import com.data.UserClassWithLombok;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.nio.file.Files;

public class APITestingWithPOJOClass {

    Playwright playwright;
    APIRequest request;
    APIRequestContext requestContext;
    APIResponse response;
    @BeforeTest
    public void setUp() {
        playwright = Playwright.create();
        request = playwright.request();
        requestContext = request.newContext();

    }
@Test
public void testAPITestingWithPOJOClass() {
    User userObj = new User("playwright Automation 510", "xacvass", 67, "sanguu");

    response = requestContext.post("http://216.10.245.166/Library/Addbook.php",
            RequestOptions.create()
                    .setHeader("Content-Type", "application/json")
                    .setData(userObj));

    System.out.println("---Response status code---");
    System.out.println(response.status());
    System.out.println("---Response status text---");
    System.out.println(response.statusText());
    //Assert.assertEquals(response.statusText(), "Created");
    System.out.println("---Response text ---");
    System.out.println(response.text());
    String responseText = response.text();
    //Deserialization
    ObjectMapper objectMapper = new ObjectMapper();
    User resUser = objectMapper.readValue(responseText, User.class);

    System.out.println(resUser.getID());

}

    @Test
    public void testAPITestingWithPOJOLombokClass() {
        UserClassWithLombok userObj = UserClassWithLombok.builder()
                .name("playwright Automation 510")
                .isbn("xacvass")
                .aisle(54)
                .author("sanguu")
                .build();


        response = requestContext.post("http://216.10.245.166/Library/Addbook.php",
                RequestOptions.create()
                        .setHeader("Content-Type", "application/json")
                        .setData(userObj));

        System.out.println("---Response status code---");
        System.out.println(response.status());
        System.out.println("---Response status text---");
        System.out.println(response.statusText());
        //Assert.assertEquals(response.statusText(), "Created");
        System.out.println("---Response text ---");
        System.out.println(response.text());
        String responseText = response.text();
        //Deserialization
        ObjectMapper objectMapper = new ObjectMapper();
        UserClassWithLombok resUser = objectMapper.readValue(responseText, UserClassWithLombok.class);

        System.out.println(resUser.getID());

    }
    @AfterTest
    public void tearDown()
    {
        playwright.close();
    }
}
