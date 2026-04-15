public class Node {
    Object data;
    Node next;

    Node() {}
    Node(Object data) {
        this.data = data;
    }

    public static void main(String[] args) {
        //memasukkan kode dari soal nomor 3
        Node node = new Node();
        node.data = "A";

        System.out.println("Node:" + node);
        System.out.println("data: " + node.data);
        System.out.println("pointer: " + node.next);
    }
}