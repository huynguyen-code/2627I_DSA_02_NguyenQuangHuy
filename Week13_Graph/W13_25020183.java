import java.util.Scanner;

public class W13_25020183 {
    static int n, m;
    static int[][] grid;
    static boolean[][] visited;

    static int count_connected(int row, int col) {
        if (row < 0 || row >= n || col < 0 || col >= m) return 0;
        if (grid[row][col] == 0 || visited[row][col]) return 0;

        visited[row][col] = true;
        int count = 1;
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;   // bỏ qua chính nó
                count += count_connected(row + dr, col + dc);
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][m];
        visited = new boolean[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();

        int best = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                if (grid[i][j] == 1 && !visited[i][j])
                    best = Math.max(best, count_connected(i, j));

        System.out.println(best);
    }
}