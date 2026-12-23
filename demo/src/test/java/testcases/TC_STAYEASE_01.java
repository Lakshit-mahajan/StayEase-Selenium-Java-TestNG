package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import basetest.basetestclass;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.support.ui.Select;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import utilities.Jsonreader;
import utilities.Jsonreader;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.FindBy;

import pageobjects.*;

public class TC_STAYEASE_01 extends basetestclass {

    @Test
    public void test_book_a_hotel_end_to_end() throws IOException{

        JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_01.json");


        Stayease_01 l = new Stayease_01(driver);
        try{
        l.open_url(p.getProperty("url"));
        l.select_from_city(data.get("from").asText());
        l.select_stay_date(data.get("stay_month").asText(),data.get("stay_date").asText());
        l.click_search();
        l.view_rooms();
        l.select_room();
        l.guest_and_payment_details(
            data.get("first_name").asText(),
            data.get("last_name").asText(),
            data.get("email").asText(),
            data.get("phone").asText(),
            data.get("estimated_arrival").asText(),
            data.get("card_number").asText(),
            data.get("cvv").asText(),
            data.get("exp").asText()
        );
        l.acceptpolicy();
        l.confirmbooking(); 
        Boolean id_empty = l.id.isEmpty();
        Assert.assertFalse(id_empty,"id is empty some error occured");
    }
    catch (Exception e){
        Assert.fail("Test failed with exception: " + e.getMessage());
    } 
    }
}

