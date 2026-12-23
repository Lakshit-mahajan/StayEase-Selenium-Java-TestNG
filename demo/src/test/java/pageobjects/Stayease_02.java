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


public class Stayease_02 extends basepageclass{
   
    public Stayease_01 stay1;
    public WebDriverWait wait;
    public int count_before_modification;
    public int count_after_modification;
    public List<Integer> list1 = new ArrayList<>();
    public List<Integer> list2 ;

    public Stayease_02(WebDriver driver){
        super(driver); 
        this.stay1 = new Stayease_01(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(4));
    }

    // webelements

    String five_star_id = "star-5";

    @FindBy(id="star-5")
    WebElement five_star;

    @FindBy(xpath = "//ul[@data-testid='hotel-list']/li")
    List<WebElement> total_hotel_counts_list;

    @FindBy(id="max-price")
    WebElement max_price;

    @FindBy(id="amenity-wifi")
    WebElement add_amenity;

    @FindBy(id="sort")
    WebElement sort;

    @FindBy(xpath = "//div[@data-testid='hotel-price']")
    List<WebElement> hotel_price;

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
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(five_star_id)));
        count_before_modification = total_hotel_counts_list.size();
    }


    public void select_5_star(){
        five_star.click();
    }

    public void lower_max_price(){

        for (int i=0;i<=4;i++){
         max_price.sendKeys(Keys.ARROW_LEFT);  // lower the max price 5 times 
        }
    }

    public void sort_price_low_to_high(){
        Select s1 = new Select(sort);
        s1.selectByValue("price-asc");
    }

    public void add_amenity(){
        add_amenity.click();
        count_after_modification = total_hotel_counts_list.size();
    }

    public void get_price(){

        for (WebElement x: hotel_price){
            String price = x.getText();
            String numeric = price.substring(1);
            int price_int = (int) Double.parseDouble(numeric);
            list1.add(price_int);
        }
        list2 = new ArrayList<>(list1);
        Collections.sort(list2);
}
}