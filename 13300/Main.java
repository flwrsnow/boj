import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        final int MAX_GRADE = 6;

        int[][] studentCnt = new int[MAX_GRADE][2];
        int answer = 0;

        for (int i = 0 ; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int gender = Integer.parseInt(st.nextToken()); // 성별
            int grade = Integer.parseInt(st.nextToken()); // 학년

            studentCnt[grade - 1][gender]++;
        }

        //결과값 도출
        for (int i = 0 ; i < MAX_GRADE; i++) {
            for (int j = 0; j < 2; j++) {
                answer += (studentCnt[i][j] + k - 1) / k;
            }
        }
        
        System.out.print(answer);
    }
}