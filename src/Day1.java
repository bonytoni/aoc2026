import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Day1 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new FileReader("resources/day1.txt"));
        String line = reader.readLine();
        List<Integer> numbers = new ArrayList<>();
        while (line != null) {
            numbers.add(Integer.parseInt(line));
            line = reader.readLine();
        }
        System.out.println(part1(numbers));
        System.out.println(part2(numbers));
        reader.close();
    }

    public static int part1(List<Integer> numbers) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int number : numbers) {
            map.put(number, map.getOrDefault(number, 0) + 1);
        }
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));
        for (int key : map.keySet()) {
            maxHeap.add(new int[]{key, map.get(key)});
        }
        int prod = 1;
        for (int i = 0; i < 3; i++){
            if (maxHeap.peek() != null) {
                prod *= maxHeap.poll()[0];
            }
        }
        return prod;
    }

    public static int part2(List<Integer> numbers) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int number : numbers) {
            map.put(number, map.getOrDefault(number, 0) + 1);
        }
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        for (int key : map.keySet()) {
            maxHeap.add(new int[]{key, map.get(key)});
        }
        int prod = 1;
        for (int i = 0; i < 3; i++){
            if (maxHeap.peek() != null) {
                prod *= maxHeap.poll()[0];
            }
        }
        return prod;
    }
}
