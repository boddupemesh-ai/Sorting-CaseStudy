import java.util.Arrays;

public class CountingSort {

    static void countingSort(int arr[]) {

        int max = Arrays.stream(arr).max().getAsInt();

        int count[] = new int[max + 1];

        for (int num : arr)
            count[num]++;

        int index = 0;

        for (int i = 0; i < count.length; i++) {

            while (count[i] > 0) {
                arr[index++] = i;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {

        int arr[] = {64, 34, 25, 12, 22, 11, 90};

        countingSort(arr);

        System.out.println("Sorted Array:");
        System.out.println(Arrays.toString(arr));
    }
}