class A extends Object{
   public int add(int n1,int n2){
      return n1+n2;
   }
   
}
class B extends A{
   public int add(int n1,int n2){
      return n1+n2+1;
   }
}
class learning{
   public static void main(String[] args) {
      B obj = new B();
      obj.add(5,6);
      
        System.out.println(obj.add(5, 6));
    }
}
   
