package tests;

import org.junit.jupiter.api.Test;

public class LoginTests extends TestBase{

    @Test
    void successfulAuthorization() {
        login.openPage();

        login.typeUserName("user-workshop")
                .typeUserPassword("user-pass")
                .submitForm();

        mainPage.checkPageIsOpened();
        mainPage.header.checkProfileLinkText("Профиль");
    }

    @Test
    void wrongCredentialsAuthorization() {
        login.openPage();

        login.typeUserName("user-workshop")
                .typeUserPassword("wrong-password")
                .submitForm();

        login.checkErrorMessage("Ты не пройдешь!");
    }
}
