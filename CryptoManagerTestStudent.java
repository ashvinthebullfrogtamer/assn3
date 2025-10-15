import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import junit.framework.TestCase;

public class CryptoManagerTestStudent extends TestCase
{
    public void testIsStringInBounds()
    {
        assertTrue(CryptoManager.isStringInBounds("HELLO WORLD 2025"));
        assertFalse(CryptoManager.isStringInBounds("hello world")); // lowercase not allowed
        assertFalse(CryptoManager.isStringInBounds("HELLO\nWORLD")); // newline not allowed
    }

    public void testVigenereEncryptDecrypt()
    {
        String plain = "MONTGOMERY 2025!";
        String key = "KEY";

        String encrypted = CryptoManager.vigenereEncryption(plain, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);

        assertEquals(plain, decrypted);
    }

    public void testCaesarEncryptDecrypt()
    {
        String plain = "HELLO 123!";
        int key = 5;

        String encrypted = CryptoManager.caesarEncryption(plain, key);
        String decrypted = CryptoManager.caesarDecryption(encrypted, key);

        assertEquals(plain, decrypted);
    }

    public void testPlayfairEncryptDecrypt()
    {
        String plain = "HELLO WORLD";
        String key = "SECRET";

        String encrypted = CryptoManager.playfairEncryption(plain, key);
        String decrypted = CryptoManager.playfairDecryption(encrypted, key);

        // Remove any extra 'X' added during encryption for duplicate letters
        decrypted = decrypted.replace("X", "");

        assertEquals("HELLO WORLD", decrypted);
    }

    public void testOutOfBounds()
    {
        String badString = "hello world"; // lowercase
        assertEquals("The selected string is not in bounds, Try again.",
                     CryptoManager.vigenereEncryption(badString, "KEY"));
        assertEquals("The selected string is not in bounds, Try again.",
                     CryptoManager.vigenereDecryption(badString, "KEY"));
        assertEquals("The selected string is not in bounds, Try again.",
                     CryptoManager.caesarEncryption(badString, 3));
        assertEquals("The selected string is not in bounds, Try again.",
                     CryptoManager.caesarDecryption(badString, 3));
        assertEquals("The selected string is not in bounds, Try again.",
                     CryptoManager.playfairEncryption(badString, "SECRET"));
        assertEquals("The selected string is not in bounds, Try again.",
                     CryptoManager.playfairDecryption(badString, "SECRET"));
    }
}
