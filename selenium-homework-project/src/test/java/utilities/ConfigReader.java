package utilities;

import java.io.FileReader;
import java.util.Properties;

public class ConfigReader {

    public static Properties properties;

    public static void initializeProperties() {
        try {
            //here we are creating an object of FileReader and passing the path to it.
            //FileReader is a class in java which is used to read info from files
            //it throws an exception which is why we have it surrounded in a try catch block
            FileReader fileReader = new FileReader("src/test/resources/config.properties.properties");
            //here we are initialize our properties object
            properties = new Properties();
            //here we are using the .load(fileReader)method in order to pass the file reader to the properties object
            properties.load(fileReader);
        } catch (Exception e) {
            //here we are just printing the exception stack trace if there is one caught
            e.printStackTrace();
        }
    }
    public static String getProperties(String key){
        //here we are returning the value store inside of the key as a argument to this method
        return properties.getProperty(key);

    }
}