package WaterDispenser;

public class Receipt {
    void getReceipt(String name,int price){
        System.out.print(name + "\t" + price + "\tBath");
        System.out.println();
    }
    void total(CalculatePrice buying){
        System.out.println(buying.Price() + " \tBath");
    }
}
