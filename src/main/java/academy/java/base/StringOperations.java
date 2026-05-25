package academy.java.base;

import java.util.StringJoiner;

public class StringOperations {

    public static int getSummaryLength(String[] strings) {
        int total = 0;
        for (int idx = 0; idx < strings.length; idx++) {
            total = total + strings[idx].length();
        }
        return total;
    }

    public static String getFirstAndLastLetterString(String string) {
        char first = string.charAt(0);
        char last = string.charAt(string.length() - 1);
        return "" + first + last;
    }

    public static boolean isSameCharAtPosition(String string1, String string2, int index) {
        return string1.charAt(index) == string2.charAt(index);
    }

    public static boolean isSameFirstCharPosition(String string1, String string2, char character) {
        return string1.indexOf(character) == string2.indexOf(character);
    }

    public static boolean isSameLastCharPosition(String string1, String string2, char character) {
        return string1.lastIndexOf(character) == string2.lastIndexOf(character);
    }

    public static boolean isSameFirstStringPosition(String string1, String string2, String str) {
        return string1.indexOf(str) == string2.indexOf(str);
    }

    public static boolean isSameLastStringPosition(String string1, String string2, String str) {
        return string1.lastIndexOf(str) == string2.lastIndexOf(str);
    }

    public static boolean isEqual(String string1, String string2) {
        return string1.equals(string2);
    }

    public static boolean isEqualIgnoreCase(String string1, String string2) {
        return string1.equalsIgnoreCase(string2);
    }

    public static boolean isLess(String string1, String string2) {
        return string1.compareTo(string2) < 0;
    }

    public static boolean isLessIgnoreCase(String string1, String string2) {
        return string1.compareToIgnoreCase(string2) < 0;
    }

    public static String concat(String string1, String string2) {
        return string1.concat(string2);
    }

    public static boolean isSamePrefix(String string1, String string2, String prefix) {
        return string1.startsWith(prefix) && string2.startsWith(prefix);
    }

    public static boolean isSameSuffix(String string1, String string2, String suffix) {
        return string1.endsWith(suffix) && string2.endsWith(suffix);
    }

    public static String getCommonPrefix(String string1, String string2) {
        int limit = string1.length() < string2.length() ? string1.length() : string2.length();
        int idx = 0;
        while (idx < limit && string1.charAt(idx) == string2.charAt(idx)) {
            idx++;
        }
        return string1.substring(0, idx);
    }

    public static String reverse(String string) {
        return new StringBuilder(string).reverse().toString();
    }

    public static boolean isPalindrome(String string) {
        return string.equals(reverse(string));
    }

    public static boolean isPalindromeIgnoreCase(String string) {
        return string.equalsIgnoreCase(reverse(string));
    }

    public static String getLongestPalindromeIgnoreCase(String[] strings) {
        String longest = "";
        for (int idx = 0; idx < strings.length; idx++) {
            if (isPalindromeIgnoreCase(strings[idx]) && strings[idx].length() > longest.length()) {
                longest = strings[idx];
            }
        }
        return longest;
    }

    public static boolean hasSameSubstring(String string1, String string2, int index, int length) {
        if (index < 0 || length < 0
                || index + length > string1.length()
                || index + length > string2.length()) {
            return false;
        }
        return string1.regionMatches(index, string2, index, length);
    }

    public static boolean isEqualAfterReplaceCharacters(String string1, char replaceInStr1, char replaceByInStr1,
                                                        String string2, char replaceInStr2, char replaceByInStr2) {
        String first = string1.replace(replaceInStr1, replaceByInStr1);
        String second = string2.replace(replaceInStr2, replaceByInStr2);
        return first.equals(second);
    }

    public static boolean isEqualAfterReplaceStrings(String string1, String replaceInStr1, String replaceByInStr1,
                                                     String string2, String replaceInStr2, String replaceByInStr2) {
        String first = string1.replace(replaceInStr1, replaceByInStr1);
        String second = string2.replace(replaceInStr2, replaceByInStr2);
        return first.equals(second);
    }

    public static boolean isPalindromeAfterRemovingSpacesIgnoreCase(String string) {
        return isPalindromeIgnoreCase(string.replace(" ", ""));
    }

    public static boolean isEqualAfterTrimming(String string1, String string2) {
        return string1.trim().equals(string2.trim());
    }

    public static String makeCsvStringFromInts(int[] array) {
        StringJoiner joiner = new StringJoiner(",");
        for (int idx = 0; idx < array.length; idx++) {
            joiner.add(Integer.toString(array[idx]));
        }
        return joiner.toString();
    }

    public static String makeCsvStringFromDoubles(double[] array) {
        StringJoiner joiner = new StringJoiner(",");
        for (int idx = 0; idx < array.length; idx++) {
            joiner.add(String.format("%.2f", array[idx]));
        }
        return joiner.toString();
    }

    public static StringBuilder makeCsvStringBuilderFromInts(int[] array) {
        return new StringBuilder(makeCsvStringFromInts(array));
    }

    public static StringBuilder makeCsvStringBuilderFromDoubles(double[] array) {
        return new StringBuilder(makeCsvStringFromDoubles(array));
    }

    public static StringBuilder removeCharacters(String string, int[] positions) {
        StringBuilder builder = new StringBuilder(string);
        for (int i = positions.length - 1; i >= 0; i--) {
            builder.deleteCharAt(positions[i]);
        }
        return builder;
    }

    public static StringBuilder insertCharacters(String string, int[] positions, char[] characters) {
        StringBuilder builder = new StringBuilder(string);
        for (int i = 0; i < positions.length; i++) {
            builder.insert(positions[i] + i, characters[i]);
        }
        return builder;
    }
}
