import java.time.temporal.UnsupportedTemporalTypeException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // task1
        List<Integer> nums = new ArrayList<>(List.of(1, 1, 2, 3, 4, 4, 5, 5, 6, 7));
        numsFromListByTwo(nums);
        // task2
        numsFromListNotByTwoWithoutRepeat(nums);
        // task 3
        uniqueWordFromList("«Он был счастлив, по-настоящему счастлив, и это счастье не имело границ».\n" +
                "\n" +
                "«Тихо, очень тихо падали листья на землю».\n" +
                "\n" +
                "«Свет, свет вокруг, в каждом луче было что-то неземное».\n" +
                "\n" +
                "«Дождь, дождь, вечный дождь, он, казалось, никогда не закончится».\n" +
                "\n" +
                "«Ночь была черной, такой черной, что казалось, не было надежды на утро».");
        // task 4
        List<String> strings = new ArrayList<>(List.of("один", "два", "два", "три", "три", "три", "четыре", "два", "восемь"));
        uniqueDouble(strings);

    }

    public static void numsFromListByTwo(List<Integer> nums) {
        List<Integer> newNums = new ArrayList<>();
        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) % 2 == 0) {
                newNums.add(nums.get(i));
            }
        }
        System.out.println(newNums);
    }

    public static void numsFromListNotByTwoWithoutRepeat(List<Integer> nums) {
        Set<Integer> numsWithoutRepeat = new HashSet<>();
        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) % 2 == 0) {
                continue;
            }
            numsWithoutRepeat.add(nums.get(i));
        }
        System.out.println(numsWithoutRepeat);
    }

    public static void uniqueWordFromList(String text) {
        Set<String> words = new HashSet<>(Arrays.asList(text.split(" ")));
        System.out.println(words + " " + words.size());
    }

    public static void uniqueDouble(List<String> words) {
        Map<String, Integer> uniqueWordsMap = new HashMap<>();
        for (String word : words) {
            if (uniqueWordsMap.containsKey(word)) {
                uniqueWordsMap.put(word, (uniqueWordsMap.get(word) + 1));
                continue;
            }
            uniqueWordsMap.put(word, 1);
        }
        System.out.println(uniqueWordsMap);
    }
}