package academy.tochkavhoda.colors.v3;

public class ColorException extends Exception {
    private final ColorErrorCode errorCode;

    public ColorException(ColorErrorCode code) {
        super(code.getErrorString());
        errorCode = code;
    }

    public ColorErrorCode getErrorCode() {
        return errorCode;
    }
}
