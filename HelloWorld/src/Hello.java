public class Hello {
        public static void main(String[] args)
        {
            System.out.println("Hello World");
            boolean isMan = false;
            if(isMan == false)
            {
                System.out.println("Its not a Man");
                System.out.println("Its could be an Boolean");
            }
            if(!isMan)
            {
                System.out.println("True");
            }
            int a = 100;
            int b =20;
            if(a>=60 && a<=150)
            {
                System.out.println("You have passed");
            }
            if(b>=30 || a<=60)
            {
                System.out.println("You have Failed");
            }
            String car="VolksWagen";
            boolean isCar = car == "VolksWagen"  ? true : false;
            if(isCar)
            {
                System.out.println("Car");
            }
        }
    }
