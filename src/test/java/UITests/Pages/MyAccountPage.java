package UITests.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MyAccountPage {

    WebDriver driver;

    public MyAccountPage(WebDriver driver) {this.driver = driver;}

    private By myAccountInformationText = By.className("Account_text__fZAIn");

    private By stellarBurgersLogo = By.xpath("//div[contains(@class, 'logo')]");

    private By constructorBtn = By.xpath("//p[contains(@class, 'AppHeader_header__linkText__3q_va') and text()='Конструктор']");

    private By logOutBtn = By.xpath("//button[contains(@class, 'Account_button__14Yp3') and text()='Выход']");

    public void waitForMyAccountPage() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(myAccountInformationText));
    }

    public void checkMyAccountInformationText() {
        assertTrue(driver.findElement(myAccountInformationText).isDisplayed());
    }

    public void pressStellarBurgersLogo() {
        assertTrue(driver.findElement(stellarBurgersLogo).isEnabled());
        driver.findElement(stellarBurgersLogo).click();
    }

    public void pressConstructorBtn() {
        assertTrue(driver.findElement(constructorBtn).isEnabled());
        driver.findElement(constructorBtn).click();
    }

    public void pressLogOutBtn() {
        assertTrue(driver.findElement(logOutBtn).isEnabled());
        driver.findElement(logOutBtn).click();
    }
}
