package UITests.Tests;

import UITests.BaseTest.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LogOutTests extends BaseTest {

    @BeforeEach
    public void logOutSetUp() {
        createUser();
    }

    @Test
    @Description("Проверка выхода из аккаунта через личный кабинет")
    public void LogOut() {
        performLogin();
        goToMyAccount();
        logout();
        verifyLogoutSuccess();
    }

    @Step("Создание пользователя")
    private void createUser() {
        userService.createUser(userData);
    }

    @Step("Выполнить вход в систему")
    private void performLogin() {
        mainPage.pressMyAccountBtn();
        loginPage.waitForLoadingLoginPage();
        loginPage.setEmail(userData.getEmail());
        loginPage.setPassword(userData.getPassword());
        loginPage.pressSignInBtn();
        mainPage.waitForLoadingMainPage();
    }

    @Step("Перейти в личный кабинет")
    private void goToMyAccount() {
        mainPage.pressMyAccountBtn();
        myAccountPage.waitForMyAccountPage();
    }

    @Step("Нажать кнопку 'Выйти'")
    private void logout() {
        myAccountPage.pressLogOutBtn();
    }

    @Step("Проверить, что выполнен выход из системы")
    private void verifyLogoutSuccess() {
        loginPage.waitForLoadingLoginPage();
        loginPage.checkSingInHeader();
    }
}