package alvitogamestore.lambda.app;

import alvitogamestore.lambda.SimpleAction;

public class SimpleActionApp {
    public static void main(String[] args) {
//        SimpleAction simpleAction = new SimpleAction() {
//            @Override
//            public String action(String name) {
//                return name + " sedang belajar Java Lambda";
//            }
//        };
//
//        System.out.println(simpleAction.action("Alvito"));
//
//        SimpleAction simpleAction2 = (String name) -> {
//            return name + " sedang belajar Java Lambda";
//        };
//
//        System.out.println(simpleAction2.action("Alvito"));

//        SimpleAction simpleAction1 = (String value) -> {
//            return "Hello " + value;
//        };
//
//        System.out.println(simpleAction1.action("Alvito"));
//
//        SimpleAction simpleAction2 = (value) -> {
//            return "Hello " + value;
//        };
//
//        System.out.println(simpleAction2.action("Alvito"));

        SimpleAction simpleAction1 = (String value) -> "Hello " + value;
        System.out.println(simpleAction1.action("Alvito"));

        SimpleAction simpleAction2 = (value) -> "Hello " + value;
        System.out.println(simpleAction2.action("Alvito"));

        SimpleAction simpleAction3 = value -> "Hello " + value;
        System.out.println(simpleAction3.action("Alvito"));


    }
}
