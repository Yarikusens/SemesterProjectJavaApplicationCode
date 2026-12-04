package model;

import java.util.ArrayList;

public class CollectionModelManager implements CollectionModel
{
  private Collection collection;

  public void registerFriend(Friend friend)
  {
    collection.getAllFriends().addFriend(friend);
  }

  public void registerContentUnit(ContentUnit contentUnit)
  {
    collection.getAllContentUnits().addContentUnit(contentUnit);
  }

  public void registerRecordToAFriend(Record record, Friend friend)
  {
    friend.addRecord(record);
  }

  public void editFriend(Friend oldVersion, Friend newVersion)
  {
    oldVersion.editFriend(newVersion);
  }

  public void editContentUnit(ContentUnit oldVersion, ContentUnit newVersion)
  {
    oldVersion.edit(newVersion);
  }

  public void editRecord(Record oldVersion, Record newVersion)
  {
    oldVersion.editRecord(newVersion);
  }

  public void removeFriend(Friend friend)
  {
    collection.getAllFriends().removeFriend(friend);
  }

  public void removeContentUnit(ContentUnit contentUnit)
  {
    collection.getAllContentUnits().removeContentUnit(contentUnit);
  }

  public void removeRecord(Record record, Friend friend)
  {
    friend.removeRecord(record);
  }

  public Collection getCollection()
  {
    return collection;
  }
}
