package Methods;

public class passByValueAndReference {

    public static  void change(int x) { 
        x = 10;
// if i print  this this will appear as 10 
       System.out.println(x);
    }
    public static void main(String[] args) {
       int x = 7;
       System.out.println(x);
       change(x);
       System.out.println(x);//iska change function se kuchh lena dena nhi hai

}
}