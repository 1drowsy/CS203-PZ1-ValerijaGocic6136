import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("OSNOVNI ALGORITMI SORTIRANJA");


        int[] original = unesiNiz(scanner);

        int izbor;

        do {
            prikaziMeni();
            System.out.print("Izaberite opciju: ");
            izbor = scanner.nextInt();

            switch (izbor) {
                case 1:
                    pokreniSortiranje("Bubble Sort", original, 1);
                    break;
                case 2:
                    pokreniSortiranje("Insertion Sort", original, 2);
                    break;
                case 3:
                    pokreniSortiranje("Merge Sort", original, 3);
                    break;
                case 4:
                    pokreniSortiranje("Quick Sort", original, 4);
                    break;
                case 5:
                    uporediAlgoritme(original);
                    break;
                case 6:
                    original = unesiNiz(scanner);
                    break;
                case 0:
                    System.out.println("Kraj programa.");
                    break;
                default:
                    System.out.println("Nepostojeca opcija.");
            }

        } while (izbor != 0);

        scanner.close();
    }

    private static int[] unesiNiz(Scanner scanner) {
        System.out.print("Koliko elemenata ima niz? ");
        int n = scanner.nextInt();

        while (n <= 0) {
            System.out.print("Broj elemenata mora biti veci od 0. Unesite ponovo: ");
            n = scanner.nextInt();
        }

        int[] niz = new int[n];

        System.out.println("Unesite elemente niza:");

        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            niz[i] = scanner.nextInt();
        }

        System.out.println("Uneti niz: " + Arrays.toString(niz));
        return niz;
    }

    private static void prikaziMeni() {
        System.out.println();
        System.out.println("MENI");
        System.out.println("1 - Bubble Sort");
        System.out.println("2 - Insertion Sort");
        System.out.println("3 - Merge Sort");
        System.out.println("4 - Quick Sort");
        System.out.println("5 - Uporedi sve algoritme");
        System.out.println("6 - Unesi novi niz");
        System.out.println("0 - Izlaz");
    }

    private static void pokreniSortiranje(String naziv, int[] original, int tip) {
        int[] niz = original.clone();

        System.out.println();
        System.out.println("Algoritam: " + naziv);
        System.out.println("Pre sortiranja: " + Arrays.toString(niz));

        long pocetak = System.nanoTime();

        if (tip == 1) {
            SortingAlgorithms.bubbleSort(niz);
        } else if (tip == 2) {
            SortingAlgorithms.insertionSort(niz);
        } else if (tip == 3) {
            SortingAlgorithms.mergeSort(niz);
        } else if (tip == 4) {
            SortingAlgorithms.quickSort(niz);
        }

        long kraj = System.nanoTime();

        System.out.println("Posle sortiranja: " + Arrays.toString(niz));
        System.out.println("Vreme izvrsavanja: " + (kraj - pocetak) + " ns");
    }

    private static void uporediAlgoritme(int[] original) {
        System.out.println();
        System.out.println("POREDJENJE ALGORITAMA ");

        testiraj("Bubble Sort", original, 1);
        testiraj("Insertion Sort", original, 2);
        testiraj("Merge Sort", original, 3);
        testiraj("Quick Sort", original, 4);

    }

    private static void testiraj(String naziv, int[] original, int tip) {
        int[] niz = original.clone();

        long pocetak = System.nanoTime();

        if (tip == 1) {
            SortingAlgorithms.bubbleSort(niz);
        } else if (tip == 2) {
            SortingAlgorithms.insertionSort(niz);
        } else if (tip == 3) {
            SortingAlgorithms.mergeSort(niz);
        } else if (tip == 4) {
            SortingAlgorithms.quickSort(niz);
        }

        long kraj = System.nanoTime();

        System.out.println(naziv + ": " + (kraj - pocetak) + " ns");
    }
}