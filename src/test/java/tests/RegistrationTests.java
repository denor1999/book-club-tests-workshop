package tests;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static tests.TestData.*;

public class RegistrationTests extends TestBase{
    String randomUserName = userName + System.currentTimeMillis();

    @Test
    void successfulRegistration() {
        register.openPage()
             .registration(randomUserName, password, password);

        mainPage.checkMainPageIsOpened();
        mainPage.header.checkProfileLinkText(profileLabelText);
    }

}
