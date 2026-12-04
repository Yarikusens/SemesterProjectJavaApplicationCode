package model;

import model.Friend;

import java.util.ArrayList;

public class FriendList
{
  private ArrayList<Friend> friends;

  public FriendList()
  {
    this.friends= new ArrayList<Friend>();
  }

  public ArrayList<Friend> getFriend()
  {
    return friends;
  }

  public void addFriend(Friend friend)
  {
    if(friend==null){
      throw new IllegalArgumentException("Friend cannot be null!");
    }
    friends.add(friend);
  }

  public void removeFriend(Friend friend)
  {
    if(friend==null){
      throw new IllegalArgumentException("Friend cannot be null!");
    }
    friends.remove(friend);
  }
}
