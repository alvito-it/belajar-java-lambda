package alvitogamestore.lambda.app;

import java.util.function.Function;

public class FunctionApp {
    public static void main(String[] args) {
        Function<String, Integer> nameLength = value -> value.length();

        System.out.println(nameLength.apply("Alvito"));
    }
}
