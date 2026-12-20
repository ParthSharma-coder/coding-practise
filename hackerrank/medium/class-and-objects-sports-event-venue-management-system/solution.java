import java.io.*;
import java.util.*;


class Venue
{
    String name,city;
    Venue(String name,String city)
    {
        this.name=name;
        this.city=city;
    }
    void displayDetails()
    {
        System.out.println("Venue Details");
        System.out.println("Venue Name : "+name);
        System.out.println("City Name : "+city);
        System.out.println(name);
    }
    
};
public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the venue name");
       String name=sc.nextLine();
       System.out.println("Enter the city name");
       String city=sc.nextLine();
       
       Venue p = new Venue(name,city);
       p.displayDetails();
    }
}

