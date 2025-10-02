package alvitogamestore.lambda.app;

import java.util.List;

public class ForEachApp {
    public static void main(String[] args) {
        List<String> names = List.of("Alvito", "Joni", "Doni", "Wawan", "Agus", "Roni");

        // for loop
//        for(var name : names) {
//            System.out.println(name);
//        }

        // forEach anonymous class
//        names.forEach(new Consumer<String>() {
//            @Override
//            public void accept(String name) {
//                System.out.println(name);
//            }
//        });

        // forEach lambda
//        names.forEach(name -> System.out.println(name));

        // forEach lambda method reference
        names.forEach(System.out::println);
    }
}
