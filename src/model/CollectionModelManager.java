package model;

import java.util.ArrayList;

public class CollectionModelManager implements CollectionModel
{
  private Friend friend;
  private ContentUnit contentUnit;
  private Record record;
  private Collection collection;

  public void registerFriend(Friend friend)
  {
    collection.getAllFriends().add(friend);
  }

  public void registerContentUnit(ContentUnit contentUnit)
  {
    collection.getAllContentUnits().add(contentUnit);
  }

  public void registerRecordToAFriend(Record record)
  {
    friend.getRecord().add(record);
  }

  public void editFriend(Friend oldVersion, Friend newVersion)
  {
    ArrayList<Friend> friends= collection.getAllFriends();
    int index = friends.indexOf(oldVersion);
    if(index != -1)
    {
      friends.set(index, newVersion);
    }
  }

  public void editContentUnit(Record oldVersion, Record newVersion)
  {
    ArrayList<Record> records= friend.getRecord();
    int index = records.indexOf(oldVersion);
    if(index != -1)
    {
      records.set(index, newVersion);
    }
  }

  public void editRecord(Record oldVersion, Record newVersion)
  {
    for(Friend friend: collection.getAllFriends())
    {
      ArrayList<Record> records= friend.getRecord();
      int index = records.indexOf(oldVersion);
      if(index != -1)
      {
        records.set(index, newVersion);
        return;
      }
    }
  }

  public void removeFriend(Friend friend)
  {
    collection.getAllFriends().remove(friend);
  }

  public void removeContentUnit(ContentUnit contentUnit)
  {
    collection.getAllContentUnits().remove(contentUnit);
  }

  public void removeRecord(Record record)
  {
    friend.getRecord().remove(record);
  }

  public Collection getCollection()
  {
    return collection;
  }
}
