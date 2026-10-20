package Arrays;

public class addMultiplyArrayElements {
    public static void main(String[] args){

    int [] arr = {2,4,6,7,5,7,9};
    int i = 0;
    while(i<=arr.length){
        if(i%2==0){
            System.out.println(arr[i]+10);
        }
        else{
            System.out.println(arr[i]*2);
        }
        i++;
    }
    
}
}
