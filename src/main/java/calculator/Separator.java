package calculator;

public class Separator {
    private String separator;

    public Separator() {
        separator = ",;";
    }

    public Separator(String separator) {
        this.separator = ",:" + separator;
    }

    public String getSeparator() {
        return separator;
    }
}
