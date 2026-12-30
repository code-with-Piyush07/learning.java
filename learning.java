 class A {
    public   void show(){
        System.out.println("in A show ");
    }
}
class B extends A {
    public void show1(){
        System.out.println("in B show ");
    }
}

class learning{
    public static void main(String[] args) {
        A obj = new B();
        obj.show(); //upcasting
        
       B obj1 = (B) obj; //downcasting
       obj1.show1();
       int num = 7;
       Integer num1 = new Integer(num);
       int num2 = num1.intValue();
       System.out.println(num2);

     String str = "12";
     Integer num3 = Integer.parseInt(str);
     System.out.println(num3*2);
    }
}