package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.ElementHelper;

public class ProductDetailPage {

    AppiumDriver appiumDriver;
    ElementHelper elementHelper;

    private static final By SALES_PERSON_BUTTON = By.xpath("//android.view.View[@content-desc='Satıcıya Git']");
    public ProductDetailPage(AppiumDriver appiumDriver){
        this.appiumDriver=appiumDriver;
        this.elementHelper= new ElementHelper(appiumDriver);

    }

    public void isSalesPersonButtonVisible(){
        Assert.assertTrue(elementHelper.isElementVisible(SALES_PERSON_BUTTON),"Element görünür değil!");
    }
}
