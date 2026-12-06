import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class StringLengthTest {

    @Test
    public void testStringLength() {
        String hello = "Hello, world123454";

        int length = hello.length();
        System.out.println("Длина строки: " + length);

        assertTrue(length > 15, "Длина строки должна быть больше 15 символов");
    }
}
