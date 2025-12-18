package Stack;

public interface StackADT<T> {
    // Thêm phần tử vào đỉnh stack
    public void push();

    // Lấy phần tử ở đỉnh danh sách và loại bỏ nó
    public T pop();

    // Lấy phần tử ở đỉnh danh sách nhưng không loại bỏ nó
    public T peek();

    // Kiểm tra stack rỗng hay không
    public boolean isEmpty();

    // Trả về số lượng phần tử của stack
    public int size();

    // In ra giá trị
    public String toString();
}
