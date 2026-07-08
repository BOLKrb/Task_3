package UITests.Tests;

import API.GSON.User.UserCredentials;
import UITests.BaseTest.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Test;

public class RegisterUserTests extends BaseTest {

    @Test
    @Description("Проверка успешной регистрации пользователя")
    public void RegisterUser() {
        openRegisterPage();
        fillRegistrationForm("tester", "testbolk@yandex.ru", "123456");
        submitRegistration();
        verifyRegistrationSuccess();
    }

    @Test
    @Description("Проверка регистрации с невалидным паролем (менее 6 символов)")
    public void RegisterUserWithNotValidPassword() {
        openRegisterPage();
        fillRegistrationForm("tester", "testbolk@yandex.ru", "123");
        submitRegistrationWithInvalidPassword();
        verifyInvalidPasswordError();
    }

    @Step("Открыть страницу регистрации")
    private void openRegisterPage() {
        mainPage.pressMyAccountBtn();
        loginPage.pressSignUpLink();
        registerPage.waitForLoadingRegisterPage();
    }

    @Step("Заполнить форму регистрации")
    private void fillRegistrationForm(String name, String email, String password) {
        registerPage.setName(name);
        registerPage.setEmail(email);
        registerPage.setPassword(password);
        userCredentials = new UserCredentials(email, password);
    }

    @Step("Нажать кнопку 'Зарегистрироваться'")
    private void submitRegistration() {
        registerPage.pressSignUpBtn();
    }

    @Step("Нажать кнопку 'Зарегистрироваться' с невалидным паролем")
    private void submitRegistrationWithInvalidPassword() {
        registerPage.pressSignUpBtn();
    }

    @Step("Проверить, что регистрация прошла успешно")
    private void verifyRegistrationSuccess() {
        loginPage.waitForLoadingLoginPage();
        loginPage.checkSingInHeader();
    }

    @Step("Проверить, что отображается ошибка о невалидном пароле")
    private void verifyInvalidPasswordError() {
        registerPage.checkWrongPasswordErr();
    }
}