package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage extends BasePage{
    private String pageUrl = "/signin";
    private SelenideElement
            loginForm = $("[data-testid=registration-form]"),
            userNameInput = $("[data-testid=username-input]"),
            passwordInput = $("[data-testid=password-input]"),
            submitButton = $("[data-testid=submit-button]"),
            errorMessage = $("[data-testid=error-message]");

    public LoginPage openPage() {
        open(pageUrl);
        checkLoginPageIsOpened();

        return this;
    }

    public  void checkLoginPageIsOpened() {
        loginForm.shouldBe(visible);
    }

    public LoginPage typeUserName(String userName) {
        userNameInput.setValue(userName);
        return this;
    }

    public LoginPage typeUserPassword(String userPassword) {
        passwordInput.setValue(userPassword);
        return this;
    }

    public void submitForm() {
        submitButton.click();
    }

    public MainPage login(String userName, String password) {
        typeUserName(userName);
        typeUserPassword(password);
        submitForm();

        return new MainPage();
    }

    public void checkErrorMessage(String message) {
        errorMessage.shouldHave(text(message));
    }
}
