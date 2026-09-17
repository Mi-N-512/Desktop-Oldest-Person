/*Contributor 08/12/21
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package oldest;
import javax.swing.*;
import java.util.*;
/**
 *
 * @author Contributor
 */
public class Oldest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String details = JOptionPane.showInputDialog("Enter the name and age. type \"stop and your best number\" to end progrsm");
        Scanner scStr = new Scanner (details); 
         String name = scStr.next();
         String hiName="";
         int age = scStr.nextInt();
         int hiAge=0;
         scStr.close ();
         if (!name.equalsIgnoreCase("Stop"))
         {
            hiName = name;
            hiAge = age;
            details = JOptionPane.showInputDialog("Enter the name and age. type \"stop and your best number\" to end progrsm");
            scStr = new Scanner (details); 
            name = scStr.next();
            age = scStr.nextInt();
            scStr.close ();
         }
         while (!name.equalsIgnoreCase("Stop"))
         { if (age > hiAge)
         {hiName = name;
          hiAge = age;}
          details = JOptionPane.showInputDialog("Enter the name and age");
          scStr = new Scanner (details); name = scStr.next();
            age = scStr.nextInt(); scStr.close ();
         }
         System.out.println ("The oldest boy was " + hiName + " who is " + hiAge + " years old");
    }
    
}
