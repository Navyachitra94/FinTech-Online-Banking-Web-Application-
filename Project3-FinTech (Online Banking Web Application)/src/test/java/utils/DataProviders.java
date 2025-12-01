package utils;

import org.testng.annotations.DataProvider;

public class DataProviders {

    private static final String TESTDATA_PATH = "src/test/resources/parabank.xlsx";

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return ExcelUtil.getSheetData(TESTDATA_PATH, "Login");
    }

    // If you want more sheets later:
    // @DataProvider(name = "transferData")
    // public Object[][] transferData() {
    //     return ExcelUtil.getSheetData(TESTDATA_PATH, "Transfer");
    // }
}
