package WaterDispenser;

public interface CalculatePrice {
    void Change();
    int Price();
    int getTotal();
    void moreMoney(int money);
    void discount50per();
    void discount100per();
    void resetPrice();
}
