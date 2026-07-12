package Methods;

public class returntype {

    public static int num(int a, int b) { // parameters
        System.out.println("This is return type function"); // if  i try to print it after return it will not
        if(a>b){return 4;}// value of function // this is like end of function
        else{return 5;}
    }
    public static void main(String[] args) {
       int a = num(7 , 8);// isko hi arguments bolte hai jo ki parameters me store hota hai
        System.out.println(a+3);//holds value of the function
    }

}