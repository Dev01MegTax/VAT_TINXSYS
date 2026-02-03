/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 * This particular class is for the purpose of generating random String
 * While generating random password the class keeps in mind that it must obey the rules followed by NIC
 * while generating random string it jsut generates random string with special characters embedded into it
 * This particular class is written by Rajib Bhattacharjee of Jorhat Engineering College and you can check the class and the other things as and when needed
 */

package Util;

import java.util.Random;

/**
 *
 * @author Rajib Bhattacharjee, Trainee at NIC shillong, MCA from Jorhat Engineering College 
 * Contact: Email: mrg999.raj@gmail.com phone: +91-9864992451
 */
public class RandomStringGenerator {
    //characters from which the password is to be made or created
    //0-22  small letters
    //23-45 capital letter
    //46-55 digits
    //56-67 characters that are allowed
    // I, i, L, l, O, o are left out as confusing with digits
    
    private char[] goodCharacter={ 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'j', 'k', 'm', 'n', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z',
                                   'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'J', 'K', 'M', 'N', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 
                                   '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
                                  };
    
    
    //getting the generated password
    public String getGeneratedPassword(int passwordLength)
    {
        return generateRandomPassword(passwordLength);
    }
    //for any string of any length
    public String getAnyRandomString(int anyStringLength)
    {
        return generateAnyRandomString(anyStringLength);
    }
    //Here i will write the method where the random number is generated
    private String generateRandomPassword(int passwordLength)
    {
        //Some covaention that are followed in this function to match the required pattern is as follows
        // 1-- default length will be 10 character long..if anything greater than 10 is set than it is overridden
        // 2-- 1st character is a capitalized english alphabet
        // 3-- 2,3,4,5 characters are lowercase alphabets
        // 4-- 6 th character is special character
        // 5-- 7-10 are decimal digits
        // 6-- if length is greater than 10 than any rule can follow
        // this portion is done to satisfy the NIC needs so that randomly generated string obeys the rule
        ////here goes the function
        if(passwordLength<1)
        {
            //throw new IllegalArgumentException("length cannot be negative");
            passwordLength = 10;
        }
        else if(passwordLength<10)
        {
            //Setting the default length so that kihor take ....
            passwordLength = 10;
        }
        //declaring the randomizer
        Random rn = new Random();
        //the String for the password
        StringBuilder sb= new StringBuilder();
        
        //running the loop to generate the password
        for(int i=0; i<passwordLength; i++)
        {
            if(i<1)
            {
                //for first character which will be uppercase
                 sb.append(goodCharacter[23+rn.nextInt(23)]);  //getting the uppercase range 23-45
            }
            else if(i<5)
            {
                //next 4 lower case letters
                sb.append(goodCharacter[rn.nextInt(23)]);  //getting the lowercase range 0-22
            }
            else if(i<6)
            {
                //next one special character
                sb.append(goodCharacter[56+rn.nextInt(12)]);  //getting the special character range 56-67
            }
            else if(i<10)
            {
                //next 4 numerical digits
                sb.append(goodCharacter[46+rn.nextInt(10)]);  //getting the digit range 46-55
            }
            else
            {
                //follow any rule
                sb.append(goodCharacter[rn.nextInt(goodCharacter.length)]);  //foloowing any range for the rest
            }
        }//end of the for loop
        
        return sb.toString();//Returning the generated password
    }
    
    //this function produces any random String
    private String generateAnyRandomString(int anyStringLength)
    {
         
        if(anyStringLength<1)
        {
            //throw new IllegalArgumentException("length cannot be negative");
            anyStringLength = 5;
        }
        else if(anyStringLength<5)
        {
            //Setting the default length so that kihor take ....
            anyStringLength = 5;
        }
        //declaring the randomizer
        Random rn = new Random();
        //the String for the anyString
        StringBuilder sb= new StringBuilder();
        
        //running the loop to generate the anyString
        for(int i=0; i<anyStringLength; i++)
        {
                //follow any rule
                sb.append(goodCharacter[rn.nextInt(goodCharacter.length)]);  //foloowing any range for the rest
        }//end of the for loop
        
        return sb.toString();//Returning the generated password
    }
}

