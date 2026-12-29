import java.util.Scanner;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MyProgram {

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("input.txt"));

        // Count how many numbers are in rawInput
        Scanner counter = new Scanner(rawInput);
        int totalNumbers = 0;
        while (counter.hasNextInt()) {
            counter.nextInt();
            totalNumbers++;
        }
        counter.close();

        // Copy numbers into an int array
        int[] input = new int[totalNumbers];
        Scanner reader = new Scanner(rawInput);
        int idx = 0;
        while (reader.hasNextInt()) {
            input[idx] = reader.nextInt();
            idx++;
        }
        reader.close();

        int[] ids = new int[input.length];
        int[] counts = new int[input.length];
        int uniqueCount = 0;

        for (int id : input) {
            int foundIndex = -1;
            for (int i = 0; i < uniqueCount; i++) {
                if (ids[i] == id) {
                    foundIndex = i;
                    break;
                }
            }

            if (foundIndex != -1) {
                counts[foundIndex]++;
            } else {
                ids[uniqueCount] = id;
                counts[uniqueCount] = 1;
                uniqueCount++;
            }
        }

        // Sort unique IDs from lowest count to highest count
        for (int i = 0; i < uniqueCount - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < uniqueCount; j++) {
                if (counts[j] < counts[minIdx]) {
                    minIdx = j;
                }
            }
            int tempCount = counts[i];
            counts[i] = counts[minIdx];
            counts[minIdx] = tempCount;

            int tempId = ids[i];
            ids[i] = ids[minIdx];
            ids[minIdx] = tempId;
        }

        long product = 1;
        for (int i = 0; i < 3 && i < uniqueCount; i++) {
            product *= ids[i];
        }

        System.out.println(product);
    }
}
