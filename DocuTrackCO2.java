public class DocuTrackCO2 {

    static int[] tree;
    static int[] accessCounts;

    static void build(int node, int start, int end) {

        if (start == end) {
            tree[node] = accessCounts[start];
        } else {

            int mid = (start + end) / 2;

            build(2 * node, start, mid);
            build(2 * node + 1, mid + 1, end);

            tree[node] = Math.max(
                    tree[2 * node],
                    tree[2 * node + 1]);
        }
    }

    static int query(int node, int start,
                     int end, int l, int r) {

        if (r < start || end < l)
            return Integer.MIN_VALUE;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return Math.max(
                query(2 * node, start,
                        mid, l, r),

                query(2 * node + 1,
                        mid + 1, end,
                        l, r));
    }

    static void update(int node,
                       int start,
                       int end,
                       int idx,
                       int value) {

        if (start == end) {

            accessCounts[idx] = value;
            tree[node] = value;
        } else {

            int mid = (start + end) / 2;

            if (idx <= mid)
                update(2 * node,
                        start,
                        mid,
                        idx,
                        value);
            else
                update(2 * node + 1,
                        mid + 1,
                        end,
                        idx,
                        value);

            tree[node] = Math.max(
                    tree[2 * node],
                    tree[2 * node + 1]);
        }
    }

    public static void main(String[] args) {

        String[] days = {
                "Monday",
                "Tuesday",
                "Wednesday",
                "Thursday",
                "Friday",
                "Saturday",
                "Sunday"
        };

        accessCounts = new int[]{
                120,
                150,
                180,
                250,
                200,
                220,
                190
        };

        int n = accessCounts.length;

        tree = new int[4 * n];

        build(1, 0, n - 1);

        System.out.println("DOCUMENT ACCESS ANALYTICS");
        System.out.println("-------------------------");

        System.out.println("\nDaily Document Access Counts:\n");

        for (int i = 0; i < n; i++) {
            System.out.println(days[i]
                    + "   = "
                    + accessCounts[i]);
        }

        int peak =
                query(1,
                        0,
                        n - 1,
                        2,
                        6);

        System.out.println(
                "\nRange Query: Wednesday to Sunday");

        System.out.println(
                "Peak Document Access Count = "
                        + peak);

        update(1,
                0,
                n - 1,
                4,
                300);

        int newPeak =
                query(1,
                        0,
                        n - 1,
                        2,
                        6);

        System.out.println(
                "\nFriday access count updated from 200 to 300");

        System.out.println(
                "New Peak Document Access Count = "
                        + newPeak);
    }
}