package pageobjects;
import java.net.http.WebSocket;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.Action;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.checkerframework.checker.units.qual.A;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;


public class Stayease_13 extends basepageclass{

    public Stayease_02 stay2;
    public Stayease_01 stay1;
    public WebDriverWait wait;
    public int count_before_modification;
    public int count_after_modification;
    public Actions action;



    public Stayease_13 (WebDriver driver){
        super(driver);

        stay1 = new Stayease_01(driver);
        stay2 = new Stayease_02(driver);
        wait = new WebDriverWait(driver,Duration.ofSeconds(4));
        action = new Actions(driver);
    }

    @FindBy(id="sort")
    WebElement sort;


    @FindBy(xpath = "//ul[@data-testid='hotel-list']/li")
    List<WebElement> total_hotel_counts_list;

    @FindBy(xpath = "//button[@data-testid='nights-inc']")
    WebElement increase_night;

    @FindBy(xpath = "//ul[@data-testid='hotel-list']/li")
    List<WebElement> hotels_list;

    @FindBy(xpath = "//button[@data-testid='select-room-deluxe']")
    WebElement deluxe_room;

    @FindBy(id="addon-breakfast")
    WebElement add_breakfast;

    @FindBy(xpath = "//button[@data-testid='continue-booking']")
    WebElement cb;

    @FindBy(xpath = "//dd[@data-testid='confirmed-room']")
    WebElement room;

    @FindBy(xpath = "//p[@data-testid='reservation-id']")
    WebElement reservation_id;

    String five_star_id = "star-5";
    String deluxe_string = "//button[@data-testid='select-room-deluxe']";
    String room_xpath = "//dd[@data-testid='confirmed-room']";


    public void open_url(String url){
        stay2.open_url(url);
    }

    public void select_from_city(String from){
        stay2.select_from_city(from);
    }

    public void select_stay_date(String stay_month,String stay_date){
        stay2.select_stay_date(stay_month,stay_date);
    }
    
    public void increase_night_click(){
        increase_night.click();
    }

    public void click_search(){
        stay2.click_search();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(five_star_id)));
        count_before_modification = total_hotel_counts_list.size();
    }


    public void select_5_star(){
        stay2.select_5_star();
    }

    public void sort_price_low_to_high(){
        Select s1 = new Select(sort);
        s1.selectByValue("price-asc");
    }

    public void select_Palm_groove(String hotel_name){
        for (WebElement x:hotels_list){
            if (x.findElement(By.xpath("div[2]/h2")).getText().equals(hotel_name)){
                action.moveToElement(x.findElement(By.xpath("div[3]/a"))).click().perform();
                break;
            }
        }
    }

    public void select_deluxe_room(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(deluxe_string)));
        action.moveToElement(deluxe_room).click().perform();
        add_breakfast.click();

    }

    public void confirm_booking(){
        cb.click();
    }

    public void guest_and_payment_details(String first_name,String last_name,String email,String phone,String estimated_arrival,String card_number,String cvv,String exp){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("guest-last-name")));
        stay1.guest_and_payment_details(first_name,last_name,email,phone,estimated_arrival,card_number,cvv,exp);

    }

    public void accept_policy(){
        stay1.acceptpolicy();
    }

    public void c_booking(){
        stay1.confirmbooking();
    }

    public String check_room(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(room_xpath)));
        return room.getText();
    }

    public String check_reservation_id(){
        return  reservation_id.getText();
    }






}