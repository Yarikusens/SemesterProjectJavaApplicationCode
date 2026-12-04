package model;

public interface CollectionModel
{
  void registerFriend(Friend friend);

  void registerContentUnit(ContentUnit contentUnit);

  void registerRecordToAFriend(Record record, Friend friend);

  void editFriend(Friend oldVersion, Friend newVersion);

  void editContentUnit(ContentUnit oldVersion, ContentUnit newVersion);

  void editRecord(Record oldVersion, Record newVersion);

  void removeFriend(Friend friend);

  void removeContentUnit(ContentUnit contentUnit);

  void removeRecord(Record record, Friend friend);

  Collection getCollection();
}
