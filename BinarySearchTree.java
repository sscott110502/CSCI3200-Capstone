package trees;

public class BinarySearchTree {

    class Node {

        int key;

        Node left;
        Node right;

        Node(int key) {
            this.key = key;
        }
    }

    private Node root;

    public void insert(int key) {

        root = insertRec(root, key);
    }

    private Node insertRec(Node root,
                           int key) {

        if(root == null) {

            root = new Node(key);
            return root;
        }

        if(key < root.key) {

            root.left =
                    insertRec(root.left, key);
        }

        else if(key > root.key) {

            root.right =
                    insertRec(root.right, key);
        }

        return root;
    }

    public boolean search(int key) {

        return searchRec(root, key);
    }

    private boolean searchRec(Node root,
                              int key) {

        if(root == null)
            return false;

        if(root.key == key)
            return true;

        if(key < root.key)
            return searchRec(
                    root.left, key);

        return searchRec(
                root.right, key);
    }

    public void inorder() {

        inorderTraversal(root);

        System.out.println();
    }

    private void inorderTraversal(Node root) {

        if(root != null) {

            inorderTraversal(root.left);

            System.out.print(
                    root.key + " ");

            inorderTraversal(root.right);
        }
    }

    public void delete(int key) {

        root =
                deleteRec(root, key);
    }

    private Node deleteRec(Node root,
                           int key) {

        if(root == null)
            return root;

        if(key < root.key) {

            root.left =
                    deleteRec(root.left,
                            key);
        }

        else if(key > root.key) {

            root.right =
                    deleteRec(root.right,
                            key);
        }

        else {

            if(root.left == null)
                return root.right;

            else if(root.right == null)
                return root.left;

            root.key =
                    minValue(root.right);

            root.right =
                    deleteRec(root.right,
                            root.key);
        }

        return root;
    }

    private int minValue(Node root) {

        int min = root.key;

        while(root.left != null) {

            min = root.left.key;

            root = root.left;
        }

        return min;
    }

    public static void main(String[] args) {

        BinarySearchTree bst =
                new BinarySearchTree();

        bst.insert(50);
        bst.insert(30);
        bst.insert(20);
        bst.insert(40);
        bst.insert(70);
        bst.insert(60);
        bst.insert(80);

        System.out.println(
                "Inorder Traversal:");

        bst.inorder();

        System.out.println(
                "Search 40: "
                + bst.search(40));

        bst.delete(20);

        System.out.println(
                "After Delete:");

        bst.inorder();
    }
}