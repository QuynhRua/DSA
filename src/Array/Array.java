package Array;

import java.util.Random;

public class Array {
    //Khai bao mang a
    int[] a;
    // Slg phan tu
    int n;

    // Viet PT in ra mang
    public void print() {
        for (int x : a) {
            System.out.print(x + " ");
        }
    }

    // Viet PT tra ve mang so thuc n phan tu
    public float[] array(int n) {
        Random r = new Random();
        float[] array = new float[n];
        for (int i = 0; i < n; i++) {
            array[i] = r.nextFloat();
        }
        return array;
    }

    // Them 1 phan tu x vao cuoi mang
    public void insert(int x) {
        n = a.length + 1;
        int[] temp = new int[n];
        for (int i = 0; i < n; i++) {
            temp[i] = a[i];
        }
        temp[n - 1] = x;
        a = temp;
    }

    // Tính tổng 2 phần tử đầu tiên
    public int sum2E() {
        return a[0] + a[1];
    }

    // In tong mang
    public int sum() {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += a[i];
        }
        return sum;
    }

    // Tim gia tri nho nhat trong mang
    public int findMin() {
        int min = a[0];
        for (int i = 0; i < n; i++) {
            if (a[i] < a[0]) {
                min = a[i];
            }
        }
        return min;
    }

    // In ra gia tri ngau nhien
    public int randomValue() {
        Random r = new Random();
        int index = r.nextInt(a.length);
        return a[index];
    }
}
