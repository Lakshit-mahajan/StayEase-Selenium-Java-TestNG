package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import pageobjects.Stayease_10;

import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import utilities.Jsonreader;

public class TC_STAYEASE_10  extends basetestclass{

    @Test
    public void test_room_capacity() throws IOException,InterruptedException{

        try{
        JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_09.json");
        Stayease_10 test_ = new Stayease_10(driver);
        test_.open_url(p.getProperty("url"));
        test_.select_from_city(data.get("from").asText());
        test_.select_stay_date(data.get("stay_month").asText(),data.get("stay_date").asText());
        test_.increase_guest_();
        test_.click_search();
        test_.view_rooms();
        Boolean status_message = test_.check_error();
        Boolean button_status = test_.button_disabled();
        Assert.assertTrue(status_message);
        Assert.assertFalse(button_status);
        }
        catch (Exception e){
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }

    
}
