package utils;
import model.*;

import parser.ParserException;
import parser.XmlJsonParser;

import java.util.List;

public class JsonFileCollectionPersistence implements CollectionPersistence {
  private String fileNameFriends;
  private String fileNameContentUnits;
  private XmlJsonParser parser;

  public JsonFileCollectionPersistence(String fileNameFriends, String fileNameContentUnits){
    this.fileNameFriends = fileNameFriends;
    this.fileNameContentUnits = fileNameContentUnits;
    parser = new XmlJsonParser();
    parser.registerPolymorphicAdapter(
        ContentUnit.class, List.of(Musical.class, Film.class, Book.class, Series.class));
  }


   public void saveFriendList(FriendList friendList) throws PersistenceException {
    try{
      parser.toJsonFile(friendList, fileNameFriends);
    }
    catch (ParserException e){
      throw new PersistenceException("The data is not saved, something went wrong", e);
    }
  }


  public FriendList loadFriendList() throws PersistenceException{
    try{
      return parser.fromJsonFile(fileNameFriends, FriendList.class);
    }
    catch (ParserException e) {
      throw new PersistenceException("Couldn't load the data", e);
    }
  }

  public void saveContentUnitList(ContentUnitList contentUnits) throws PersistenceException {
    try{
      parser.toJsonFile(contentUnits, fileNameContentUnits);
    }
    catch (ParserException e){
      throw new PersistenceException("The data is not saved, something went wrong", e);
    }
  }

  public ContentUnitList loadContentUnitList() throws PersistenceException{
    try{
      ContentUnitList contentUnits = parser.fromJsonFile(fileNameContentUnits, ContentUnitList.class);
      return contentUnits;
    }
    catch (ParserException e) {
      throw new PersistenceException("Couldn't load the data", e);
    }
  }
}
