package UITests.Tests;

import UITests.BaseTest.BaseTest;
import UITests.Pages.RestorePasswordPage;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SignInTests extends BaseTest {

    private RestorePasswordPage restorePasswordPage;

    @BeforeEach
    public void signInSetUp() {
        createUser();
        restorePasswordPage = new RestorePasswordPage(driver);
    }

    @Test
    @Description("Проверка входа через кнопку 'Личный кабинет' на главной странице")
    public void signInWithMyAccountBtn() {
        pressMyAccountButton();
        enterCredentials();
        pressSignInButton();
        verifyMainPageLoaded();
    }

    @Test
    @Description("Проверка входа через кнопку 'Войти в аккаунт' на главной странице")
    public void signInWithLogInAccountBtn() {
        pressLoginAccountButton();
        enterCredentials();
        pressSignInButton();
        verifyMainPageLoaded();
    }

    @Test
    @Description("Проверка входа через кнопку 'Войти' на странице регистрации")
    public void signInWithLogInRegisterPageBtn() {
        pressMyAccountButton();
        pressSignUpLink();
        pressSignInLinkOnRegisterPage();
        enterCredentials();
        pressSignInButton();
        verifyMainPageLoaded();
    }

    @Test
    @Description("Проверка входа через кнопку 'Войти' на странице восстановления пароля")
    public void signInWithForgotPasswordLink() {
        pressMyAccountButton();
        pressForgotPasswordLink();
        pressSignInButtonOnRestorePage();
        enterCredentials();
        pressSignInButton();
        verifyMainPageLoaded();
    }

    @Step("Создание пользователя")
    private void createUser() {
        userService.createUser(userData);
    }

    @Step("Нажать кнопку 'Личный кабинет'")
    private void pressMyAccountButton() {
        mainPage.pressMyAccountBtn();
    }

    @Step("Нажать кнопку 'Войти в аккаунт'")
    private void pressLoginAccountButton() {
        mainPage.pressLogInAccountBtn();
    }

    @Step("Нажать ссылку 'Зарегистрироваться'")
    private void pressSignUpLink() {
        loginPage.pressSignUpLink();
    }

    @Step("Нажать ссылку 'Войти' на странице регистрации")
    private void pressSignInLinkOnRegisterPage() {
        registerPage.pressSignInLink();
    }

    @Step("Нажать ссылку 'Восстановить пароль'")
    private void pressForgotPasswordLink() {
        loginPage.pressforgotPasswordLink();
        restorePasswordPage.waitForLoadingPasswordHeaderPage();
    }

    @Step("Нажать кнопку 'Войти' на странице восстановления пароля")
    private void pressSignInButtonOnRestorePage() {
        restorePasswordPage.pressSignInBtn();
    }

    @Step("Ввести email и пароль")
    private void enterCredentials() {
        loginPage.setEmail(userData.getEmail());
        loginPage.setPassword(userData.getPassword());
    }

    @Step("Нажать кнопку 'Войти'")
    private void pressSignInButton() {
        loginPage.pressSignInBtn();
    }

    @Step("Проверить, что главная страница загружена")
    private void verifyMainPageLoaded() {
        mainPage.waitForLoadingMainPage();
        mainPage.checkMainPageHeader();
    }
}