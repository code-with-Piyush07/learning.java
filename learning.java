 final class A {
    public  final void show(){
        System.out.println("in A show ");
    }
}
class B {
    public void show1(){
        System.out.println("in B show ");
    }
}
class C {
    public void show2(){
        System.out.println("in C show ");
    }
    
}
class learning{
    public static void main(String[] args) {
        A obj = new A();
        obj.show();
        final int num  = 7;
        System.out.println(num);

    }
}