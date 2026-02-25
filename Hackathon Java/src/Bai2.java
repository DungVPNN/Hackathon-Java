

public class Bai2 {
    static void insertShiftRightFixedSize(int[] arr, int index, int x) {

        for (int i = arr.length - 1; i > index; i--) {
            arr[i] = arr[i - 1];
        }
        arr[index] = x;
    }

    static Integer secondLargestOnePass(int[] arr) {
        Integer max = null;
        Integer second = null;

        for (int v : arr) {
            if (max == null || v > max) {
                if (max != null) {
                    second = max;
                }
                max = v;
            } else if (v < max) {
                if (second == null || v > second) {
                    second = v;
                }
            }

        }

        return second;
    }
    public static void main(String[] args){

        int[] a = {10, 20, 30, 40, 50};
        int index = 1, x = 99;
        insertShiftRightFixedSize(a, index, x);
        printArray(a);

        int[] b1 = {10, 5, 8, 12, 3};
        Integer s1 = secondLargestOnePass(b1);
        if (s1 == null) System.out.println("Không tồn tại số lớn thứ nhì");
        else System.out.println("Max: 12, Second: " + s1);

        int[] b2 = {20, 10, 20, 5};
        Integer s2 = secondLargestOnePass(b2);
        if (s2 == null) System.out.println("Không tồn tại số lớn thứ nhì");
        else System.out.println("Max: 20, Second: " + s2);

        int[] b3 = {5, 5, 5};
        Integer s3 = secondLargestOnePass(b3);
        if (s3 == null) System.out.println("Không tồn tại số lớn thứ nhì");
        else System.out.println("Second: " + s3);
    }

    private static void printArray(int[] a) {
    }
}

