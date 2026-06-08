package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.PropertyReader;

import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class BaseTest {

    protected String user = System.getProperty("user", PropertyReader.getProperty("user"));//переменная для скрытия данных
    protected String password = System.getProperty("password", PropertyReader.getProperty("password"));//переменная для скрытия данных

    @BeforeMethod
    public void setup() {
        Configuration.browser = "chrome"; //выбор браузера
        Configuration.timeout = 60000; //таймаут на ожидания
        Configuration.pageLoadTimeout = 60000;
        Configuration.baseUrl = "https://app.qase.io";
        Configuration.clickViaJs = true; //все клики будут javascript
        //    Configuration.assertionMode = AssertionMode.SOFT; //проверки самого селенида будут софт (не рекомендуется)
        Configuration.headless = false;
        //Настройка опций браузера как в селениуме
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");
        Configuration.browserCapabilities = options;//команда, что бы применить селенивские опции
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());

    }

    @AfterMethod
    public void tearDown() {
        WebDriver driver = getWebDriver();
        if (driver != null) {
            driver.quit();
        }
    }
}
