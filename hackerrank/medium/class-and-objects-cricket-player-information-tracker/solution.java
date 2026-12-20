import java.io.*;
import java.util.*;

class Player {
    String name;
    String country;
    String skill;

    public Player(String name, String country, String skill) {
        this.name = name;
        this.country = country;
        this.skill = skill;
    }

    public void display() {
        System.out.println("Player Details");
        System.out.println("Player Name : " + name);
        System.out.println("Country Name : " + country);
        System.out.println("Skill : " + skill);
    }
}

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the player details");
        String input = sc.nextLine();

        String[] details = input.split(",");

        Player player = new Player(details[0].trim(), details[1].trim(), details[2].trim());
        player.display();

        sc.close();
    }
}
