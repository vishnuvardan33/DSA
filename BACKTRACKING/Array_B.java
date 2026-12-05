
public class Array_B {

    public static void changeArr(int arr[], int i, int val) {
        //base case
        if (i == arr.length) {
            PrintArr(arr);
            return;
        }
        //recursion
        arr[i] = val;
        changeArr(arr, i + 1, val + 1);
        arr[i] = arr[i] - 2; // backtracking step to restore the original value
    }

    public static void PrintArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = new int[5]; // Create an array of size 5
        changeArr(arr, 0, 1); // Start from index 0 and replace with 1
        PrintArr(arr); // Print the modified array
    }

}
