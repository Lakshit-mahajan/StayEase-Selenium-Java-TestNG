package pageobjects;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Stayease_03 extends basepageclass {

    public Stayease_01 stay1;
    public WebDriverWait wait;
    public Double tax_before;
    public Double tax_after;
    public Double price_before;
    public Double price_after;

    
    public Stayease_03(WebDriver driver){
        super(driver);
        this.stay1 = new Stayease_01(driver);
        wait = new WebDriverWait(driver,Duration.ofSeconds(4));
    }


    // webelements

    @FindBy(id="addon-breakfast")
    WebElement addon_breakfast;

     @FindBy(id="addon-pickup")
    WebElement airport_pickup_addon;

    @FindBy(xpath = "//dd[@data-testid='price-taxes']")
    WebElement tax_price;

    @FindBy(xpath ="//dd[@data-testid='price-addons']")
    WebElement price_addon;

    @FindBy(xpath = "//dd[@data-testid='price-total']")
    WebElement total_price;

    String price_addon_locator = "//dd[@data-testid='price-addons']";



    // action methods

    public void open_url(String url){
        driver.get(url);
    }


    public void select_from_city(String from){
        stay1.select_from_city(from);
    }

    public void select_stay_date(String stay_month,String stay_date){
        stay1.select_stay_date(stay_month,stay_date);
    }

    public void click_search(){
        stay1.click_search();
    }

    public void view_rooms(){
        stay1.view_rooms();
    }

    public void select_room(){
        stay1.select_room();
    }   
    
    public void add_on_breakfast(){

        
        String total_before_string = total_price.getText();
        price_before = Double.parseDouble(total_before_string.substring(1));
        String tax_before_string = tax_price.getText();
        tax_before = Double.parseDouble(tax_before_string.substring(1));

        addon_breakfast.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(price_addon_locator)));
    }
    public void add_on_airport_pickup(){
        airport_pickup_addon.click();

        String tax_after_string = tax_price.getText();
        tax_after = Double.parseDouble(tax_after_string.substring(1));

        String total_after_string = total_price.getText();
        price_after = Double.parseDouble(total_after_string.substring(1));
    }


}
