import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ExcelDemo {

    @Test
    public void getExcel() throws IOException {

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
                //data[i][j] = row.getCell(j).toString();
                System.out.println(row.getCell(j));
            }

            System.out.println("-----------------------------");
        }

    }

}
