package com.cookdtv.automation.generic.FileUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class File {

   

    public String GetData(String Key) throws Exception {

        FileInputStream fis = new FileInputStream(
            "src/test/resources/ConfigurationData/PropertyFile.properties");

        Properties p = new Properties();
        p.load(fis);
        return p.getProperty(Key);
    }


}