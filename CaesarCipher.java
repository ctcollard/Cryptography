package Cryptography;

import java.util.Scanner;

public class CaesarCipher {

    Scanner input = new Scanner(System.in);
    String message = input.nextLine();
    
    public void decode(String message) {
        for (int shift = 1; shift < 26; shift++) {
            char[] decoded = new char[message.length()];

            for (int letter = 0; letter <= message.length(); letter++) {
                char c1 = decoded[letter];
                
            }
        }
    }
    
}
