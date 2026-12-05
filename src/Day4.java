import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class Day4 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new FileReader("resources/day4.txt"));
        String line = reader.readLine();
        List<String> barcode = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        while (line != null) {
            barcode.add(line);
            sb.append(line);
            line = reader.readLine();
        }
        System.out.println(part1(barcode));
        System.out.println(part1(new ArrayList<>(List.of(sb.toString()))));
        reader.close();
    }

    public static int part1(List<String> barcode) {
        int instructions = 0;
        for (String line : barcode) {
            for (int len = 1; len <= line.length(); len++) {
                if (findValidRepeatingSubstring(line, len)){
                    instructions += len;
                    break;
                }
            }
        }
        return instructions;
    }

    public static boolean findValidRepeatingSubstring(String line, int len) {
        for (int i = 0; i < len; i++) {
            int index = i;
            char baseChar = line.charAt(index);
            while (index < line.length()) {
                char ch = line.charAt(index);
                if (baseChar == '?') {
                    baseChar = ch;
                }
                else if (ch != '?' && ch != baseChar) {
                    return false;
                }
                index += len;
            }
        }
        return true;
    }
}
