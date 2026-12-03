
public class Movezeros {
    public static void main(String[] args) {

        int[] arr = {0, 5, 0, 3, 12, 0, 8};

        int index = 0;

        // Move non-zero elements to the front
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        // Fill remaining positions with zeros
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }

        // Print the array
        System.out.print("Output: ");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}