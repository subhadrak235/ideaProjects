public class OperatorChallenge {
    public static void main(String[] args) {
            double d = 20.00;
            double d1 = 80.00;
            double res = (d + d1) * 100.00;
            System.out.println(res);
            double rem = res % 40.00;
             System.out.println(rem);
            boolean val = rem == 0.00 ? true : false;
            System.out.println(val);
            if (!val)
                System.out.println("Got some remainder");

        }
    }
