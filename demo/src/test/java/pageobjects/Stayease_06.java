package pageobjects;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.openqa.selenium.support.FindBy;


public class Stayease_06 extends basepageclass{

    public WebDriverWait wait;
    public Actions action;

    public Stayease_06(WebDriver driver){
        super(driver);
        this.wait = new WebDriverWait(driver,Duration.ofSeconds(4));
        this.action = new Actions(driver);
    }


    @FindBy(xpath="//button[@type='submit']")
    WebElement search_button;

    String search_button_xpath= "//button[@type='submit']";

    @FindBy(xpath = "//p[@data-testid='error-city']")
    WebElement error;

    @FindBy(xpath = "//p[@data-testid='error-checkin']")
    WebElement error2;

    public void open_url(String url){
        driver.get(url);
    }

    public void click_search(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(search_button_xpath)));
        search_button.click();
    }

    public Boolean error_message_1(){
        Boolean status = false;
        if (error.isDisplayed()){
            status = true;
        }
        return status;
    }

    public Boolean error_message_2(){
        Boolean status2 = false;
        if (error2.isDisplayed()){
            status2 = true;
        }
        return status2;
    }

    


}