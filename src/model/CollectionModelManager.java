package model;

import utils.CollectionPersistence;
import utils.JsonFileCollectionPersistence;
import utils.PersistenceException;

public class CollectionModelManager implements CollectionModel
{
  private Collection collection;
  private CollectionPersistence collectionPersistence;

  public CollectionModelManager(String fileNameFriends, String fileNameContentUnits)
  {
    collection = new Collection();
    try
    {
      collectionPersistence = new JsonFileCollectionPersistence(fileNameFriends, fileNameContentUnits);
      FriendList loadedFriendList = collectionPersistence.loadFriendList();
      ContentUnitList loadedContentUnitList = collectionPersistence.loadContentUnitList();

      if (loadedFriendList == null || loadedContentUnitList == null)
      {
        //System.out.println("No save was found, so new collection is created. ");
        return;
      }

      for (Friend friend : loadedFriendList.getFriends())
        for (Record record : friend.getRecords())
          for (ContentUnit contentUnit : loadedContentUnitList.getContentUnits())
            if (record.getContentUnit().equals(contentUnit))
            {
              record.setContentUnit(contentUnit);
              break;
            }

      collection.setAllFriends(loadedFriendList);
      collection.setAllContentUnits(loadedContentUnitList);
    }
    catch (PersistenceException e)
    {
      //System.out.println("No save was found, so new collection is created. ");
    }
  }

  public void saveData()
  {
    try
    {
      collectionPersistence.save(collection.getAllFriends(), collection.getAllContentUnits());
    }
    catch (Exception e)
    {
      System.out.println("Collection was not saved! ");
    }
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
    for (Friend friend : collection.getAllFriends().getFriends())
      for (Record record : friend.getRecords())
        if (record.getContentUnit().equals(contentUnit))
          throw new IllegalArgumentException("This record is a part of someone's record!");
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
