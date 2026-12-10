package Day_1;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DayOne {

    public void solvePartOne() throws IOException {
        int[] numbers = importInput();
        Map<Integer, Integer> ids = new HashMap<>();
        for (int number : numbers) {
            ids.putIfAbsent(number, 1);
            ids.put(number, ids.get(number) + 1);
        }

        List<Integer> topThree = ids.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();

        int result = 1;

        for (int number : topThree){
            result = result * number;
        }

        System.out.println(result);
    }

    public void solvePartTwo() throws IOException{
        int[] numbers = importInput();
        Map<Integer, Integer> ids = new HashMap<>();
        for (int number : numbers) {
            ids.putIfAbsent(number, 1);
            ids.put(number, ids.get(number) + 1);
        }

        List<Integer> topThree = ids.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();

        int result = 1;

        for (int number : topThree){
            result = result * number;
        }

        System.out.println(result);
    }

    public int[] importInput() throws IOException {
        var lines = Files.lines(Path.of("src/Day_1/input.txt"));
        int[] numbers = lines
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .toArray();

        return numbers;
    }
}
