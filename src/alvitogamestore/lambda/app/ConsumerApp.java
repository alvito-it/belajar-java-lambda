package alvitogamestore.lambda.app;

import java.util.function.Consumer;

public class ConsumerApp {
    public static void main(String[] args) {
        Consumer<String> sayHello = value -> System.out.println("Hello " + value);

        sayHello.accept("Alvito");
    }
}
