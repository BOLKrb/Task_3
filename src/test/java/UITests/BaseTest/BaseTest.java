package UITests.BaseTest;

import API.GSON.User.UserCredentials;
import API.GSON.User.UserData;
import API.Service.UserService;
import UITests.Pages.LoginPage;
import UITests.Pages.MainPage;
import UITests.Pages.MyAccountPage;
import UITests.Pages.RegisterPage;
import io.qameta.allure.Allure;
import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseTest {

    protected WebDriver driver;

    protected String accessToken;

    protected UserService userService;
    protected UserData userData;

    protected UserCredentials userCredentials;

    protected MainPage mainPage;
    protected RegisterPage registerPage;
    protected LoginPage loginPage;
    protected MyAccountPage myAccountPage;

    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = "https://qa-stellarburgers.education-services.ru";

        String browser = System.getProperty("browser", "chrome");

        Allure.label("browser", browser);
        Allure.parameter("Браузер", browser);

        ChromeOptions options = new ChromeOptions();

        if (browser.equalsIgnoreCase("yandex")) {
            options.setBinary("C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe");
            System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver-148\\chromedriver-win64\\chromedriver.exe");
        }

        driver = new ChromeDriver(options);
        driver.get("https://qa-stellarburgers.education-services.ru");

        userService = new UserService();
        userData = new UserData("testbolk@yandex.ru", "123456", "tester");
        userCredentials = new UserCredentials("testbolk@yandex.ru", "123456");

        mainPage = new MainPage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        myAccountPage = new MyAccountPage(driver);
    }

    @AfterEach
    public void cleanUp() {
        try {
            if (accessToken == null) {
                accessToken = userService.getUserAccessToken(userCredentials);
            }
            userService.deleteUser(accessToken);
        } catch (Exception exception) {
            System.out.println(exception.getMessage());
        }

        driver.quit();
    }
}