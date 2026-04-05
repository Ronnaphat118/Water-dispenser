package WaterDispenser;

import java.util.ArrayList;

public class Stock {
    ArrayList<Item>stock = new ArrayList<>(54);
    static int price;
    void addItem(Item item){
        if (stock.size()<54){
            stock.add(item);
        }else {
            System.out.println("Stock is Full!!");
        }
    }
    void removeItem(int IndexItem){
        stock.remove(IndexItem);
    }
    void checkStock(){
        if (stock.isEmpty()){
            System.out.println("Empty");
        }else {
            for (int i = 0; i < stock.size(); i++) {
            System.out.println(i+1 +"."+ stock.get(i).itemName + " Price: " + stock.get(i).price + " Amount: " + stock.get(i).amount);
            }
        }
    }
    void setPrice(int position){
        if (stock.get(position).amount>0) {
            price += stock.get(position).price;
        }
    }
    int Price(){
        return price;
    }
    void DecreaseAmount(int position){
        if (stock.get(position).amount>0) {
            stock.get(position).amount -= 1;
        }else if (stock.get(position).amount<=0){
            System.out.println("Out of Stock");
            System.out.println("Can't add");
        }
    }
    void addStock(int position,int amount){
        stock.get(position).amount += amount;
    }
    void returnPrice(int position){
        price -= stock.get(position).price;
    }
    void IncreaseAmount(int position){
        stock.get(position).amount += 1;
    }
}
