package Methods;


public class functionCallingfunction {
    public static void main(String[] args) {
        third();
    }
    public static void first(){
        System.out.println("This is first function");
        
    }

    public static void second() {
        System.out.println("This is second function");
        first();
    }
    public static void third() {
        System.out.println("This is third function");
        second();
    }
}