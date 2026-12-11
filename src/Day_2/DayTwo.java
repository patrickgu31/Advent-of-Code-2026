package Day_2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class DayTwo {

    public void solvePartOne() throws IOException {
        String instructions = importInput();
        Map<String, Integer> robotPath = new HashMap<>(Map.of(
                "r", 1,
                "o", 2,
                "y", 3,
                "g", 4,
                "b", 5,
                "v", 6
        ));
        int currentPosition = 1;
        int result = 0;
        for (String letter : instructions.split("")){
            if (robotPath.get(letter) - currentPosition == 0){
                result += 6;
            } else if (robotPath.get(letter) < currentPosition) {
                result += (6-currentPosition + robotPath.get(letter));
            } else {
                result += (robotPath.get(letter) - currentPosition);
            }
            currentPosition = robotPath.get(letter);
        }
        System.out.println(result);
    }

    public void solvePartTwo() throws IOException {
        String instructions = importInput();
        Map<String, Integer> robotPath = new HashMap<>(Map.of(
                "r", 7, //Make first letter highest value for sorting later
                "o", 2,
                "y", 3,
                "g", 4,
                "b", 5,
                "v", 6
        ));
        int currentPosition = 1;
        int result = 0;

        String sortedInstructions = Arrays.stream(instructions.split(""))
                .sorted(Comparator.comparingInt(robotPath::get).reversed())
                .collect(Collectors.joining());

        robotPath.replace("r",1); //replace back to the original position

        for (String letter : sortedInstructions.split("")){
            if (robotPath.get(letter) - currentPosition == 0){
                result += 6;
            } else if (robotPath.get(letter) < currentPosition) {
                result += (6-currentPosition + robotPath.get(letter));
            } else {
                result += (robotPath.get(letter) - currentPosition);
            }
            currentPosition = robotPath.get(letter);
        }
        System.out.println(result);
    }

    public String importInput() throws IOException {
        String input = Files.readString(Path.of("src/Day_2/input.txt"));
        return input;
    }
}
