package WaterDispenser;

public class Item {
    String itemName;
    int price;
    int amount;
    Item(){
        itemName = null;
        price = 0;
        amount = 0;
    }
    Item(String ItemName,int price,int amount){
        this.itemName = ItemName;
        this.price = price;
        this.amount = amount;
    }
}
