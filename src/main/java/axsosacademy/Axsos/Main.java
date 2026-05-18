package axsosacademy.Axsos;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://omayo.blogspot.com/");

        WebElement disabledButton = driver.findElement(By.id("but1"));

        String buttonText = disabledButton.getText();

        System.out.println("Text on Disabled Button: " + buttonText);

        driver.quit();
    }
}
