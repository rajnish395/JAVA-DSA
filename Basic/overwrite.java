public class overwrite {
    public static void main(String[] args) {
        int x = 10; // local variable declaration and initialization
        x = x+15; // local variable re-initialization
        System.out.println(x);//like ab iski value 25 ho gayi hai

        x = x - 5; // local variable re-initialization
        System.out.println(x);//like ab iski value 20 ho gayi hai

    }
    //we are giving right value to left side variable and we can re-initialize the variable but we cannot re-declare the variable in the same scope
}
// ye always line by line hi solve krte jayega 