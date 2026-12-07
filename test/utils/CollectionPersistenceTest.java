package utils;

import model.*;
import model.Record;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class CollectionPersistenceTest {

  @Test 
  void savingACollection() {
    JsonFileCollectionPersistence persistence = new JsonFileCollectionPersistence("SemesterProjectJavaApplicationCode/resources/friends/friends.json", "SemesterProjectJavaApplicationCode/resources/contentUnits/contentUnits.json");
    assertDoesNotThrow(() -> persistence.saveFriendList(createCollections().getCollection().getAllFriends()));
    assertDoesNotThrow(()-> persistence.saveContentUnitList(createCollections().getCollection().getAllContentUnits()));
  }

  @Test void loadingACollection() throws PersistenceException
  {
    JsonFileCollectionPersistence persistence = new JsonFileCollectionPersistence("SemesterProjectJavaApplicationCode/resources/friends/friends.json", "SemesterProjectJavaApplicationCode/resources/contentUnits/contentUnits.json");
    ContentUnitList contentlist = persistence.loadContentUnitList();

    assertDoesNotThrow(() ->  persistence.loadFriendList());
    assertDoesNotThrow(()-> persistence.loadContentUnitList());

    Friend bob = new Friend("Bob");
    ContentUnit hobbit = new Book("Hobbit");
    ContentUnit harryPotter = new Book("Harry Potter");
    Record record1 = new Record("Nice songs!", 5,new Date(10, 5, 2020), hobbit);
    Record record2 = new Record("Nice title!", 10, new Date(12, 11, 2021), harryPotter);
    bob.addRecord(record1);
    bob.addRecord(record2);
    assertEquals(bob, persistence.loadFriendList().getFriend(0));
    assertEquals(hobbit, persistence.loadContentUnitList().getContentUnit(0));
  }


  private CollectionModel createCollections() {
    ContentUnit hobbit = new Book("Hobbit");
    ContentUnit harryPotter = new Book("Harry Potter");
    Record record1 = new Record("Nice songs!", 5,new Date(10, 5, 2020), hobbit);
    Record record2 = new Record("Nice title!", 10, new Date(12, 11, 2021), harryPotter);

    CollectionModel model = new CollectionModelManager();
    model.registerContentUnit(hobbit);
    model.registerContentUnit(harryPotter);
    model.registerFriend(new Friend("Bob"));
    model.registerRecordToAFriend(record1, "Bob");
    model.registerRecordToAFriend(record2, "Bob");

    return model;
  }
}