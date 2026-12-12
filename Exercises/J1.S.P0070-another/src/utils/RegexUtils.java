/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.util.regex.Pattern;

/**
 *
 * @author Admin
 */
public class RegexUtils {
    
    public static boolean matches(String input, String regex){
        
        if(input == null){
            return false;
        }
        
        return Pattern.matches(regex, input);
    }
}
