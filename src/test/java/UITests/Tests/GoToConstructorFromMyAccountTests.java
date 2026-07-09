package UITests.Tests;

import UITests.BaseTest.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GoToConstructorFromMyAccountTests extends BaseTest {

    @BeforeEach
    public void goToConstructorFromMyAccountSetUp() {
        createUser();
    }

    @Test
    @Description("Проверка перехода в конструктор через логотип Stellar Burgers из личного кабинета")
    public void goToConstructorWithLogo() {
        performLogin();
        goToMyAccount();
        navigateToConstructorByLogo();
    }

    @Test
    @Description("Проверка перехода в конструктор через кнопку 'Конструктор' из личного кабинета")
    public void goToConstructorWithConstructorBtn() {
        performLogin();
        goToMyAccount();
        navigateToConstructorByButton();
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
        myAccountPage.checkMyAccountInformationText();
    }

    @Step("Перейти в конструктор через логотип")
    private void navigateToConstructorByLogo() {
        myAccountPage.pressStellarBurgersLogo();
        mainPage.checkMainPageHeader();
    }

    @Step("Перейти в конструктор через кнопку 'Конструктор'")
    private void navigateToConstructorByButton() {
        myAccountPage.pressConstructorBtn();
        mainPage.checkMainPageHeader();
    }
}