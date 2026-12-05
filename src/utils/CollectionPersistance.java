package utils;
import model.CollectionModelManager;
import model.FriendList;
import model.ContentUnitList;

public interface CollectionPersistance {
  void saveFriendList(FriendList friends) throws PersistenceException;
  FriendList loadFriendList();

  void saveContentUnitList(ContentUnitList contentUnits) throws PersistenceException;
  ContentUnitList loadContentUnitList();
}
