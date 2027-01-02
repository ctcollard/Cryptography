package Cryptography;


import java.util.Scanner;

public class BlockCipher {

    public static void main(String[] args) {
        String userMessage;
        Scanner input = new Scanner(System.in);
        userMessage = input.nextLine();
        String[] blockedMessage = splitString(userMessage, '~');
        System.out.println(noTilde(String.join("",blockedMessage), '~'));

    }

    public static String[] splitString(String message, char pad) {
        int size = 4;
        //I made the key 0321 instead of 1432 because it has the same effect of switching the second and last elements and it allowed me to have the elements represent the indices.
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
            //I decided to just brute force reset the key for each turn through the for loop to avoid errors.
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

    public static String noTilde(String text, char pad) {
        int end = text.length();
        while (end > 0 && text.charAt(end - 1) == pad) {
            end--;
        }
        return text.substring(0, end);
    }

}
