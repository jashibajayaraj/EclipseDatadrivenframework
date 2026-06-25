package ExcelUtilities;

import java.io.FileInputStream;


import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Utilities {
	public static String getCellValue(String xl , String sheet , int r , int c) 
	{
		try {
			FileInputStream fl = new FileInputStream(xl);
			XSSFWorkbook wb = new XSSFWorkbook(fl);
			XSSFCell cell = wb.getSheet(sheet).getRow(r).getCell(c);
			
			if(cell.getCellType()==CellType.STRING) {
				return cell.getStringCellValue();
			}
			else {
				return cell.getRawValue();
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return " ";
		}
		
		
	}
	public static int rowcount(String xl , String sheet) {
		try {
		FileInputStream fl = new FileInputStream(xl);
		XSSFWorkbook wb = new XSSFWorkbook(fl);
		return wb.getSheet(sheet).getLastRowNum();
		
	}
		catch(Exception e) {
			return 0;
		}
	}

}
	

