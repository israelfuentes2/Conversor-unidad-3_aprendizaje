
import java.util.*;
import java.util.stream.Collectors;

public class MainCollections {
    private static final Scanner sc = new Scanner(System.in);

    // Main storage: ArrayList as primary history
    private static final List<ConversionRecord> history = new ArrayList<>();
    private static final LinkedList<ConversionRecord> historyLinked = new LinkedList<>();
    private static final Set<Integer> historySet = new HashSet<>();
    private static final SortedSet<Integer> historyTree = new TreeSet<>();
    private static final Map<Integer, ConversionRecord> indexMap = new HashMap<>();

    public static void main(String[] args) {
        while (true) {
            showMenu();
            var opt = sc.nextLine().trim();
            switch (opt) {
                case "1" -> convertAndStore();
                case "2" -> showHistory();
                case "3" -> navigateHistoryLinked();
                case "4" -> runStreamOperations();
                case "5" -> runSetOperations();
                case "6" -> runMapOperations();
                case "7" -> runBenchmark();
                case "8" -> exportIndex();
                case "9" -> { System.out.println("Saliendo..."); return; }
                default -> System.out.println("Opción no válida.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\nCONVERSOR - COLECCIONES MODERNAS (Java 17)");
        System.out.println("1. Convertir número y guardar registro (ArrayList, LinkedList, Set, TreeSet, Map)"); 
        System.out.println("2. Mostrar historial (ArrayList)"); 
        System.out.println("3. Navegar historial (LinkedList - anterior/siguiente)"); 
        System.out.println("4. Operaciones con Streams (filter/map/sort/group)"); 
        System.out.println("5. Operaciones con Sets (union/intersection/difference)"); 
        System.out.println("6. Operaciones con Maps (indexing, grouping, top-N)"); 
        System.out.println("7. Benchmark ligero (n=10000)"); 
        System.out.println("8. Exportar índice (Map) actual"); 
        System.out.println("9. Salir"); 
        System.out.print("Seleccione una opción: ");
    }

    private static void convertAndStore() {
        System.out.print("Ingrese número decimal: ");
        try {
            int num = Integer.parseInt(sc.nextLine().trim());
            if (historySet.contains(num)) {
                System.out.println("Ya existe una conversión para ese número (evitado con Set).");
            } else {
                var rec = Conversor.convertirCompleto(num);
                history.add(rec);
                historyLinked.add(rec);
                historySet.add(num);
                historyTree.add(num);
                indexMap.put(num, rec);
                System.out.println("Registro agregado: " + rec);
            }
        } catch (NumberFormatException ex) {
            System.out.println("Entrada inválida.");
        }
    }

    private static void showHistory() {
        if (history.isEmpty()) { System.out.println("Historial vacío."); return; }
        System.out.println("\nHISTORIAL (ArrayList) — total: " + history.size());
        history.forEach(System.out::println);
    }

    private static void navigateHistoryLinked() {
        if (historyLinked.isEmpty()) { System.out.println("Historial LinkedList vacío."); return; }
        var cursor = historyLinked.listIterator();
        while (true) {
            if (cursor.hasNext()) System.out.println("Siguiente: " + cursor.next());
            else System.out.println("No hay siguiente."); 
            System.out.print("Comando (n=next, p=prev, q=quit): ");
            var cmd = sc.nextLine().trim().toLowerCase();
            if (cmd.equals("q")) break;
            else if (cmd.equals("p")) {
                if (cursor.hasPrevious()) System.out.println("Anterior: " + cursor.previous());
                else System.out.println("No hay anterior.");
            }
        }
    }

    private static void runStreamOperations() {
        if (history.isEmpty()) { System.out.println("Historial vacío."); return; }
        System.out.println("\nStream: Filtrar pares (even) — map a hex — ordenar por numero");
        var evens = CollectionsUtils.filterEven(history);
        System.out.println("Pares encontrados: " + evens.size());
        var hexs = CollectionsUtils.mapToHex(history);
        System.out.println("Hexadecimales (muestra 10): " + hexs.stream().limit(10).collect(Collectors.toList()));
        var grouped = CollectionsUtils.groupByBinaryLengthCount(history);
        System.out.println("Agrupación por longitud de binario: " + grouped);
    }

    private static void runSetOperations() {
        if (history.isEmpty()) { System.out.println("Historial vacío."); return; }
        System.out.println("\nOperaciones con Set (ejemplo con TreeSet y HashSet)"); 
        var a = new HashSet<>(historyTree); // números convertidos
        var b = new HashSet<>(Arrays.asList(1,2,3,5,8,13,21)); // ejemplo pequeño
        System.out.println("Unión: " + CollectionsUtils.union(a,b).stream().limit(20).collect(Collectors.toList()));
        System.out.println("Intersección: " + CollectionsUtils.intersection(a,b));
        System.out.println("Diferencia: " + CollectionsUtils.difference(a,b).stream().limit(20).collect(Collectors.toList()));
    }

    private static void runMapOperations() {
        if (history.isEmpty()) { System.out.println("Historial vacío."); return; }
        System.out.println("\nMap: build index & top-N por longitud binaria");
        var idx = CollectionsUtils.buildIndex(history);
        System.out.println("Índice tamaño: " + idx.size());
        var grouped = history.stream().collect(Collectors.groupingBy(r -> r.binario().length(), Collectors.counting()));
        var top = grouped.entrySet().stream().sorted(Map.Entry.<Integer,Long>comparingByValue().reversed()).limit(5).collect(Collectors.toList());
        System.out.println("Top grupos por longitud binaria: " + top);
    }

    private static void runBenchmark() {
        System.out.println("Ejecutando benchmark ligero para n=10000 (puede tardar algunos segundos)...");
        var res = CollectionsUtils.benchmark(10000);
        res.forEach((k,v) -> System.out.println(k + " = " + v + " ns"));
    }

    private static void exportIndex() {
        if (indexMap.isEmpty()) { System.out.println("Índice vacío."); return; }
        System.out.println("Exportando índice (muestra 20 entradas):");
        indexMap.entrySet().stream().limit(20).forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue()));
    }
}
