package WaterDispenser;

import java.util.ArrayList;
import java.util.Scanner;
// ==========================================================
// โปรแกรมระบบตู้น้ำอัตโนมัติ (Water Dispenser System)
// ----------------------------------------------------------
// โปรแกรมนี้พัฒนาด้วยภาษา Java โดยใช้แนวคิดเชิงวัตถุ (OOP)
// เพื่อจำลองการทำงานของตู้น้ำและระบบขายสินค้าอัตโนมัติ

// วัตถุประสงค์ของโปรแกรม
// - เพื่อให้ผู้ใช้สามารถเลือกซื้อสินค้าได้สะดวก
// - เพื่อจำลองระบบจัดการสินค้าและการขาย
// - เพื่อศึกษาการเขียนโปรแกรมเชิงวัตถุ
// - เพื่อพัฒนาระบบสมาชิกและการสะสมแต้ม

// องค์ประกอบหลักของระบบ
// 1. คลาส Item ใช้เก็บข้อมูลสินค้า เช่น ชื่อ ราคา จำนวน
// 2. คลาส Stock ใช้จัดการสินค้าในคลัง
// 3. คลาส Selling ใช้คำนวณราคาและเงินทอน
// 4. คลาส Member ใช้เก็บข้อมูลสมาชิก
// 5. คลาส Receipt ใช้แสดงใบเสร็จ
// 6. Interface CalculatePrice ใช้กำหนดรูปแบบการคำนวณ

// ระบบรองรับผู้ใช้งาน 2 ประเภท
// - Admin (ผู้ดูแลระบบ)
// - Customer (ผู้ใช้งานทั่วไป)

// ฟังก์ชันของ Admin
// - ตรวจสอบสินค้าในคลัง (checkStock)
// - เพิ่มสินค้าใหม่ (addItem)
// - ลบสินค้า (removeItem)
// - เพิ่มจำนวนสินค้า (addStock)

// ฟังก์ชันของ Customer
// - เลือกซื้อสินค้า (buyItem)
// - ชำระเงิน (summit)
// - สมัครสมาชิก (register)
// - ตรวจสอบสมาชิก (member)
// - คืนสินค้า (return)

// การทำงานของระบบการขาย
// - ผู้ใช้เลือกสินค้า
// - ระบบตรวจสอบจำนวนสินค้า
// - เพิ่มราคาสินค้าเข้าสู่ราคารวม
// - ลดจำนวนสินค้าในคลัง

// ระบบการชำระเงิน
// - ผู้ใช้ใส่จำนวนเงิน
// - ระบบคำนวณเงินทอน
// - หากเงินไม่พอสามารถเพิ่มเงินได้
// - ระบบรองรับการคำนวณแบบต่อเนื่อง

// ระบบสมาชิก
// - สมัครสมาชิกโดยใช้ชื่อ นามสกุล และเบอร์โทร
// - เก็บข้อมูลใน ArrayList
// - สมาชิกสามารถสะสมแต้มได้

// ระบบสะสมแต้ม
// - ทุกการซื้อจะได้รับ 5 คะแนน
// - ใช้ 50 คะแนน แลกส่วนลด 50%
// - ใช้ 100 คะแนน แลกส่วนลด 100%

// ระบบส่วนลด
// - ตรวจสอบแต้มก่อนใช้งาน
// - ลดราคาสินค้าตามเงื่อนไข
// - ปรับราคารวมใหม่หลังใช้ส่วนลด

// ระบบใบเสร็จ
// - แสดงรายการสินค้าที่ซื้อ
// - แสดงราคาของแต่ละรายการ
// - แสดงส่วนลด (ถ้ามี)
// - แสดงราคารวมทั้งหมด

// ระบบคืนสินค้า
// - ผู้ใช้สามารถคืนสินค้าได้
// - เพิ่มจำนวนสินค้าในคลัง
// - ลบสินค้าจากรายการซื้อ
// - ปรับราคารวมให้ถูกต้อง

// โครงสร้างข้อมูลที่ใช้
// - ArrayList<Item> สำหรับเก็บสินค้า
// - ArrayList<String> สำหรับรายการซื้อ
// - ArrayList<Integer> สำหรับราคาสินค้า
// - ArrayList<Member> สำหรับข้อมูลสมาชิก

// จุดเด่นของโปรแกรม
// - ใช้แนวคิด OOP อย่างชัดเจน
// - แยกหน้าที่ของแต่ละคลาสอย่างเป็นระบบ
// - รองรับการขยายระบบในอนาคต
// - มีระบบสมาชิกและส่วนลด

// สรุปการทำงานของโปรแกรม
// ผู้ใช้เลือกสินค้า → ระบบคำนวณราคา → รับเงิน
// → คำนวณเงินทอน → ใช้แต้ม (ถ้ามี)
// → แสดงใบเสร็จ → อัปเดตสต็อกและข้อมูลสมาชิก

// ==========================================================
public class User {
    public static void main(String[] args) {
        Stock stock = new Stock();//ใช้เก็บและจัดการสินค้า
        Receipt receipt = new Receipt();//ใช้แสดงใบเสร็จ
        Scanner kb = new Scanner(System.in);//รับค่าจากผู้ใช้
        char checkMember;
        String phoneMember;
        String name;
        String surname;
        String phone;
        String UserInput;
        String person;
        String itemName;
        int position;
        Item item;
        int price;
        int amount;
        int money;
        int listItem = 0;
        boolean confirmMember;
        boolean discount50 = false;
        boolean discount100 = false;
        ArrayList<String>DrinkList = new ArrayList<>();// เก็บรายการสินค้าที่ซื้อ
        ArrayList<Integer>DrinkPrice = new ArrayList<>();// เก็บราคาสินค้า
        ArrayList<Member>ListMember = new ArrayList<>();// เก็บข้อมูลสมาชิก
        while (true) {// ลูปหลักของโปรแกรม ทำงานตลอดเวลา
            System.out.println("==========================");
            System.out.println("Customer or Admin");
            person = kb.next();// ให้ผู้ใช้เลือกโหมดการใช้งาน (Admin หรือ Customer)
            if (person.equalsIgnoreCase("admin")){// ===== ส่วนของผู้ดูแลระบบ (Admin) =====
               while (true){
                   System.out.println("==========================");
                   System.out.println("What do you want to do?");
                   System.out.println("(Q/CheckStock/AddItem/AddStock/RemoveItem)");// เมนูจัดการสินค้า
                   UserInput = kb.next();
                   if (UserInput.equalsIgnoreCase("q")){
                       break;
                   }
                   if (UserInput.equalsIgnoreCase("checkStock")){// checkStock = ดูสินค้า
                       stock.checkStock();
                   }
                   if (UserInput.equalsIgnoreCase("addItem")){// addItem = เพิ่มสินค้า
                       System.out.println("==========================");
                       System.out.println("What do you want to add?(Item)/(Price)/(Amount)");
                       itemName = kb.next();
                       price = kb.nextInt();
                       amount = kb.nextInt();
                       item = new Item(itemName,price,amount);
                       stock.addItem(item);
                       System.out.println("==========================");
                       System.out.println("Add Item Success");
                   }
                   if (UserInput.equalsIgnoreCase("removeItem")){// removeItem = ลบสินค้า
                       System.out.println("==========================");
                       System.out.println("What position do you want to delete the product?(Number)");
                       position = kb.nextInt();
                       stock.removeItem(position-1);
                       System.out.println("==========================");
                       System.out.println("Remove Item Success");
                   }
                   if (UserInput.equalsIgnoreCase("addstock")){// addStock = เพิ่มจำนวนสินค้า
                       System.out.println("==========================");
                       System.out.println("What position do you want to add stock the product?(Number)");
                       position = kb.nextInt();
                       System.out.println("==========================");
                       System.out.println("How many do you want add int stock?(Amount)");
                       amount = kb.nextInt();
                       stock.addStock(position-1,amount);
                       System.out.println("==========================");
                       System.out.println("Add stock success");
                   }
               }
            }
            if (person.equalsIgnoreCase("customer")){// ===== ส่วนของลูกค้า (Customer) =====
                while (true){
                    System.out.println("==========================");
                    System.out.println("BuyItem/Return/Summit/Register/Member/Q");// เมนูซื้อสินค้า ชำระเงิน สมัครสมาชิก และคืนสินค้า
                    UserInput = kb.next();
                    if (UserInput.equalsIgnoreCase("q")){
                        break;
                    }
                    if (UserInput.equalsIgnoreCase("buyitem")&&!stock.stock.isEmpty()) {// เลือกซื้อสินค้า
                        while (true) {
                            System.out.println("==========================");
                            stock.checkStock();// แสดงรายการสินค้า
                            System.out.println("==========================");
                            System.out.println("What do you want to buy?(NUM)/0 to Exit");
                            position = kb.nextInt();// รับตำแหน่งสินค้า
                            if (position!=0) {
                                System.out.println("==========================");
                                System.out.println("Are you sure?(Y/N)");
                                UserInput = kb.next();
                                if (UserInput.equalsIgnoreCase("y")) {
                                    Stock bill = new Selling();
                                    stock.setPrice(position - 1);// เพิ่มราคาและลดจำนวนสินค้า
                                    stock.DecreaseAmount(position - 1);
                                    System.out.println("==========================");
                                    System.out.println("Price: " + bill.Price());
                                    listItem++;
                                    DrinkList.add(stock.stock.get(position-1).itemName);
                                    DrinkPrice.add(stock.stock.get(position-1).price);
                                }
                                if (UserInput.equalsIgnoreCase("n")){
                                    break;
                                }
                            }
                            if (position==0){
                                break;
                            }
                        }
                    }
                    if (UserInput.equalsIgnoreCase("summit")){
                        while (true) {
                            System.out.println("==========================");
                            System.out.print("Input Money: ");
                            money = kb.nextInt();// รับเงินจากผู้ใช้
                            CalculatePrice buying = new Selling(money);
                            buying.Change();// คำนวณเงินทอน
                            if (buying.getTotal() < 0) {
                                while (true) {
                                    System.out.println("==========================");
                                    System.out.println("Input Money more: " + buying.getTotal() * -1 + " Bath");// ถ้าเงินไม่พอ ให้เติมเงินเพิ่ม
                                    System.out.print("Input Money: ");
                                    money = kb.nextInt();
                                    buying.moreMoney(money);
                                    buying.Change();
                                    if (buying.getTotal()==0){
                                        break;
                                    }
                                    if (buying.getTotal()>0){
                                        break;
                                    }
                                }
                            }
                            if (buying.getTotal() > 0) {
                                System.out.println("==========================");
                                System.out.println("Do you want to use point?(Y/N)");
                                checkMember = kb.next().charAt(0);
                                if (checkMember=='Y'||checkMember=='y') {
                                    System.out.println("==========================");
                                    System.out.print("Input your phone number: ");
                                    phoneMember = kb.next();
                                    confirmMember = false;
                                    for (int i = 0; i < ListMember.size(); i++) {
                                        if (phoneMember.equalsIgnoreCase(ListMember.get(i).phone)) {// ตรวจสอบสมาชิกจากเบอร์โทร
                                            confirmMember = true;
                                            if (ListMember.get(i).point >= 50 && ListMember.get(i).point < 100) {// ใช้แต้มแลกส่วนลด 50% หรือ 100%
                                                buying.discount50per();
                                                discount50 = true;
                                                buying.Change();
                                                ListMember.get(i).point -= 50;
                                            } else if (ListMember.get(i).point == 100) {
                                                buying.discount100per();
                                                discount100 = true;
                                                buying.Change();
                                                ListMember.get(i).point -= 100;
                                            } else {
                                                System.out.println("==========================");
                                                System.out.println("Your point not enough");
                                            }
                                        }
                                    }
                                    if (!confirmMember){
                                        System.out.println("==========================");
                                        System.out.println("This phone number isn't have a member.");
                                    }
                                }
                                System.out.println("==========================");
                                System.out.println("Your change: " + buying.getTotal() + " Bath");
                                System.out.println("Buying Success");
                                System.out.println("==========================");
                                System.out.println("Do you have member?(Y/N)");
                                checkMember = kb.next().charAt(0);
                                if (checkMember=='y' || checkMember=='Y'){
                                    System.out.println("==========================");
                                    System.out.print("Input your phone number: ");
                                    phoneMember = kb.next();
                                    confirmMember = false;
                                    for (int i = 0; i < ListMember.size(); i++) {
                                        if (phoneMember.equalsIgnoreCase(ListMember.get(i).phone)){
                                            ListMember.get(i).ReceivePoint();
                                            confirmMember = true;
                                        }
                                    }
                                    if (!confirmMember){
                                        System.out.println("==========================");
                                        System.out.println("This phone number isn't have a member.");
                                    }else {
                                        System.out.println("==========================");
                                        System.out.println("Receive 5 Point");
                                    }
                                }
                                System.out.println("=======Your receipt=======");//แสดงรายการสินค้าที่ซื้อ
                                for (int i = 0; i < DrinkList.size(); i++) {
                                    receipt.getReceipt(DrinkList.get(i),DrinkPrice.get(i));
                                }
                                if (discount50){//แสดงส่วนลด (ถ้ามี)
                                    System.out.println("Member discount\t50%");
                                }else if (discount100){
                                    System.out.println("Member discount\t100%");
                                }
                                System.out.println("==========Total===========");
                                receipt.total(buying);//แสดงราคารวม
                                buying.resetPrice();
                                break;
                            }
                            if (buying.getTotal()==0){
                                System.out.println("==========================");
                                System.out.println("Do you want to use point?(Y/N)");
                                checkMember = kb.next().charAt(0);
                                if (checkMember=='Y'||checkMember=='y'){
                                    System.out.println("==========================");
                                    System.out.print("Input your phone number: ");
                                    phoneMember = kb.next();
                                    confirmMember = false;
                                    for (int i = 0; i < ListMember.size(); i++){
                                        if (phoneMember.equalsIgnoreCase(ListMember.get(i).phone)) {
                                            confirmMember = true;
                                            if (ListMember.get(i).point >= 50 && ListMember.get(i).point < 100) {
                                                buying.discount50per();
                                                buying.Change();
                                                ListMember.get(i).point -= 50;
                                            } else if (ListMember.get(i).point == 100) {
                                                buying.discount100per();
                                                buying.Change();
                                                ListMember.get(i).point -= 100;
                                            } else {
                                                System.out.println("==========================");
                                                System.out.println("Your point not enough");
                                            }
                                        }
                                    }
                                    if (!confirmMember){
                                        System.out.println("==========================");
                                        System.out.println("This phone number isn't have a member.");
                                    }
                                }
                                System.out.println("==========================");
                                System.out.println("Your change: " + buying.getTotal() + " Bath");
                                System.out.println("Buying Success");
                                System.out.println("==========================");
                                System.out.println("Do you have member?(Y/N)");
                                checkMember = kb.next().charAt(0);
                                if (checkMember=='y' || checkMember=='Y'){
                                    System.out.println("==========================");
                                    System.out.print("Input your phone number: ");
                                    phoneMember = kb.next();
                                    confirmMember = false;
                                    for (int i = 0; i < ListMember.size(); i++) {
                                        if (phoneMember.equalsIgnoreCase(ListMember.get(i).phone)){
                                            ListMember.get(i).ReceivePoint();
                                            confirmMember = true;
                                        }
                                    }
                                    if (!confirmMember){
                                        System.out.println("==========================");
                                        System.out.println("This phone number isn't have a member.");
                                    }else {
                                        System.out.println("==========================");
                                        System.out.println("Receive 5 Point");
                                    }
                                }
                                System.out.println("=======Your receipt=======");
                                for (int i = 0; i < DrinkList.size(); i++) {
                                    receipt.getReceipt(DrinkList.get(i),DrinkPrice.get(i));
                                }
                                if (discount50){
                                    System.out.println("Member discount\t50%");
                                }else if (discount100){
                                    System.out.println("Member discount\t100%");
                                }
                                System.out.println("==========Total===========");
                                receipt.total(buying);
                                buying.resetPrice();
                                break;
                            }
                        }
                    }
                    if (UserInput.equalsIgnoreCase("register")){
                        Register reg = new Register();//สมัครสมาชิกใหม่
                        System.out.println("==========================");
                        System.out.print("Input name: ");
                        name = kb.next();//รับชื่อ
                        System.out.println("==========================");
                        System.out.print("Input surname: ");
                        surname = kb.next();//นามสกุล
                        System.out.println("==========================");
                        System.out.print("Input phone number: ");
                        phone = kb.next();//เบอร์โทร
                        Member member = new Member(name,surname,phone);
                        System.out.println("==========================");
                        System.out.println("Register success");
                        reg.process(member);
                        ListMember.add(member);// เพิ่มสมาชิกลงในระบบ
                    }
                    if (UserInput.equalsIgnoreCase("member")){
                        if (ListMember.isEmpty()){
                            System.out.println("==========================");
                            System.out.println("Don't have any member.");
                        }
                        for (int i = 0; i < ListMember.size(); i++) {//แสดงรายชื่อสมาชิกทั้งหมด
                            System.out.println(i+1 + "." + ListMember.get(i).name + " " + ListMember.get(i).surname + " Point: " + ListMember.get(i).point);
                        }
                    }
                    if (UserInput.equalsIgnoreCase("return")){//คืนสินค้า
                        for (int i = 0; i < DrinkList.size(); i++) {
                            System.out.println(i+1+"." +DrinkList.get(i));//เพิ่มจำนวนสินค้าใน stock
                        }
                        System.out.println("==========================");
                        System.out.println("What item do you want to return?(Text)");
                        UserInput = kb.next();
                        boolean haveItem = false;
                        for (int i = 0; i < stock.stock.size(); i++) {
                            if (UserInput.equalsIgnoreCase(stock.stock.get(i).itemName)&&listItem!=0){
                                stock.IncreaseAmount(i);
                                stock.returnPrice(i);//ปรับราคารวม
                                DrinkList.remove(i);//ลบสินค้าออกจากรายการซื้อ
                                listItem--;
                                haveItem = true;
                                break;
                            }
                        }
                        if (haveItem) {
                            System.out.println("==========================");
                            System.out.println("Return Success");
                        }else {
                            System.out.println("==========================");
                            System.out.println("Don't have item in list");
                        }
                    }
                }
            }
        }
    }
}
