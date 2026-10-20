package Arrays;

public class rotateArray{

    static void rotate(int arr[]){
        int temp = arr[0];
        for(int i = 1; i<arr.length; i++){
            arr[i-1] = arr[i];
        }
        arr[arr.length-1] = temp;
    }
    
    public static void main(String[] args){
        int arr[] = {2,4,5,6,7,8,9};
         
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        rotate(arr);
        
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}