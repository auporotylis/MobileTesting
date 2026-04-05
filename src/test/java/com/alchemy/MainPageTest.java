package com.alchemy;

import com.codeborne.selenide.WebDriverRunner;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainPageTest {

    public AppiumDriver driver;

    @BeforeEach
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("emulator-5554")
                .setPlatformName("Android")
                .setAppPackage("com.ilyin.alchemy")
                .setAppActivity("com.ilyin.app_google_core.MainComposeActivity")
                .setNoReset(false);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        WebDriverRunner.setWebDriver(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }

    @Test
    public void addHintsTest() {

        MainPage mainPage = new MenuPage().playButtonClick();
        int startHints = mainPage.getNumberOfHints();
        mainPage.freeHintsButtonClick();
        mainPage.getHintsButtonClick();
        mainPage.closeNavigationAreaClick();
        int endHints = mainPage.getNumberOfHints();
        assertEquals(2, endHints - startHints, "Ошибка при добавлении подсказок");
        assertEquals(4, endHints, "Ошибочное количество подсказок");
    }

    @AfterEach
    public void teardown() {
        if (driver != null) driver.quit();
    }
}
