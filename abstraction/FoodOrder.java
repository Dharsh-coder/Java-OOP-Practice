package abstraction;
abstract class FoodItem{
    abstract void prepare();
}
class pizza extends FoodItem{
    @Override
    void prepare(){
        System.out.println("Preparing Pizza");
    }
}
public class FoodOrder {
    public static void main(String[] args) {
        FoodItem o1 = new pizza();
        o1.prepare();
    }
}
