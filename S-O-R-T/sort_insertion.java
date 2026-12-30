import java.util.Arrays;

public class sort_insertion {
    public static void main(String[] args) {
        int[] arr={2,43,5,4,6,7,45,1,12,44};
        inser_sort(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void inser_sort(int[] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<i+1;j++){
                sort(arr,i,j);
            }
        }
    }

    static void sort(int[] arr,int start,int end){
        for(int i=0;i<arr.length-1;i++){
            swap(arr,i,i+1);
        }
    }

    static void swap(int[] arr, int s, int e){
        if (arr[s]<arr[e]){
            int r=arr[s];
            arr[s]=arr[e];
            arr[e]=r;
        }
    }
}


