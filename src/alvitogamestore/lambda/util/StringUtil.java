package alvitogamestore.lambda.util;

public class StringUtil {
    public static boolean isUpperCase(String value) {
        for(var c : value.toCharArray()) {
            if (!Character.isUpperCase(c)) return false;
        }
        return true;
    }
}
