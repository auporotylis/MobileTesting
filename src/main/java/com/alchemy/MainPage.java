package com.alchemy;

import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class MainPage {

    private By hintsButton() {
        return By.xpath("//android.view.View[@content-desc=\"Бесплатные подсказки\"]");
    }

    private By getHintsButton() {
        return By.xpath("//android.widget.TextView[@text=\"Получить!\"]");
    }

    private By closeNavigationArea() {
        return By.xpath("//android.view.View[@content-desc=\"Закрыть меню навигации\"]");
    }

    private By hintsInfo() {
        return By.xpath("//android.widget.TextView[contains(@text, \"Подсказки (\")]");
    }

    public void freeHintsButtonClick() {
        $(hintsButton()).click();
    }

    public void getHintsButtonClick() {
        $(getHintsButton()).click();
    }

    public void closeNavigationAreaClick() {
        $(closeNavigationArea()).click();
    }

    public int getNumberOfHints() {
        String text = $(hintsInfo()).getAttribute("text");
        return Integer.parseInt(text.replaceAll("\\D", ""));
    }
}
