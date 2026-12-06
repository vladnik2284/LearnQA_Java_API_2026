import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MetodHeadrTest {
    @Test
    public void testHomeworkHeader() {
        Response response = RestAssured
                .get("https://playground.learnqa.ru/api/homework_header")
                .andReturn();

        response.prettyPrint();
        System.out.println("Все заголовки: " + response.getHeaders());

        String actualHeaderValue = response.getHeader("x-secret-homework-header");

        assertEquals("Some secret value", actualHeaderValue,
                "Заголовок x-secret-homework-header имеет неверное значение");
    }
}
