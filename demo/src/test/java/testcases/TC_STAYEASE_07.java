package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import utilities.Jsonreader;
import pageobjects.*;


public class TC_STAYEASE_07 extends basetestclass{


    @Test
    public void test_checkout_with_empty_guest_form() throws IOException{

        JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_06.json");

        Stayease_07 test = new Stayease_07(driver);
        try{
        test.open_url(p.getProperty("url"));
        test.select_from_city(data.get("from").asText());
        test.select_stay_date(data.get("stay_month").asText(), data.get("stay_date").asText());
        test.click_search();
        test.view_rooms();
        test.select_room();
        test.continue_booking();
        test.confirm_booking();
        int total = test.get_errors();
        System.out.println(total);
        Assert.assertEquals(total, 4);
        }
        catch (Exception e){
            Assert.fail("Test failed with exception: " + e.getMessage());
        }

    }



}