package factory;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import emulator.Emulator;
import emulator.EmulatorProvider;
import io.appium.java_client.android.AndroidDriver;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import java.net.URL;
import java.time.Duration;



@Singleton
@AllArgsConstructor(onConstructor_ = @Inject)
public class AndroidDriverFactory {

  private EmulatorProvider emulatorProvider;
  private Capabilities capabilities;

  @SneakyThrows
  public WebDriver create() {
    Emulator emulator = emulatorProvider.takeAndGet();
    AndroidDriver driver = new AndroidDriver(
        new URL("%s:%d/".formatted(System.getProperty("appium.server.url"), emulator.getPort())),
        capabilities);
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    return driver;
  }

  public void quit(WebDriver driver) {
    emulatorProvider.putBack();
    driver.quit();
  }
}
