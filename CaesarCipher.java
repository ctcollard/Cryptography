package Cryptography;

import java.util.Scanner;

public class CaesarCipher {

   
    public void decode() {
         Scanner input = new Scanner(System.in);
        String message = input.nextLine();
        for (int shift = 1; shift < 26; shift++) {
            String decoded = " ";

            for (int letter = 0; letter < message.length(); letter++) {
                
                if (65 <= message.charAt(letter) && message.charAt(letter)<= 122) {
                    if (Character.isLowerCase(message.charAt(letter))) {
                    decoded += (char) ((message.charAt(letter) + shift)%26 + 'a');
                }
                if (Character.isUpperCase(message.charAt(letter))) {
                    decoded += (char) ((message.charAt(letter) + shift) %26 + 'A');
                }
                }
                
            
            }
            //System.out.println(message);
            System.out.println(decoded);
        }
    }

    public static void main(String[] args) {
        CaesarCipher myCipher = new CaesarCipher();
        myCipher.decode();
    }
    
}
