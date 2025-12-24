package WEEK_7;


/**
 * Write a description of class Result here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Result
{
    int subject1;
    int subject2;
    int subject3;
    int Total;
    double Percent;
    
    public Result(int sub1, int sub2, int sub3){
        this.subject1=sub1;
        this.subject2=sub2;
        this.subject3=sub3;
    
    }
    
    void calculator(){
        Total=subject1+subject2+subject3;
    }
    
    void percentage(){
        Percent=((subject1+subject2+subject3)/3.0);
    }
    
    void displayInfo(){
        System.out.println("The total marks for all subjects is: "+Total);
        System.out.println("The percentage for all subjects is: "+Percent+"%");
    }
   

}