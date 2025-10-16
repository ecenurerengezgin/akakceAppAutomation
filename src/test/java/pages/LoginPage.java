package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import utils.ElementHelper;

public class LoginPage {

    AppiumDriver appiumDriver;
    ElementHelper elementHelper;

    private static final By WELCOME_TEXT = By.id("com.akakce.akakce:id/welcome_text");
    private static final By CONTINUE_WITHOUT_REGISTER = By.id("com.akakce.akakce:id/continueWithoutRegister");
    public LoginPage(AppiumDriver appiumDriver){
        PageFactory.initElements(appiumDriver, this);
        this.appiumDriver=appiumDriver;
        this.elementHelper= new ElementHelper(appiumDriver);

    }

    public boolean isWelcomeTextVisible(String expectedText) {
        if (elementHelper.isElementVisible(WELCOME_TEXT)){
            String actualText = elementHelper.getTextElement(WELCOME_TEXT);
            return actualText.trim().equalsIgnoreCase(expectedText.trim());
        }
        return false;
    }

    public void clickContinueWithoutRegister(){
        elementHelper.clickElement(CONTINUE_WITHOUT_REGISTER);
    }






}
