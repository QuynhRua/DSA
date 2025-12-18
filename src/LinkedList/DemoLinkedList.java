package LinkedList;

public class DemoLinkedList<T> {
    private Node<T> head;

    public DemoLinkedList() {
        this.head = null;
    }

    // Duyet tung phan tu
    public void traverse() {
        Node <T> temp = head;
        while (temp != null) {
            System.out.println(temp.getData());
            temp = temp.getNext();
        }
    }

    // Them phan tu vao dau danh sach
    public void addFirst(T data) {
        Node <T> newNode = new Node<T>();
        newNode.setData(data);
        newNode.setNext(head);
        head = newNode;
    }
}
