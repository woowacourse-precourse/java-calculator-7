package calculator;

import static calculator.Extractor.*;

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

        numbers = split(input);
        calculateResult();

        return result;
    }

    private String getNewInputIfCustom(String input) {
        if (input.matches("^//.\\\\n.*")) {
            String customDelimiter = extractCustomDelimiter(input);
            delimiter = new Delimiter(customDelimiter);
            input = extractPureInput(input);
        }
        return input;
    }

    private String[] split(String input) {
        return input.split("[" + delimiter.getDelimiter() + "]");
    }

    private void calculateResult() {
        for (String number : numbers) {
            // 만약 s가 숫자(양수)가 아니면 IllegalArgumentException 예외 발생
            try {
                result += Integer.parseUnsignedInt(number);
            } catch (RuntimeException e) {
                throw new IllegalArgumentException();
            }
        }
    }
}
