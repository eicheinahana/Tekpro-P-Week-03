public class Sort {
    public static void shell_sort(Sortable[] a) {
        // Shell sort body
        int n = a.length;

        // Start with a large gap, then reduce it step by step
        for (int gap = n / 2; gap > 0; gap /= 2) {

            // Perform a "gapped" insertion sort for this gap size
            for (int i = gap; i < n; i++) {

                // Current element to be placed correctly
                Sortable temp = a[i];
                int j = i;

                // Shift elements that are greater than temp to make space
                while (j >= gap && a[j - gap].compare(temp) > 0) {
                    a[j] = a[j - gap];
                    j -= gap;
                }

                // Place temp in its correct location
                a[j] = temp;
            }
        }
    }
}
