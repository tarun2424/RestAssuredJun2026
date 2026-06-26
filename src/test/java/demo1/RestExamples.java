package demo1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class RestExamples {

	//To check value present in headers
	@Test
	public void test_responseHeaderData() {
		given()
		.accept(ContentType.JSON)
		.header("x-api-key","your api key")
	.when()
		.get("https://reqres.in/api/users?page=2")
	.then()
		.assertThat()
		.statusCode(200)
	 .and()
	 	.contentType(ContentType.JSON)
	 .and()
	 	.header("Connection", "keep-alive")
		.log().all();
	}
	
	//Query Parameter
	@Test
	public void test_queryParam() {
		given()
			.accept(ContentType.JSON)
			.header("x-api-key","your api key")
			.queryParam("page", "2")
			.log().all()
		.when()
			.get("https://reqres.in/api/users")
		.then()
			.assertThat()
			.and()
			.body("data[1].first_name", equalTo("Lindsay"))
			.body("data.first_name", hasItems("Michael","Lindsay","Tobias"))
			.log().all();
	}
	
	//Path Parameter
	@Test
	public void test_pathParam() {
		int[] userIds = {1,2,3,4};
		
		for(int id: userIds)
		{
			given()
			.pathParam("id",id)
		.when()
			.get("https://jsonplaceholder.typicode.com/posts/{id}")
		.then()
			.statusCode(200)
			.log().all();
		}
		
	}
	
	//Create Data Provider
	@DataProvider(name="UserId")
	public Object[][] createData1() {
		 return new Object[][] {
		   {1},
		   {2},
		   {3},
		   {4}
		 };
		}

	//Creating Data Provider to read data from Excel file
	 @DataProvider(name = "excelData")
	    public Object[][] provideDataFromExcel() throws Exception {
	      
	        String excelFilePath = "src/test/resources/Sample1.xlsx";

	        // Read the file and get the workbook
	        FileInputStream fis = new FileInputStream(excelFilePath);
	        XSSFWorkbook workbook = new XSSFWorkbook(fis);
	        
	        // Get the workbook with name Sheet1
	        XSSFSheet sheet = workbook.getSheet("Sheet1");;
	        
	        // Get the number of rows and columns with data
	        int rowCount = sheet.getLastRowNum();
	        int colCount = sheet.getRow(0).getLastCellNum();
	        
	        // Create a 2D array to hold the data, skipping the header row
	        Object[][] data = new Object[rowCount][colCount];
	        
	        // Loop through each row (starting from 1 to skip the header)
	        for (int i = 1; i <= rowCount; i++) {
	            XSSFRow row = sheet.getRow(i);
	            
	            // Loop through each column
	            for (int j = 0; j < colCount; j++) {
	                XSSFCell cell = row.getCell(j);
	                
	                // Get cell data based on its type
	                switch (cell.getCellType()) {
	                    case STRING:
	                        data[i-1][j] = cell.getStringCellValue();
	                        break;
	                    case NUMERIC:
	                        data[i-1][j] = (int) cell.getNumericCellValue();
	                        break;
	                    case BOOLEAN:
	                        data[i-1][j] = cell.getBooleanCellValue();
	                        break;
	                    default:
	                        data[i-1][j] = "";
	                }
	            }
	        }
	        
	        // Close the file stream and workbook
	        fis.close();
	        workbook.close();
	        
	        return data;
	    }
	
	//passing values to the parameters from Data Provider
	@Test(dataProvider="excelData")
	public void test_DataDriven(int a) {
		given()
		.pathParam("id",a)
		.log().all()
	.when()
		.get("https://jsonplaceholder.typicode.com/posts/{id}")
	.then()
		.statusCode(200)
		.log().all();
	}
	
	//Response Specification Builder
	ResponseSpecification checkStatusAndContentType = new ResponseSpecBuilder()
			.expectStatusCode(200)
			.expectContentType(ContentType.JSON).build();
	
	@Test
	public void test_usingRespSpec() {
		given()
			.accept(ContentType.JSON)
			.header("x-api-key","your api key")
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()
			.assertThat()
			.spec(checkStatusAndContentType)
		.and()
			.body("data[1].first_name", equalTo("Lindsay"))
		.and()
			.body("data.first_name", hasItems("Michael","Lindsay","Tobias"))
			.log().all();
	}
	
	
	
}
