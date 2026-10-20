package Arrays;

public class seconMaxElements{
    public static void main(String[] args){
        int arr[] = {3,5,6,7,8,9,10,11,11};
        int max = arr[0];
        int secondmax = arr[0];

        for(int i = 0; i < arr.length; i++){
            if(arr[i]>max){ 
             max=arr[i];
            }
        }
        for(int i = 0; i < arr.length; i++){
            if(arr[i]>secondmax && arr[i] < max){ 
             secondmax=arr[i];
            }
        }
        System.out.println(secondmax);
    }
}