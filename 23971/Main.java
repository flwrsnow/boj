import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int h = Integer.parseInt(st.nextToken()); // 행
        int w = Integer.parseInt(st.nextToken()); // 열
        int n = Integer.parseInt(st.nextToken()); // 세로 n칸
        int m = Integer.parseInt(st.nextToken()); // 가로 m칸

        int answer = ((h + n) / (n + 1)) * ((w + m) / (m + 1));

        System.out.print(answer);
    }
}