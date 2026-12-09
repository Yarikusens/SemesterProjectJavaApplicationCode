package utils;

import model.*;
import model.Record;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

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

  @Test void creatingBigCollection() throws PersistenceException
  {
    Film film1 = new Film("Interstellar");
    film1.setProductionDate(new Date(26,10,2014));
    film1.setLength(new Time(2,49,3));

    Musical musical1 = new Musical("Lion King", "Roger Allers", new Date(24,6,1994), new ArrayList<Genre>(List.of(Genre.ADVENTURE, Genre.FANTASY)), new Time(1,28,24), "Circle of Life");

    Series series1 = new Series("Rick and Morty");
    series1.setGenres(new ArrayList<Genre>(List.of(Genre.COMEDY, Genre.FANTASY, Genre.ADVENTURE)));
    series1.setProductionDate(new Date(16,1,2019));

    CollectionModel model = new CollectionModelManager();
    model.registerContentUnit(musical1);
    model.registerContentUnit(film1);
    model.registerContentUnit(series1);


    Friend friend1 = new Friend("Lynx");
    Friend friend2 = new Friend("Yaro");
    Friend friend3 = new Friend("Avely");

    model.registerFriend(friend1);
    model.registerFriend(friend2);
    model.registerFriend(friend3);


    Record record1 = new Record("Nice songs!", 8, new Date(3,12,2026), musical1);
    Record record2 = new Record("Rick: Listen, Morty, I hate to break it to you, but what people call \"love\" is just a chemical reaction that compels animals to breed. It hits hard, Morty, then it slowly fades, leaving you stranded in a failing marriage. I did it. Your parents are gonna do it", 10, new Date(11,11,2022), series1);
    Record record3 = new Record("Cool! ", 9, new Date(16, 11, 2025), film1);

    model.registerRecordToAFriend(record1, "Lynx");
    model.registerRecordToAFriend(record2, "Yaro");
    model.registerRecordToAFriend(record3, "Avely");

    JsonFileCollectionPersistence persistence = new JsonFileCollectionPersistence("SemesterProjectJavaApplicationCode/resources/friends/friends.json", "SemesterProjectJavaApplicationCode/resources/contentUnits/contentUnits.json");
    persistence.saveFriendList(model.getCollection().getAllFriends());
    persistence.saveContentUnitList(model.getCollection().getAllContentUnits());

  }
}