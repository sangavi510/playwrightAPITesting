package com.api.testing;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.HttpHeader;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

public class APITestingGET {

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
    public void  getRequest(){
       response = requestContext.get("https://gorest.co.in/public/v2/users");
        System.out.println("---Response status---");
       System.out.println(response.status());

       Assert.assertEquals(response.status(), 200);
        System.out.println("---Response status text---");
        System.out.println(response.statusText());
        Assert.assertEquals(response.statusText(), "OK");
        System.out.println("---Response body ---");
        System.out.println(response.body());
        System.out.println("---Response headers---");
        System.out.println(response.headers());
       Assert.assertEquals(response.headers().get("content-type"), "application/json; charset=utf-8");
        System.out.println("---Response URL---");
        System.out.println(response.url());
        System.out.println("---Response text---");
        System.out.println(response.text());

        //reposnse body to pretty text using jackson bind

        ObjectMapper mapper = new ObjectMapper();
        JsonNode jsonNode= mapper.readTree(response.body());
        System.out.println("---Response body in pretty text ---");
        System.out.println(jsonNode.toPrettyString());
    }

    @Test
    public void  getRequestWithQueryParam(){
        response=requestContext.get("https://gorest.co.in/public/v2/users",
                RequestOptions.create().setQueryParam("name","Shridevi Chaturvedi"));

        Assert.assertEquals(response.status(), 200);
        System.out.println("---Response status text---");
        System.out.println(response.statusText());
        Assert.assertEquals(response.statusText(), "OK");
        System.out.println("---Response body ---");
        System.out.println(response.body());

        System.out.println("---Response headers---");
        Map<String, String> headers = response.headers();
        headers.forEach((k,v)->System.out.println(k+" : "+v));
        System.out.println("---size of headers---"+headers.size());

        System.out.println("---Response headersArray---");
        List<HttpHeader> headersArray = response.headersArray();

        for (HttpHeader header : headersArray) {
            System.out.println(header.name + " : " + header.value);
        }
        System.out.println("size of headersArray---"+headersArray.size());
        Assert.assertEquals(headers.get("content-type"), "application/json; charset=utf-8");
        System.out.println("---Response URL---");
        System.out.println(response.url());
        System.out.println("---Response text---");
        System.out.println(response.text());

        ObjectMapper mapper = new ObjectMapper();
        JsonNode jsonNode= mapper.readTree(response.body());
        System.out.println("---Response body in pretty text ---");
        System.out.println(jsonNode.toPrettyString());

    }
    @AfterTest
    public void tearDown() {
        playwright.close();
    }
}
