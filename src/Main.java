import java.util.*;

class Node {
    String name;
    Node left, right;

    Node(String name) {
        this.name = name;
    }
}

class BST {
    Node root;

    Node insert(Node root, String name) {
        if (root == null) return new Node(name);

        if (name.compareTo(root.name) < 0)
            root.left = insert(root.left, name);
        else if (name.compareTo(root.name) > 0)
            root.right = insert(root.right, name);

        return root;
    }

    void inorder(Node root, List<String> res) {
        if (root != null) {
            inorder(root.left, res);
            res.add(root.name);
            inorder(root.right, res);
        }
    }

    void preorder(Node root, List<String> res) {
        if (root != null) {
            res.add(root.name);
            preorder(root.left, res);
            preorder(root.right, res);
        }
    }

    void postorder(Node root, List<String> res) {
        if (root != null) {
            postorder(root.left, res);
            postorder(root.right, res);
            res.add(root.name);
        }
    }

    boolean search(Node root, String key) {
        if (root == null) return false;
        if (root.name.equals(key)) return true;

        if (key.compareTo(root.name) < 0)
            return search(root.left, key);
        else
            return search(root.right, key);
    }

    String findMin(Node root) {
        while (root.left != null) root = root.left;
        return root.name;
    }

    String findMax(Node root) {
        while (root.right != null) root = root.right;
        return root.name;
    }

    Node delete(Node root, String key) {
        if (root == null) return null;

        if (key.compareTo(root.name) < 0)
            root.left = delete(root.left, key);
        else if (key.compareTo(root.name) > 0)
            root.right = delete(root.right, key);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            Node successor = getMin(root.right);
            root.name = successor.name;
            root.right = delete(root.right, successor.name);
        }
        return root;
    }

    Node getMin(Node root) {
        while (root.left != null) root = root.left;
        return root;
    }
}

public class Main {
    public static void main(String[] args) {

        BST tree = new BST();

        String[] data = {
                "Raden Wijaya",
                "Jayanegara",
                "Tribhuwana",
                "Hayam Wuruk",
                "Gajah Mada",
                "Kertanegara"
        };

        for (String d : data) {
            tree.root = tree.insert(tree.root, d);
        }

        System.out.println(">>> KITAB NEGARAKERTAGAMA: MAJAPAHIT DYNASTY <<<");
        System.out.println("[Theory] Root: Founding Father, Leaves: The Legacy...\n");

        System.out.println("[Structure Visualization (BST Alphabetical)]");
        System.out.println("        Raden Wijaya (Root)");
        System.out.println("        /               \\");
        System.out.println("   Jayanegara       Tribhuwana");
        System.out.println("    /     \\");
        System.out.println("Gajah Mada  Kertanegara");
        System.out.println("    \\");
        System.out.println("  Hayam Wuruk\n");

        List<String> res = new ArrayList<>();

        tree.inorder(tree.root, res);
        System.out.println("1. InOrder (Alphabetical Sort):");
        System.out.println(String.join(" -> ", res));

        res.clear();
        tree.preorder(tree.root, res);
        System.out.println("\n2. PreOrder (Royal Decree Structure):");
        System.out.println(String.join(" -> ", res));

        res.clear();
        tree.postorder(tree.root, res);
        System.out.println("\n3. PostOrder (Historical Archives):");
        System.out.println(String.join(" -> ", res));

        System.out.println("\n>>> UPDATING CHRONICLES (SEARCH & DELETE) <<<");

        System.out.println("Is 'Gajah Mada' in the tree? " +
                (tree.search(tree.root, "Gajah Mada") ? "YES" : "NO"));

        System.out.println("Is 'Lembu Sora' in the tree? " +
                (tree.search(tree.root, "Lembu Sora") ? "YES" : "NO"));

        System.out.println("First Alphabetical Name: " + tree.findMin(tree.root));
        System.out.println("Last Alphabetical Name: " + tree.findMax(tree.root));

        System.out.println("Removing 'Jayanegara' from history...\n");

        tree.root = tree.delete(tree.root, "Jayanegara");

        res.clear();
        tree.inorder(tree.root, res);
        System.out.println("1. InOrder (Alphabetical Sort):");
        System.out.println(String.join(" -> ", res));
    }
}