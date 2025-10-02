package alvitogamestore.lambda.app;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class RemoveIfApp {
    public static void main(String[] args) {
        List<String> students = new ArrayList<>();
        students.addAll(List.of("Alvito", "Roni", "Beni", "Toni", "Rudi", "Gilang"));

        students.removeIf(student -> student.length() > 5);

        System.out.println(students);
    }
}
