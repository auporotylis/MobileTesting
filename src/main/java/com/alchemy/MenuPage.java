package com.alchemy;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class MenuPage {

    private By playButton() {
        return By.xpath("//android.widget.TextView[@text=\"Играть\"]");
    }

    public MainPage playButtonClick() {
        $(playButton()).click();
        return new MainPage();
    }
}
