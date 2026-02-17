import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class DataProviderDemo1 {

    DataFormatter formatter = new DataFormatter();
    @Test(dataProvider="driveTest")
    public void testCaseData(String greeting,String communication,String id)
    {
        System.out.println("Greeting: "+greeting);
        System.out.println("Communication: "+communication);
        System.out.println("ID: "+id);
        System.out.println("-----------------------------");
    }


    @DataProvider(name = "driveTest")
    public Object[][] getData() throws IOException {


        FileInputStream fis = new FileInputStream(new File(System.getProperty("user.dir")+"/data/TestNGDataExcel.xlsx"));
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheetAt(0);
        int rowCount = sheet.getPhysicalNumberOfRows();
        XSSFRow row = sheet.getRow(0);
        int columnCount = row.getLastCellNum();//Column Count logic

        Object[][] data = new Object[rowCount-1][row.getLastCellNum()];

        for(int i=0; i<rowCount-1; i++){
            row = sheet.getRow(i+1);//Row after Header Row
            for(int j=0; j<columnCount; j++){
                XSSFCell cell = row.getCell(j);
                data[i][j] =  formatter.formatCellValue(cell);
            }
        }
         return data;
    }

}
