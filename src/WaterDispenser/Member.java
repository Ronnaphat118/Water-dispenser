package WaterDispenser;

public class Member {
    String name;
    String surname;
    String phone;
    int point;
    Member(){
        this.name = null;
        this.surname = null;
        this.phone = null;
        this.point = 0;
    }
    Member(String name,String surname,String phone){
        this.name = name;
        this.surname = surname;
        this.phone = phone;
    }
    public int calculateFee(){
        return 0;
    }
    public void displayInfo(){
        System.out.println("Member: " + name + " " + surname + " " + phone + " Point: " + point);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
    void ReceivePoint(){
        this.point+=5;
    }
}
