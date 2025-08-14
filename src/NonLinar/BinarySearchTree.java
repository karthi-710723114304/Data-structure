package NonLinar;

public class BinarySearchTree {

    static class BST {
        int data;
        BST left, right;

        public BST(int data) {
            this.data = data;
            left = right = null;
        }
    }

    static BST root;

    public static void insert(int data) {
        root = insertRec(root, data);
    }

    private static BST insertRec(BST root, int data) {
        if (root == null) {
            root = new BST(data);
            return root;
        }

        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }

        return root;
    }

    public static void inorderTraversal(BST root) {
        if (root != null) {
            inorderTraversal(root.left);
            System.out.print(root.data + " ");
            inorderTraversal(root.right);
        }
    }

    public static void main(String[] args) {
        insert(50);
        insert(30);
        insert(70);
        insert(20);
        insert(40);
        insert(60);
        insert(80);

        System.out.print("Inorder traversal of BST: ");
        inorderTraversal(root);
    }
}
