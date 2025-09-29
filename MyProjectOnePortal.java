/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package myprojectone.portal;
import java.util.*;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;


/**
 *
 * @author Hp
 */

public class MyProjectOnePortal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // عملت هيك عشان تظهر الكتابة بالعربي 
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));            
        } catch (UnsupportedEncodingException e) {
            System.out.println("خطأ في الترميز: " + e.getMessage());
        }

        
        StudentPortal portal = new StudentPortal(); 
        portal.menu();
    
        
        
        
        
    }
    
    
}
