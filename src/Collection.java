import model.ContentUnit;
import model.Friend;
import java.util.ArrayList;
public class Collection
{
  private ArrayList<Friend>allFriends= new ArrayList<>();
  private ArrayList<ContentUnit>allContentUnits= new ArrayList<>();

  public Collection(ArrayList<Friend> allFriends, ArrayList<ContentUnit>allContentUnits)
  {
    this.allFriends = allFriends;
    this.allContentUnits= allContentUnits;
  }

  public ArrayList<Friend> getAllFriends()
  {
    return allFriends;
  }

  public ArrayList<ContentUnit> getAllContentUnits()
  {
    return allContentUnits;
  }
}
