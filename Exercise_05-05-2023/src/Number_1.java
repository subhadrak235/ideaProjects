import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class MusicLibrary
{
    List<String> songList = new ArrayList<>();
    public void addSong(String songName)
    {
        songList.add(songName);
    }
    public void removeSong(String songName)
    {
        if(songList.isEmpty())
            System.out.println("Nothing in List");
        else if(songList.contains(songName)) {
            songList.remove(songName);
            System.out.println("Removed the song from list:" + songName);
        }
        else
           System.out.println("No such song is present in the List");
    }
   public void randomSong()
    {
     double songNumber =  Math.random();
     System.out.println(songList.get((int) (songNumber-1)));
    }
}
class Main
{
    public static void main(String[] args) {
        boolean check =true;
        while (check) {
            System.out.println("Choose any one of the Options from Below:\n1.Add song to the list\n2.Remove song from the list\n3.Play a Random song");
            Scanner sc = new Scanner(System.in);
            MusicLibrary m = new MusicLibrary();
            m.songList.add("Hey Chali");
            m.songList.add("Cheliya");
            m.songList.add("Hey Guru");
            System.out.println(m.songList);
            String songName;
            int value = sc.nextInt();
            if (value == 1) {
                while (true) {
                    songName = sc.nextLine();
                    if (songName.equals(" "))
                        break;
                    m.addSong(songName);
                }
            } else if (value == 2) {
                System.out.println(m.songList+"\nSelect the song which needs to be removed from List");
                songName = sc.next();
                m.removeSong(songName);
            } else if (value == 3)
                m.randomSong();

            System.out.println("Do you want to Continue: Yes/No");
            String checking = sc.next();
            if(checking.equalsIgnoreCase("Yes"))
                check=true;
            else
                check=false;
        }
    }
}