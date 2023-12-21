public class Main {
    public static void main(String[] args) {
        String str = "LULULEMON_PRIVATE_LIMITED";
        str=str.toLowerCase();
        String str2 = str.substring(0,9);
        String str3 = str.substring(10,17);
        String str4 = str.substring(18,25);
        String str5 = str2.concat(str3);
        str4=str4.replace("l","L");
        String finalString = str5.concat(str4);
        finalString= finalString.replace("p","P");
        System.out.println(finalString);
    }
}