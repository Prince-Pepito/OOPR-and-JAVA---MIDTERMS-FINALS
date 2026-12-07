import java.util.ArrayList;
import java.util.Scanner;

public class WEEK_16_F_ACTIVITY_2_OOP {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("===== PROGRAMS =====");
            System.out.println("1. Program 1 - Animal");
            System.out.println("2. Program 2 - Shape");
            System.out.println("3. Program 3 - Employee");
            System.out.println("4. Program 4 - Delivery");
            System.out.println("5. Program 5 - Student");
            System.out.println("6. Program 6 - Rental");
            System.out.println("7. Program 7 - Bank");
            System.out.println("8. Program 8 - Library");
            System.out.println("9. Program 9 - Checkout");
            System.out.println("10. Program 10 - Utility Billing");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (Exception e) {
                choice = -1;
            }

            System.out.println();

            switch (choice) {
                case 1:
                    AnimalDemo.main(args);
                    break;
                case 2:
                    ShapeDemo.main(args);
                    break;
                case 3:
                    EmployeeDemo.main(args);
                    break;
                case 4:
                    DeliveryDemo.main(args);
                    break;
                case 5:
                    StudentDemo.main(args);
                    break;
                case 6:
                    RentalDemo.main(args);
                    break;
                case 7:
                    BankDemo.main(args);
                    break;
                case 8:
                    LibraryDemo.main(args);
                    break;
                case 9:
                    CheckoutDemo.main(args);
                    break;
                case 10:
                    UtilityBillingDemo.main(args);
                    break;
                case 0:
                    System.out.println("BYE!");
                    break;
                default:
                    System.out.println("INVALID CHOICE!");
            }

            System.out.println();
        }

        input.close();
    }
}

// PROGRAM 1 - ANIMAL

abstract class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String makeSound();
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    public String makeSound() {
        return "Bark";
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    public String makeSound() {
        return "Meow";
    }
}

class AnimalDemo {
    public static void main(String[] args) {
        Animal dog = new Dog("Bruno");
        Animal cat = new Cat("Luna");

        System.out.println(dog.getName() + ": " + dog.makeSound());
        System.out.println(cat.getName() + ": " + cat.makeSound());
    }
}

// PROGRAM 2 - SHAPE

abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateArea();
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }

    public void display() {
        System.out.println(getName() + " (" + length + " x " + width + "): "
                + String.format("%.2f", calculateArea()));
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public void display() {
        System.out.println(getName() + " (radius " + radius + "): "
                + String.format("%.2f", calculateArea()));
    }
}

class ShapeDemo {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(5, 4);
        Circle circle = new Circle(3);

        rectangle.display();
        circle.display();
    }
}

// PROGRAM 3 - EMPLOYEE

abstract class Employee {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public abstract double calculatePay();
}

class SalariedEmployee extends Employee {
    private double fixedPay;

    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        this.fixedPay = fixedPay;
    }

    public double calculatePay() {
        return fixedPay;
    }
}

class HourlyEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String employeeId, String name, double hoursWorked, double hourlyRate) {
        super(employeeId, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }

    public String getDetails() {
        return hoursWorked + " hours at PHP " + hourlyRate + " per hour";
    }
}

class EmployeeDemo {
    public static void main(String[] args) {
        Employee[] employees = {
            new SalariedEmployee("E101", "Ana", 15000),
            new HourlyEmployee("E102", "Ben", 20, 200)
        };

        for (int i = 0; i < employees.length; i++) {
            System.out.print(employees[i].getEmployeeId() + " | ");
            System.out.print(employees[i].getName() + " | PHP ");
            System.out.println(String.format("%.2f", employees[i].calculatePay()));
        }
    }
}

// PROGRAM 4 - DELIVERY

abstract class Delivery {
    private String trackingNumber;
    private String type;

    public Delivery(String trackingNumber, String type) {
        this.trackingNumber = trackingNumber;
        this.type = type;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public String getType() {
        return type;
    }

    public abstract double calculateFee();
}

class StandardDelivery extends Delivery {
    private double baseFee;

    public StandardDelivery(String trackingNumber, double baseFee) {
        super(trackingNumber, "Standard");
        this.baseFee = baseFee;
    }

    public double calculateFee() {
        return baseFee;
    }
}

class ExpressDelivery extends Delivery {
    private double baseFee;
    private double surcharge;

    public ExpressDelivery(String trackingNumber, double baseFee, double surcharge) {
        super(trackingNumber, "Express");
        this.baseFee = baseFee;
        this.surcharge = surcharge;
    }

    public double calculateFee() {
        return baseFee + surcharge;
    }
}

class DeliveryDemo {
    public static void main(String[] args) {
        Delivery[] deliveries = {
            new StandardDelivery("D101", 80),
            new ExpressDelivery("D102", 80, 50)
        };

        for (int i = 0; i < deliveries.length; i++) {
            System.out.println(deliveries[i].getTrackingNumber() + " | "
                    + deliveries[i].getType() + " | PHP "
                    + String.format("%.2f", deliveries[i].calculateFee()));
        }
    }
}

// PROGRAM 5 - STUDENT

abstract class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateGrade();
}

class LectureStudent extends Student {
    private double quizScore;
    private double examScore;

    public LectureStudent(String studentId, String name, double quizScore, double examScore) {
        super(studentId, name);
        this.quizScore = quizScore;
        this.examScore = examScore;
    }

    public double calculateGrade() {
        return (quizScore * 0.40) + (examScore * 0.60);
    }

    public String getDetails() {
        return "Quiz: " + quizScore + ", Exam: " + examScore;
    }
}

class LabStudent extends Student {
    private double activityScore;
    private double practicalScore;

    public LabStudent(String studentId, String name, double activityScore, double practicalScore) {
        super(studentId, name);
        this.activityScore = activityScore;
        this.practicalScore = practicalScore;
    }

    public double calculateGrade() {
        return (activityScore * 0.50) + (practicalScore * 0.50);
    }

    public String getDetails() {
        return "Activity: " + activityScore + ", Practical: " + practicalScore;
    }
}

class StudentDemo {
    public static void main(String[] args) {
        Student[] students = {
            new LectureStudent("S101", "Mia", 80, 90),
            new LabStudent("S102", "Leo", 85, 95)
        };

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].getStudentId() + " | "
                    + students[i].getName() + " | Grade: "
                    + String.format("%.2f", students[i].calculateGrade()));
        }
    }
}

// PROGRAM 6 - RENTAL

abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;
    private String type;

    public RentalVehicle(String plateNumber, int rentalDays, String type) {
        this.plateNumber = plateNumber;
        this.rentalDays = rentalDays;
        this.type = type;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public String getType() {
        return type;
    }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {
    private double dailyRate = 1500;

    public Car(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays, "Car");
    }

    public double calculateRentalCost() {
        return dailyRate * getRentalDays();
    }
}

class Motorcycle extends RentalVehicle {
    private double dailyRate = 600;

    public Motorcycle(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays, "Motorcycle");
    }

    public double calculateRentalCost() {
        double total = dailyRate * getRentalDays();

        if (getRentalDays() >= 3) {
            total = total - (total * 0.10);
        }

        return total;
    }
}

class Van extends RentalVehicle {
    private double dailyRate = 2000;
    private double cleaningFee = 500;

    public Van(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays, "Van");
    }

    public double calculateRentalCost() {
        return (dailyRate * getRentalDays()) + cleaningFee;
    }
}

class RentalDemo {
    public static void main(String[] args) {
        RentalVehicle[] vehicles = {
            new Car("CAR-111", 3),
            new Motorcycle("MOTO-222", 3),
            new Van("VAN-333", 3)
        };

        double total = 0;

        for (int i = 0; i < vehicles.length; i++) {
            double cost = vehicles[i].calculateRentalCost();
            total = total + cost;

            System.out.println(vehicles[i].getType() + ": PHP "
                    + String.format("%.2f", cost));
        }

        System.out.println("Combined total: PHP " + String.format("%.2f", total));
    }
}

// PROGRAM 7 - BANK

abstract class BankAccount {
    private String accountNumber;
    private String accountType;
    private double balance;

    public BankAccount(String accountNumber, String accountType, double balance) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    public void debit(double amount) {
        balance = balance - amount;
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    private double minimumBalance = 500;

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, "Savings", balance);
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && getBalance() - amount >= minimumBalance) {
            debit(amount);
            return true;
        }

        return false;
    }
}

class CheckingAccount extends BankAccount {
    private double fee = 20;

    public CheckingAccount(String accountNumber, double balance) {
        super(accountNumber, "Checking", balance);
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && getBalance() >= amount + fee) {
            debit(amount + fee);
            return true;
        }

        return false;
    }
}

class BankDemo {
    public static void main(String[] args) {
        BankAccount[] accounts = {
            new SavingsAccount("SA-001", 1000),
            new CheckingAccount("CA-001", 1000)
        };

        for (int i = 0; i < accounts.length; i++) {
            accounts[i].withdraw(400);
            System.out.print(accounts[i].getAccountType() + ": PHP "
                    + String.format("%.2f", accounts[i].getBalance()));

            boolean success = accounts[i].withdraw(200);

            System.out.print(" | After second withdrawal: PHP "
                    + String.format("%.2f", accounts[i].getBalance()));

            if (!success) {
                System.out.print(" (rejected)");
            }

            System.out.println();
        }
    }
}

// PROGRAM 8 - LIBRARY

abstract class LibraryItem {
    private String itemId;
    private String title;
    private String type;
    private int daysOverdue;

    public LibraryItem(String itemId, String title, String type, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        this.type = type;
        this.daysOverdue = daysOverdue;
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }

    public abstract double calculateLateFee();
}

class Book extends LibraryItem {
    private double feePerDay = 5;

    public Book(String itemId, String title, int daysOverdue) {
        super(itemId, title, "Book", daysOverdue);
    }

    public double calculateLateFee() {
        return feePerDay * getDaysOverdue();
    }
}

class Magazine extends LibraryItem {
    private double feePerDay = 3;
    private double maxFee = 30;

    public Magazine(String itemId, String title, int daysOverdue) {
        super(itemId, title, "Magazine", daysOverdue);
    }

    public double calculateLateFee() {
        double fee = feePerDay * getDaysOverdue();

        if (fee > maxFee) {
            fee = maxFee;
        }

        return fee;
    }
}

class DVD extends LibraryItem {
    private double feePerDay = 10;

    public DVD(String itemId, String title, int daysOverdue) {
        super(itemId, title, "DVD", daysOverdue);
    }

    public double calculateLateFee() {
        return feePerDay * getDaysOverdue();
    }
}

class LibraryDemo {
    public static void main(String[] args) {
        ArrayList<LibraryItem> items = new ArrayList<>();

        items.add(new Book("B1", "Java Basics", 4));
        items.add(new Magazine("M1", "Tech Weekly", 12));
        items.add(new DVD("D1", "Coding Tutorial", 0));

        double total = 0;
        int itemsWithFee = 0;

        for (int i = 0; i < items.size(); i++) {
            double fee = items.get(i).calculateLateFee();
            total = total + fee;

            if (fee > 0) {
                itemsWithFee++;
            }

            System.out.println(items.get(i).getType() + " ("
                    + items.get(i).getDaysOverdue() + " days): PHP "
                    + String.format("%.2f", fee));
        }

        System.out.println("Total: PHP " + String.format("%.2f", total)
                + " across " + itemsWithFee + " items");
    }
}

// PROGRAM 9 - CHECKOUT

abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }

    public abstract double calculateSubtotal();
}

class RegularProduct extends Product {
    public RegularProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
}

class DiscountedProduct extends Product {
    private double discountPercent;

    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
        super(name, unitPrice, quantity);
        this.discountPercent = discountPercent;
    }

    public double calculateSubtotal() {
        double total = getBaseSubtotal();
        return total - (total * discountPercent / 100);
    }
}

class BundleProduct extends Product {
    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    public double calculateSubtotal() {
        int groups = getQuantity() / 3;
        int remaining = getQuantity() % 3;
        int paidUnits = (groups * 2) + remaining;

        return paidUnits * getUnitPrice();
    }
}

class CheckoutDemo {
    public static void main(String[] args) {
        ArrayList<Product> cart = new ArrayList<>();

        cart.add(new RegularProduct("Regular", 100, 2));
        cart.add(new DiscountedProduct("Discounted", 200, 3, 10));
        cart.add(new BundleProduct("Bundle", 50, 7));

        double grandTotal = 0;

        for (int i = 0; i < cart.size(); i++) {
            double subtotal = cart.get(i).calculateSubtotal();
            grandTotal = grandTotal + subtotal;

            System.out.println(cart.get(i).getName() + ": PHP "
                    + String.format("%.2f", subtotal));
        }

        System.out.println("Grand total: PHP " + String.format("%.2f", grandTotal));
    }
}

// PROGRAM 10 - UTILITY BILLING

abstract class UtilityAccount {
    private String accountNumber;
    private String accountHolder;
    private String type;

    public UtilityAccount(String accountNumber, String accountHolder, String type) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.type = type;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getType() {
        return type;
    }

    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {
    private double kwhUsed;

    public ElectricityAccount(String accountNumber, String accountHolder, double kwhUsed) {
        super(accountNumber, accountHolder, "Electricity");
        this.kwhUsed = kwhUsed;
    }

    public double calculateBill() {
        if (kwhUsed <= 100) {
            return kwhUsed * 10;
        }

        return (100 * 10) + ((kwhUsed - 100) * 15);
    }
}

class WaterAccount extends UtilityAccount {
    private double cubicMeters;

    public WaterAccount(String accountNumber, String accountHolder, double cubicMeters) {
        super(accountNumber, accountHolder, "Water");
        this.cubicMeters = cubicMeters;
    }

    public double calculateBill() {
        if (cubicMeters <= 10) {
            return cubicMeters * 20;
        }

        return (10 * 20) + ((cubicMeters - 10) * 35);
    }
}

class InternetAccount extends UtilityAccount {
    private double gbUsed;

    public InternetAccount(String accountNumber, String accountHolder, double gbUsed) {
        super(accountNumber, accountHolder, "Internet");
        this.gbUsed = gbUsed;
    }

    public double calculateBill() {
        if (gbUsed <= 100) {
            return 999;
        }

        return 999 + ((gbUsed - 100) * 10);
    }
}

class UtilityBillingDemo {
    public static void main(String[] args) {
        UtilityAccount[] accounts = {
            new ElectricityAccount("U-001", "Campus A", 120),
            new WaterAccount("U-002", "Campus A", 15),
            new InternetAccount("U-003", "Campus A", 120)
        };

        UtilityAccount highest = accounts[0];

        for (int i = 0; i < accounts.length; i++) {
            double bill = accounts[i].calculateBill();

            System.out.println(accounts[i].getType() + ": PHP "
                    + String.format("%.2f", bill));

            if (bill > highest.calculateBill()) {
                highest = accounts[i];
            }
        }

        System.out.println("Highest bill: " + highest.getType()
                + ", PHP " + String.format("%.2f", highest.calculateBill()));
    }
}
