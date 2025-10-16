package utils;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Properties;

public class Hook {

    private static Logger logger = LoggerFactory.getLogger(Hook.class);

    private static AppiumDriver appiumDriver;

    public static Properties properties = ConfigReader.initialize_Properties();


    @Before
    public void before(){
        logger.info("Test Başlıyor!");
        logger.info("=======================");
        String platform = ConfigReader.getProperties().getProperty("Platform");
        appiumDriver = DriverManager.initialize_driver(platform);

    }

    @After
    public static void after(){
        logger.info("=======================");
        appiumDriver.quit();

    }
}
