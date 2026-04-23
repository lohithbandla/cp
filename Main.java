import java.io.*;
import java.util.*;

public class Main {
    static FastScanner in;
    static PrintWriter out;

    public static void main(String[] args) {
        in = new FastScanner();
        out = new PrintWriter(System.out);
        int t = 1;
        t = in.nextInt();           // comment if single test-case
        while (t-- > 0) solve();
        out.close();
    }

    /* -------------------- PUT YOUR CODE HERE -------------------- */
    static void solve() {
        int n = in.nextInt();
        long[] a = in.nextLongArray(n);
        out.println(Arrays.toString(a));
    }
    /* ------------------------------------------------------------ */

    /* ---------------------- FAST I/O ---------------------- */
    static class FastScanner {
        BufferedReader br;
        StringTokenizer st;

        FastScanner() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreTokens()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return st.nextToken();
        }

        int nextInt() { return Integer.parseInt(next()); }
        long nextLong() { return Long.parseLong(next()); }
        double nextDouble() { return Double.parseDouble(next()); }

        String nextLine() {
            String s = "";
            try {
                s = br.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return s;
        }

        int[] nextIntArray(int n) {
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = nextInt();
            return a;
        }

        long[] nextLongArray(int n) {
            long[] a = new long[n];
            for (int i = 0; i < n; i++) a[i] = nextLong();
            return a;
        }
    }
}
