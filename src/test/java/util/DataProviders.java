package util;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {
    @DataProvider(name="Logindata")
   public String[][] getdata() throws IOException {
String path= System.getProperty("user.dir")+"\\testdata\\Opencart_LoginData.xlsx";
ExcelUtility excelUtility = new ExcelUtility(path);
        int totalrows=excelUtility.getRowCount("Sheet1");
        int totalcols=excelUtility.getCellCount("Sheet1",1);

        String logindata[][]=new String[totalrows][totalcols];//created for two dimension array which can store the data user and password

        for(int i=1;i<=totalrows;i++)  //1   //read the data from xl storing in two deminsional array
        {
            for(int j=0;j<totalcols;j++)  //0    i is rows j is col
            {
                logindata[i-1][j]= excelUtility.getCellData("Sheet1",i, j);  //1,0
            }
        }
        return logindata;//returning two dimension array
    }
}
