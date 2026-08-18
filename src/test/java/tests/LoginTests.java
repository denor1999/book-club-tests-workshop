package tests;

import org.junit.jupiter.api.Test;

import static tests.TestData.*;

public class LoginTests extends TestBase{

    @Test
    void successfulAuthorization() {
        String user = "autotest_user_" + System.currentTimeMillis();

        login.openPage()
             .login(userName, password);

        mainPage.checkMainPageIsOpened();
        mainPage.header.checkProfileLinkText(profileLabelText);
    }

    @Test
    void wrongCredentialsAuthorization() {
        login.openPage();

        login.login(userName, wrongPassword);

        login.checkErrorMessage(wrongCredentialsErrorMessage);
    }

}
