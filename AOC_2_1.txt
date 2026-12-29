import java.util.ArrayList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MyProgram {

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("input.txt"));
    {
       int steps = 0; // starting off with 0 steps taken
       int currentPos = 0; // starting off at position 0 becasue it corresponds to the color red (r) in the arraylist
       
        ArrayList<String> colors = new ArrayList<String>(); //"assinging" each color a number to make it easy to do math with
        colors.add("r");//0
        colors.add("o");//1
        colors.add("y");//2
        colors.add("g");//3
        colors.add("b");//4
        colors.add("v");//5
        for (int i = 0; i < input.length(); i++ ){
            String target = input.substring(i, i+1);
            int targetPos = colors.indexOf(target);
            
            if (targetPos > currentPos) {
                steps += (targetPos - currentPos);
            } else if (currentPos > targetPos) {
                steps += (6 - currentPos) + targetPos;
            } else {
                steps += 6;
            }
            currentPos = targetPos; // sets current target position to become the new current position
        }
         System.out.println(steps);
    }
}
