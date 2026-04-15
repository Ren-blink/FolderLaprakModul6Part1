public class SingleLinkedList {
    Node head, tail;
    int size = 0;

    void init() {
        head = null;
    }

    boolean isEmpty() {
        return size == 0;
    }

    int size()  {
        return size;
    }

    void addFirst(Node data) {
        if (isEmpty()) {
            head = data;
            tail = data;
        } else {
            data.next = head;
            head = data;
        }
        size++;
    }

    void addLast(Node data) {
        if (isEmpty()) {
            head = data;
            tail = data;
        } else {
            tail.next = data;
            tail = data;
        }
        size++;
    }

    //method untuk mencari nilai tertentu
    void mencariNodeTertentu(Object data) {
        Node current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                System.out.println("Node ditemukan: " + current.data);
                return;
            }
            current = current.next;
        }
        System.out.println("Node tidak ditemukan: " + "null");
    }

    //method untuk mencari node di posisi ke-n, jika ditemukan maka tampilkan data node tersebut, jika tidak ditemukan maka tampilkan null
    void mencariNodeDiPosisiKeN(int n) {
        if (n < 0 || n >= size) {
            System.out.println("Posisi tidak valid: " + "null");
            return;
        }
        Node current = head;
        for (int i = 0; i < n; i++) {
            current = current.next;
        }
        System.out.println("Node ditemukan di posisi " + n + ": " + current.data);
    }

    //method untuk menghapus node di posis ke-n jika ditemukan, jika tidak return null
    void hapusNodeDiPosisiKeN(int n) {
        if (n < 0 || n >= size) {
            System.out.println("Posisi tidak valid: " + "null");
            return;
        }
        if (n == 0) {
            head = head.next;
            if (size == 1) {
                tail = null;
            }
        } else {
            Node current = head;
            for (int i = 0; i<n; i++) {
                current = current.next;
            }
            if (n == size - 1) {
                tail = current;
            }
            current.next = current.next.next;
        }
        size--;
        System.out.println("Node di posisi " + n + " berhasil dihapus");
    }

    //method untuk menghapus node dengan nilai data tertentu jika ditemukan
    void hapusNodeDenganData(Object data) {
        if (isEmpty()) {
            System.out.println("List kosong: tidak ada node untuk dihapus");
            return;
        }
        // Jika node yang dihapus adalah head
        if (head.data.equals(data)) {
            head = head.next;
            if (size == 1) {
                tail = null;
            }
            size--;
            System.out.println("Node dengan data " + data + " berhasil dihapus");
            return;
        }
        // Cari node dengan data yang sesuai
        Node current = head;
        while (current.next != null) {
            if (current.next.data.equals(data)) {
                // Jika node yang dihapus adalah tail
                if (current.next == tail) {
                    tail = current;
                }
                current.next = current.next.next;
                size--;
                System.out.println("Node dengan data " + data + " berhasil dihapus");
                return;
            }
            current = current.next;
        }
        // Jika node tidak ditemukan
        System.out.println("Node dengan data " + data + " tidak ditemukan");
    }

    //method untuk menambah node di posisi ke-n jika posisi valid
    void tambahNodeDiPosisiKeN(int n, Node newNode) {
        if (n < 0 || n > size) {
            System.out.println("Posisi tidak valid: gagal menambah node");
            return;
        }
        // Jika menambah di posisi pertama (head)
        if (n == 0) {
            newNode.next = head;
            head = newNode;
            if (size == 0) {
                tail = newNode;
            }
        }
        // Jika menambah di posisi terakhir (tail)
        else if (n == size) {
            tail.next = newNode;
            tail = newNode;
        }
        // Jika menambah di posisi tengah
        else {
            Node current = head;
            for (int i = 0; i < n - 1; i++) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
        System.out.println("Node dengan data " + newNode.data + " berhasil ditambah di posisi " + n);
    }

    //method untuk menambah node setelah node dengan nilai data tertentu
    void tambahNodeSetelahData(Object targetData, Node newNode) {
        if (isEmpty()) {
            System.out.println("List kosong: tidak bisa menambah node");
            return;
        }
        // Cari node dengan data yang sesuai
        Node current = head;
        while (current != null) {
            if (current.data.equals(targetData)) {
                // Jika node yang ditemukan adalah tail, update tail reference
                if (current == tail) {
                    current.next = newNode;
                    tail = newNode;
                } else {
                    newNode.next = current.next;
                    current.next = newNode;
                }
                size++;
                System.out.println("Node dengan data " + newNode.data + " berhasil ditambah setelah node " + targetData);
                return;
            }
            current = current.next;
        }
        // Jika node tidak ditemukan
        System.out.println("Node dengan data " + targetData + " tidak ditemukan: gagal menambah node");
    }

    // Method untuk menambah node sebelum node dengan nilai data tertentu
void tambahNodeSebelumData(Object targetData, Node newNode) {
    if (isEmpty()) {
        System.out.println("List kosong: tidak bisa menambah node");
        return;
    }
    // Jika node target adalah head
    if (head.data.equals(targetData)) {
        newNode.next = head;
        head = newNode;
        size++;
        System.out.println("Node dengan data " + newNode.data + " berhasil ditambah sebelum node " + targetData);
        return;
    }
    // Cari node sebelum node target
    Node current = head;
    while (current.next != null) {
        if (current.next.data.equals(targetData)) {
            newNode.next = current.next;
            current.next = newNode;
            size++;
            System.out.println("Node dengan data " + newNode.data + " berhasil ditambah sebelum node " + targetData);
            return;
        }
        current = current.next;
    }
    // Jika node target tidak ditemukan
    System.out.println("Node dengan data " + targetData + " tidak ditemukan: gagal menambah node");
}

    public static void main(String[] args) {
        SingleLinkedList list = new SingleLinkedList();

        System.out.println("head: " + list.head);
        System.out.println("tail: " + list.tail);

        list.addFirst(new Node("A"));
        System.out.println("head: " + list.head.data);
        System.out.println("tail: " + list.tail.data);

        list.addFirst(new Node("B"));
        System.out.println("head: " + list.head.data);
        System.out.println("tail: " + list.tail.data);

        list.addLast(new Node("C"));
        System.out.println("Head: " + list.head.data);
        System.out.println("Tail: " + list.tail.data);

        // Mencari node tertentu (memanggil method mencari)
        System.out.println("\n--- Pencarian Node ---");
        list.mencariNodeTertentu("B");
        list.mencariNodeTertentu("A");
        list.mencariNodeTertentu("C");
        list.mencariNodeTertentu("D");

        // Mencari node di posisi ke-n (memanggil method mencariNodeDiPosisiKeN)
        System.out.println("\n--- Pencarian Node di Posisi ke-n ---");
        list.mencariNodeDiPosisiKeN(0);
        list.mencariNodeDiPosisiKeN(1);
        list.mencariNodeDiPosisiKeN(2);
        list.mencariNodeDiPosisiKeN(3);

        // Menghapus node dengan data tertentu
        System.out.println("\n--- Penghapusan Node dengan Data Tertentu ---");
        list.hapusNodeDenganData("B");
        list.hapusNodeDenganData("C");
        list.hapusNodeDenganData("A");
        list.hapusNodeDenganData("D"); // Data tidak ditemukan

        //menghapus node di posisi ke-n
        System.out.println("\n--- Penghapusan Node di Posisi ke-n ---");
        list.hapusNodeDiPosisiKeN(1); 
        list.hapusNodeDiPosisiKeN(0);
        list.hapusNodeDiPosisiKeN(0); 
        list.hapusNodeDiPosisiKeN(5);

        System.out.println("\n--- Penghapusan Node dengan Data Tertentu ---");
        list.hapusNodeDenganData("A");
        list.hapusNodeDenganData("B");

        // Menambah node di posisi ke-n
        System.out.println("\n--- Penambahan Node di Posisi ke-n ---");
        list.tambahNodeDiPosisiKeN(0, new Node("X")); // Tambah di posisi 0 (head)
        list.tambahNodeDiPosisiKeN(1, new Node("Y")); // Tambah di posisi 1
        list.tambahNodeDiPosisiKeN(3, new Node("Z")); // Tambah di posisi 3 (tail)
        list.tambahNodeDiPosisiKeN(5, new Node("W")); // Posisi tidak valid
        
        // Tampilkan list setelah penambahan
        System.out.println("\n--- Isi List Setelah Penambahan ---");
        list.mencariNodeDiPosisiKeN(0);
        list.mencariNodeDiPosisiKeN(1);
        list.mencariNodeDiPosisiKeN(2);
        list.mencariNodeDiPosisiKeN(3);

        // Menambah node setelah node dengan data tertentu
        System.out.println("\n--- Penambahan Node Setelah Node dengan Data Tertentu ---");
        list.tambahNodeSetelahData("A", new Node("M")); // Tambah setelah A
        list.tambahNodeSetelahData("C", new Node("N")); // Tambah setelah C
        list.tambahNodeSetelahData("Z", new Node("O")); // Tambah setelah Z (tail)
        list.tambahNodeSetelahData("Q", new Node("P")); // Data tidak ditemukan

        System.out.println("\n--- Penambahan Node Sebelum Node dengan Data Tertentu ---");
        list.tambahNodeSebelumData("X", new Node("P")); // Tambah sebelum head
        list.tambahNodeSebelumData("Y", new Node("Q")); // Tambah sebelum tengah
        list.tambahNodeSebelumData("Z", new Node("R")); // Tambah sebelum tail
        list.tambahNodeSebelumData("T", new Node("S")); // Data tidak ditemukan
    }
}
