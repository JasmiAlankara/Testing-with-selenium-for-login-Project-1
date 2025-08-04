import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class InvalidPasswordTest {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\WebDrivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/login");

        driver.findElement(By.id("userName")).sendKeys("testuser");
        driver.findElement(By.id("password")).sendKeys("wrongpass");
        driver.findElement(By.id("login")).click();

        Thread.sleep(30000);
        boolean errorShown = driver.findElement(By.id("name")).getText().contains("Invalid");
        System.out.println(errorShown ? " Invalid Password Test Passed" : " Invalid Password Test Failed");

        driver.quit();
    }
}
