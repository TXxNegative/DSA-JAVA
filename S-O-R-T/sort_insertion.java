import java.util.Arrays;

public class sort_insertion {
    public static void main(String[] args) {
        int[] arr = {2,43,5,4,6,7,45,1,12,44};
        inser_sort(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void inser_sort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            for (int j = i; j > 0; j--) {
                if (arr[j] < arr[j - 1]) {
                    swap(arr, j, j - 1);
                } else {
                    break;
                }
            }
        }
    }

    static void swap(int[] arr, int s, int e) {
        int temp = arr[s];
        arr[s] = arr[e];
        arr[e] = temp;
    }
}




