package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class LoginPage extends BasePage{
    private String pageUrl = "/signin";
    private SelenideElement
            loginForm = $("[data-testid=login-form]"),
            userNameInput = $("[data-testid=username-input]"),
            userPasswordInput = $("[data-testid=password-input]"),
            submitButton = $("[data-testid=submit-button]"),
            errorMessage = $("[data-testid=error-message]");

    public void openPage() {
        open(pageUrl);
        checkPageIsOpened();
    }

    public  void checkPageIsOpened() {
        loginForm.shouldBe(visible);
    }

    public void checkPageIsDisappeared() {
        webdriver().shouldNotHave(urlContaining(pageUrl));
        loginForm.should(disappear);
    }

    public LoginPage typeUserName(String userName) {
        userNameInput.setValue(userName);
        return this;
    }

    public LoginPage typeUserPassword(String userPassword) {
        userPasswordInput.setValue(userPassword);
        return this;
    }

    public void submitForm() {
        submitButton.click();
    }

    public void checkErrorMessage(String message) {
        errorMessage.shouldHave(text(message));
    }
}
