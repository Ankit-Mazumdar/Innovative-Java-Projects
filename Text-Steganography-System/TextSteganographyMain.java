import java.util.Scanner;

public class TextSteganographyMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== TEXT STEGANOGRAPHY SYSTEM =====");
            System.out.println("1. Encode Message");
            System.out.println("2. Decode Message");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter cover text file name: ");
                    String coverFile = sc.nextLine();

                    System.out.print("Enter secret message: ");
                    String secretMessage = sc.nextLine();

                    String coverText = FileHandler.readFile(coverFile);

                    if (coverText == null) {
                        System.out.println("File not found!");
                        break;
                    }

                    String encodedText = Encoder.encodeMessage(coverText, secretMessage);

                    String outputFile = "encoded_" + coverFile;

                    FileHandler.writeFile(outputFile, encodedText);

                    System.out.println("Message hidden successfully!");
                    System.out.println("Encoded file saved as: " + outputFile);

                    break;

                case 2:

                    System.out.print("Enter encoded file name: ");
                    String encodedFile = sc.nextLine();

                    String encodedContent = FileHandler.readFile(encodedFile);

                    if (encodedContent == null) {
                        System.out.println("File not found!");
                        break;
                    }

                    String hiddenMessage = Decoder.decodeMessage(encodedContent);

                    System.out.println("Hidden Message: " + hiddenMessage);

                    break;

                case 3:

                    System.out.println("Exiting program...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}