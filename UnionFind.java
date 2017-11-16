public final class UnionFind {
    private final int[] parent;
    private final int[] size;
    private int components;

    public UnionFind(int count) {
        if (count < 0) throw new IllegalArgumentException("Count must be nonnegative");
        components = count;
        parent = new int[count];
        size = new int[count];
        for (int i = 0; i < count; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    public int find(int element) {
        int root = element;
        while (parent[root] != root) root = parent[root];
        while (element != root) {
            int next = parent[element];
            parent[element] = root;
            element = next;
        }
        return root;
    }

    public boolean union(int a, int b) {
        int larger = find(a);
        int smaller = find(b);
        if (larger == smaller) return false;
        if (size[larger] < size[smaller]) {
            int temp = larger;
            larger = smaller;
            smaller = temp;
        }
        parent[smaller] = larger;
        size[larger] += size[smaller];
        components--;
        return true;
    }

    public boolean connected(int a, int b) {
        return find(a) == find(b);
    }

    public int componentCount() {
        return components;
    }

    public static void main(String[] args) {
        UnionFind sets = new UnionFind(5);
        int[][] edges = {{0, 1}, {2, 3}, {1, 2}, {0, 3}};
        for (int[] edge : edges) {
            if (!sets.union(edge[0], edge[1])) {
                System.out.println("Redundant edge: " + edge[0] + " - " + edge[1]);
            }
        }
        System.out.println("0 and 3 connected: " + sets.connected(0, 3));
        System.out.println("Components: " + sets.componentCount());
    }
}
