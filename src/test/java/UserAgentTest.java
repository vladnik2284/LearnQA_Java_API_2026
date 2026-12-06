import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.List;

public class UserAgentTest {

    // Общий список неправильно обработанных User Agent
    private static final List<String> brokenUserAgents = new ArrayList<>();

    @ParameterizedTest
    @CsvSource(value = {
            // User Agent | device | browser | platform
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/78.0.3904.108 Safari/537.36|Unknown|Chrome|web",
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:71.0) Gecko/20100101 Firefox/71.0|Unknown|Firefox|web",
            "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/13.0.5 Safari/605.1.15|Unknown|Safari|web",
            "Mozilla/5.0 (Linux; Android 4.0.4; HTC One X Build/IMM76D) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.166 Mobile Safari/535.19|Android|Chrome|mobile",
            "Mozilla/5.0 (iPhone; CPU iPhone OS 12_1 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/12.0 Mobile/15E148 Safari/604.1|iOS|Safari|mobile",
            "Mozilla/5.0 (iPhone; CPU iPhone OS 12_1 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) CriOS/78.0.3904.108 Mobile/15E148 Safari/604.1|iOS|Chrome|mobile",
            "Mozilla/5.0 (Linux; Android 9; Pixel 3) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/78.0.3904.108 Mobile Safari/537.36|Android|Chrome|mobile",
            "Mozilla/5.0 (Linux; Android 5.1.1; KFSUWI) AppleWebKit/537.36 (KHTML, like Gecko) Silk/78.1.1 like Chrome/78.0.3904.62 Safari/537.36|Android|Unknown|mobile",
            "SomeRandomUserAgent|Unknown|Unknown|Unknown"
    }, delimiter = '|')
    public void testUserAgent(String userAgent, String expectedDevice,
                              String expectedBrowser, String expectedPlatform) {

        JsonPath response = RestAssured
                .given()
                .header("User-Agent", userAgent)
                .when()
                .get("https://playground.learnqa.ru/ajax/api/user_agent_check")
                .then()
                .extract()
                .jsonPath();

        String actualDevice = response.getString("device");
        String actualBrowser = response.getString("browser");
        String actualPlatform = response.getString("platform");

        // Собираем все несовпавшие параметры, а не останавливаемся на первом
        List<String> wrongParams = new ArrayList<>();
        if (!expectedDevice.equals(actualDevice)) {
            wrongParams.add("device: ожидалось '" + expectedDevice + "', пришло '" + actualDevice + "'");
        }
        if (!expectedBrowser.equals(actualBrowser)) {
            wrongParams.add("browser: ожидалось '" + expectedBrowser + "', пришло '" + actualBrowser + "'");
        }
        if (!expectedPlatform.equals(actualPlatform)) {
            wrongParams.add("platform: ожидалось '" + expectedPlatform + "', пришло '" + actualPlatform + "'");
        }

        if (!wrongParams.isEmpty()) {
            brokenUserAgents.add(userAgent + " -> " + String.join("; ", wrongParams));
        }
    }

    @AfterAll
    public static void printBrokenUserAgents() {
        System.out.println("=== Результат ===");
        if (brokenUserAgents.isEmpty()) {
            System.out.println("Все User Agent обработаны корректно");
        } else {
            System.out.println("Неправильно отработали следующие User Agent:");
            brokenUserAgents.forEach(System.out::println);
        }
    }
}
