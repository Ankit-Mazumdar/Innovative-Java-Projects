public class Decoder {

    public static String decodeMessage(String encodedText) {

        String binaryData = invisibleToBinary(encodedText);

        return BinaryConverter.binaryToText(binaryData);
    }


    public static String invisibleToBinary(String text) {

        StringBuilder binary = new StringBuilder();

        for (char ch : text.toCharArray()) {

            if (ch == Utils.ZERO_WIDTH_SPACE) {
                binary.append('0');
            }
            else if (ch == Utils.ZERO_WIDTH_NON_JOINER) {
                binary.append('1');
            }
        }

        return binary.toString();
    }
}