import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterButtonTest {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\WebDrivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/login");

        driver.findElement(By.id("newUser")).click();
        Thread.sleep(30000);

        boolean onRegisterPage = driver.getCurrentUrl().contains("register");
        System.out.println(onRegisterPage ? " Navigation to Registration Passed" : " Navigation Failed");

        driver.quit();
    }
}

