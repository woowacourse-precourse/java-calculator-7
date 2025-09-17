package calculator;

import static calculator.Extractor.*;

public class Calculator {
    private Separator separator;
    private String[] split;
    private int result;
    
    public int calculate(String input) {
        if (input.isEmpty()) {
            return 0;
        }

        input = getNewInputIfCustom(input);

        if (separator == null) {
            separator = new Separator();
        }

        split = split(input);
        calculateResult();

        return result;
    }

    private String getNewInputIfCustom(String input) {
        if (input.matches("^//.\\\\n.*")) {
            String customSeparator = extractCustomSeparator(input);
            separator = new Separator(customSeparator);
            input = extractPureInput(input);
        }
        return input;
    }

    private String[] split(String input) {
        return input.split("[" + separator.getSeparator() + "]");
    }

    private void calculateResult() {
        for (String s : split) {
            // 만약 s가 숫자(양수)가 아니면 IllegalArgumentException 예외 발생
            try {
                result += Integer.parseUnsignedInt(s);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException();
            }
        }
    }
}
