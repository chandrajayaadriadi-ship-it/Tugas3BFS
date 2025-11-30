import java.util.*;

public class Tugas3BFS {

    private Map<Integer, List<Integer>> graph = new HashMap<>();

    public void addEdge(int node, Integer... neighbors) {
        graph.put(node, Arrays.asList(neighbors));
    }

    public void bfs(int start, int target) {
        System.out.println("=== Proses BFS ===");
        System.out.println("Mulai dari node: " + start);

        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.println("Kunjungi: " + current);

            if (current == target) {
                System.out.println("TARGET " + target + " ditemukan!");
                return;
            }

            for (int next : graph.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(next)) {
                    queue.add(next);
                    visited.add(next);
                }
            }
        }
    }

    public static void main(String[] args) {
        Tugas3BFS bfs = new Tugas3BFS();

        bfs.addEdge(1, 2, 3);
        bfs.addEdge(2, 4, 5);
        bfs.addEdge(3, 6);
        bfs.addEdge(4);
        bfs.addEdge(5, 7, 8);
        bfs.addEdge(6);
        bfs.addEdge(7);
        bfs.addEdge(8);

        int target = 7;

        bfs.bfs(1, target);
    }
}