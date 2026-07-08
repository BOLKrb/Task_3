package UITests.Tests;

import UITests.BaseTest.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GoToMyAccountTests extends BaseTest {

    @BeforeEach
    public void goToMyAccountSetUp() {
        createUser();
    }

    @Test
    @Description("Проверка перехода в личный кабинет авторизованного пользователя")
    public void goToMyAccount() {
        openLoginPage();
        enterCredentials();
        submitLogin();
        navigateToMyAccount();
    }

    @Step("Создание пользователя")
    private void createUser() {
        userService.createUser(userData);
    }

    @Step("Открыть страницу логина")
    private void openLoginPage() {
        mainPage.pressMyAccountBtn();
        loginPage.waitForLoadingLoginPage();
    }

    @Step("Ввести email и пароль")
    private void enterCredentials() {
        loginPage.setEmail(userData.getEmail());
        loginPage.setPassword(userData.getPassword());
    }

    @Step("Нажать кнопку 'Войти'")
    private void submitLogin() {
        loginPage.pressSignInBtn();
        mainPage.waitForLoadingMainPage();
    }

    @Step("Перейти в личный кабинет")
    private void navigateToMyAccount() {
        mainPage.pressMyAccountBtn();
        myAccountPage.waitForMyAccountPage();
        myAccountPage.checkMyAccountInformationText();
    }
}