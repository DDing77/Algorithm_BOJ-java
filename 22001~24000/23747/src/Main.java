import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Main {

    public static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static final StringBuilder sb = new StringBuilder();
    public static StringTokenizer st;

    private static final int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private int R;
    private int C;
    private char[][] map;
    private boolean[][] checkedMap;
    private char[] log;

    private void place(int x, int y) {
        char target = map[x][y];

        checkedMap[x][y] = true;
        ArrayDeque<int[]> que = new ArrayDeque<>();
        que.add(new int[]{x, y});
        while (!que.isEmpty()) {
            int[] cur = que.poll();
            for (int[] dir : dirs) {
                int nX = cur[0] + dir[0];
                int nY = cur[1] + dir[1];

                if (0 > nX || 0 > nY || nX >= R || nY >= C || checkedMap[nX][nY]) {
                    continue;
                }

                if (map[nX][nY] == target) {
                    checkedMap[nX][nY] = true;
                    que.add(new int[]{nX, nY});
                }
            }
        }
    }

    private void solution() throws IOException {
        st = new StringTokenizer(br.readLine());
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        map = new char[R][C];
        checkedMap = new boolean[R][C];

        for (int i = 0; i < R; i++) {
            map[i] = br.readLine().toCharArray();
        }

        int curX = 0;
        int curY = 0;
        st = new StringTokenizer(br.readLine());
        curX = Integer.parseInt(st.nextToken()) - 1;
        curY = Integer.parseInt(st.nextToken()) - 1;

        log = br.readLine().toCharArray();
        for (char op : log) {
            if (op == 'W') {
                place(curX, curY);
            } else if (op == 'U') {
                curX += dirs[1][0];
                curY += dirs[1][1];
            } else if (op == 'D') {
                curX += dirs[0][0];
                curY += dirs[0][1];
            } else if (op == 'L') {
                curX += dirs[3][0];
                curY += dirs[3][1];
            } else if (op == 'R') {
                curX += dirs[2][0];
                curY += dirs[2][1];
            }
        }

        checkedMap[curX][curY] = true;
        for (int[] dir : dirs) {
            int nX = curX + dir[0];
            int nY = curY + dir[1];

            if (nX >= 0 && nX < R && nY >= 0 && nY < C) {
                checkedMap[nX][nY] = true;
            }
        }

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (checkedMap[i][j]) {
                    sb.append('.');
                } else {
                    sb.append('#');
                }
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }

    public static void main(String[] args) throws IOException {
        Main main = new Main();
        main.solution();
    }
}
