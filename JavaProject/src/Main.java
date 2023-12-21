import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)  {
        // -----------> Read from a file <------------
        try {
            File in = new File("D:\\Users\\ksubhadra\\IdeaProjects\\JavaProject\\input.txt");
            Scanner sc = new Scanner(in);
            while (sc.hasNextLine())
            {
                String data= sc.nextLine();
                System.out.println(data);
            }
            sc.hasNextLine();
            /*
            ---> About the methods in Files <-----------
            if (in.exists()) {
                System.out.println("New file created " + in.getName());
                System.out.println("New file " + in.getAbsolutePath());
                System.out.println("New " + in.canRead());
                System.out.println("New files " + in.canWrite());
                System.out.println("News " + in.length());
            } else
                System.out.println("File does not exists");*/

            /*
            ---------> Write data into Java File <-----------
            FileWriter in = new FileWriter("D:\\Users\\ksubhadra\\IdeaProjects\\JavaProject\\input.txt");
            in.write("Java language");
            in.close();
            System.out.println("Successfully written");*/
        } catch (FileNotFoundException e) {
            System.out.println("An error occured");
        }

    }
}