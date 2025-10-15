
/**
 * This is a utility class that encrypts and decrypts a phrase using three
 * different approaches.
 * 
 * The first approach is called the Vigenere Cipher.Vigenere encryption is a
 * method of encrypting alphabetic text based on the letters of a keyword.
 * 
 * The second approach is Playfair Cipher. It encrypts two letters (a digraph)
 * at a time instead of just one.
 * 
 * The third approach is Caesar Cipher. It is a simple replacement cypher.
 * 
 * @author Huseyin Aygun
 * @version 8/3/2025
 */
/*
 * Class: CMSC203 
 * Instructor: Professor Farnaz Eivazi
 * Description: 3 different encryption methids w decrypytion
 * Due: 10/14/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming  assignment independently. 
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Ashvin Thirumal
*/


import java.util.ArrayList;


public class CryptoManager
{
    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    private static final String ALPHABET64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 !\"#$%&'()*+,-./:;<=>?@[\\]^_";

    public static boolean isStringInBounds(String plainText)
    {
        for (int i = 0; i < plainText.length(); i++)
        {
            if (plainText.charAt(i) < LOWER_RANGE || plainText.charAt(i) > UPPER_RANGE)
            {
                return false;
            }
        }
        return true;
    }

    public static String vigenereEncryption(String plainText, String key)
    {
        if (!isStringInBounds(plainText))
        {
            return "The selected string is not in bounds, Try again.";
        }

        ArrayList<Character> result = new ArrayList<Character>();

        for (int i = 0; i < plainText.length(); i++)
        {
            int shift = key.charAt(i % key.length()) - 'A';
            char c = (char)(plainText.charAt(i) + shift);
            if (c > UPPER_RANGE)
            {
                c = (char)(c - RANGE);
            }
            result.add(c);
        }

        String output = "";
        for (char c : result)
        {
            output += c;
        }

        return output;
    }

    public static String vigenereDecryption(String encryptedText, String key)
    {
        if (!isStringInBounds(encryptedText))
        {
            return "The selected string is not in bounds, Try again.";
        }

        ArrayList<Character> result = new ArrayList<Character>();

        for (int i = 0; i < encryptedText.length(); i++)
        {
            int shift = key.charAt(i % key.length()) - 'A';
            char c = (char)(encryptedText.charAt(i) - shift);
            if (c < LOWER_RANGE)
            {
                c = (char)(c + RANGE);
            }
            result.add(c);
        }

        String output = "";
        for (char c : result)
        {
            output += c;
        }

        return output;
    }

    public static String caesarEncryption(String plainText, int key)
    {
        if (!isStringInBounds(plainText))
        {
            return "The selected string is not in bounds, Try again.";
        }

        ArrayList<Character> result = new ArrayList<Character>();

        for (int i = 0; i < plainText.length(); i++)
        {
            char c = (char)((plainText.charAt(i) - LOWER_RANGE + key) % RANGE + LOWER_RANGE);
            result.add(c);
        }

        String output = "";
        for (char c : result)
        {
            output += c;
        }

        return output;
    }

    public static String caesarDecryption(String encryptedText, int key)
    {
        if (!isStringInBounds(encryptedText))
        {
            return "The selected string is not in bounds, Try again.";
        }

        ArrayList<Character> result = new ArrayList<Character>();

        for (int i = 0; i < encryptedText.length(); i++)
        {
            char c = (char)((encryptedText.charAt(i) - LOWER_RANGE - key + RANGE) % RANGE + LOWER_RANGE);
            result.add(c);
        }

        String output = "";
        for (char c : result)
        {
            output += c;
        }

        return output;
    }

    public static String playfairEncryption(String plainText, String key)
    {
        if (!isStringInBounds(plainText))
        {
            return "The selected string is not in bounds, Try again.";
        }

        char[][] matrix = new char[8][8];
        int idx = 0;
        String used = "";

        for (int i = 0; i < key.length(); i++)
        {
            char c = key.charAt(i);
            if (used.indexOf(c) == -1)
            {
                matrix[idx / 8][idx % 8] = c;
                used += c;
                idx++;
            }
        }

        for (int i = 0; i < ALPHABET64.length(); i++)
        {
            char c = ALPHABET64.charAt(i);
            if (used.indexOf(c) == -1)
            {
                matrix[idx / 8][idx % 8] = c;
                idx++;
            }
        }

        ArrayList<Character> arr = new ArrayList<Character>();
        for (int i = 0; i < plainText.length(); i++)
        {
            arr.add(plainText.charAt(i));
        }

        for (int i = 0; i < arr.size(); i += 2)
        {
            if (i + 1 >= arr.size())
            {
                arr.add('X');
            }
            else if (arr.get(i) == arr.get(i + 1))
            {
                arr.add(i + 1, 'X');
            }
        }

        ArrayList<Character> result = new ArrayList<Character>();

        for (int i = 0; i < arr.size(); i += 2)
        {
            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;
            for (int r = 0; r < 8; r++)
            {
                for (int c = 0; c < 8; c++)
                {
                    if (matrix[r][c] == arr.get(i)) { r1 = r; c1 = c; }
                    if (matrix[r][c] == arr.get(i + 1)) { r2 = r; c2 = c; }
                }
            }

            if (r1 == r2)
            {
                result.add(matrix[r1][(c1 + 1) % 8]);
                result.add(matrix[r2][(c2 + 1) % 8]);
            }
            else if (c1 == c2)
            {
                result.add(matrix[(r1 + 1) % 8][c1]);
                result.add(matrix[(r2 + 1) % 8][c2]);
            }
            else
            {
                result.add(matrix[r1][c2]);
                result.add(matrix[r2][c1]);
            }
        }

        String output = "";
        for (char c : result)
        {
            output += c;
        }

        return output;
    }

    public static String playfairDecryption(String encryptedText, String key)
    {
        if (!isStringInBounds(encryptedText))
        {
            return "The selected string is not in bounds, Try again.";
        }

        char[][] matrix = new char[8][8];
        int idx = 0;
        String used = "";

        for (int i = 0; i < key.length(); i++)
        {
            char c = key.charAt(i);
            if (used.indexOf(c) == -1)
            {
                matrix[idx / 8][idx % 8] = c;
                used += c;
                idx++;
            }
        }

        for (int i = 0; i < ALPHABET64.length(); i++)
        {
            char c = ALPHABET64.charAt(i);
            if (used.indexOf(c) == -1)
            {
                matrix[idx / 8][idx % 8] = c;
                idx++;
            }
        }

        ArrayList<Character> arr = new ArrayList<Character>();
        for (int i = 0; i < encryptedText.length(); i++)
        {
            arr.add(encryptedText.charAt(i));
        }

        ArrayList<Character> result = new ArrayList<Character>();

        for (int i = 0; i < arr.size(); i += 2)
        {
            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;
            for (int r = 0; r < 8; r++)
            {
                for (int c = 0; c < 8; c++)
                {
                    if (matrix[r][c] == arr.get(i)) { r1 = r; c1 = c; }
                    if (matrix[r][c] == arr.get(i + 1)) { r2 = r; c2 = c; }
                }
            }

            if (r1 == r2)
            {
                result.add(matrix[r1][(c1 + 7) % 8]);
                result.add(matrix[r2][(c2 + 7) % 8]);
            }
            else if (c1 == c2)
            {
                result.add(matrix[(r1 + 7) % 8][c1]);
                result.add(matrix[(r2 + 7) % 8][c2]);
            }
            else
            {
                result.add(matrix[r1][c2]);
                result.add(matrix[r2][c1]);
            }
        }

        String output = "";
        for (char c : result)
        {
            output += c;
        }

        return output;
    }
}
