package methodOverloading;

public class FoodDelivery {
    void order(String foodItem){
        System.out.println("Your order: "+foodItem);
    }
    void order(String foodItem, int quantity){
        System.out.println("Your order: "+foodItem);
        System.out.println("Quantity: "+quantity);
    }
    void order(String foodItem,int quantity, String address){
        System.out.println("Your order: "+foodItem);
        System.out.println("Quantity: "+quantity);
        System.out.println("Your Address: "+address);
    }
    public static void main(String[] args) {
        FoodDelivery o1 = new FoodDelivery();
        o1. order("Rasamalaai");
        o1.order("Briyani", 3);
        o1.order("Dosa", 10, "Thudupathi");
    }
}
