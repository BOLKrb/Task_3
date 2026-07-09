package UITests.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {this.driver = driver;}

    private By registerPageHeader = By.xpath("//h2[contains(text(), 'Регистрация')]");

    private By nameField = By.xpath("//label[contains(@class, 'input__placeholder') and text()='Имя']/following-sibling::input");

    private By emailField = By.xpath("//label[contains(@class, 'input__placeholder') and text()='Email']/following-sibling::input");

    private By passwordField = By.xpath("//label[contains(@class, 'input__placeholder') and text()='Пароль']/following-sibling::input");

    private By signUpBtn = By.xpath("//button[text()='Зарегистрироваться']");

    private By wrongPasswordErr = By.xpath("//p[@class='input__error text_type_main-default' and text()='Некорректный пароль']");

    private By logInLink = By.className("Auth_link__1fOlj");

    public void waitForLoadingRegisterPage() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(registerPageHeader));
    }

    public void setName(String name) {
        assertTrue(driver.findElement(nameField).isEnabled());
        driver.findElement(nameField).clear();
        driver.findElement(nameField).sendKeys(name);
    }

    public void setEmail(String email) {
        assertTrue(driver.findElement(emailField).isEnabled());
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void setPassword(String password) {
        assertTrue(driver.findElement(passwordField).isEnabled());
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void pressSignUpBtn() {
        assertTrue(driver.findElement(signUpBtn).isEnabled());
        driver.findElement(signUpBtn).click();
    }

    public void pressSignInLink() {
        assertTrue(driver.findElement(logInLink).isEnabled());
        driver.findElement(logInLink).click();
    }

    public void checkWrongPasswordErr() {
        assertTrue(driver.findElement(wrongPasswordErr).isDisplayed());
    }
}
