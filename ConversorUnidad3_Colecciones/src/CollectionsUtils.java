
import java.util.*;
import java.util.stream.Collectors;

public class CollectionsUtils {

    // Filter example: keep only even original numbers
    public static List<ConversionRecord> filterEven(List<ConversionRecord> list) {
        return list.stream()
                .filter(r -> r.numeroOriginal() % 2 == 0)
                .collect(Collectors.toList());
    }

    // Map example: get hex strings
    public static List<String> mapToHex(List<ConversionRecord> list) {
        return list.stream()
                .map(ConversionRecord::hexadecimal)
                .collect(Collectors.toList());
    }

    // Sorted example: sort by numeroOriginal
    public static List<ConversionRecord> sortByNumber(List<ConversionRecord> list) {
        return list.stream()
                .sorted(Comparator.comparingInt(ConversionRecord::numeroOriginal))
                .collect(Collectors.toList());
    }

    // Grouping: group by length of binary representation
    public static Map<Integer, Long> groupByBinaryLengthCount(List<ConversionRecord> list) {
        return list.stream()
                .collect(Collectors.groupingBy(r -> r.binario().length(), Collectors.counting()));
    }

    // Set operations examples (using Integer original numbers)
    public static Set<Integer> union(Set<Integer> a, Set<Integer> b) {
        Set<Integer> u = new HashSet<>(a);
        u.addAll(b);
        return u;
    }

    public static Set<Integer> intersection(Set<Integer> a, Set<Integer> b) {
        Set<Integer> i = new HashSet<>(a);
        i.retainAll(b);
        return i;
    }

    public static Set<Integer> difference(Set<Integer> a, Set<Integer> b) {
        Set<Integer> d = new HashSet<>(a);
        d.removeAll(b);
        return d;
    }

    // Build index map: number -> record
    public static Map<Integer, ConversionRecord> buildIndex(List<ConversionRecord> list) {
        return list.stream().collect(Collectors.toMap(ConversionRecord::numeroOriginal, r -> r, (a,b) -> a));
    }

    // Benchmark simple: insertion and lookup
    public static Map<String, Long> benchmark(int n) {
        Map<String, Long> results = new LinkedHashMap<>();
        List<ConversionRecord> list = new ArrayList<>(n);

        long t0 = System.nanoTime();
        for (int i = 0; i < n; i++) list.add(Conversor.convertirCompleto(i));
        long t1 = System.nanoTime();
        results.put("ArrayList_insertion_ns", t1 - t0);

        LinkedList<ConversionRecord> linked = new LinkedList<>();
        t0 = System.nanoTime();
        for (int i = 0; i < n; i++) linked.add(Conversor.convertirCompleto(i));
        t1 = System.nanoTime();
        results.put("LinkedList_insertion_ns", t1 - t0);

        Map<Integer, ConversionRecord> hashMap = new HashMap<>(n*2);
        t0 = System.nanoTime();
        for (int i = 0; i < n; i++) hashMap.put(i, Conversor.convertirCompleto(i));
        t1 = System.nanoTime();
        results.put("HashMap_insertion_ns", t1 - t0);

        // lookup test
        t0 = System.nanoTime();
        for (int i = 0; i < n; i++) list.contains(new ConversionRecord(n-1, "", "", "")); // O(n) existence
        t1 = System.nanoTime();
        results.put("ArrayList_exists_ns", t1 - t0);

        t0 = System.nanoTime();
        for (int i = 0; i < n; i++) hashMap.containsKey(n-1);
        t1 = System.nanoTime();
        results.put("HashMap_lookup_ns", t1 - t0);

        return results;
    }
}
