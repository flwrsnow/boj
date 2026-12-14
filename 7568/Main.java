import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());
        int rank[] = new int[n];
        int people[][] = new int[n][2];

        for (int i = 0; i < n; i++){
            rank[i] = 1;
            String line = br.readLine();
            st = new StringTokenizer(line, " ");
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            people[i][0] = x;
            people[i][1] = y;
        }

        for (int i = 0; i < n - 1; i++){
            for (int j = i + 1; j < n; j++){
                if (people[i][0] > people[j][0] && people[i][1] > people[j][1]) {
                    rank[j]++;
                } else if (people[i][0] < people[j][0] && people[i][1] < people[j][1]) {
                    rank[i]++;
                }
            }
        }

        for (int i = 0; i < n; i++){
            System.out.print(rank[i] + " ");
        }
    }
}