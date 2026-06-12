package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.RegistrationPage;

import java.time.Duration;
import java.util.HashMap;
import java.util.Set;

public class RegistrationTestCase  {
    @Test(groups = {"smoke"})
    void Registeruser() {
        String str = "I belong to the world";
        String[] nstr = str.split("\\s");
        for (String s : nstr) {
            String newStr = "";
            char[] arr = s.toCharArray();
            for (char d : arr) {
                newStr = d + newStr;
            }
            System.out.print(newStr);
            System.out.print(" ");
        }
    }
       @Test(groups = {"smoke"})
        void Registeruuser(){
            String str="I belong to the world";
            String[] nstr=str.split("\\s");
            for(String s : nstr){
                String newStr="";
                char[] arr =s.toCharArray();
                for(char d : arr){
                    newStr = d + newStr;
                }
                System.out.print(newStr);
                System.out.print(" ");
            }}

    @Test(groups = {"smoke"},alwaysRun = true)
    public void Test2()
    {
        System.out.println("test2");
        Assert.assertEquals(true, true);
    }

    @Test(groups = {"smoke"})
           public void Test1()
           {
               System.out.println("test1");
               Assert.assertEquals(false, true);
           }




    }
