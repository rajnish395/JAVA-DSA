public class chardatatype {
    public static void main(String[] args) {
        char ch = 'A'; // variable declaration and initialization
        System.out.println(ch);

        ch = 'B'; // variable re-initialization
        System.out.println(ch);

        char ch2; // variable declaration
        ch2 = '3'; // variable initialization
        System.out.println(ch2);

        int z = (int) ch2; // char to int type casting explicit type conversion
        System.out.println(z);

        int x = ch + ch2; // char + char = int  implicit type conversion
        System.out.println(x);

        double y = (double) ch; // char to double type casting explicit type conversion
        System.out.println(y);

        //integer to char type casting explicit type conversion
        int a = 97;
        char b = (char) a;
        System.out.println(b);

        int r = 4*2/3;     // left to right associativity in arithmetic operations
        System.out.println(r);
    }
}
