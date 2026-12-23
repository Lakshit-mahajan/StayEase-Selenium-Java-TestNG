package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import utilities.Jsonreader;
import pageobjects.*;

public class TC_STAYEASE_06 extends basetestclass{


    @Test
    public void test_search_without_destination(){
        Stayease_06 stay6 = new Stayease_06(driver);
        try{
                stay6.open_url(p.getProperty("url"));
                stay6.click_search();
                Boolean status = stay6.error_message_1();
                Boolean status2 = stay6.error_message_2();

                Assert.assertTrue(status);
                Assert.assertTrue(status2);
                
        }

        catch (Exception e){
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
}
