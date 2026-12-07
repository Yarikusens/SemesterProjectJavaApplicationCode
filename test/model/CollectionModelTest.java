package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CollectionModelTest
{
  @Test void registerFriendTest()
  {
    CollectionModel model = new CollectionModelManager();

    assertDoesNotThrow(() -> model.registerFriend(new Friend("Yaroslav")));
    assertEquals(new Friend("Yaroslav"), model.getCollection().getAllFriends().getFriend(0));

    assertDoesNotThrow(() -> model.registerFriend(new Friend("Vladislav")));
    assertEquals(new Friend("Vladislav"), model.getCollection().getAllFriends().getFriend(1));
  }

  @Test void registerContentUnit()
  {
    CollectionModel model = new CollectionModelManager();

    assertDoesNotThrow(() -> model.registerContentUnit(new Book("Harry Potter")));
    assertEquals(new Book("Harry Potter"), model.getCollection().getAllContentUnits().getContentUnit(0));

    assertDoesNotThrow(() -> model.registerContentUnit(new Book("Hobbit")));
    assertEquals(new Book("Hobbit"), model.getCollection().getAllContentUnits().getContentUnit(1));
  }

  @Test void registerRecordToAFriendTest()
  {
    CollectionModel model = new CollectionModelManager();
    model.registerFriend(new Friend("Yaroslav"));

    assertDoesNotThrow(() -> model.registerRecordToAFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), "Yaroslav"));
    assertEquals(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), model.getCollection().getAllFriends().getFriend(0).getRecord(0));
  }

  @Test void editFriendTest()
  {
    CollectionModel model = new CollectionModelManager();
    model.registerFriend(new Friend("Yaroslav"));
    model.registerRecordToAFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), "Yaroslav");

    assertDoesNotThrow(() -> model.editFriend(new Friend("Yaroslav"), new Friend("Vladislav")));
    assertEquals("Vladislav", model.getCollection().getAllFriends().getFriend(0).getUsername());
  }

  @Test void editContentUnitTest()
  {
    CollectionModel model = new CollectionModelManager();
    model.registerContentUnit(new Book("Harry Potter"));

    assertDoesNotThrow(() -> model.editContentUnit(new Book("Harry Potter"), new Book("Hobbit")));

    assertEquals("Hobbit", model.getCollection().getAllContentUnits().getContentUnit(0).getTitle());
  }

  @Test void editRecordOnFriend()
  {
    CollectionModel model = new CollectionModelManager();
    model.registerFriend(new Friend("Bob"));
    model.registerRecordToAFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), "Bob");

    assertDoesNotThrow(() -> model.editRecordOnFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")),
        new Record("AMAZING TITLE!", 5, new Date(10,5,2020), new Book("Hobbit")),
        "Bob"));
    assertEquals("AMAZING TITLE!", model.getCollection().getAllFriends().getFriendByName("Bob").getRecord(0).getReview());
  }

  @Test void removeFriendTest()
  {
    CollectionModel model = new CollectionModelManager();

    model.registerFriend(new Friend("Bob"));
    assertEquals(1, model.getCollection().getAllFriends().getSize());

    assertDoesNotThrow(() -> model.removeFriend(new Friend("Bob")));
    assertEquals(0, model.getCollection().getAllFriends().getSize());
  }

  @Test void removeContentUnitTest()
  {
    CollectionModel model = new CollectionModelManager();

    model.registerContentUnit(new Book("Harry Potter"));
    assertEquals(1, model.getCollection().getAllContentUnits().getSize());

    assertDoesNotThrow(() -> model.removeContentUnit(new Book("Harry Potter")));
    assertEquals(0, model.getCollection().getAllContentUnits().getSize());
  }

  @Test void removeRecordOnFriendTest()
  {
    CollectionModel model = new CollectionModelManager();

    model.registerFriend(new Friend("Bob"));
    model.registerRecordToAFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), "Bob");
    assertEquals(1, model.getCollection().getAllFriends().getFriendByName("Bob").getRecords().size());


    assertDoesNotThrow(() -> model.removeRecordOnFriend(new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit")), "Bob"));
    assertEquals(0, model.getCollection().getAllFriends().getFriendByName("Bob").getRecords().size());
  }
}