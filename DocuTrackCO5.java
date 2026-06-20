import java.util.*;

public class DocuTrackCO5 {

    // Merge Sort
    static void mergeSort(int arr[], int l, int r) {

        if (l < r) {

            int m = (l + r) / 2;

            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);

            int temp[] = new int[r - l + 1];

            int i = l;
            int j = m + 1;
            int k = 0;

            while (i <= m && j <= r) {

                if (arr[i] < arr[j])
                    temp[k++] = arr[i++];
                else
                    temp[k++] = arr[j++];
            }

            while (i <= m)
                temp[k++] = arr[i++];

            while (j <= r)
                temp[k++] = arr[j++];

            for (i = l, k = 0; i <= r; i++, k++)
                arr[i] = temp[k];
        }
    }

    // Quick Sort
    static void quickSort(int arr[], int low, int high) {

        if (low < high) {

            int pivot = arr[high];
            int i = low - 1;

            for (int j = low; j < high; j++) {

                if (arr[j] < pivot) {

                    i++;

                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

            int temp = arr[i + 1];
            arr[i + 1] = arr[high];
            arr[high] = temp;

            int pi = i + 1;

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Heap Sort
    static void heapSort(int arr[]) {

        PriorityQueue<Integer> pq =
                new PriorityQueue<>();

        for (int x : arr)
            pq.add(x);

        int i = 0;

        while (!pq.isEmpty())
            arr[i++] = pq.poll();
    }

    // Radix Sort
    static void radixSort(int arr[]) {

        int max = Arrays.stream(arr)
                .max()
                .getAsInt();

        for (int exp = 1; max / exp > 0; exp *= 10) {

            int output[] = new int[arr.length];
            int count[] = new int[10];

            for (int x : arr)
                count[(x / exp) % 10]++;

            for (int i = 1; i < 10; i++)
                count[i] += count[i - 1];

            for (int i = arr.length - 1; i >= 0; i--) {

                output[count[(arr[i] / exp) % 10] - 1]
                        = arr[i];

                count[(arr[i] / exp) % 10]--;
            }

            System.arraycopy(output, 0,
                    arr, 0, arr.length);
        }
    }

    public static void main(String[] args) {

        int documents[] =
                {250, 120, 300, 180, 150};

        System.out.println("");
        System.out.println("DocuTrack : Document Ranking & Catalog Organization");
        System.out.println("");

        int a1[] = documents.clone();
        mergeSort(a1, 0, a1.length - 1);

        System.out.println("\nSorted Document Catalog (Merge Sort)");
        System.out.println(Arrays.toString(a1));

        int a2[] = documents.clone();
        quickSort(a2, 0, a2.length - 1);

        System.out.println("\nDocument Popularity Ranking (Quick Sort)");
        System.out.println(Arrays.toString(a2));

        int a3[] = documents.clone();
        heapSort(a3);

        System.out.println("\nFrequently Accessed Documents (Heap Sort)");
        System.out.println(Arrays.toString(a3));

        int a4[] = documents.clone();
        radixSort(a4);

        System.out.println("\nDocumentID Ordering (Radix Sort)");
        System.out.println(Arrays.toString(a4));
    }
}