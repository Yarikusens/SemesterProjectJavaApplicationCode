package model;

import java.util.ArrayList;

public interface CollectionModel
{
  void registerFriend(Friend friend);

  void registerContentUnit(ContentUnit contentUnit);

  void registerRecordToAFriend(Record record, String friendName);

  void editFriend(Friend oldVersion, Friend newVersion);

  void editContentUnit(ContentUnit oldVersion, ContentUnit newVersion);

  void editRecordOnFriend(Record oldVersion, Record newVersion, String friendName);

  void removeFriend(Friend friend);

  void removeContentUnit(ContentUnit contentUnit);

  void removeRecordOnFriend(Record record, String friendName);

  Collection getCollection();
}
