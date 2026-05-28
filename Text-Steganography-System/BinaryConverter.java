public class BinaryConverter {

    // Convert text to binary
    public static String textToBinary(String text) {

        StringBuilder binary = new StringBuilder();

        for (char ch : text.toCharArray()) {

            String binaryChar = Integer.toBinaryString(ch);

            // Make binary 8 bits
            binaryChar = Utils.padBinary(binaryChar);

            binary.append(binaryChar);
        }

        return binary.toString();
    }


    // Convert binary to text
    public static String binaryToText(String binary) {

        StringBuilder text = new StringBuilder();

        for (int i = 0; i < binary.length(); i += 8) {

            if (i + 8 > binary.length()) {
                break;
            }

            String byteString = binary.substring(i, i + 8);

            int ascii = Integer.parseInt(byteString, 2);

            text.append((char) ascii);
        }

        return text.toString();
    }
}