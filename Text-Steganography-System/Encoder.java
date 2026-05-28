public class Encoder {

    public static String encodeMessage(String coverText, String secretMessage) {

        // Convert secret message to binary
        String binaryMessage = BinaryConverter.textToBinary(secretMessage);

        // Convert binary to invisible characters
        String invisibleData = binaryToInvisible(binaryMessage);

        // Append invisible data to cover text
        return coverText + invisibleData;
    }


    public static String binaryToInvisible(String binary) {

        StringBuilder invisible = new StringBuilder();

        for (char bit : binary.toCharArray()) {

            if (bit == '0') {
                invisible.append(Utils.ZERO_WIDTH_SPACE);
            }
            else if (bit == '1') {
                invisible.append(Utils.ZERO_WIDTH_NON_JOINER);
            }
        }

        return invisible.toString();
    }
}