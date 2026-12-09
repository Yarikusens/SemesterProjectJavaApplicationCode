package utils;
import model.FriendList;
import model.ContentUnitList;

public interface CollectionPersistence
{
  void save(FriendList friends, ContentUnitList contentUnits) throws PersistenceException;

  FriendList loadFriendList() throws PersistenceException;

  ContentUnitList loadContentUnitList() throws PersistenceException;
}
