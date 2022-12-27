package com.automation.test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    @AfterMethod
    public void cleanUp() {
        System.out.println("Close Browser");
        System.out.println("Close Database Connection");
    }

    @BeforeMethod
    public void setUp() {
        System.out.println("Open Browser");
        System.out.println("Open Database Connection");
    }

    @Test(groups = "smoke test")
    public void verifyLoginSuccessful() {
        System.out.println("Open Website");
        System.out.println("Do login");
        System.out.println("Verify Login successful");
    }

    @Test(groups = "regration test")
    public void secondTest() {
        System.out.println("Second Test");
    }

    @Test
    public void thirdTest() {
        System.out.println("Third Test");
    }

}