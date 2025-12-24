package WEEK_7;


/**
 * Write a description of class Laptop here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Laptop
{
    String brand;
    int RAM;
    int price;
    
    public Laptop(String b,int RAM,int p)
    {
        this.brand=b;
        this.RAM=RAM;
        this.price=p;
           
    }
    
    
    void greater(){
        if (RAM>8){
            System.out.println(brand+"\n"+RAM+"\n"+price+"\n");
        }
    }
    
}