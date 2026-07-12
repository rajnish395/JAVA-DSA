package Methods;

public class max {

    public static void max(int a, int b, int c) { // parameters
        if(a>b){
            System.out.println(a);
        }
        else if(b>c){
            System.out.println(b);
        }
        else{
            System.out.println(c);
        }
    }
    public static void main(String[] args) {
        max(10, 20, 30);
    }
}