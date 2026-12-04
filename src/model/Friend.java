package model;

import java.lang.reflect.Array;
import java.util.ArrayList;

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

  public ArrayList<Record> getRecord()
  {
    return records;
  }

  public void addRecord(Record record)
  {
    if(record==null){
      throw new IllegalArgumentException("Record cannot be null!");
    }
    records.add(record);
  }

  public void removeRecord(Record record)
  {
    if(record==null){
      throw new IllegalArgumentException("Record cannot be null!");
    }
    records.remove(record);
  }

  public void editFriend(Friend newVersion){
    if(newVersion==null){
      throw new IllegalArgumentException("newVersion cannot be null.");
    }
    setUsername(newVersion.getUsername());
  }
}
