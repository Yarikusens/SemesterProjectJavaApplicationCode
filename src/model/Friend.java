package model;

import java.util.ArrayList;
import java.util.List;

public class Friend
{
  private String username;
  private ArrayList<Record> records;

  public Friend(String username)
  {
    setUsername(username);
    this.records = new ArrayList<Record>();
  }

  public String getUsername()
  {
    return username;
  }

  public void setUsername(String username)
  {
    if(username==null || username.isBlank())
    {
      throw new IllegalArgumentException("Name can not be null or blank");
    }
    this.username = username;
  }

  public List<Record> getRecords()
  {
    return List.copyOf(records);
  }

  public Record getRecord(int index)
  {
    if (index < 0)
      throw new IllegalArgumentException("Index cannot be negative!");
    if (index > records.size() - 1)
      throw new IllegalArgumentException("Index cannot be higher than the size of list!");
    return records.get(index);
  }

  public void addRecord(Record record)
  {
    if(record==null){
      throw new IllegalArgumentException("Record cannot be null!");
    }
    records.add(record);
    record.getContentUnit().addRating(record.getRating());
  }

  public void editRecord(Record oldVersion, Record newVersion)
  {
    if (oldVersion == null)
      throw new IllegalArgumentException("OldVersion cannot be null!");

    for (Record recordInList : records)
      if (recordInList.equals(oldVersion))
      {
        recordInList.edit(newVersion);
        return;
      }
    throw new IllegalArgumentException("OldVersion has not been found!");
  }

  public void removeRecord(Record record)
  {
    if(record==null){
      throw new IllegalArgumentException("Record cannot be null!");
    }
    records.remove(record);
    record.getContentUnit().removeRating(record.getRating());
  }

  public void edit(Friend newVersion){
    if(newVersion==null){
      throw new IllegalArgumentException("newVersion cannot be null.");
    }
    setUsername(newVersion.getUsername());
  }

  @Override
  public boolean equals(Object obj)
  {
    if (obj instanceof Friend other)
      return this.username.equals(other.username) && this.records.equals(other.records);
    return false;
  }
}
