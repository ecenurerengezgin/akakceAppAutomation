package utils;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.*;

import static java.time.Duration.ofMillis;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.openqa.selenium.interactions.PointerInput.Kind.TOUCH;
import static org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT;
import static org.openqa.selenium.interactions.PointerInput.Origin.viewport;

public class ElementHelper {
    private static Logger logger = LoggerFactory.getLogger(ElementHelper.class);
    private final static PointerInput FINGER = new PointerInput(TOUCH, "finger");
    AppiumDriver appiumDriver;
    WebDriverWait wait;
    public ElementHelper(AppiumDriver appiumDriver){
        this.appiumDriver = appiumDriver;
        this.wait = new WebDriverWait(appiumDriver, Duration.ofSeconds(30));
    }

    public WebElement presenceElement(By key){
        return wait.until(ExpectedConditions.presenceOfElementLocated(key));

    }

    public List<WebElement> presenceElements(By key){
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(key));

    }

    public WebElement findElement(By key){
        logger.info(key + " elementi aranıyor..");
        WebElement element =presenceElement(key);

        if (element == null) {
            throw new NoSuchElementException("Element not found: " + key.toString());
        }
        return element;
    }

    public List<WebElement> findElements(By key){
        logger.info(key + "elementi aranıyor..");
        List<WebElement> elements =presenceElements(key);
        if (elements == null || elements.isEmpty()) {
            throw new NoSuchElementException("Elements not found: " + key.toString());
        }
        return elements;
    }


    public void clickElement(By key){

        findElement(key).click();
        logger.info(key + "elementine tıklandı!");
    }

    public void clickElements(By key, int index){

        findElements(key).get(index-1).click();
        logger.info(key + "elementine tıklandı!");
    }
    public void sendKeysElement(By key, String text){
        findElement(key).clear();
        findElement(key).sendKeys(text);
        logger.info(key + "elementine" + text + "değeri yazıldı!");

    }

    public void sendKeysToElements(By key, int index,String text){
        findElement(key).clear();
        findElements(key).get(index).sendKeys(text);
        logger.info(key + "elementine" + text + "değeri yazıldı!");
        ((JavascriptExecutor) appiumDriver).executeScript("mobile: performEditorAction", ImmutableMap.of("action", "search"));
    }

    public String getTextElement(By key){
        return findElement(key).getText();
    }
    
    public void clickTextElements(By key,String expectedText,int parentIndex){
        List<WebElement> elements = findElements(key);
        logger.info("Toplam bulunan element sayısı: " + elements.size());

        for (WebElement element : elements) {
            String actualText = element.getText().trim();
            logger.info("Bulunan elementin texti: " + actualText);
            if (actualText.equals(expectedText)) {
                switch (parentIndex) {
                    case 1:
                        String parentXpath = "//*[contains(@text,'"+ actualText + "')]/..";
                        WebElement parent = appiumDriver.findElement(By.xpath(parentXpath));
                        logger.info("Bulunan elemente " + actualText + " tıklandı!");
                        parent.click();
                        //element.findElement(By.xpath("..")).click();
                        break;
                    case 2:
                        String mainparentXpath = "//*[contains(@text,'"+ actualText + "')]/../..";
                        WebElement mainparent = appiumDriver.findElement(By.xpath(mainparentXpath));
                        mainparent.click();
                        logger.info("Bulunan elemente " + actualText + " tıklandı!");
                        //element.findElement(By.xpath("../..")).click();
                        break;
                    default:
                        element.click();
                }
                return;
            }
        }

        throw new NoSuchElementException("Text Elementi Bulunamadı! " + expectedText);
    }


    public boolean isElementVisible(By key) {
        try {
            presenceElement(key);
            logger.info(key + " elementi görüldü");
            return true;
        } catch (Exception e) {
            logger.info(key + " element bulunamadı!");
            return false;
        }
    }

    public void scrollElement(String scrollText){
        ((AndroidDriver)appiumDriver).findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
                        +"new UiSelector().text(\"" + scrollText + "\"))"));
    }

    public void doSwipe() {
        Dimension dimension = appiumDriver.manage().window().getSize();
        Point start = new Point((int) (dimension.width * 0.5), (int) (dimension.height * 0.5));
        Point end = new Point((int) (dimension.width * 0.2), (int) (dimension.height * 0.1));
        Sequence swipe = new Sequence(FINGER, 1)
                .addAction(FINGER.createPointerMove(ofMillis(0), viewport(), start.getX(), start.getY()))
                .addAction(FINGER.createPointerDown(LEFT.asArg()))
                .addAction(FINGER.createPointerMove(ofMillis(1000), viewport(), end.getX(), end.getY()))
                .addAction(FINGER.createPointerUp(LEFT.asArg()));
        appiumDriver.perform(Arrays.asList(swipe));
    }

    public boolean getElementTextVisibleCheckTextControl(By key, String text) {
        if (isElementVisible(key)) {
            List<WebElement> elements = findElements(key);
            return elements.stream().anyMatch(data -> data.getText().contains(text));
        }
        return false;
    }

    public void swipeRightUntilFoundText(By key, String text) {
        while (!getElementTextVisibleCheckTextControl(key, text)) {
            doSwipe();
        }
    }

    public void swipeDownUntilFound(By key) {
        int attempts = 0;
        while (!isElementVisible(key)) {
            doSwipe();
            attempts++;
            if (attempts >= 3) {
                throw new RuntimeException("Element " + key + " bulunamadı!");
            }
        }
    }




    public void clickCardAtIndex(By cardLocator, int targetIndex) {
        List<WebElement> allCards = new ArrayList<>();
        Set<String> allCardKeys = new HashSet<>();
        boolean isEndScroll = false;

        while (!isEndScroll) {
            List<WebElement> elements = findElements(cardLocator);
            for (WebElement element : elements) {
                String uniqueTexts = element.getText();

                if (!allCardKeys.contains(uniqueTexts)) {
                    allCardKeys.add(uniqueTexts);
                    allCards.add(element);
                    logger.info("Eklenen text değeri: " + uniqueTexts);

                }

                if (allCards.size() >= targetIndex) {
                    isEndScroll = true;
                    break;
                }
            }

            if (!isEndScroll) {
                doSwipe();
            }
        }

        if (allCards.size() >= targetIndex) {
            WebElement targetCard = allCards.get(targetIndex - 1);
            targetCard.click();
            logger.info(targetIndex + " index değerine tıklandı");
        } else {
            throw new NoSuchElementException("İstenen sayıda kart bulunamadı. Bulunan kart sayısı: " + allCards.size());
        }
    }




        }



