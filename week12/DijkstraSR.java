import java.io.*;
import java.util.*;

class Result {

    public static List<Integer> shortestReach(int n, int[][] edges, int s) {
        int[][] minWeight = new int[n + 1][n + 1];
        for (int i = 1; i <= n; i++) {
            Arrays.fill(minWeight[i], Integer.MAX_VALUE);
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];
            if (w < minWeight[u][v]) {
                minWeight[u][v] = w;
                minWeight[v][u] = w;
            }
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s] = 0;
        boolean[] visited = new boolean[n + 1];

        for (int count = 0; count < n; count++) {
            int u = -1;
            int minDist = Integer.MAX_VALUE;
            for (int i = 1; i <= n; i++) {
                if (!visited[i] && dist[i] < minDist) {
                    minDist = dist[i];
                    u = i;
                }
            }

            if (u == -1) {
                break; 
            }
            visited[u] = true;

            int[] row = minWeight[u];
            for (int v = 1; v <= n; v++) {
                if (!visited[v] && row[v] != Integer.MAX_VALUE) {
                    int newDist = dist[u] + row[v];
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                    }
                }
            }
        }

        List<Integer> result = new ArrayList<>(n - 1);
        for (int i = 1; i <= n; i++) {
            if (i != s) {
                result.add(dist[i] == Integer.MAX_VALUE ? -1 : dist[i]);
            }
        }
        return result;
    }
}

public class Solution {
    private static final InputStream in = System.in;
    private static final byte[] buffer = new byte[1 << 16];
    private static int ptr = 0, len = 0;

    private static int readByte() throws IOException {
        if (ptr >= len) {
            len = in.read(buffer);
            ptr = 0;
            if (len <= 0) return -1;
        }
        return buffer[ptr++];
    }

    private static int nextInt() throws IOException {
        int c = readByte();
        while (c <= 32) {
            if (c == -1) return -1;
            c = readByte();
        }
        int res = 0;
        while (c > 32) {
            res = res * 10 + (c - '0');
            c = readByte();
        }
        return res;
    }

    public static void main(String[] args) throws IOException {
        String outputPath = System.getenv("OUTPUT_PATH");
        PrintWriter out = (outputPath != null)
                ? new PrintWriter(new BufferedWriter(new FileWriter(outputPath)))
                : new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int t = nextInt();
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = nextInt();
            int m = nextInt();

            int[][] edges = new int[m][3];
            for (int i = 0; i < m; i++) {
                edges[i][0] = nextInt();
                edges[i][1] = nextInt();
                edges[i][2] = nextInt();
            }

            int s = nextInt();
            List<Integer> result = Result.shortestReach(n, edges, s);

            for (int i = 0; i < result.size(); i++) {
                if (i > 0) sb.append(' ');
                sb.append(result.get(i));
            }
            sb.append('\n');
        }

        out.print(sb);
        out.flush();
        out.close();
    }
}