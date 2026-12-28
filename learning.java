class A extends Object{
   public  A(){
      super();
      System.out.println("in A");
      
   }
   public A(int n){
      super();
      System.out.println("in A int");
   }
}
class B extends A{
   public B(){
      super(5);
      System.out.println("inn B");
   }
   public B(int n){
      super(n);
      System.out.println("in B int");
   }
}
class learning{
   public static void main(String[] args) {
      B obj = new B();
   }
}