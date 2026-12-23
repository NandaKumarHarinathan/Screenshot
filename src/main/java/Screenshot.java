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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Screenshot {
    public static void main(String[] args) throws IOException, InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("http://airportzo.net.in");
        driver.manage().window().maximize();

        Thread.sleep(30000);

        TakesScreenshot camera = (TakesScreenshot) driver;
        File temp = camera.getScreenshotAs(OutputType.FILE);
        /*Files.copy(temp.toPath(), Path.of("screenshot.png"), StandardCopyOption.REPLACE_EXISTING); */
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
        Path dest = Path.of("screenshots", "Screenshot_" + timestamp + ".png");
        Files.createDirectories(dest.getParent());
        Files.copy(temp.toPath(), dest);
        driver.quit();
    }
}
