package util;

/**
 * Sorts a list by natural order (Comparable).
 * @author Dongwook Won
 */
public class Sort {
    /**
     * @param list list to sort
     */
    public static <E extends Comparable<? super E>> void sort(List<E> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(j).compareTo(list.get(minIdx)) < 0) minIdx = j;
            }
            if (minIdx != i) {
                E tmp = list.get(i);
                list.set(i, list.get(minIdx));
                list.set(minIdx, tmp);
            }
        }
    }
}
