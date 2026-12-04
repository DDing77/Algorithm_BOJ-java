import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static final StringBuilder sb = new StringBuilder();
    public static StringTokenizer st;

    private int N;

    private int getSection(int M) {
        if (M >= 300) {
            return 1;
        } else if (M >= 275) {
            return 2;
        } else if (M >= 250) {
            return 3;
        }
        return 4;
    }

    private void solution() throws IOException {
        N = Integer.parseInt(br.readLine());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            int M = Integer.parseInt(st.nextToken());
            sb.append(getSection(M)).append(" ");
        }
        System.out.print(sb);
    }

    public static void main(String[] args) throws IOException {
        Main main = new Main();
        main.solution();
    }
}
