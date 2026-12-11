import java.io.*;
import java.util.*;

public class Main {

    static final int INF = 1_000_000_000;

    static int N, M, K, S, D;
    static int[][] dp;
    static Edge[] edges;

    static class Edge {
        int a, b, w;

        Edge(int a, int b, int w) {
            this.a = a;
            this.b = b;
            this.w = w;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());

        S = Integer.parseInt(st.nextToken());
        D = Integer.parseInt(st.nextToken());

        edges = new Edge[M];

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());

            edges[i] = new Edge(a, b, w);
        }

        dp = new int[N][N + 1];

        for (int i = 0; i < N; i++) {
            Arrays.fill(dp[i], INF);
        }

        dp[0][S] = 0;

        for (int k = 1; k < N; k++) {
            for (Edge edge : edges) {
                int a = edge.a;
                int b = edge.b;
                int w = edge.w;

                if (dp[k - 1][a] != INF) {
                    dp[k][b] = Math.min(
                            dp[k][b],
                            dp[k - 1][a] + w
                    );
                }

                if (dp[k - 1][b] != INF) {
                    dp[k][a] = Math.min(
                            dp[k][a],
                            dp[k - 1][b] + w
                    );
                }
            }
        }

        int tax = 0;

        sb.append(getMinCost(tax)).append('\n');

        for (int i = 0; i < K; i++) {
            tax += Integer.parseInt(br.readLine());

            sb.append(getMinCost(tax)).append('\n');
        }

        System.out.print(sb);
    }

    static int getMinCost(int tax) {
        int min = INF;

        for (int k = 1; k < N; k++) {
            if (dp[k][D] == INF) {
                continue;
            }

            min = Math.min(min, dp[k][D] + k * tax);
        }

        return min;
    }
}