import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int afternoon = Integer.parseInt(st.nextToken());
        int night = Integer.parseInt(st.nextToken());
        int v = Integer.parseInt(st.nextToken());

        int answer = (v  - night - 1) / (afternoon - night) + 1;
        

        System.out.print(answer);
    }
}