import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int p = Integer.parseInt(st.nextToken());
        int w = Integer.parseInt(st.nextToken());

        String s = br.readLine();

        String[] buttons = {
                " ",
                "ABC", "DEF", "GHI",
                "JKL", "MNO", "PQRS",
                "TUV", "WXYZ"
        };

        int answer = 0;
        int prev = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            for (int j = 0; j < buttons.length; j++) {
                int idx = buttons[j].indexOf(c);

                if (idx == -1) {
                    continue;
                }

                if (j != 0 && prev == j) {
                    answer += w;
                }

                answer += (idx + 1) * p;

                prev = j;
                break;
            }
        }

        System.out.println(answer);
    }
}
