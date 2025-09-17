package calculator;

public abstract class Extractor {
    public static String extractCustomDelimiter(String input) {
        return input.substring(2, 3);
    }

    public static String extractPureInput(String input) {
        return input.substring(5);
    }
}
