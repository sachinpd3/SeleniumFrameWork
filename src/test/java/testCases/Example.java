package testCases;

public class Example {

    int a;
    int b;
    static String name = "Selenium";
     void  method1(int a, int b){
        System.out.println("Method 1");
       this.a=a;
       this.b=b;
    }
    void method2(){
        System.out.println("Method 2");

    }

}

class Example2 {
    public static void main(String[] args){
        Example e1= new Example();
        e1.method1(10, 20);
        System.out.println(e1.a);
        System.out.println(e1.b);
        System.out.println(Example.name);
    }
}