class Node {
    int key;
    int height;
    int size;

    Node left;
    Node right;

    Node(int key) {
        this.key = key;
        this.height = 1;
        this.size = 1;
    }
}