import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidLoginTest {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\WebDrivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/login");

        driver.findElement(By.id("userName")).sendKeys("jasmi2");
        driver.findElement(By.id("password")).sendKeys("Jasmi@123");
        driver.findElement(By.id("login")).click();

        Thread.sleep(50000);
        boolean success = driver.findElement(By.id("userName-value")).isDisplayed();
        System.out.println(success ? " Valid Login Passed" : " Valid Login Failed");

        driver.quit();
    }
}
