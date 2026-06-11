public class WarehouseSystem {

    public static int findPackageIndex(long[] trackingNumbers, long targetPackage) {
        int left = 0;
        int right = trackingNumbers.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (trackingNumbers[mid] == targetPackage) {
                return mid;
            }

            if (trackingNumbers[mid] < targetPackage) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        long[] trackingNumbers = {
                100015L, 100021L, 100028L, 100034L, 100041L,
                100050L, 100063L, 100072L, 100085L, 100099L
        };


        long existingPackage = 100050L;
        int result1 = findPackageIndex(trackingNumbers, existingPackage);

        if (result1 != -1) {
            System.out.println("Paczka o numerze " + existingPackage +
                    " znajduje się w magazynie na indeksie: " + result1);
        } else {
            System.out.println("Paczka o numerze " + existingPackage +
                    " nie została znaleziona.");
        }


        long missingPackage = 100060L;
        int result2 = findPackageIndex(trackingNumbers, missingPackage);

        if (result2 != -1) {
            System.out.println("Paczka o numerze " + missingPackage +
                    " znajduje się w magazynie na indeksie: " + result2);
        } else {
            System.out.println("Paczka o numerze " + missingPackage +
                    " nie została znaleziona.");
        }
    }
}