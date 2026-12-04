import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day3 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new FileReader("resources/day3.txt"));
        String line = reader.readLine();
        char[][] grid = new char[line.length()][line.length()];
        int row = 0;
        while (line != null) {
            for (int col = 0; col < line.length(); col++) {
                grid[row][col] = line.charAt(col);
            }
            row++;
            line = reader.readLine();
        }
        System.out.println(part1(grid));
        System.out.println(part2(grid));
        reader.close();
    }

    public static int part1(char[][] grid) {
        Map<Integer, List<Integer>> map = getValidPositions(grid);
        int count = 0;
        for (int row = 0; row < grid.length; row++) {
            List<Integer> rowList = map.get(row);
            for (int i = 0; i < rowList.size(); i++) {
                int left = rowList.get(i);
                for (int j = i + 1; j < rowList.size(); j++) {
                    int right = rowList.get(j);
                    if (right-left + row < grid.length && grid[row+right-left][left] == '#' && grid[row+right-left][right] == '#') {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public static int part2(char[][] grid) {
        Map<Integer, List<Integer>> map = getValidPositions(grid);
        int count = 0;
        for (int row = 0; row < grid.length; row++) {
            List<Integer> rowList = map.get(row);
//            System.out.println(row + " " + rowList);
            for (int i = 0; i < rowList.size(); i++) {
                int left = rowList.get(i);
                for (int nextRow = row; nextRow < grid.length; nextRow++) {
                    List<Integer> nextRowList = map.get(nextRow);
//                    System.out.println("nextRow " + nextRow + " " + nextRowList);
                    for (int j = 0; j < nextRowList.size(); j++) {
                        int right = nextRowList.get(j);
                        int rowDiff = right - left;
                        int colDiff = nextRow - row;
                        if (right > left && row+rowDiff < grid.length && nextRow+rowDiff < grid.length && left - colDiff >= 0 && right - colDiff >= 0 &&
                                grid[row+rowDiff][left-colDiff] == '#' && grid[nextRow+rowDiff][right-colDiff] == '#') {
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }

    public static Map<Integer, List<Integer>> getValidPositions(char[][] grid) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < grid.length; i++) {
            map.put(i, new ArrayList<>());
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '#'){
                    map.get(i).add(j);
                }
            }
        }
        return map;
    }
}
