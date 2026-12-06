import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MetodCookTest {
    @Test
    public void testHomeworkCookie() {
        // Шаг 1: запрос и разведка — что за cookie приходит
        Response response = RestAssured
                .get("https://playground.learnqa.ru/api/homework_cookie")
                .andReturn();

        response.prettyPrint();
        System.out.println("Пришли такие cookie: " + response.getCookies());

        String actualCookieValue = response.getCookie("HomeWork");

        assertEquals("hw_value", actualCookieValue,
                "Cookie HomeWork имеет неверное значение");
    }
}
