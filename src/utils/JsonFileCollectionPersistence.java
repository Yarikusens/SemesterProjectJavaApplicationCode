package utils;

import model.ContentUnitList;
import model.FriendList;
import parser.ParserException;
import parser.XmlJsonParser;

public class JsonFileCollectionPersistence implements CollectionPersistence {
  private String fileNameFriends;
  private String fileNameContentUnits;
  private XmlJsonParser parser;

  public JsonFileCollectionPersistence(String fileNameFriends, String fileNameContentUnits){
    this.fileNameFriends = fileNameFriends;
    this.fileNameContentUnits = fileNameContentUnits;
    parser = new XmlJsonParser();
  }

  @Override public void saveFriendList(FriendList friendList) throws PersistenceException {
    try{
      parser.toJsonFile(friendList, fileNameFriends);
    }
    catch (ParserException e){
      throw new PersistenceException("The data is not saved, something went wrong", e);
    }
  }

  @Override public FriendList loadFriendList() throws PersistenceException{
    try{
      FriendList friendList = parser.fromJsonFile(fileNameFriends, FriendList.class);
      return friendList;
    }
    catch (ParserException e) {
      throw new PersistenceException("Couldn't load the data", e);
    }
  }

  @Override public void saveContentUnitList(ContentUnitList contentUnits) throws PersistenceException {
    try{
      parser.toJsonFile(contentUnits, fileNameContentUnits);
    }
    catch (ParserException e){
      throw new PersistenceException("The data is not saved, something went wrong", e);
    }
  }

  @Override public ContentUnitList loadContentUnitList() throws PersistenceException{
    try{
      ContentUnitList contentUnits = parser.fromJsonFile(fileNameContentUnits, ContentUnitList.class);
      return contentUnits;
    }
    catch (ParserException e) {
      throw new PersistenceException("Couldn't load the data", e);
    }
  }
}
