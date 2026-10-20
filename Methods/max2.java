package Methods;

public class max2 {

    public static int max(int a, int b, int c) { // parameters
        if(a>=b && a>=c) return a;
        
        else if(b>=c && b>=a) return b;
        
        else return c;
    }
    public static void main(String[] args) {
        System.out.println(max(10, 20, 30));
    }
}