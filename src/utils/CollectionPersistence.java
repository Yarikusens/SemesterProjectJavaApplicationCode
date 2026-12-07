package utils;
import model.FriendList;
import model.ContentUnitList;

public interface CollectionPersistence
{
  void saveFriendList(FriendList friends) throws PersistenceException;

  FriendList loadFriendList() throws PersistenceException;

  void saveContentUnitList(ContentUnitList contentUnits) throws PersistenceException;

  ContentUnitList loadContentUnitList() throws PersistenceException;
}
