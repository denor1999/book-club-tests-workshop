package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class RegistrationPage extends BasePage{
    private String pageUrl = "/signup";
    private SelenideElement
            registerForm = $("[data-testid=signup-form]"),
            userNameInput = $("[data-testid=username-input]"),
            passwordInput = $("[data-testid=password-input]"),
            confirmPasswordInput = $("[data-testid=confirm-password-input]"),
            signupButton = $("[data-testid=signup-button]"),
            errorMessage = $("[data-testid=error-message]");

    public RegistrationPage openPage() {
        open(pageUrl);
        checkRegistrationPageIsOpened();

        return this;
    }

    public  void checkRegistrationPageIsOpened() {
        registerForm.shouldBe(visible);
    }

    public RegistrationPage typeUserName(String userName) {
        userNameInput.setValue(userName);
        return this;
    }

    public RegistrationPage typeUserPassword(String userPassword) {
        passwordInput.setValue(userPassword);
        return this;
    }

    public RegistrationPage typeConfirmPasswordInput(String userPassword) {
        confirmPasswordInput.setValue(userPassword);
        return this;
    }

    public void submitForm() {
        signupButton.click();
    }

    public MainPage registration(String userName, String password, String confirmPassword) {
        typeUserName(userName);
        typeUserPassword(password);
        typeConfirmPasswordInput(confirmPassword);
        submitForm();

        return new MainPage();
    }

    public void checkErrorMessage(String message) {
        errorMessage.shouldHave(text(message));
    }
}
