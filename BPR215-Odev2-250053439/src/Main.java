import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Kendi öğrenci numaranızı (sonunda L ile) ve adınızı buraya yazınız
        long studentSeed = 250053439L;
        System.out.println("BPR215 Ödev 2 | Mehmet Cem Erkan | 250053439");
        System.out.println("=================================================================");

        // 2. 1.000 koşucu üretimi ve özyinelemeli metotlar
        System.out.println("\n--- 1.000 KOŞUCU ÖZYİNELEME ANALİZİ ---");
        Runner[] runners = RunnerGenerator.generate(1000, studentSeed);

        System.out.println("İlk 5 Koşucu:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  " + runners[i]);
        }

        long totalDuration = SearchTools.totalSeconds(runners, 0);
        long averageDuration = totalDuration / runners.length;
        Runner fastestRunner = SearchTools.fastest(runners, 0);
        int alanyaCount = SearchTools.countByCity(runners, 0, "Alanya");

        System.out.println("Toplam Süre (sn)      : " + totalDuration);
        System.out.println("Ortalama Süre (sn)    : " + averageDuration);
        System.out.println("En Hızlı Koşucu       : " + fastestRunner);
        System.out.println("Alanya Koşucu Sayısı  : " + alanyaCount);

        System.out.println("\n--- ARAMA DENEYLERİ ---");
        int existingBib = 1612;
        SearchTools.inspectedCount = 0;
        int foundBibIndex = SearchTools.binarySearchByBib(runners, existingBib, 0, runners.length - 1);
        System.out.println("İkili Arama (Göğüs #" + existingBib + ")   -> İndeks: " + foundBibIndex
                + " | Bakılan Eleman: " + SearchTools.inspectedCount);

        int missingBib = 9999;
        SearchTools.inspectedCount = 0;
        int missingBibIndex = SearchTools.binarySearchByBib(runners, missingBib, 0, runners.length - 1);
        System.out.println("İkili Arama (Göğüs #" + missingBib + ")   -> İndeks: " + missingBibIndex
                + " | Bakılan Eleman: " + SearchTools.inspectedCount);

        String lastRunnerName = runners[runners.length - 1].getName();
        SearchTools.inspectedCount = 0;
        int foundNameIndex = SearchTools.linearSearchByName(runners, lastRunnerName);
        System.out.println("Doğrusal Arama (" + lastRunnerName + ") -> İndeks: " + foundNameIndex
                + " | Bakılan Eleman: " + SearchTools.inspectedCount);

        String missingName = "Ali Veli";
        SearchTools.inspectedCount = 0;
        int missingNameIndex = SearchTools.linearSearchByName(runners, missingName);
        System.out.println("Doğrusal Arama (" + missingName + ")   -> İndeks: " + missingNameIndex
                + " | Bakılan Eleman: " + SearchTools.inspectedCount);


        System.out.println("\n--- SIRALAMA PERFORMANS DENEYİ ---");
        System.out.println("Boyut\tAlgoritma\tKarşılaştırma\tSüre (ms)\tDoğrulama");
        int[] testSizes = {100, 1000, 10000};

        for (int size : testSizes) {
            Runner[] baseDataset = RunnerGenerator.generate(size, studentSeed);
            Runner[] referenceSorted = baseDataset.clone();
            Arrays.sort(referenceSorted);

            // Selection Sort
            Runner[] selectionCopy = baseDataset.clone();
            Sorter.comparisonCount = 0;
            long startSelection = System.nanoTime();
            Sorter.selectionSort(selectionCopy);
            double selectionMs = (System.nanoTime() - startSelection) / 1_000_000.0;
            String selectionCheck = isSameDurationOrder(selectionCopy, referenceSorted) ? "doğru" : "hatalı";
            System.out.printf("%d\tSelection Sort\t%d\t%.3f\t%s%n",
                    size, Sorter.comparisonCount, selectionMs, selectionCheck);


            Runner[] insertionCopy = baseDataset.clone();
            Sorter.comparisonCount = 0;
            long startInsertion = System.nanoTime();
            Sorter.insertionSort(insertionCopy);
            double insertionMs = (System.nanoTime() - startInsertion) / 1_000_000.0;
            String insertionCheck = isSameDurationOrder(insertionCopy, referenceSorted) ? "doğru" : "hatalı";
            System.out.printf("%d\tInsertion Sort\t%d\t%.3f\t%s%n",
                    size, Sorter.comparisonCount, insertionMs, insertionCheck);


            Runner[] mergeInput = baseDataset.clone();
            Sorter.comparisonCount = 0;
            long startMerge = System.nanoTime();
            Runner[] mergeResult = Sorter.mergeSort(mergeInput);
            double mergeMs = (System.nanoTime() - startMerge) / 1_000_000.0;
            String mergeCheck = isSameDurationOrder(mergeResult, referenceSorted) ? "doğru" : "hatalı";
            System.out.printf("%d\tMerge Sort\t%d\t%.3f\t%s%n",
                    size, Sorter.comparisonCount, mergeMs, mergeCheck);
        }


        System.out.println("\n--- KARARLILIK DENEYİ ---");
        Runner[] stabilityList = {
                new Runner(1001, "Ali", "Alanya", 12000),
                new Runner(1002, "Banu", "Konya", 11000),
                new Runner(1003, "Cem", "Alanya", 12000),
                new Runner(1004, "Duru", "İzmir", 10500),
                new Runner(1005, "Eda", "Antalya", 11000),
                new Runner(1006, "Fatih", "Ankara", 12000),
                new Runner(1007, "Gül", "Manavgat", 10500),
                new Runner(1008, "Hakan", "Alanya", 11000)
        };

        Runner[] selectionStability = stabilityList.clone();
        Sorter.selectionSort(selectionStability);
        System.out.println("Selection Sort Sonucu (Kararsız):");
        for (Runner runner : selectionStability) {
            System.out.println("  " + runner);
        }

        Runner[] insertionStability = stabilityList.clone();
        Sorter.insertionSort(insertionStability);
        System.out.println("\nInsertion Sort Sonucu (Kararlı):");
        for (Runner runner : insertionStability) {
            System.out.println("  " + runner);
        }


    }

    private static boolean isSameDurationOrder(Runner[] actual, Runner[] expected) {
        if (actual.length != expected.length) {
            return false;
        }
        for (int i = 0; i < actual.length; i++) {
            if (actual[i].getFinishSeconds() != expected[i].getFinishSeconds()) {
                return false;
            }
        }
        return true;
    }
}
