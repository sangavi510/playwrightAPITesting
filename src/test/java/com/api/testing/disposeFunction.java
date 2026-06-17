package com.api.testing;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class disposeFunction {

    Playwright playwright;
    APIRequest request;
    APIRequestContext  requestContext;
    APIResponse response;
    @BeforeTest
    public void setUp() {
        playwright = Playwright.create();
        request = playwright.request();
        requestContext = request.newContext();

    }

    @Test
    public void disposeFunction() {
        response = requestContext.get("https://gorest.co.in/public/v2/users",
                RequestOptions.create().setQueryParam("name", "Shridevi Chaturvedi"));
        System.out.println("--Response text before dispose---");
        System.out.println(response.text());
        response.dispose();

        //response.dispose only clears body not status,url,etc
        System.out.println(response.status());
        System.out.println(response.statusText());
        System.out.println("--Response text after dispose---");

        System.out.println(response.text());
    }
    @Test
    public void disposeFunctionAtRequestContext() {
        response = requestContext.get("https://gorest.co.in/public/v2/users",
                RequestOptions.create().setQueryParam("name", "Shridevi Chaturvedi"));
        System.out.println("--Response text before dispose---");
        System.out.println(response.text());
        //dispose can be done at requestContext level as well
        requestContext.dispose();
        System.out.println(response.status());
        System.out.println(response.statusText());
        System.out.println("--Response text after dispose---");
        System.out.println(response.text());


    }
    @AfterTest
    public void tearDown() {
        playwright.close();
    }
}
