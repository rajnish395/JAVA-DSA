package Arrays;

public class rotate2Array{

    static void rotate(int arr[]){
        int n = arr.length;
        int i = 0; 
        int j = n-1;
        int d = n/2;
        d = d%n;
        reverse(arr,i,d-1);
        reverse(arr, d, j);
       
    }
    static void reverse(int arr[], int i, int j){
         
         int temp = arr[i];
         arr[i] = arr[j];
         arr[j] = temp;
         i++;
         j--;
    }
    
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5,6};

        for( int el: arr){
            System.out.print(el + " ");
         }
         System.out.println();
         
         rotate(arr);
         
         for( int el: arr){
            System.out.print(el + " ");
         }  
    }
}