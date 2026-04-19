/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configuration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author LENOVO
 */
public class Configuration {
    private static Configuration instance;
private Properties konfiguracija;
    private Configuration() {
        konfiguracija = new Properties();
        try {
            konfiguracija.load(new FileInputStream("C:\\Users\\LENOVO\\Documents\\NetBeansProjects\\SeminarskiServer\\config\\config.properties"));
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public static Configuration getInstance(){
        if(instance == null){
            instance = new Configuration();
        }
        return instance;
    }

    public String getProperty(String key){
        return konfiguracija.getProperty(key, "n/a");
    }
    
    public void setProperty(String key, String value){
        konfiguracija.setProperty(key, value);
    }
    
    public void SacuvajIzmene() throws IOException{
        try {
            konfiguracija.store(new FileOutputStream("C:\\Users\\LENOVO\\Documents\\NetBeansProjects\\SeminarskiServer\\config\\config.properties"),null);
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
    }
    
}
