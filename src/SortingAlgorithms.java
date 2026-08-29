public class SortingAlgorithms {

    public static void bubbleSort(int[] niz) {
        for (int i = 0; i < niz.length - 1; i++) {
            for (int j = 0; j < niz.length - 1 - i; j++) {
                if (niz[j] > niz[j + 1]) {
                    int temp = niz[j];
                    niz[j] = niz[j + 1];
                    niz[j + 1] = temp;
                }
            }
        }
    }

    public static void insertionSort(int[] niz) {
        for (int i = 1; i < niz.length; i++) {
            int trenutni = niz[i];
            int j = i - 1;

            while (j >= 0 && niz[j] > trenutni) {
                niz[j + 1] = niz[j];
                j--;
            }

            niz[j + 1] = trenutni;
        }
    }

    public static void mergeSort(int[] niz) {
        if (niz.length < 2) {
            return;
        }

        int sredina = niz.length / 2;

        int[] levi = new int[sredina];
        int[] desni = new int[niz.length - sredina];

        for (int i = 0; i < sredina; i++) {
            levi[i] = niz[i];
        }

        for (int i = sredina; i < niz.length; i++) {
            desni[i - sredina] = niz[i];
        }

        mergeSort(levi);
        mergeSort(desni);

        spoji(niz, levi, desni);
    }

    private static void spoji(int[] niz, int[] levi, int[] desni) {
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < levi.length && j < desni.length) {
            if (levi[i] <= desni[j]) {
                niz[k] = levi[i];
                i++;
            } else {
                niz[k] = desni[j];
                j++;
            }
            k++;
        }

        while (i < levi.length) {
            niz[k] = levi[i];
            i++;
            k++;
        }

        while (j < desni.length) {
            niz[k] = desni[j];
            j++;
            k++;
        }
    }

    public static void quickSort(int[] niz) {
        quickSort(niz, 0, niz.length - 1);
    }

    private static void quickSort(int[] niz, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(niz, low, high);

            quickSort(niz, low, pivotIndex - 1);
            quickSort(niz, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] niz, int low, int high) {
        int pivot = niz[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (niz[j] <= pivot) {
                i++;

                int temp = niz[i];
                niz[i] = niz[j];
                niz[j] = temp;
            }
        }

        int temp = niz[i + 1];
        niz[i + 1] = niz[high];
        niz[high] = temp;

        return i + 1;
    }
}