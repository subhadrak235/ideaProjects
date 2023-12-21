import java.util.ArrayList;
import java.util.List;

class SportsTeam
{
    private String teamName;
    private List<Player> teamMembers= new ArrayList<>();
    private int totalWins=0;
    private int totalLooses=0;
    private int totalTies=0;

    public SportsTeam(String philips) {
        this.teamName = philips;
    }

    public void addTeamMemeber(Player player)
    {
        if(!teamMembers.contains(player))
        {
            teamMembers.add(player);
        }
    }
    public void listTeamMembers()
    {
        System.out.println(teamName + "Roaster");
        System.out.println(teamMembers);
    }
    public int ranking()
    {
        return (totalLooses*2)+ totalTies + 1;
    }
    public String setScore(int ourScore, int score)
    {
        String message = "lost to";
        if(ourScore > score)
        {
            totalWins++;
            message = "beat";
        }
        else if (ourScore == score)
        {
            totalTies++;
            message = "tied";
        }
        else
        {
            totalLooses++;
        }
        return message;
    }
    public String toString()
    {
        return teamName+ " (Ranked " + ranking() + ")";
    }
}
