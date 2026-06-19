package Templates;

import java.io.*;
import java.util.*;

public class Main {

    static final int MOD = 1_000_000_007;
    static final int INF = (int) 1e9;
    static final long LINF = (long) 1e18;

    static final int[] DX4 = {-1, 0, 1, 0};
    static final int[] DY4 = {0, 1, 0, -1};

    static final int[] DX8 = {-1, -1, -1, 0, 0, 1, 1, 1};
    static final int[] DY8 = {-1, 0, 1, -1, 1, -1, 0, 1};

    static final FastScanner in = new FastScanner();
    static final StringBuilder out = new StringBuilder();

    public static void main(String[] args) {

        int t = 1;

        // Uncomment if the problem has multiple test cases.
        // t = in.nextInt();

        while (t-- > 0) {
            solve();
        }


        System.out.print(out);
    }

    static void solve() {
        out.append(gcd(12, 18)).append('\n');
    }

    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    static long modPow(long base, long exp) {
        long result = 1;
        base %= MOD;

        while (exp > 0) {
            if ((exp & 1) == 1)
                result = (result * base) % MOD;

            base = (base * base) % MOD;
            exp >>= 1;
        }

        return result;
    }

    static int lowerBound(int[] arr, int target) {
        int l = 0, r = arr.length;

        while (l < r) {
            int mid = l + (r - l) / 2;

            if (arr[mid] < target)
                l = mid + 1;
            else
                r = mid;
        }

        return l;
    }

    static int upperBound(int[] arr, int target) {
        int l = 0, r = arr.length;

        while (l < r) {
            int mid = l + (r - l) / 2;

            if (arr[mid] <= target)
                l = mid + 1;
            else
                r = mid;
        }

        return l;
    }

    static class FastScanner {

        private final BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        private StringTokenizer st;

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

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }

        int[] nextIntArray(int n) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = nextInt();
            }
            return arr;
        }

        long[] nextLongArray(int n) {
            long[] arr = new long[n];
            for (int i = 0; i < n; i++) {
                arr[i] = nextLong();
            }
            return arr;
        }
    }
}