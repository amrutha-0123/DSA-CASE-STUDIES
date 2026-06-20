import java.util.*;

public class DocuTrackCO6 {

    // Activity Selection
    static void activitySelection() {

        int start[] = {1, 3, 0, 5, 8, 5};
        int finish[] = {2, 4, 6, 7, 9, 9};

        System.out.println("\nScheduled Document Processing Tasks");
        System.out.print("Selected Tasks: ");

        int i = 0;
        System.out.print("TASK" + i + " ");

        for (int j = 1; j < start.length; j++) {

            if (start[j] >= finish[i]) {

                System.out.print("TASK" + j + " ");
                i = j;
            }
        }

        System.out.println();
    }

    // Fractional Knapsack
    static void fractionalKnapsack() {

        double value[] = {60, 100, 120};
        double weight[] = {10, 20, 30};

        double ratio[][] = new double[3][2];

        for (int i = 0; i < 3; i++) {
            ratio[i][0] = value[i] / weight[i];
            ratio[i][1] = i;
        }

        Arrays.sort(ratio,
                (a, b) -> Double.compare(b[0], a[0]));

        double capacity = 50;
        double maxValue = 0;

        for (double r[] : ratio) {

            int idx = (int) r[1];

            if (weight[idx] <= capacity) {

                maxValue += value[idx];
                capacity -= weight[idx];
            } else {

                maxValue += value[idx] *
                        (capacity / weight[idx]);

                break;
            }
        }

        System.out.println("\nStorage Utilization using Fractional Knapsack");
        System.out.println("Maximum archival value achieved = " + maxValue);
    }

    // 0/1 Knapsack
    static void zeroOneKnapsack() {

        int value[] = {60, 100, 120};
        int weight[] = {10, 20, 30};

        int W = 50;

        int dp[][] = new int[4][W + 1];

        for (int i = 1; i <= 3; i++) {

            for (int w = 1; w <= W; w++) {

                if (weight[i - 1] <= w) {

                    dp[i][w] = Math.max(
                            value[i - 1] +
                                    dp[i - 1][w - weight[i - 1]],
                            dp[i - 1][w]);
                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        System.out.println("\nBackup Selection using 0/1 Knapsack");
        System.out.println("Optimal backup value = " + dp[3][W]);
    }

    // Longest Increasing Subsequence
    static void LIS() {

        int accessTrend[] =
                {120, 150, 180, 250, 300};

        int dp[] = new int[accessTrend.length];

        Arrays.fill(dp, 1);

        int max = 1;

        for (int i = 1; i < accessTrend.length; i++) {

            for (int j = 0; j < i; j++) {

                if (accessTrend[i] >
                        accessTrend[j]) {

                    dp[i] =
                            Math.max(dp[i],
                                    dp[j] + 1);
                }
            }

            max = Math.max(max, dp[i]);
        }

        System.out.println("\nDocument Usage Trend Analysis");
        System.out.println("Longest increasing access trend length = " + max);
    }

    public static void main(String[] args) {

        System.out.println("");
        System.out.println("DocuTrack : Storage Optimization & Trend Analysis");
        System.out.println("");

        activitySelection();

        fractionalKnapsack();

        zeroOneKnapsack();

        LIS();
    }
}