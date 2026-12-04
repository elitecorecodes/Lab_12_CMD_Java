
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

/**
 * Lab 12 - CMD Line Java
 * File Inspector
 * Supports interactive and headless execution.
 */
public class FileInspector {

    public static void main(String[] args) {

        File selectedFile;

        // Headless mode: use the command-line argument.
        if (args.length > 0) {
            selectedFile = new File(args[0]);
        }

        // Interactive mode: use JFileChooser.
        else {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Select a Text File");
            chooser.setFileFilter(
                    new FileNameExtensionFilter("Text Files", "txt"));

            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
            } else {
                System.out.println("No file selected.");
                return;
            }
        }

        // Process the file in either execution mode.
        try {
            List<String> lines =
                    Files.readAllLines(selectedFile.toPath());

            int lineCount = lines.size();
            int wordCount = 0;
            int characterCount = 0;

            System.out.println("===== FILE INSPECTOR =====");
            System.out.println("File: " + selectedFile.getName());
            System.out.println("\n===== FILE CONTENTS =====");

            for (String line : lines) {
                System.out.println(line);

                characterCount += line.length();

                if (!line.trim().isEmpty()) {
                    wordCount += line.trim().split("\\s+").length;
                }
            }

            System.out.println("\n===== FILE STATISTICS =====");
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of characters: " + characterCount);

        } catch (IOException e) {
            System.out.println(
                    "Error reading file: " + e.getMessage());
        }
    }
}
