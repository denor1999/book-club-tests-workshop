package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Configuration.baseUrl;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.url;

public class MainPage extends BasePage{

    private String pageUrl = "";
    private SelenideElement clubsPageContainer = $("[class=clubs-page]");

    public void openPage() {
        open(pageUrl);
        checkPageIsOpened();
    }

    public void checkPageIsOpened() {
        webdriver().shouldHave(url(baseUrl));
        clubsPageContainer.shouldBe(visible);
    }

}
