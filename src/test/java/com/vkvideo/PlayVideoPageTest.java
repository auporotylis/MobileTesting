package com.vkvideo;

import com.codeborne.selenide.Selenide;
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

import static org.junit.jupiter.api.Assertions.*;

public class PlayVideoPageTest {

    public AppiumDriver driver;
    private VkVideoPage vkVideoPage;

    @BeforeEach
    public void setup() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("emulator-5554")
                .setPlatformName("Android")
                .setAppPackage("com.vk.vkvideo")        // пакет установленного приложения
                .setAppActivity("com.vk.video.screens.main.MainActivity") // стартовая activity
                .setNoReset(false);
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        WebDriverRunner.setWebDriver(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        vkVideoPage = new VkVideoPage();
        if (vkVideoPage.closeButtonIsVisible())
            vkVideoPage.closeButtonClick();
        if (vkVideoPage.skipButtonIsVisible())
            vkVideoPage.skipButtonClick();
    }

    @Test
    public void playVideoTest() {
        vkVideoPage.clickFirstTitle();

        PlayVideoPage playVideoPage = new PlayVideoPage();

        assertFalse(playVideoPage.progressViewIsVisible(), "Видео не воспроизводится (загрузка)");
        playVideoPage.clickOnPlayer();

        String start = playVideoPage.getVideoTimeCode();

        Selenide.sleep(3000);

        if (!playVideoPage.seekBarIsVisible())
            playVideoPage.clickOnPlayer();
        String end = playVideoPage.getVideoTimeCode();
        System.out.println("start = " + start + " end = " + end);
        assertNotEquals(start, end, "Видео не воспроизводится - время не изменилось");

    }

    @AfterEach
    public void teardown() {
        if (driver != null) driver.quit();
    }
}