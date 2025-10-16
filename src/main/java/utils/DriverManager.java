package utils;


import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverManager {

    private static Logger logger = LoggerFactory.getLogger(DriverManager.class);

    private static AppiumDriver appiumDriver;

    public static AppiumDriver initialize_driver(String platform) {

        logger.info(platform + " uygulama başlatılıyor..");

        if(platform.equalsIgnoreCase("Android")) {
            appiumDriver=getAppiumDriver(platform);
        }
        if(platform.equalsIgnoreCase("IOS")) {
            //  appiumDriver=getIOSDriver();

        }


        return getApp();
    }

    public static AppiumDriver getAppiumDriver(String platform)  {

        UiAutomator2Options uiAutomator2Options = new UiAutomator2Options();


        String appPackage = Hook.properties.getProperty("AppPackage");
        String appActivity = Hook.properties.getProperty("AppActivity");
        String deviceName = Hook.properties.getProperty("DeviceName");
        String version = Hook.properties.getProperty("Version");
        String url = Hook.properties.getProperty("Url");

        logger.info(appPackage);
        logger.info(appActivity);
        logger.info(deviceName);
        logger.info(version);
        logger.info(url);


        uiAutomator2Options.setPlatformName(platform);
        uiAutomator2Options.setAutomationName("UiAutomator2");
        uiAutomator2Options.setAppPackage(appPackage);
        uiAutomator2Options.setAppActivity(appActivity);
        uiAutomator2Options.setDeviceName(deviceName);
        uiAutomator2Options.setPlatformVersion(version);

        logger.info("değerler set edildi");

        try {

            appiumDriver = new AndroidDriver(new URL(url), uiAutomator2Options);


        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        return getApp();

    }

    public void  getIOSDriver(){
        XCUITestOptions options = new XCUITestOptions();
        // options.setDeviceName();
    }

    public static AppiumDriver getApp(){
        return appiumDriver;
    }




}
