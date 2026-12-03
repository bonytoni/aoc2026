import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class Day2 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new FileReader("resources/day2.txt"));
        String line = reader.readLine();
        System.out.println(part1(line));
        System.out.println(part2(line));
        reader.close();
    }

    public static int part1(String line) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('r', 1);
        map.put('o', 2);
        map.put('y', 3);
        map.put('g', 4);
        map.put('b', 5);
        map.put('v', 6);
        int distance = 0;
        char prev = 'r';
        for (int i = 0; i < line.length(); i++) {
            char next = line.charAt(i);
            if (map.get(next) < map.get(prev)) {
                distance += 6 - map.get(prev) + map.get(next);
            }
            else if (map.get(next) > map.get(prev)) {
                distance +=  map.get(next) - map.get(prev);
            }
            else{
                distance += 6;
            }
            prev = next;
        }
        return distance;
    }

    public static int part2(String line) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('r', 1);
        map.put('o', 2);
        map.put('y', 3);
        map.put('g', 4);
        map.put('b', 5);
        map.put('v', 6);
        int distance = 0;
        Map<Character, Integer> frequency = new HashMap<>();
        for (int i = 0; i < line.length(); i++) {
            frequency.put(line.charAt(i), frequency.getOrDefault(line.charAt(i), 0) + 1);
        }
        char prev = 'r';
        String optimal = "rvbgyo";
        for (int i = 0; i < optimal.length(); i++) {
            char next = optimal.charAt(i);
            if (frequency.get(next) != null){
                if (map.get(optimal.charAt(i)) < map.get(prev)) {
                    distance += 6 - map.get(prev) + map.get(next);
                    distance += (frequency.get(next)-1) * 6;
                }
                else if (map.get(next) > map.get(prev)) {
                    distance += map.get(next) - map.get(prev);
                    distance += (frequency.get(next)-1) * 6;
                }
                else {
                    distance += frequency.get(next) * 6;
                }
                prev = next;
            }
        }
        return distance;
    }
}
