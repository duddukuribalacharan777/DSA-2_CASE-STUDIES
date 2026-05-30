public class Main {

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        Node root = null;

        int members[] = {101, 105, 110, 120, 130, 140, 150};

        System.out.println("Inserted Members:");

        for (int member : members) {

            root = tree.insert(root, member);
            System.out.print(member + " ");
        }

        System.out.println("\n");

        System.out.println("AVL Tree Balanced Successfully");

        System.out.print("\nInorder Traversal: ");
        tree.inorder(root);

        int k = 3;

        int result = tree.kthSmallest(root, k);

        System.out.println("\n");
        System.out.println(k + "rd Most Senior Member: " + result);
    }
}