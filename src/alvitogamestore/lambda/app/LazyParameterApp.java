package alvitogamestore.lambda.app;

import java.util.function.Supplier;

public class LazyParameterApp {
    public static void main(String[] args) {
        testScore(80, LazyParameterApp::getName);
    }

    public static void testScore(int score, Supplier<String> name) {
        if(score > 75) {
            System.out.println("Selamat " + name.get() + ", Anda lulus");
        } else {
            System.out.println("Coba lagi tahun depan");
        }
    }

    public static String getName() {
        System.out.println("Method getName() dipanggil");
        return "Alvito";
    }
}
