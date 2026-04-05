package com.vkvideo;

import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class PlayVideoPage {

    private By bySeekBar() {
        return By.id("com.vk.vkvideo:id/current_progress");
    }

    private By byPlayer() {
        return By.id("com.vk.vkvideo:id/video_subtitles");
    }

    private By progressView() {
        return By.id("com.vk.vkvideo:id/progress_view");
    }

    public String getVideoTimeCode() {
        return $(bySeekBar()).getAttribute("text");
    }

    public void clickOnPlayer() {
        $(byPlayer()).click();
    }

    public boolean seekBarIsVisible() {
        return $(bySeekBar()).exists();
    }

    public boolean progressViewIsVisible() {
        return $(progressView()).exists();
    }
}
