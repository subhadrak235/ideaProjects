public class Sample1 {
    public static void main(String[] args) {
        String str = "LULULEMON_PRIVATE_LIMITED";
       System.out.println(str.substring(0,9).toLowerCase()+ str.charAt(10)+
                str .substring(11,17).toLowerCase()+ str.charAt(18)+
                str.substring(19,25).toLowerCase());
        System.out.println(str);
    }
}