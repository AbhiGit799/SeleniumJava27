import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

public class DataDriven {

    public ArrayList<String> getData(String testCaseName) throws IOException {

        FileInputStream fis = new FileInputStream(new File(System.getProperty("user.dir")+"/data/DataExcel.xlsx"));

        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        System.out.println("Number of Sheets in ExcelWorkBook = "+workbook.getNumberOfSheets());
        System.out.println();


        int sheets = workbook.getNumberOfSheets();

        ArrayList<String> a = new ArrayList<String>();

        for(int i=0; i<sheets; i++){
            if(workbook.getSheetName(i).equalsIgnoreCase("testdata")){
                System.out.println("Sheet found");
            }

            XSSFSheet sheet = workbook.getSheetAt(i);

            Iterator<Row> rows = sheet.iterator();

            //sheet is collection of rows.
            // row is collection of cells

            Row firstrow = rows.next();

            Iterator<Cell> ce = firstrow.cellIterator();

            int k=0;
            int column=0;

            while (ce.hasNext())
            {
                Cell value = ce.next();
                if(value.getStringCellValue().equalsIgnoreCase("Testcases")){
                    System.out.println("Testcases column found");
                    column = k;
                }
                k++;
            }

            System.out.println(column);

            //once column is identified then scan entire testcase column to identify purchase testcase row
            while (rows.hasNext())
            {
                Row r = rows.next();
                if(r.getCell(column).getStringCellValue().equalsIgnoreCase(testCaseName)){
                    //after you grab purchase testcase row = pull all the data of that row and feed into test
                    Iterator<Cell> cv = r.cellIterator();
                    while (cv.hasNext()){
                        //System.out.println(cv.next().getStringCellValue());
                        Cell c = cv.next();
                        if(c.getCellType()== CellType.STRING){
                            a.add(c.getStringCellValue());
                        }
                        else {
                            a.add(NumberToTextConverter.toText(c.getNumericCellValue()));
                        }


                    }
                }
            }

        }

        return a;
    }


}
