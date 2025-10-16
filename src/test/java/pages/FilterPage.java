package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import utils.ElementHelper;

public class FilterPage {
    AppiumDriver appiumDriver;
    ElementHelper elementHelper;


    private static final By FILTER_VALUE = By.xpath("//android.widget.TextView");

    private static final By PRODUCTS_VİEW_BUTTON = By.id("com.akakce.akakce:id/apply");

//Birden fazla tıklama olduğunda durum hepsi için ayrı method oluşturmamak için ne yapılır?
    public FilterPage(AppiumDriver appiumDriver){
        this.appiumDriver=appiumDriver;
        this.elementHelper= new ElementHelper(appiumDriver);

    }

    public void filterValueClick(String text){
        elementHelper.swipeRightUntilFoundText(FILTER_VALUE,text);
        elementHelper.clickTextElements(FILTER_VALUE,text,1);
    }

    public void setProductsViewButton(){
        elementHelper.clickElement(PRODUCTS_VİEW_BUTTON);
    }


}
