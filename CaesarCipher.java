package Cryptography;

import java.util.Scanner;

public class CaesarCipher {

   
    public void decode() {
        Scanner input = new Scanner(System.in);
        String message = input.nextLine();
        for (int shift = 1; shift < 26; shift++) {
            String decoded = "";

            for (int letter = 0; letter < message.length(); letter++) {
                
                /*if (65 <= message.charAt(letter) && message.charAt(letter)<= 122) {
                    if (Character.isLowerCase(message.charAt(letter))) {
                    decoded += (char) ((message.charAt(letter) - 'a' + shift) %26 + 'a');
                }
                if (Character.isUpperCase(message.charAt(letter))) {
                    decoded += (char) ((message.charAt(letter) - 'A' + shift) %26 + 'A');
                }*/
               char current = message.charAt(letter); 
               if (Character.isLowerCase(current)) {
                decoded += (char) ((current - 'a' + shift) % 26 + 'a');
                }
                else if (Character.isUpperCase(current)) {
                    decoded += (char) ((current - 'A' + shift) % 26 + 'A');
                }
                else {
                    decoded = decoded + current;
                }
                
            
            }
            System.out.println(decoded);
        }
    }

    public static void main(String[] args) {
        CaesarCipher myCipher = new CaesarCipher();
        myCipher.decode();
    }
    
}
