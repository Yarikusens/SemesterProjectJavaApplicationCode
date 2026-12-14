package model;

import java.util.ArrayList;
import java.util.List;

public class FriendList
{
  private ArrayList<Friend> friends;

  public FriendList()
  {
    this.friends= new ArrayList<Friend>();
  }

  public List<Friend> getFriends()
  {
    return List.copyOf(friends);
  }

  public Friend getFriend(int index)
  {
    if (index < 0)
      throw new IllegalArgumentException("Index cannot be negative!");
    if (index > friends.size() - 1)
      throw new IllegalArgumentException("Index cannot be higher than the size of list!");
    return friends.get(index);
  }

  public Friend getFriendByName(String friendName)
  {
    if (friendName == null || friendName.isBlank())
      throw new IllegalArgumentException("FriendName cannot be null or blank!");

    for (Friend friendOnStep : friends)
      if (friendOnStep.getUsername().equals(friendName))
        return friendOnStep;

    throw new IllegalArgumentException("Friend is not found!");
  }

  public int getSize()
  {
    return friends.size();
  }

  public void addFriend(Friend friend)
  {
    if(friend==null){
      throw new IllegalArgumentException("Friend cannot be null!");
    }
    for (Friend friendInList : friends)
      if (friendInList.getUsername().equals(friend.getUsername()))
        throw new IllegalArgumentException("Name has to be unique!");
    friends.add(friend);
  }

  public void removeFriend(Friend friend)
  {
    if(friend==null){
      throw new IllegalArgumentException("Friend cannot be null!");
    }
    for (Friend friendInList : friends)
      if (friendInList.equals(friend))
      {
        for (Record record : friendInList.getRecords())
          friendInList.removeRecord(record);
        break;
      }
    friends.remove(friend);
  }

  public void editFriend(Friend oldVersion, Friend newVersion){
    if (oldVersion == null)
      throw new IllegalArgumentException("OldVersion cannot be null!");

    if (newVersion == null)
      throw new IllegalArgumentException("NewVersion cannot be null!");

    Friend friendToEdit = null;
    for (Friend friendInList : friends)
    {
      if (friendInList.getUsername().equals(oldVersion.getUsername()))
        friendToEdit = friendInList;

      if ((!friendInList.equals(oldVersion)) && friendInList.getUsername().equals(newVersion.getUsername()))
        throw new IllegalArgumentException("Name has to be unique!");
    }

    if (friendToEdit == null)
      throw new IllegalArgumentException("OldVersion has not been found in the list!");

    friendToEdit.edit(newVersion);
  }
}
