package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import pageobjects.Stayease_12;
import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import utilities.Jsonreader;

public class TC_STAYEASE_12 extends basetestclass{

    @Test
    public void test_Invalid_email_format() throws IOException{

    try{
    JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_11.json");
    Stayease_12 test_ = new Stayease_12(driver);
    test_.open_url(p.getProperty("url"));
    test_.select_from_city(data.get("from").asText());
    test_.select_stay_date(data.get("stay_month").asText(),data.get("stay_date").asText());
    test_.click_search();
    test_.view_rooms();
    test_.select_room();
    test_.continue_to_booking_text();
    test_.enter_email(data.get("email").asText());
    test_.confirm_booking_button();
    String error = test_.get_error();
    String expected_error = "Enter a valid email";
    Assert.assertEquals(error, expected_error);
    }
    catch (Exception e){

        Assert.fail("Test failed with exception: " + e.getMessage());

    }
}
}