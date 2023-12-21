package org.example;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static <StringUtils> void main(String[] args) {
       String str = "Supraja";
       String str1 = "";
       String str2 = "   ";
       String str3 = " ";
       String name = new String("ASV");
       System.out.println(str.charAt(5));
       System.out.println(str.length());
       System.out.println(String.format("Name is %s %s",str,name));
       System.out.println(str.substring(2));
        System.out.println(str.substring(1,7));
        System.out.println(str.contains("praa"));
        System.out.println(str.concat(" Kotha"));
        System.out.println(name.replace("A","A"));
        System.out.println(str.replace("Su","SU"));
        System.out.println(str.equalsIgnoreCase("supraja"));
        System.out.println(str.isEmpty());

        System.out.println("---------------");
        System.out.println(str1.isBlank());
        System.out.println(str1.isEmpty());
        System.out.println(str1.length());
       System.out.println(str2.isBlank());
        System.out.println(str2.isEmpty());
        System.out.println(str2.length());
        System.out.println(str3.isBlank());
        System.out.println(str3.isEmpty());
        System.out.println(str3.length());
    }
}