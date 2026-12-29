import java.util.ArrayList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MyProgram {

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("input.txt"));
    {
        int steps = 0;
        int currentPos = 0;
      
        ArrayList<String> colors = new ArrayList<String>(); //"assinging" values to each color using arraylist 
        colors.add("r");//0
        colors.add("o");//1
        colors.add("y");//2
        colors.add("g");//3
        colors.add("b");//4
        colors.add("v");//5

        ArrayList<String> remaining = new ArrayList<String>(); //makes new arraylist called remaining
        
        for (int i = 0; i < input.length(); i++)
        {
            remaining.add(input.substring(i, i + 1)); //will keep all the unused colors stored here
        }
        
        for (int i = 0; i < input.length(); i++)
        {
            int bestIndex = -1; //bestIndex, bestTargetPos, and bestSteps can be any number <=-1
            int bestTargetPos = -1;
            int bestSteps = -1;

            for (int j = 0; j < remaining.size(); j++)
            {
                String candidate = remaining.get(j);
                int targetPos = colors.indexOf(candidate);
                int moveSteps = 0;

                if (targetPos > currentPos)
                {
                    moveSteps = (targetPos - currentPos);
                }
                else if (currentPos > targetPos)
                {
                    moveSteps = (6 - currentPos) + targetPos;
                }
                else
                {
                    moveSteps = 6;
                }

                if (moveSteps > bestSteps)
                {
                    bestSteps = moveSteps;
                    bestTargetPos = targetPos;
                    bestIndex = j;
                }
            }

            steps += bestSteps;
            currentPos = bestTargetPos;
            remaining.remove(bestIndex); // makes sure colors that were just used gets deleted so avoid using the same one twice
        }

        System.out.println(steps);
    }
}
