package UITests.Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainPage {

    WebDriver driver;

    public MainPage(WebDriver driver) {this.driver = driver;}

    private By mainPageHeader = By.xpath("//h1[text()='Соберите бургер']");

    private By myAccountBtn = By.xpath("//p[@class='AppHeader_header__linkText__3q_va ml-2' and text()='Личный Кабинет']");

    private By logInAccountBtn = By.xpath("//button[text()='Войти в аккаунт']");

    private By getIngredientsSectionLocator(String sectionName) {
        return By.xpath("//div[contains(@class, 'tab_tab__1SPyG')]//span[text()='" + sectionName + "']");
    }

    private By getIngredientsActiveSectionLocator(String sectionName) {
        return By.xpath("//div[contains(@class, 'tab_tab_type_current__2BEPc')]//span[text()='" + sectionName + "']");
    }

    private By getIngredientsListHeaderLocator(String listName) {
        return By.xpath("//h2[contains(@class, 'text') and text()='" + listName + "']");
    }

    public void waitForLoadingMainPage() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(mainPageHeader));
    }

    public void pressMyAccountBtn() {
        assertTrue(driver.findElement(myAccountBtn).isEnabled());
        driver.findElement(myAccountBtn).click();
    }

    public void pressLogInAccountBtn() {
        assertTrue(driver.findElement(logInAccountBtn).isEnabled());
        driver.findElement(logInAccountBtn).click();
    }

    public void checkMainPageHeader() {
        assertTrue(driver.findElement(mainPageHeader).isDisplayed());
    }

    public void pressIngredientsSection(String sectionName) {
        assertTrue(driver.findElement(getIngredientsSectionLocator(sectionName)).isEnabled());
        driver.findElement(getIngredientsSectionLocator(sectionName)).click();
    }

    public void checkActiveIngredientsSection(String sectionName) {
        WebElement activeTab = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(getIngredientsActiveSectionLocator(sectionName)));
        assertTrue(activeTab.isDisplayed());
    }

    public void checkIngredientsListHeader(String listName) {
        WebElement header = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(getIngredientsListHeaderLocator(listName)));
        assertTrue(header.isDisplayed());
    }

    public void waitForScrollToSelectedIngredient(String listName) {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(getIngredientsListHeaderLocator(listName)));
    }
}
