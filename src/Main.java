public class Main {
    static int MatrixMultiplication(int[] p) {
        int n = p.length;
        int[][] m = new int[n][n];

        for (int i = 1; i < n; i++) m[i][i] = 0;

        for (int L = 2; L < n; L++) {
            for (int i = 1; i <= n - L; i++) {
                int j = i + L - 1;
                m[i][j] = Integer.MAX_VALUE;
                for (int k = i; k <= j - 1; k++) {
                    int cost = m[i][k] + m[k + 1][j] + p[i - 1] * p[k] * p[j];
                    if (cost < m[i][j]) {
                        m[i][j] = cost;
                    }
                }
            }
        }
        return m[1][n - 1];
    }

    public static void main(String[] args) {
        int[] arr = {10, 100, 5, 50};
        System.out.println("Минимальное количество умножений: " + MatrixMultiplication(arr));
    }
}
