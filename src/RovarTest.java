import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RovarTest {
    private static final String low_con = "bcdfghjklmnpqrstvwxyz";
    private static final String upp_con = "BCDFGHJKLMNPQRSTVWXYZ";
    private static final String low_vow = "aeiou";
    private static final String upp_vow = "AEIOU";
    private Rovar rovar;

    @BeforeEach
    void setUp() {
        rovar = new Rovar();
    }

    @Test
    void enrovUpperConsonant() {
        for (char c : upp_con.toCharArray()) {
            String actual = String.valueOf(c);
            String expected = c + "O" + c;
            Assertions.assertEquals(expected, rovar.enrov(actual));
        }
    }

    @Test
    void enrovLowerConsonant() {
        for (char c : low_con.toCharArray()) {
            String actual = String.valueOf(c);
            String expected = c + "o" + c;
            Assertions.assertEquals(expected, rovar.enrov(actual));
        }
    }

    @Test
    void enrovLowerVowels() {
        for (char c : low_vow.toCharArray()) {
            Assertions.assertEquals(String.valueOf(c), rovar.enrov(String.valueOf(c)));
        }
    }

    @Test
    void enrovUpperVowels() {
        for (char c : upp_vow.toCharArray()) {
            Assertions.assertEquals(String.valueOf(c), rovar.enrov(String.valueOf(c)));
        }
    }

    @Test
    void enrovNumbers() {
        for (int i = 0; i < 10; i++) {
            Assertions.assertEquals(String.valueOf(i), rovar.enrov(String.valueOf(i)));
        }
    }

    @Test
    void enrovSpecialCharacters() {
        String specialChars = "!”#€%&/()=?)";
        Assertions.assertEquals(specialChars, rovar.enrov(specialChars));
    }

    @Test
    void enrovEmpty() {
        Assertions.assertEquals("", rovar.enrov(""));
    }

    @Test
    void enrovNull() {
        Assertions.assertNull(rovar.enrov(null));
    }

    @Test
    void derovUpperConsonants() {
        for (char c : upp_con.toCharArray()) {
            String actual = c + "O" + c;
            Assertions.assertEquals(String.valueOf(c), rovar.derov(actual));
        }
    }

    @Test
    void derovLowerConsonants() {
        for (char c : low_con.toCharArray()) {
            String actual = c + "o" + c;
            Assertions.assertEquals(String.valueOf(c), rovar.derov(actual));
        }
    }

    @Test
    void derovUpperVowels() {
        for (char c : upp_vow.toCharArray()) {
            Assertions.assertEquals(String.valueOf(c), rovar.derov(String.valueOf(c)));
        }
    }

    @Test
    void derovLowerVowels() {
        for (char c : low_vow.toCharArray()) {
            Assertions.assertEquals(String.valueOf(c), rovar.derov(String.valueOf(c)));
        }
    }

    @Test
    void derovNumbers() {
        for (int i = 0; i < 10; i++) {
            Assertions.assertEquals(String.valueOf(i), rovar.derov(String.valueOf(i)));
        }
    }

    @Test
    void derovSpecialCharacters() {
        String specialChars = "!”#€%&/()=?)";
        Assertions.assertEquals(specialChars, rovar.derov(specialChars));
    }

    @Test
    void derovEmpty() {
        Assertions.assertEquals("", rovar.derov(""));
    }

    @Test
    void derovNull() {
        Assertions.assertNull(rovar.derov(null));
    }
}