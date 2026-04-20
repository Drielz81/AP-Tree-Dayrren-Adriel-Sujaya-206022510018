package treecollectionproject;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BuildTree {

    private BuildNode root;

    public BuildTree() {
        this.root = new BuildNode("Start Build");
    }

    public BuildNode getRoot() {
        return root;
    }

    public boolean addItem(String parentName, String newItem) {
        BuildNode parent = findNode(root, parentName);
        if (parent == null) {
            System.out.println("[ERROR] Parent '" + parentName + "' tidak ditemukan.");
            return false;
        }
        parent.addChild(new BuildNode(newItem));
        System.out.println("[ADD] '" + newItem + "' ditambahkan di bawah '" + parentName + "'.");
        return true;
    }

    public boolean removeItem(String itemName) {
        if (root.getItemName().equalsIgnoreCase(itemName)) {
            System.out.println("[ERROR] Root node tidak bisa dihapus.");
            return false;
        }
        boolean removed = removeRecursive(root, itemName);
        if (removed)
            System.out.println("[REMOVE] '" + itemName + "' dan subtree-nya berhasil dihapus.");
        else
            System.out.println("[ERROR] '" + itemName + "' tidak ditemukan.");
        return removed;
    }

    private boolean removeRecursive(BuildNode curr, String target) {
        if (curr.removeChild(target))
            return true;
        for (BuildNode child : curr.getChildren()) {
            if (removeRecursive(child, target))
                return true;
        }
        return false;
    }

    public void printTree() {
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║       MLBB PHYSICAL ATTACK BUILD TREE            ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        printTreeRecursive(root, "", true, true);
        System.out.println();
    }

    private void printTreeRecursive(BuildNode node, String prefix, boolean isLast, boolean isRoot) {
        if (isRoot) {
            System.out.println("⚔  " + node.getItemName());
        } else {
            String connector = isLast ? "└── " : "├── ";
            String tag = node.isLeaf() ? "  " : "";
            System.out.println(prefix + connector + node.getItemName() + tag);
        }
        List<BuildNode> children = node.getChildren();
        String newPrefix = isRoot ? "" : prefix + (isLast ? "    " : "│   ");
        for (int i = 0; i < children.size(); i++) {
            printTreeRecursive(children.get(i), newPrefix, i == children.size() - 1, false);
        }
    }

    public void printAllCompleteBuildPath() {
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║      SEMUA JALUR BUILD (ROOT -> ITEM JADI)        ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        List<String> path = new ArrayList<>();
        int[] count = { 0 };
        buildPathRecursive(root, path, count);
        System.out.println("\nTotal jalur build: " + count[0]);
        System.out.println();
    }

    private void buildPathRecursive(BuildNode node, List<String> path, int[] count) {
        path.add(node.getItemName());
        if (node.isLeaf()) {
            count[0]++;
            String finalItem = path.get(path.size() - 1);
            String chain = String.join(" -> ", path.subList(0, path.size() - 1));
            System.out.printf("  [%2d] %-45s ->  %s%n", count[0], chain, finalItem);
        }
        for (BuildNode child : node.getChildren())
            buildPathRecursive(child, path, count);
        path.remove(path.size() - 1); // backtrack
    }

    public int countNodes() {
        int count = countNodesRecursive(root);
        System.out.println("[COUNT] Total node dalam tree : " + count);
        return count;
    }

    private int countNodesRecursive(BuildNode node) {
        if (node == null)
            return 0;
        int count = 1;
        for (BuildNode c : node.getChildren())
            count += countNodesRecursive(c);
        return count;
    }

    public int countLeafs() {
        int count = countLeafsRecursive(root);
        System.out.println("[COUNT] Total item jadi (leaf): " + count);
        return count;
    }

    private int countLeafsRecursive(BuildNode node) {
        if (node.isLeaf())
            return 1;
        int count = 0;
        for (BuildNode c : node.getChildren())
            count += countLeafsRecursive(c);
        return count;
    }

    public int height() {
        int h = heightRecursive(root);
        System.out.println("[HEIGHT] Kedalaman jalur build terpanjang: " + h + " level");
        return h;
    }

    private int heightRecursive(BuildNode node) {
        if (node.isLeaf())
            return 0;
        int max = 0;
        for (BuildNode c : node.getChildren())
            max = Math.max(max, heightRecursive(c));
        return max + 1;
    }

    public List<String> findPath(String target) {
        List<String> path = new ArrayList<>();
        boolean found = findPathRecursive(root, target, path);

        if (found) {
            System.out.println("[FIND PATH] '" + target + "' ditemukan.");
            System.out.println("  Path  : " + String.join(" -> ", path));
            System.out.println("  Level : " + (path.size() - 1));
        } else {
            System.out.println("[FIND PATH] '" + target + "' tidak ditemukan dalam tree.");
        }

        return path;
    }

    private boolean findPathRecursive(BuildNode curr, String target, List<String> path) {
        path.add(curr.getItemName());
        if (curr.getItemName().equalsIgnoreCase(target))
            return true;
        for (BuildNode child : curr.getChildren()) {
            if (findPathRecursive(child, target, path))
                return true;
        }
        path.remove(path.size() - 1);
        return false;
    }

    private BuildNode findNode(BuildNode start, String name) {
        Queue<BuildNode> q = new LinkedList<>();
        q.offer(start);
        while (!q.isEmpty()) {
            BuildNode curr = q.poll();
            if (curr.getItemName().equalsIgnoreCase(name))
                return curr;
            q.addAll(curr.getChildren());
        }
        return null;
    }

    public int countItemOccurrences(String itemName) {
        int count = countOccurrencesRec(root, itemName);
        System.out.println("'" + itemName + "' ditemukan sebanyak: " + count + " kali");

        if (count == 0) {
            System.out.println("  -> Item tidak ada dalam tree.");
        } else if (count == 1) {
            System.out.println("  -> Item unik, tidak ada duplikat.");
        } else {
            System.out.println("  -> Item ini muncul di " + count + " jalur build berbeda (node duplikat).");
        }
        return count;
    }

    private int countOccurrencesRec(BuildNode node, String target) {
        int count = node.getItemName().equalsIgnoreCase(target) ? 1 : 0;
        for (BuildNode child : node.getChildren()) {
            count += countOccurrencesRec(child, target);
        }
        return count;
    }

    public void findPathImmortal() {
        List<String> path = new ArrayList<>();
        boolean found = findPathRecursive(root, "Immortality", path);

        if (found) {
            System.out.println("[FIND PATH] 'Immortality' ditemukan.");
            System.out.println("  Path  : " + String.join(" -> ", path));
            System.out.println("  Level : " + (path.size() - 1));
        } else {
            System.out.println("[FIND PATH] 'Immortality' tidak ditemukan dalam tree.");
        }
    }
}
