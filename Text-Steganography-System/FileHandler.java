import java.io.*;

public class FileHandler {

    // Read file content
    public static String readFile(String fileName) {

        StringBuilder content = new StringBuilder();

        try {

            BufferedReader br = new BufferedReader(new FileReader(fileName));

            String line;

            while ((line = br.readLine()) != null) {
                content.append(line).append("\n");
            }

            br.close();

            return content.toString();

        }
        catch (IOException e) {
            return null;
        }
    }


    // Write content to file
    public static void writeFile(String fileName, String content) {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));

            bw.write(content);

            bw.close();

        }
        catch (IOException e) {
            System.out.println("Error writing file!");
        }
    }
}