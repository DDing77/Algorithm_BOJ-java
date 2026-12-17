import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        for (int tc = 1; tc <= T; tc++) {
            int n = Integer.parseInt(br.readLine());

            String result;

            if (n <= 25) {
                result = "World Finals";
            } else if (n <= 1000) {
                result = "Round 3";
            } else if (n <= 4500) {
                result = "Round 2";
            } else {
                result = "Round 1";
            }

            sb.append("Case #")
                    .append(tc)
                    .append(": ")
                    .append(result)
                    .append("\n");
        }

        System.out.print(sb);
    }
}