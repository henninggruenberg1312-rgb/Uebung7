package h2;


public class H2_main {

    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(
                change(new int[]{2,7,1,9}, new int[]{5,6,7}, 2, 4))); // [2, 7, 1, 9]

        System.out.println(java.util.Arrays.toString(
                change(new int[]{2,7,1,9}, new int[]{2,7,1,9}, 2, 4))); // [7, 9]

        System.out.println(java.util.Arrays.toString(
                change(new int[]{2,7,1,9}, new int[]{2,7,1,9}, 3, 2))); // []
    }

    public static int[] change(int[] a, int[] b, int start, int end) {

        // Fall: end <= start -> leeres Array
        if (end <= start) {
            return new int[0];
        }

        // Wenn a und b nicht identisch sind -> Kopie von a zurückgeben
        if (java.util.Arrays.compare(a, b) != 0) {
            return java.util.Arrays.copyOf(a, a.length);
        }

        // a und b sind identisch -> a sortieren und Bereich [start, end) zurückgeben
        int[] copy = java.util.Arrays.copyOf(a, a.length);
        java.util.Arrays.sort(copy);
        return java.util.Arrays.copyOfRange(copy, start, end);
    }
}
