class Singleton{
    private static Singleton instance;
    private Singleton(){
        System.out.println("Singleton instance created");

    }
    public static Singleton getInstance(){
        if(instance==null){
            instance=new Singleton();
        }
        return instance;
    }
    public void showmessage(){
        System.out.println("hello from singleton");


    }
}

public class Main {
    public static void main(String[] args) {
        Singleton s1= Singleton.getInstance();
        Singleton s2= Singleton.getInstance();
        s1.showmessage();

    
    System.out.println("both are instances");
}
    
}
