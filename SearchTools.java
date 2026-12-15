public class SearchTools {
    public static int inspectedCount = 0;


    public static long totalSeconds(Runner[] runners, int index) {
        if (index >= runners.length) {
            return 0;
        }
        return runners[index].getFinishSeconds() + totalSeconds(runners, index + 1);
    }

    public static Runner fastest(Runner[] runners, int index) {
        if (index == runners.length - 1) {
            return runners[index];
        }
        Runner fastestInRest = fastest(runners, index + 1);
        if (runners[index].compareTo(fastestInRest) <= 0) {
            return runners[index];
        }
        return fastestInRest;
    }


    public static int countByCity(Runner[] runners, int index, String city) {
        if (index >= runners.length) {
            return 0;
        }
        int match = runners[index].getCity().equals(city) ? 1 : 0;
        return match + countByCity(runners, index + 1, city);
    }

    public static int binarySearchByBib(Runner[] sortedByBib, int bib, int low, int high) {
        if (low > high) {
            return -1;
        }
        int middle = low + (high - low) / 2;
        inspectedCount++;
        int currentBib = sortedByBib[middle].getBibNumber();

        if (currentBib == bib) {
            return middle;
        } else if (bib < currentBib) {
            return binarySearchByBib(sortedByBib, bib, low, middle - 1);
        } else {
            return binarySearchByBib(sortedByBib, bib, middle + 1, high);
        }
    }

    public static int linearSearchByName(Runner[] runners, String name) {
        for (int i = 0; i < runners.length; i++) {
            inspectedCount++;
            if (runners[i].getName().equals(name)) {
                return i;
            }
        }
        return -1;
    }
}