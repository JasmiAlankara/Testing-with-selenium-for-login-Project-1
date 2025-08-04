import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EmptyFieldsTest {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\WebDrivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/login");

        driver.findElement(By.id("login")).click();
        Thread.sleep(3000);

        boolean error = driver.findElement(By.id("name")).isDisplayed();
        System.out.println(error ? "Empty Fields Test Passed" : "Empty Fields Test Failed");

        driver.quit();
    }
}
