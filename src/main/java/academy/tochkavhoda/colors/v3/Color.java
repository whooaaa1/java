package academy.tochkavhoda.colors.v3;

public enum Color {
    RED,
    GREEN,
    BLUE;

    public static Color colorFromString(String colorString) throws ColorException {
        if (colorString == null) {
            throw new ColorException(ColorErrorCode.NULL_COLOR);
        }
        Color[] palette = values();
        for (int idx = 0; idx < palette.length; idx++) {
            if (palette[idx].name().equals(colorString)) {
                return palette[idx];
            }
        }
        throw new ColorException(ColorErrorCode.WRONG_COLOR_STRING);
    }
}
