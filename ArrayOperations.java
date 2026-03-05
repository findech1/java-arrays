public class ArrayOperations {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        
        int sumEven = 0;
        int productOdd = 1;
        
        // Add even numbers and multiply odd numbers
        for (int num : arr) {
            if (num % 2 == 0) {
                sumEven += num;
            } else {
                productOdd *= num;
            }
        }
        
        // Reverse the array
        reverseArray(arr);
        
        System.out.println("Sum of even numbers: " + sumEven);
        System.out.println("Product of odd numbers: " + productOdd);
        System.out.println("Array in reverse: ");
        printArray(arr);
    }
    
    static void reverseArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
    
    static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}