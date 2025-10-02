package alvitogamestore.lambda.app;

import java.util.function.Predicate;

public class PredicateApp {
    public static void main(String[] args) {
        Predicate<String> checkBlank = value -> value.isBlank();

        System.out.println(checkBlank.test(""));
        System.out.println(checkBlank.test("Alvito"));
    }
}
