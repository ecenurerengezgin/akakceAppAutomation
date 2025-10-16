package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;


import utils.ElementHelper;



public class HomePage {

    AppiumDriver appiumDriver;
    ElementHelper elementHelper;


    private static final By SEARCH_TEXT = By.id("com.akakce.akakce:id/searchTextView");

    public HomePage(AppiumDriver appiumDriver){
        this.appiumDriver=appiumDriver;
        this.elementHelper= new ElementHelper(appiumDriver);

    }


    public void productSearch(String text){
        elementHelper.clickElement(SEARCH_TEXT);
        elementHelper.sendKeysToElements(SEARCH_TEXT,1,text);
    }

}
