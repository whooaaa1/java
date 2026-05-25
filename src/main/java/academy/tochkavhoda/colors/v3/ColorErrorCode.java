package academy.tochkavhoda.colors.v3;

public enum ColorErrorCode {
    WRONG_COLOR_STRING("Строка не соответствует ни одному цвету палитры"),
    NULL_COLOR("В качестве цвета передан null");

    private final String errorString;

    ColorErrorCode(String description) {
        errorString = description;
    }

    public String getErrorString() {
        return errorString;
    }
}
