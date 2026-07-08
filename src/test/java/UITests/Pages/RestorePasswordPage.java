package UITests.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RestorePasswordPage {

    WebDriver driver;

    public RestorePasswordPage(WebDriver driver) {this.driver = driver;}

    private By restorePasswordHeaderText = By.xpath("//h2[contains(text(), 'Восстановление пароля')]");

    private By signInBtn = By.xpath("//a[text()='Войти']");

    public void waitForLoadingPasswordHeaderPage() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(restorePasswordHeaderText));
    }

        public void pressSignInBtn() {
        assertTrue(driver.findElement(signInBtn).isEnabled());
        driver.findElement(signInBtn).click();
    }
}
