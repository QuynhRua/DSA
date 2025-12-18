package LinkedList;

public class SimpleLinkedList<T> {
    class Node {
        T data;
        Node next;
    }

    private Node top = null;
    private Node bot = null;
    private int n = 0;

    public void add(T data) {
        // Them phan tu vao dau danh sach
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = top;
        top = newNode;
        if (bot == null) {
            bot = newNode;
        }
        n++;
    }

    public void addBot(T data) {
        // Them phan tu vao cuoi danh sach
        Node newNode = new Node();
        newNode.data = data;
        if (top == null) {
            top = newNode;
            bot = newNode;
        } else {
            bot.next = newNode;
            bot = newNode;
        }
        n++;
    }

    public T get(int i) {
        // Lay phan tu o vi tri thu i
        if (i < 0 || i >= n) {
            return null;
        }
        Node temp = top;
        for (int j = 0; j < i; j++) {
            temp = temp.next;
        }
        return temp.data;
    }

    public void set(int i, T data) {
        // Gan gia tri o vi tri i bang data
        if (i < 0 || i >= n) {
            return;
        }

        Node temp = top;
        for (int j = 0; j < i; j++) {
            temp = temp.next;
        }
        temp.data = data;
    }

    public boolean isContain(T data) {
        // Kiem tra trong danh sach co chua phan tu data hay khong
        if (n == 0) {
            return false;
        }
        Node temp = top;
        for (int i = 0; i < n; i++) {
            if (temp.data.equals(data)) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public int size() {
        // Tra lai thong tin so phan tu co trong danh sach
        return n;
    }

    public boolean isEmpty() {
        // Kiem tra danh sach co rong hay khong?
        return n == 0;
    }

    public T removeTop() {
        // Xoa phan tu o dau danh sach, tra lai gia tri data cua phan tu do
        if (n == 0) {
            return null;
        }
        T data = top.data;
        top = top.next;
        n--;

        if (n == 0) {
            bot = null;
        }
        return data;
    }

    public T removeBot() {
        // Xoa phan tu o cuoi danh sach, tra lai gia tri data cua phan tu do
        if (n == 0) {
            return null;
        }
        Node temp = top;
        while (temp.next != null) {
            temp = temp.next;
        }
        T data = bot.data;
        temp.next = null;
        bot = temp;
        n--;
        return data;
    }

    public void remove(T data) {
        // Xoa tat ca cac phan tu co gia tri bang data
        if (n == 0) {
            return;
        }

        // 1.Xoa cac phan tu o dau
        while (top != null && top.data.equals(data)) {
            top = top.next;
            n--;
        }

        // Neu danh sach rong sau khi xoa
        if (n == 0) {
            bot = null;
            return;
        }

        // 2.Xoa cac phan tu o giua va cuoi
        Node prev = top;
        Node cur = top.next;
        while (cur != null) {
            // Neu vi tri hien tai can xoa
            if (cur.data.equals(data)) {
                prev.next = cur.next;
                n--;
                cur = prev.next;
            } else { // Neu vi tri hien tai khong can xoa
                prev = cur;
                cur = cur.next;
            }
        }
        // 3. Cap nhat node cuoi cung
        bot = prev;
    }
}
