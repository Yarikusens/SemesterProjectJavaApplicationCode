package model;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Friend
{
  private String username;
  private ArrayList<Record> record = new ArrayList<>();

  public Friend(String username, ArrayList<Record> record)
  {
    setUsername(username);
    this.record = record;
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
    return record;
  }

  public void addRecord(Record records)
  {
    record.add(records);
  }

  public void removeRecord(Record records){
    record.remove(records);
  }

  public void editFriend(Friend newVersion){
    if(newVersion==null){
      throw new IllegalArgumentException("newVersion cannot be null.");
    }
    setUsername(newVersion.getUsername());
  }
}
