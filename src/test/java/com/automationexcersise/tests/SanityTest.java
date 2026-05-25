package com.automationexcersise.tests;

import org.testng.annotations.Test;

import com.automationexcersise.base.BaseTest;

public class SanityTest extends BaseTest{
@Test
// Quick test to verify browser opens and URL loads correctly
public void appliocationLaunch(){
    // Get current URL from browser
    String currentUrl = driver.getCurrentUrl();
    // Print URL to console to verify
    System.out.println("Application URL : " + currentUrl);
    // Print title to console
    System.out.println("Page Title : "+ driver.getTitle());
    }
}
