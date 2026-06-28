public class variablenaming {
    public static void main(String[] args) {
        int myVariable = 10; // camelCase naming convention
        int MyVariable = 20; // PascalCase naming convention
        int my_variable = 30; // snake_case naming convention
        int MY_VARIABLE = 40; // UPPERCASE naming convention
       // int 1myVariable = 50; // Invalid variable name (starts with a digit) 

        System.out.println("myVariable: " + myVariable);
        System.out.println("MyVariable: " + MyVariable);
        System.out.println("my_variable: " + my_variable);
        System.out.println("MY_VARIABLE: " + MY_VARIABLE);
    }
}