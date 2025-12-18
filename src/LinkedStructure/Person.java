package LinkedStructure;

public class Person {
    private String name;
    private String address;
    private Person next;

    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Person getNext() {
        return next;
    }

    public void setNext(Person next) {
        this.next = next;
    }

    public String toString() {
        return "Name: " + name + ", address: " + address;
    }

    public static void main(String[] args) {
        Person p1 = new Person("Pham Tuan Kiet", "Linh Nam");
        Person p2 = new Person("Nguyen Quynh Anh", "Tay Mo");
        Person p3 = new Person("Ngo Mai Anh", "Xuan Phuong");
        Person p4 = new Person("Nguyen Ngoc Bich", "Luong The Vinh");
        Person p5 = new Person("Bui Thuy Chau Anh", "Ha Dong");

        p1.setNext(p2);
        p2.setNext(p3);
        p3.setNext(p4);
        p4.setNext(p5);

        Person current = p1;
        while (true) {
            System.out.println(current);
            current = current.next;
            if (current == null) {
                break;
            }
        }
    }
}
