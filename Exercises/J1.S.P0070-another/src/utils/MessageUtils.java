/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import entity.Locate;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 *
 * @author Admin
 */
public class MessageUtils {

    public static ResourceBundle loadBundle(Locate locate) {

        return ResourceBundle.getBundle(
                "resource." + locate.getBundleName(), Locale.ROOT);
    }
}
