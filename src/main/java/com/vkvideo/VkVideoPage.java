package com.vkvideo;

import org.openqa.selenium.By;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class VkVideoPage {

    private By preview() {
        return By.id("com.vk.vkvideo:id/preview");
    }
    private By closeButton() {
        return By.id("com.vk.vkvideo:id/close_btn_left");
    }
    private By skipButton() {
        return By.id("com.vk.vkvideo:id/fast_login_tertiary_btn");
    }

    public void clickFirstTitle() {
        $$(preview()).first().click();
    }

    public boolean closeButtonIsVisible() {
        return $(closeButton()).exists();
    }

    public boolean skipButtonIsVisible() {
        return $(skipButton()).exists();
    }

    public void closeButtonClick() {
        $(closeButton()).click();
    }

    public void skipButtonClick() {
        $(skipButton()).click();
    }
}
