import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class Screenshot {
    public static void main(String[] args) throws IOException, InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("http://airportzo.com");
        driver.manage().window().maximize();

        Thread.sleep(30000);

        TakesScreenshot camera = (TakesScreenshot) driver;
        File temp = camera.getScreenshotAs(OutputType.FILE);
        Files.copy(temp.toPath(), Path.of("screenshot.png"), StandardCopyOption.REPLACE_EXISTING);
        driver.quit();
    }
}
