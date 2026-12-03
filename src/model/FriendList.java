import model.Friend;

import java.util.ArrayList;

public class FriendList
{
  private ArrayList<Friend>friend= new ArrayList<>();

  public ArrayList<Friend> FriendList(){
    return friend;
  }

  public ArrayList<Friend> getFriend()
  {
    return friend;
  }

  public void addFriend(Friend friends){
    friend.add(friends);
  }

  public void removeFriend(Friend friends){
    friend.remove(friends);
  }
}
