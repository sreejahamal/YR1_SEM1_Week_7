package WEEK_7;


/**
 * Write a description of class Mobile here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Mobile
{
    String brand;
    int price;
    
    public Mobile(String b, int p){
        this.brand=b;
        this.price=p;
    }
    
    void isAffordable(){
        if (price < 20000){
            System.out.println("The price is less than 20000 and is affordable");
        }
        else{
            System.out.println("The price is greater than 20000");
        }
    }
}
