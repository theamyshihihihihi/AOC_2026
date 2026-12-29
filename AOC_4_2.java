MyProgram.java:
--------------
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MyProgram {

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("input.txt"));
        StringBuilder combined = new StringBuilder();
        
        for (String line: input.split("\\R")) {
            line = line.trim();
            if (!line.isEmpty()) {
                combined.append(line);
            }
            int answer = shortestPeriod(combined.toString());
            System.out.println(answer);
        }
    }
    
    public static int shortestPeriod(String s) {
        int n = s.length();

        for (int p = 1; p <= n; p++) {
            char[] pattern = new char[p];
            boolean ok = true;

            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);
                if (c == '?') continue;

                int slot = i % p;
                if (pattern[slot] == 0) {
                    pattern[slot] = c;
                } else if (pattern[slot] != c) {
                    ok = false;
                    break;
                }
            }

            if (ok) return p;
        }

        return n;
    }
}
