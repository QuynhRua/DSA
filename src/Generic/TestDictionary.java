package Generic;

public class TestDictionary {
    public static void main(String[] args) {
        Dictionary<String, String> d1 = new Dictionary<>("hello", "xin chao");
        Dictionary<String, String> d2 = new Dictionary<>("corn", "bap ngo");
        Dictionary<Integer, String> d3 = new Dictionary<>(29, "Ha Noi");
        Dictionary<Integer, String> d4 = new Dictionary<>(36, "Thanh Hoa");
    }
}
