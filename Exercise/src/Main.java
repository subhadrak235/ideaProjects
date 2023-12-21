import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Password:");
        String pass = sc.nextLine();
        char ch;
        boolean digit = false;
        boolean upper = false;
        boolean lower = false;
        boolean space = false;
        System.out.println("Length of the Password is:"+pass.length());
        if(pass.length()<6)
            System.out.println("Invalid Password, try again");
        else
        {
           for(int i=0;i<pass.length();i++)
           {
               ch = pass.charAt(i);
               if(Character.isDigit(ch))
                   digit=true;
               if(Character.isUpperCase(ch))
                   upper=true;
               if(Character.isLowerCase(ch))
                   lower = true;
           }
           if (!pass.contains(" "))
               space = true;
         //  System.out.println(digit+" "+upper+" "+lower+" "+space);
            if(digit&&upper&&lower&&space)
                System.out.println("Password is valid");
            else
                System.out.println("Invalid Password, try again");
        }

    }
}