public class Utils {

    // Invisible Unicode Characters
    public static final char ZERO_WIDTH_SPACE = '\u200B';

    public static final char ZERO_WIDTH_NON_JOINER = '\u200C';


    // Make binary string 8 bits
    public static String padBinary(String binary) {

        while (binary.length() < 8) {
            binary = "0" + binary;
        }

        return binary;
    }
}