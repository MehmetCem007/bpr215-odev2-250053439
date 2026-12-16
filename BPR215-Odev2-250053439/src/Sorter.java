public class Sorter {
    public static long comparisonCount = 0;

    private static boolean isGreater(Runner left, Runner right) {
        comparisonCount++;
        return left.compareTo(right) > 0;
    }

    public static void selectionSort(Runner[] runners) {
        int length = runners.length;
        for (int i = 0; i < length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < length; j++) {
                if (isGreater(runners[minIndex], runners[j])) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Runner temp = runners[i];
                runners[i] = runners[minIndex];
                runners[minIndex] = temp;
            }
        }
    }

    public static void insertionSort(Runner[] runners) {
        int length = runners.length;
        for (int i = 1; i < length; i++) {
            Runner keyRunner = runners[i];
            int j = i - 1;
            while (j >= 0 && isGreater(runners[j], keyRunner)) {
                runners[j + 1] = runners[j];
                j--;
            }
            runners[j + 1] = keyRunner;
        }
    }

    public static Runner[] mergeSort(Runner[] runners) {
        if (runners.length <= 1) {
            return runners.clone();
        }
        int mid = runners.length / 2;
        Runner[] leftHalf = new Runner[mid];
        Runner[] rightHalf = new Runner[runners.length - mid];

        for (int i = 0; i < mid; i++) {
            leftHalf[i] = runners[i];
        }
        for (int i = mid; i < runners.length; i++) {
            rightHalf[i - mid] = runners[i];
        }

        Runner[] sortedLeft = mergeSort(leftHalf);
        Runner[] sortedRight = mergeSort(rightHalf);

        return merge(sortedLeft, sortedRight);
    }

    private static Runner[] merge(Runner[] left, Runner[] right) {
        Runner[] merged = new Runner[left.length + right.length];
        int leftIndex = 0;
        int rightIndex = 0;
        int mergedIndex = 0;

        while (leftIndex < left.length && rightIndex < right.length) {
            if (isGreater(left[leftIndex], right[rightIndex])) {
                merged[mergedIndex++] = right[rightIndex++];
            } else {
                merged[mergedIndex++] = left[leftIndex++];
            }
        }

        while (leftIndex < left.length) {
            merged[mergedIndex++] = left[leftIndex++];
        }
        while (rightIndex < right.length) {
            merged[mergedIndex++] = right[rightIndex++];
        }

        return merged;
    }
}