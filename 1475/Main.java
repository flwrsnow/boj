import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        String n = st.nextToken();
        int[] numbers = new int[10];

        for (int i = 0; i < n.length(); i++) {
            int num = n.charAt(i) - '0';
            numbers[num]++;
        }

        numbers[9] = ((numbers[9] + numbers[6] + 1) / 2);
        numbers[6] = 0;

        int max = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (max < numbers[i]) {
                max = numbers[i];
            }
        }

        System.out.print(max);
    }
}