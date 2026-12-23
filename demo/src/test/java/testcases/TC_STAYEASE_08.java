package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import utilities.Jsonreader;
import pageobjects.*;


public  class TC_STAYEASE_08 extends basetestclass{




    @Test
    public void test_Invalid_phone() throws IOException {
        JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_07.json");
        try{
        Stayease_08 test_ = new Stayease_08(driver);
        test_.open_url(p.getProperty("url"));
        test_.select_from_city(data.get("from").asText());
        test_.select_stay_date(data.get("stay_month").asText(),data.get("stay_date").asText());
        test_.click_search();
        test_.view_rooms();
        test_.select_room();
        test_.continue_booking();
        test_.enter_invalid_phone(data.get("phone").asText());
        test_.confirm_booking();
        String expected_error = test_.expected_error();
        String actual_error = test_.get_error();
        Assert.assertEquals(expected_error, actual_error);
    }
    catch (Exception e){
        Assert.fail("Test failed with exception: " + e.getMessage());
    }
}
    
}