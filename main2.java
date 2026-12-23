abstract class Objects{
    abstract void showShape();
    public void shape(){
        System.out.println("I' from abstract class");
    }
}
class Sphere extends Objects{
    void showShape(){
        System.out.println("Object type is sphere");
    }
}
class Cuboid extends objects{
    void showShape(){
        System.out.println("Object type is cuboid.");
    }
}
class Prism extends Objects{
    void showShape(){
        System.out.println("Object type is prism");
    }
}
public class Main{
    public static void main(String[]args){
        objects obj=new Sphere();
        obj.shape();
        obj.showShape();
        obj=new cuboid();
        obj.shape();
        obj.showShape();
        obj=new prism();
        obj.shape();
        obj.showShape();
    }
}