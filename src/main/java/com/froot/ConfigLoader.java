package com.froot;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigLoader {
    public static String getApiKey() throws Exception {
        Properties props = new Properties();
        props.load(new FileInputStream("config.properties"));
        return props.getProperty("api.key");
    }
}