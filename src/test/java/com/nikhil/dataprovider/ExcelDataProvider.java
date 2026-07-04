package com.nikhil.dataprovider;

import com.nikhil.excel.ExcelUtility;
import org.testng.annotations.DataProvider;

import java.io.IOException;

public class ExcelDataProvider {

    @DataProvider(name = "userData")
    public Object[][] getUserData() throws IOException {

        return ExcelUtility.getTestData("Users");
    }
}