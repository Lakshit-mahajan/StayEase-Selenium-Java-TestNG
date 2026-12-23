package pageobjects;
import java.time.Duration;

import org.apache.commons.collections4.functors.WhileClosure;
import org.apache.commons.lang3.time.DurationUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import lombok.val;


public class Stayease_11 extends basepageclass{

    public Stayease_01 stay1;
    public WebDriverWait wait;
    public Boolean status;
    public Boolean status2 ;
    

    public Stayease_11(WebDriver driver){
        super(driver);
        stay1 = new Stayease_01(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(4));
        status2 = true;
    }


    @FindBy(xpath = "//button[@data-testid='nights-dec']")
    WebElement night_decrease_button;

    @FindBy(xpath = "//button[@data-testid='nights-inc']")
    WebElement night_increase_button;

    @FindBy(xpath = "//span[@data-testid='nights-value']")
    WebElement nights_text;

    public void open_url(String url){
        stay1.open_url(url);

    }

    public void select_from_city(String from){
        stay1.select_from_city(from);
    }

    public void select_stay_date(String stay_month,String stay_date){
        stay1.select_stay_date(stay_month, stay_date);
    
    }

    public Boolean decrease_night(){

        while (true) {
            String value = nights_text.getText();
            if (!value.equals("1")){
                night_decrease_button.click(); 
                value = nights_text.getText();   

            }
            if (value.equals("1")){
                status = night_decrease_button.isEnabled();
            }  
            return status;

        }
    } 

    public Boolean increase_night(){

    
            String value = nights_text.getText();
            while (!value.equals("14")) {
                night_increase_button.click(); 
                value = nights_text.getText();
            }
            if (value.equals("14")){
                status2 = night_increase_button.isEnabled();
                return status2;
            }  
            return status2;
        }
    } 
