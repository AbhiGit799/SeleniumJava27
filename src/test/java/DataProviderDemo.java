import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {

    @Test(dataProvider="testData")
    public void testCaseData(String greeting,String communication,int id)
    {
        System.out.println("Greeting: "+greeting);
        System.out.println("Communication: "+communication);
        System.out.println("ID: "+id);
        System.out.println("-----------------------------");
    }


    @DataProvider(name = "testData")
    public Object[][] getData()
    {
        Object[][] data = {{"hello","text","1"},
                {"bye","message","143"},
                {"solo","call","453"}
        };

        return data;
    }

}
