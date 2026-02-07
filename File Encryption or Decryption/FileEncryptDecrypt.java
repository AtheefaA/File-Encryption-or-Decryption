import java.io.*;
import java.util.*;

public class FileEncryptDecrypt {

    // Simple encryption/decryption method using a key
    private static String processText(String text, int key) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            result.append((char) (c + key));
        }
        return result.toString();
    }

    // Method to read file contents
    private static String readFile(String filePath) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                content.append(line).append("\n");
            }
        }
        return content.toString();
    }

    // Method to write content to a file
    private static void writeFile(String filePath, String content) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write(content);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to File Encryption/Decryption Program");
        System.out.print("Enter the file path: ");
        String filePath = scanner.nextLine();

        System.out.println("Choose an option: ");
        System.out.println("1. Encrypt the file");
        System.out.println("2. Decrypt the file");
        int choice = scanner.nextInt();

        System.out.print("Enter a key (integer) for encryption/decryption: ");
        int key = scanner.nextInt();
        if (choice == 2) {
            key = -key; // Reverse the key for decryption
        }

        try {
            String content = readFile(filePath);
            String processedContent = processText(content, key);

            String outputFilePath = (choice == 1) ? "encrypted_output.txt" : "decrypted_output.txt";
            writeFile(outputFilePath, processedContent);

            System.out.println((choice == 1 ? "Encrypted" : "Decrypted") + " file saved as: " + outputFilePath);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}
