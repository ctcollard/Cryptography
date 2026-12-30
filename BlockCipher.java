package Cryptography;

import java.util.Arrays;
import java.util.Scanner;

public class BlockCipher {

    public static void main(String[] args) {
        String userMessage;
        Scanner input = new Scanner(System.in);
        userMessage = input.nextLine();
        //String[] blockedMessage = splitString(userMessage, '~');
        //int[] myKey = {1, 4, 3, 2};
        String[] blockedMessage = splitString(userMessage, '~');
        //original order, in blocks
        System.out.println(Arrays.toString(blockedMessage));
        
    }

    public static String[] splitString(String message, char pad) {
        int size = 4;
        int[] myKey = {0, 3, 2, 1};
        int numBlocks = (message.length() + size - 1) / size;
        String[] blocks = new String[numBlocks];

        for (int i = 0; i < numBlocks; i++) {
            char[] block = new char[size];
            int start = i * size;
            for (int j = 0; j < size; j++) {
                int position = start + j;
                if (position < message.length()) {
                    block[j] = message.charAt(position);
                }
                else {
                    block[j] = pad;
                }
            }
            swipSwap(block, myKey);
            blocks[i] = new String(block);
            myKey[0] = 0;
            myKey[1] = 3;
            myKey[2] = 2;
            myKey[3] = 1;
        }
        return blocks;
    }

    public static void swipSwap(char[] arr, int[] index) {
        int i = 0;
        while (i < arr.length) {
            if (index[i] == i) {
                i++;
            }
            else {
                char a = arr[i];
                arr[i] = arr[index[i]];
                arr [index[i]] = a;

                int b = index[i];
                index[i] = index[b];
                index[b] = b;
            }
        }
    }

}
