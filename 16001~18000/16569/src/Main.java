
import java.io.*;
import java.util.*;

public class Main {

    static int M, N, V;
    static int[][] height;
    static int[][] lava;
    static boolean[][] volcano;
    static boolean[][] visited;

    static final int INF = 1_000_000_000;

    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    static class Node {
        int r, c, time;

        Node(int r, int c, int time) {
            this.r = r;
            this.c = c;
            this.time = time;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine());

        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        V = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());

        int X = Integer.parseInt(st.nextToken()) - 1;
        int Y = Integer.parseInt(st.nextToken()) - 1;

        height = new int[M][N];
        lava = new int[M][N];
        volcano = new boolean[M][N];
        visited = new boolean[M][N];

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < N; j++) {
                height[i][j] = Integer.parseInt(st.nextToken());
                lava[i][j] = INF;
            }
        }

        PriorityQueue<Node> pq = new PriorityQueue<>(
                Comparator.comparingInt(a -> a.time)
        );

        // 화산 정보 입력
        for (int i = 0; i < V; i++) {
            st = new StringTokenizer(br.readLine());

            int r = Integer.parseInt(st.nextToken()) - 1;
            int c = Integer.parseInt(st.nextToken()) - 1;
            int t = Integer.parseInt(st.nextToken());

            volcano[r][c] = true;

            if (t < lava[r][c]) {
                lava[r][c] = t;
                pq.offer(new Node(r, c, t));
            }
        }

        // 1. 다익스트라: 화산쇄설류 도착 시각
        while (!pq.isEmpty()) {
            Node cur = pq.poll();

            if (cur.time != lava[cur.r][cur.c]) {
                continue;
            }

            for (int d = 0; d < 4; d++) {
                int nr = cur.r + dr[d];
                int nc = cur.c + dc[d];

                if (nr < 0 || nr >= M || nc < 0 || nc >= N) {
                    continue;
                }

                int nextTime = cur.time + 1;

                if (nextTime < lava[nr][nc]) {
                    lava[nr][nc] = nextTime;
                    pq.offer(new Node(nr, nc, nextTime));
                }
            }
        }

        // 2. BFS: 재상이의 이동
        Queue<Node> q = new ArrayDeque<>();

        q.offer(new Node(X, Y, 0));
        visited[X][Y] = true;

        int maxHeight = height[X][Y];
        int minTime = 0;

        while (!q.isEmpty()) {
            Node cur = q.poll();

            int h = height[cur.r][cur.c];

            if (h > maxHeight) {
                maxHeight = h;
                minTime = cur.time;
            } else if (h == maxHeight) {
                minTime = Math.min(minTime, cur.time);
            }

            for (int d = 0; d < 4; d++) {
                int nr = cur.r + dr[d];
                int nc = cur.c + dc[d];

                if (nr < 0 || nr >= M || nc < 0 || nc >= N) {
                    continue;
                }

                if (visited[nr][nc] || volcano[nr][nc]) {
                    continue;
                }

                int nextTime = cur.time + 1;

                if (nextTime >= lava[nr][nc]) {
                    continue;
                }

                visited[nr][nc] = true;
                q.offer(new Node(nr, nc, nextTime));
            }
        }

        System.out.println(maxHeight + " " + minTime);
    }
}
