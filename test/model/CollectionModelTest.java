package model;

import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class CollectionModelTest
{
  @Test void registerFriendTest()
  {
    CollectionModel model = new CollectionModelManager(null, null);

    assertDoesNotThrow(() -> model.registerFriend(new Friend("Yaroslav")));
    assertEquals(new Friend("Yaroslav"), model.getCollection().getAllFriends().getFriend(0));

    assertDoesNotThrow(() -> model.registerFriend(new Friend("Vladislav")));
    assertEquals(new Friend("Vladislav"), model.getCollection().getAllFriends().getFriend(1));
  }

  @Test void registerContentUnit()
  {
    CollectionModel model = new CollectionModelManager(null, null);

    assertDoesNotThrow(() -> model.registerContentUnit(new Book("Harry Potter")));
    assertEquals(new Book("Harry Potter"), model.getCollection().getAllContentUnits().getContentUnit(0));

    assertDoesNotThrow(() -> model.registerContentUnit(new Book("Hobbit")));
    assertEquals(new Book("Hobbit"), model.getCollection().getAllContentUnits().getContentUnit(1));
  }

  @Test void registerRecordToAFriendTest()
  {
    CollectionModel model = new CollectionModelManager(null, null);
    model.registerFriend(new Friend("Yaroslav"));

    assertDoesNotThrow(() -> model.registerRecordToAFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), "Yaroslav"));
    assertEquals(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), model.getCollection().getAllFriends().getFriend(0).getRecord(0));
  }

  @Test void editFriendTest()
  {
    CollectionModel model = new CollectionModelManager(null, null);
    model.registerFriend(new Friend("Yaroslav"));
    model.registerRecordToAFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), "Yaroslav");

    assertDoesNotThrow(() -> model.editFriend(new Friend("Yaroslav"), new Friend("Vladislav")));
    assertEquals("Vladislav", model.getCollection().getAllFriends().getFriend(0).getUsername());
  }

  @Test void editContentUnitTest()
  {
    CollectionModel model = new CollectionModelManager(null, null);
    model.registerContentUnit(new Book("Harry Potter"));

    assertDoesNotThrow(() -> model.editContentUnit(new Book("Harry Potter"), new Book("Hobbit")));

    assertEquals("Hobbit", model.getCollection().getAllContentUnits().getContentUnit(0).getTitle());
  }

  @Test void editRecordOnFriend()
  {
    CollectionModel model = new CollectionModelManager(null, null);
    model.registerFriend(new Friend("Bob"));
    model.registerRecordToAFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), "Bob");

    assertDoesNotThrow(() -> model.editRecordOnFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")),
        new Record("AMAZING TITLE!", 5, new Date(10,5,2020), new Book("Hobbit")),
        "Bob"));
    assertEquals("AMAZING TITLE!", model.getCollection().getAllFriends().getFriendByName("Bob").getRecord(0).getReview());
  }

  @Test void removeFriendTest()
  {
    CollectionModel model = new CollectionModelManager(null, null);

    model.registerFriend(new Friend("Bob"));
    assertEquals(1, model.getCollection().getAllFriends().getSize());

    assertDoesNotThrow(() -> model.removeFriend(new Friend("Bob")));
    assertEquals(0, model.getCollection().getAllFriends().getSize());
  }

  @Test void removeContentUnitTest()
  {
    CollectionModel model = new CollectionModelManager(null, null);

    model.registerContentUnit(new Book("Harry Potter"));
    assertEquals(1, model.getCollection().getAllContentUnits().getSize());

    assertDoesNotThrow(() -> model.removeContentUnit(new Book("Harry Potter")));
    assertEquals(0, model.getCollection().getAllContentUnits().getSize());

    model.registerContentUnit(new Book("Hobbit"));
    model.registerFriend(new Friend("Bob"));
    model.registerRecordToAFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), "Bob");
    assertThrows(IllegalArgumentException.class, () -> model.removeContentUnit(new Book("Hobbit")));
  }

  @Test void removeRecordOnFriendTest()
  {
    CollectionModel model = new CollectionModelManager(null, null);

    model.registerFriend(new Friend("Bob"));
    model.registerRecordToAFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), "Bob");
    assertEquals(1, model.getCollection().getAllFriends().getFriendByName("Bob").getRecords().size());


    assertDoesNotThrow(() -> model.removeRecordOnFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), "Bob"));
    assertEquals(0, model.getCollection().getAllFriends().getFriendByName("Bob").getRecords().size());
  }

  @Test void persistenceTest() throws IOException
  {
    new FileWriter("SemesterProjectJavaApplicationCode/test/model/resources/friends.json", false).close(); // clears saved data from the files
    new FileWriter("SemesterProjectJavaApplicationCode/test/model/resources/contentUnits.json", false).close(); // clears saved data from the files

    CollectionModel model = new CollectionModelManager("SemesterProjectJavaApplicationCode/test/model/resources/friends.json", "SemesterProjectJavaApplicationCode/test/model/resources/contentUnits.json");

    ContentUnit hobbit = new Book("Hobbit");
    ContentUnit harryPotter = new Book("Harry Potter");
    Record record1 = new Record("Nice songs!", 5,new Date(10, 5, 2020), hobbit);
    Record record2 = new Record("Nice title!", 10, new Date(12, 11, 2021), harryPotter);

    model.registerContentUnit(hobbit);
    model.registerContentUnit(harryPotter);
    model.registerFriend(new Friend("Bob"));
    model.registerRecordToAFriend(record1, "Bob");
    model.registerRecordToAFriend(record2, "Bob");

    model.saveData();

    CollectionModel loadedModel = new CollectionModelManager("SemesterProjectJavaApplicationCode/test/model/resources/friends.json", "SemesterProjectJavaApplicationCode/test/model/resources/contentUnits.json");

    assertTrue(loadedModel.getCollection().getAllFriends().getFriendByName("Bob").getRecord(0).getContentUnit() ==
        loadedModel.getCollection().getAllContentUnits().getContentUnit(0));
  }
}