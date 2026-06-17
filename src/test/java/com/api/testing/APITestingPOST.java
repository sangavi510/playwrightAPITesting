package com.api.testing;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class APITestingPOST {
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
    public void APITestingPOST() {

        HashMap<String, Object> data = new HashMap<>();
        data.put("name","playwright Automation with Java");
        data.put("isbn","ztba");
        data.put("aisle","20");
        data.put("author","sangavi123");

        response = requestContext.post("http://216.10.245.166/Library/Addbook.php",
                RequestOptions.create()
                        .setHeader("Content-Type", "application/json")
                        .setData(data));

        System.out.println("---Response status code---");
        System.out.println(response.status());
        System.out.println("---Response status text---");
        System.out.println(response.statusText());
        //Assert.assertEquals(response.statusText(), "Created");
        System.out.println("---Response text ---");
        System.out.println(response.text());

        //get response to verify

        APIResponse getresponse1 = requestContext.get("http://216.10.245.166/Library/Addbook.php"
        ,RequestOptions.create()
                        .setQueryParam("isbn","ztba"));
        System.out.println("---Get Response status code---");
        System.out.println(getresponse1.status());
        System.out.println("---Get Response status text---");
        System.out.println(getresponse1.statusText());



    }


    @Test
    public void APITestingPOSTWithJsonFile() throws IOException {

        byte[] jsonData = null;
        File file = new File("./src/main/resources/data/requestFile.json");
        jsonData = Files.readAllBytes(file.toPath());

        response = requestContext.post("http://216.10.245.166/Library/Addbook.php",
                RequestOptions.create()
                        .setHeader("Content-Type", "application/json")
                        .setData(jsonData));

        System.out.println("---Response status code---");
        System.out.println(response.status());
        System.out.println("---Response status text---");
        System.out.println(response.statusText());
        //Assert.assertEquals(response.statusText(), "Created");
        System.out.println("---Response text ---");
        System.out.println(response.text());

        //get response to verify

        APIResponse getresponse1 = requestContext.get("http://216.10.245.166/Library/Addbook.php"
                ,RequestOptions.create()
                        .setQueryParam("isbn","abcde"));
        System.out.println("---Get Response status code---");
        System.out.println(getresponse1.status());
        System.out.println("---Get Response status text---");
        System.out.println(getresponse1.statusText());



    }


    @Test
    public void APITestingPOST1() {

        Map<String, Object> location = new HashMap<>();
        location.put("lat", -38.383494);
        location.put("lng", 33.427362);

        List<String> types = new ArrayList<>();
        types.add("shoe park");
        types.add("shop");

        Map<String, Object> data = new HashMap<>();
        data.put("location", location);
        data.put("accuracy", 50);
        data.put("name", "Frontline house");
        data.put("phone_number", "(+91) 983 893 3937");
        data.put("address", "29, side layout, cohen 09");
        data.put("types", types);
        data.put("website", "http://google.com");
        data.put("language", "French-IN");


        response = requestContext.post("https://rahulshettyacademy.com/maps/api/place/add/json",
                RequestOptions.create()
                        .setQueryParam("key","qaclick123")
                        .setHeader("Content-Type", "application/json")
                        .setData(data));

        System.out.println("---Response status code---");
        System.out.println(response.status());
        System.out.println("---Response status text---");
        System.out.println(response.statusText());
        System.out.println("---Response text ---");
        System.out.println(response.text());

        ObjectMapper mapper = new ObjectMapper();
        JsonNode jsonNode= mapper.readTree(response.body());
        System.out.println("---Response body in pretty text ---");
        System.out.println(jsonNode.toPrettyString());

    }

    @AfterTest
    public void tearDown()
    {
        playwright.close();
    }
}
