abstract class car{
    public abstract void drive();
    public void music(){
    
        System.out.println("play music");
    }
}
class wagonr extends car{
    public void drive(){
        System.out.println("Driving..");
    }
}
class learning{
    public static void main(String[] args) {
        car obj = new wagonr();
        obj.drive();
    }
}