package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import pageobjects.Stayease_10;
import pageobjects.Stayease_11;

import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import utilities.Jsonreader;

public class TC_STAYEASE_11 extends basetestclass{

    @Test
    public void test_Night_stepper_bounds() throws IOException{

    try{
    JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_10.json");
    Stayease_11 test_ = new Stayease_11(driver);
    test_.open_url(p.getProperty("url"));
    test_.select_from_city(data.get("from").asText());
    test_.select_stay_date(data.get("stay_month").asText(),data.get("stay_date").asText());
    Boolean status = test_.decrease_night();
    Assert.assertFalse(status);
    Boolean status2 = test_.increase_night();
    Assert.assertFalse((status2));
    }
    catch (Exception e){
        Assert.fail("Test failed with exception: " + e.getMessage());
    }




}
}