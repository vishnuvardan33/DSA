
class checkArray {

    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 3};
        //
        int n = arr.length;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1] && arr[i - 1] < arr[n - 1]) {
                System.out.println("Array is in increasing order");
                break;

            } else if (arr[i] < arr[i - 1] && arr[i - 1] > arr[n - 1]) {
                System.out.println("Array is in decreasing order");
                break;

            } else if (arr[i] < arr[i - 1]) {
                System.out.println("Array is rotated decreasing order");
                break;

            } else {
                System.out.println("Array is rotated in increasing order");
                break;

            }
        }

    }
}
