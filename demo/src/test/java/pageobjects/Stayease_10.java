package pageobjects;
import java.time.Duration;
import org.apache.commons.lang3.time.DurationUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Stayease_10 extends basepageclass{

    public Stayease_01 stay1;
    public WebDriverWait wait;
    

    public Stayease_10(WebDriver driver){
        super(driver);
        stay1 = new Stayease_01(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(4));
    }

    @FindBy(xpath = "//button[@data-testid='guests-inc']")
    WebElement increase_guest;

    @FindBy(xpath = "//p[@data-testid='room-standard-capacity']")
    WebElement room_capacity_message;

    @FindBy(xpath = "//button[@data-testid='select-room-standard']")
    WebElement standard_room_select;

    String guest_value_xpath = "//span[@data-testid='guests-value']";




    public void open_url(String url){
        stay1.open_url(url);

    }

    public void select_from_city(String from){
        stay1.select_from_city(from);
    }

    public void select_stay_date(String stay_month,String stay_date){
        stay1.select_stay_date(stay_month, stay_date);
    
    }

    public void increase_guest_(){
        increase_guest.click();
        wait.until(ExpectedConditions.textToBe(By.xpath(guest_value_xpath), "3"));
        
    }


    public void click_search(){
        stay1.click_search();
    }


    public void view_rooms(){
        stay1.view_rooms();
    }

    public Boolean check_error(){
        return room_capacity_message.isDisplayed();
    }
    public Boolean button_disabled(){
        return standard_room_select.isEnabled();

    }

}