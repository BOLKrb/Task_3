package UITests.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {this.driver = driver;};

    private By singInHeader = By.xpath("//h2[contains(text(), 'Вход')]");

    private By emailField = By.xpath("//label[contains(@class, 'input__placeholder') and text()='Email']/following-sibling::input");

    private By passwordField = By.xpath("//label[contains(@class, 'input__placeholder') and text()='Пароль']/following-sibling::input");

    private By signInBtn = By.xpath("//button[text()='Войти']");

    private By signUpLink = By.xpath("//a[@class='Auth_link__1fOlj' and text()='Зарегистрироваться']");

    private By forgotPasswordLink = By.xpath("//a[@class='Auth_link__1fOlj' and text()='Восстановить пароль']");

    public void waitForLoadingLoginPage() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(singInHeader));
    }

    public void checkSingInHeader() {
        assertTrue(driver.findElement(singInHeader).isDisplayed());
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

    public void pressSignInBtn() {
        assertTrue(driver.findElement(signInBtn).isEnabled());
        driver.findElement(signInBtn).click();
    }

    public void pressSignUpLink() {
        assertTrue(driver.findElement(signUpLink).isEnabled());
        driver.findElement(signUpLink).click();
    }

    public void pressforgotPasswordLink() {
        assertTrue(driver.findElement(forgotPasswordLink).isEnabled());
        driver.findElement(forgotPasswordLink).click();
    }
}
