package im.table;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.ss.usermodel.*;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {
	public static void main(String[] args) throws IOException  {
		File f=new File("C:\\Users\\SATHISHKUMAR\\eclipse-workspace\\NEWPROJECTMAAVAN\\src\\main\\resources\\sample for testing.xlsx");
		FileInputStream fi=new FileInputStream(f);
		Workbook w=new XSSFWorkbook(fi);
//		getSheet
		Sheet sh=w.getSheet("Sheet1");
		
//		getRow
		Row r=sh.getRow(1);
//		getCell
		Cell c=r.getCell(3);
		System.out.println(c);
//		total no of rows
		int nr = sh.getPhysicalNumberOfRows();
		System.out.println("No of rows  =  "+nr);
//		total no of cells
		int nc = r.getPhysicalNumberOfCells();
		System.out.println("No of cells   = "+nc);
		System.out.println("_________________________________");
		for(int i=0;i<r.getPhysicalNumberOfCells();i++) {
		System.out.println(r.getCell(i));
		}
		System.out.println("_________________________________");
		for (int i=0;i<sh.getPhysicalNumberOfRows();i++) {
			Row r1 = sh.getRow(i);
			for(int p=0;p<r1.getPhysicalNumberOfCells();p++) {
				System.out.println("\n"+ r1.getCell(p));
			}
		}
		System.out.println("_________________________________");
		CellType cellType = c.getCellType();
		System.out.println(cellType);
		
		switch (cellType) {
		case STRING:
			 System.out.println(c.getStringCellValue());
			break;
		case NUMERIC:
			if (DateUtil.isCellInternalDateFormatted(c)) {
				Date dateCellValue = c.getDateCellValue();
				SimpleDateFormat sd=new SimpleDateFormat("D-MM-YYYY");
				System.out.println(sd.format(dateCellValue));
			 }
			 else {
				 double numericCellValue = c.getNumericCellValue();
				 long l=(long) numericCellValue;
				 System.out.println(String.valueOf(l));
			 }
			

		default:
			break;
		}
		
		
	}
	
	

}
