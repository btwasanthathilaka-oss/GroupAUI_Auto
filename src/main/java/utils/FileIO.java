package utils;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class FileIO {

    public static List<Map<String, String>> readExcelData(String path, String sheetName) throws IOException {

        List<Map<String, String>> returnDataList = new ArrayList<>();
        List<String> headers = new ArrayList<>();
        
        FileInputStream fileInputStream = new FileInputStream(new File(path));
        XSSFWorkbook xssfWorkbook = new XSSFWorkbook(fileInputStream);
        XSSFSheet xssfSheet = xssfWorkbook.getSheet(sheetName);

        IntStream.range(0, xssfSheet.getLastRowNum()+1).forEach((index) -> {
            XSSFRow xssfRow = xssfSheet.getRow(index);
            if (xssfRow != null) {
                if(index == 0){
                    IntStream.range(0, xssfRow.getLastCellNum()).forEach((colIndex) -> {
                        XSSFCell xssfCell = xssfRow.getCell(colIndex);
                        if (xssfCell != null) {
                            headers.add(xssfCell.getStringCellValue());
                        }
                    });
                }else{
                    Map<String, String> rowData = new HashMap<>();
                    IntStream.range(0, xssfRow.getLastCellNum()).forEach((colIndex) -> {
                        XSSFCell xssfCell = xssfRow.getCell(colIndex);
                        if (xssfCell != null) {
                            rowData.put(headers.get(colIndex), xssfCell.getStringCellValue());
                        } else {
                            rowData.put(headers.get(colIndex), "");
                        }
                    });
                    returnDataList.add(rowData);
                }
            }
        });
        
        xssfWorkbook.close();
        fileInputStream.close();
        
        return returnDataList;
    }

}
