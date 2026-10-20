package Arrays;
public class Firstindex {

    static int firstindex(int[] arr, int x, int index) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == x) {
            return index;
        }
        return firstindex(arr, x, index + 1);
    }
    public static void main(String[] args) {

        int[] arr = {2, 5, 8, 5, 9};
        int x = 2;

        int ans = firstindex(arr, x, 0);

        System.out.println("First Index = " + ans);
    }
}