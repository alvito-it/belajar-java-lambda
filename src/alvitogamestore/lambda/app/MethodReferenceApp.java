package alvitogamestore.lambda.app;

import alvitogamestore.lambda.util.StringUtil;

import java.util.function.Function;
import java.util.function.Predicate;

public class MethodReferenceApp {
    public static void main(String[] args) {
        // Predicate<String> checkUpperCase = value -> StringUtil.isUpperCase(value);
        Predicate<String> checkUpperCase = StringUtil::isUpperCase;

        System.out.println(checkUpperCase.test("Alvito"));
        System.out.println(checkUpperCase.test("ALVITO"));

        // Method Reference di parameter
        // Function<String, String> upperConversion = value -> value.toUpperCase();
        // Function<String, String> upperConversion = (String value) -> value.toUpperCase();
        Function<String, String> upperConversion = String::toUpperCase;

        System.out.println(upperConversion.apply("Muhammmad"));
        System.out.println(upperConversion.apply("Alvito"));
        System.out.println(upperConversion.apply("madisYahpUtra"));
    }

    public void run() {
//        MethodReferenceApp app = new MethodReferenceApp();
//        Predicate<String> checkUpperCase = app::isUpperCase;

        Predicate<String> checkUpperCase = this::isUpperCase;

        System.out.println(checkUpperCase.test("Alvito"));
        System.out.println(checkUpperCase.test("ALVITO"));
    }

    public boolean isUpperCase(String value) {
        for(var c : value.toCharArray()) {
            if (!Character.isUpperCase(c)) return false;
        }
        return true;
    }
}
