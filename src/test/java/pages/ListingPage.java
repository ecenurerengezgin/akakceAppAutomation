package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.ElementHelper;

public class ListingPage {
    AppiumDriver appiumDriver;
    ElementHelper elementHelper;


    private static final By FILTER_BUTTON = By.id("com.akakce.akakce:id/filterArea");


    private static final By SORT_BUTTON = By.id("com.akakce.akakce:id/sortArea");

    private static final By SORT_TEXT_CHECKBOX = By.id("com.akakce.akakce:id/sort_name");
    private static final By PRODUCT_CARD = By.xpath("//android.widget.TextView[@resource-id='com.akakce.akakce:id/name']");


    private static final By PRODUCT_DETAIL_GO_BUTTON = By.id("com.akakce.akakce:id/detailBtnLayout");

     public ListingPage(AppiumDriver appiumDriver){
        this.appiumDriver=appiumDriver;
        this.elementHelper= new ElementHelper(appiumDriver);

    }

    public void scrollFilterText(String text){
        elementHelper.scrollElement(text);

    }

    public void filterButtonClick(String text){
         By elementValue = By.id("com.akakce.akakce:id/"+ text);
        elementHelper.clickElement(elementValue);
    }

    public void text(String text){
         elementHelper.getTextElement(FILTER_BUTTON);
    }


    public void setSortButton(){
        elementHelper.clickElement(SORT_BUTTON);
    }

    public void setSortTextCheckbox(String text){
        elementHelper.clickTextElements(SORT_TEXT_CHECKBOX,text,2);

    }

    public void productCardClick(int index){
        elementHelper.clickCardAtIndex(PRODUCT_CARD,index);
        elementHelper.swipeDownUntilFound(PRODUCT_DETAIL_GO_BUTTON);
        elementHelper.clickElement(PRODUCT_DETAIL_GO_BUTTON);

    }



}
