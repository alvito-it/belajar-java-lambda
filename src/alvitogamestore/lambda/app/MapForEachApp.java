package alvitogamestore.lambda.app;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class MapForEachApp {
    public static void main(String[] args) {
        Map<String, String> student = new HashMap<>();
        student.put("name", "Muhammad Alvito Madisyahputra");
        student.put("age", "22");
        student.put("email", "muhalvito@gmail.com");

        student.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}
