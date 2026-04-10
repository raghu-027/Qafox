package utils;

import org.testng.annotations.DataProvider;
import java.io.IOException;

public class DataProviders {

    static final String FILE_PATH = System.getProperty("user.dir")
            + "/src/test/resources/testdata.xlsx";

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() throws IOException {
        return new ExcelReader(FILE_PATH).getSheetData("LoginData");
    }

    @DataProvider(name = "searchData")
    public Object[][] getSearchData() throws IOException {
        return new ExcelReader(FILE_PATH).getSheetData("SearchData");
    }

    @DataProvider(name = "productData")
    public Object[][] getProductData() throws IOException {
        return new ExcelReader(FILE_PATH).getSheetData("ProductData");
    }

    @DataProvider(name = "registerData")
    public Object[][] getRegisterData() throws IOException {
        return new ExcelReader(FILE_PATH).getSheetData("RegisterData");
    }
}
