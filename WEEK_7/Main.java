package WEEK_7;


/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    public static void main(String[] args){
    
        Book b1=new Book();
        b1.title="The alchesmist";
        b1.author="Paula Coelho";
        b1.price=250;
        
        Book b2=new Book();
        b2.title="The midnight library";
        b2.author="Matt Haig";
        b2.price=900;
        
        System.out.println("The title is: "+b1.title);
        System.out.println("The author is: "+b1.author);
        System.out.println("The price is: "+b1.price);
        System.out.println();
        System.out.println();
        
        Rectangle r1= new Rectangle();
        r1.length=30;
        r1.breadth=50;
        
        System.out.println("The  length of first rectangle is: "+r1.length);
        System.out.println("The breadth of first reactangle is: "+r1.breadth);
        System.out.println();
        
        Rectangle r2=new Rectangle();
        r2.length=70;
        r2.breadth=20;
        
        System.out.println("The  length of second rectangle is: "+r2.length);
        System.out.println("The breadth of second reactangle is: "+r2.breadth);
        System.out.println();
        
        System.out.println("The area of the first rectangle:");
        System.out.println();
        r1.area();
        
        System.out.println("The area of the second rectangle:");
        r2.area();
        
        System.out.println();
        System.out.println();
        
        Employee e1=new Employee();
        e1.ID=123;
        e1.name="Ram";
        e1.salary=6000;
        
        System.out.println("Employee ID: "+e1.ID);
        System.out.println("Employee name: "+e1.name);
        System.out.println("Employee salary: "+e1.salary);
        System.out.println();
        
        Employee e2=new Employee();
        e2.ID=456;
        e2.name="Shyam";
        e2.salary=5000;
        
        System.out.println("Employee ID: "+e2.ID);
        System.out.println("Employee name: "+e2.name);
        System.out.println("Employee salary: "+e2.salary);
        System.out.println();
        
        Employee e3=new Employee();
        e3.ID=789;
        e3.name="Hari";
        e3.salary=9000;
        
        System.out.println("Employee ID: "+e3.ID);
        System.out.println("Employee name: "+e3.name);
        System.out.println("Employee salary: "+e3.salary);
        System.out.println();
        
        
        System.out.println("The employee with the highest salary and their details are: ");
        if (e1.salary > e2.salary && e1.salary > e3.salary){
                e1.displayDetails();
        }
        else if (e2.salary > e3.salary && e2.salary > e1.salary){
                e2.displayDetails();
        }
        else if (e3.salary > e1.salary && e3.salary > e2.salary){
                e3.displayDetails();
        }
        else{
            System.out.println("Salary is equal");
        }
        System.out.println();
        System.out.println();
        
        System.out.println("The laptops with RAM greater than 8 and their details are");
        Laptop l1=new Laptop("Lenovo",16,70000);
        Laptop l2=new Laptop("Dell",8,40000);
        Laptop l3=new Laptop("ASUS",32,80000);
        
        l1.greater();
        l2.greater();
        l3.greater();
        System.out.println();
        System.out.println();
        
        Mobile m1= new Mobile("Android",800000);
        Mobile m2= new Mobile("Apple",90000);
        Mobile m3= new Mobile("Xiaomi",10000);
        
        m1.isAffordable();
        m2.isAffordable();
        m3.isAffordable();
        System.out.println();
        System.out.println();
        
        
        
        Result z1= new Result(35,75,60);
        Result z2=new Result(65,25,70);
        
        System.out.println();
        System.out.println("For the first student:\n");
        z1.calculator();
        z1.percentage();
        z1.displayInfo();
        
        System.out.println();
        System.out.println("For the second student:\n");
        z2.calculator();
        z2.percentage();
        z2.displayInfo();
        
        System.out.println();
        System.out.println();
        
        BankAccount a1=new BankAccount(4567,"Ram",20000);
        BankAccount a2=new BankAccount(9090,"Shyam",30000);
        
        System.out.println("For the first person:\n");
        a1.depositMoney();
        a1.withdrawMoney();
        a1.displayBalance();
        System.out.println();
        
        System.out.println("For the second person:\n");
        a2.depositMoney();
        a2.withdrawMoney();
        a2.withdrawMoney();
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
        
    
}