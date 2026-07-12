package Methods;

public class builtInMethods{
    public static void main(String[] args) {
       System.out.println(Math.sqrt(16));//we can do cbrt also by using Math.cbrt(27)
       System.out.println(Math.pow(2, 3));//2^3 = 8  negative no ka power negative nhi ho skta
       System.out.println(Math.max(10, 20));
       System.out.println(Math.min(10, 20));
       System.out.println(Math.abs(-10));//absolute value
       System.out.println(Math.random());//gives random number between 0 and 1
       System.out.println(Math.random()*100);//gives random number between 0 and 100
       System.out.println(Math.round(10.5));//rounds the number to nearest integer
       System.out.println(Math.ceil(10.5));//rounds the number to nearest integer
       System.out.println(Math.floor(10.5));//rounds the number to nearest integer
       System.out.println(Math.sin(30));
       System.out.println(Math.cos(30));
       System.out.println(Math.tan(30));
       System.out.println(Math.toDegrees(30));
       System.out.println(Math.toRadians(30));
       System.out.println(Math.log(10));
       System.out.println(Math.log10(10));
       System.out.println(Math.exp(10));//gives e^x

    }

}