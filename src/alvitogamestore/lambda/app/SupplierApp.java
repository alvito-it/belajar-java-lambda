package alvitogamestore.lambda.app;

import java.util.function.Supplier;

public class SupplierApp {
    public static void main(String[] args) {
        Supplier<String> result = () -> "Muhammad Alvito Madisyahputra";

        System.out.println(result.get());
    }
}
