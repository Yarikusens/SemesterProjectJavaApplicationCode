package model;

public interface CollectionModel
{
  void registerFriend(Friend friend);

  void registerContentUnit(ContentUnit contentUnit);

  void registerRecordToAFriend(Record record);

  void editFriend(Friend oldVersion, Friend newVersion);

  void editContentUnit(Record oldVersion, Record newVersion);

  void editRecord(Record oldVersion, Record newVersion);

  void removeFriend(Friend friend);

  void removeContentUnit(ContentUnit contentUnit);

  void removeRecord(Record record);

  Collection getCollection();
}
