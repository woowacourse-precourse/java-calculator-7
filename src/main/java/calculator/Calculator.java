package calculator;

public class Calculator {
    private Delimiter delimiter;
    private String[] numbers;
    private int result;
    
    public int calculate(String input) {
        if (input.isEmpty()) {
            return 0;
        }

        input = getNewInputIfCustom(input);

        if (delimiter == null) {
            delimiter = new Delimiter();
        }

        numbers = delimiter.split(input);
        calculateResult();

        return result;
    }

    private String getNewInputIfCustom(String input) {
        if (input.matches("^//.\\\\n.*")) {
            String customDelimiter = Extractor.extractCustomDelimiter(input);
            delimiter = new Delimiter(customDelimiter);
            input = Extractor.extractPureInput(input);
        }
        return input;
    }

    private void calculateResult() {
        for (String number : numbers) {
            // 만약 s가 숫자(양수)가 아니면 IllegalArgumentException 예외 발생
            // 오버플로우 발생 시 예외 발생
            try {
                result = safeAdd(result, Integer.parseUnsignedInt(number));
            } catch (RuntimeException e) {
                System.out.println(e);
                throw new IllegalArgumentException();
            }
        }
    }

    private int safeAdd(int result, int number) {
        if (result > Integer.MAX_VALUE - number) {
            throw new ArithmeticException("Overflow");
        }
        return result + number;
    }

    private abstract static class Extractor {
        public static String extractCustomDelimiter(String input) {
            return input.substring(2, 3);
        }

        public static String extractPureInput(String input) {
            return input.substring(5);
        }
    }
}