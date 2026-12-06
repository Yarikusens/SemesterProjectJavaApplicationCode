package model;

import java.util.ArrayList;

public class CollectionModelManager implements CollectionModel
{
  private Collection collection;

  public CollectionModelManager()
  {
    collection = new Collection();
  }

  public void registerFriend(Friend friend)
  {
    collection.getAllFriends().addFriend(friend);
  }

  public void registerContentUnit(ContentUnit contentUnit)
  {
    collection.getAllContentUnits().addContentUnit(contentUnit);
  }

  public void registerRecordToAFriend(Record record, String friendName)
  {
    collection.getAllFriends().getFriendByName(friendName).addRecord(record);
  }

  public void editFriend(Friend oldVersion, Friend newVersion)
  {
    collection.getAllFriends().editFriend(oldVersion, newVersion);
  }

  public void editContentUnit(ContentUnit oldVersion, ContentUnit newVersion)
  {
    collection.getAllContentUnits().editContentUnit(oldVersion, newVersion);
  }

  public void editRecordOnFriend(Record oldVersion, Record newVersion, String friendName)
  {
    collection.getAllFriends().getFriendByName(friendName).editRecord(oldVersion, newVersion);
  }

  public void removeFriend(Friend friend)
  {
    collection.getAllFriends().removeFriend(friend);
  }

  public void removeContentUnit(ContentUnit contentUnit)
  {
    collection.getAllContentUnits().removeContentUnit(contentUnit);
  }

  public void removeRecordOnFriend(Record record, String friendName)
  {
    collection.getAllFriends().getFriendByName(friendName).removeRecord(record);
  }

  public Collection getCollection()
  {
    return collection;
  }
}
