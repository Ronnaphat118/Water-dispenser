package WaterDispenser;

public class Selling extends Stock implements CalculatePrice{
    int money;
    int total;
    Selling(){
        money = 0;
        total = 0;
    }
    Selling(int money){
        this.money = money;
    }
    @Override
    public void Change() {
        this.total = money - price;
    }
    @Override
    public int Price() {
        return price;
    }
    public int getTotal(){
        return total;
    }
    public void moreMoney(int money){
        this.money += money;
    }
    public void discount50per(){
        price -= price*50/100;
    }
    public void discount100per(){
        price -= price*100/100;
    }
    public void resetPrice(){
        price = 0;
    }
}
