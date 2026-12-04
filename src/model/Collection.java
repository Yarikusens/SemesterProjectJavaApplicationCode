package model;

import java.util.ArrayList;
public class Collection
{
  private ArrayList<Friend> allFriends;
  private ArrayList<ContentUnit> allContentUnits;

  public Collection()
  {
    this.allFriends = new ArrayList<Friend>();
    this.allContentUnits = new ArrayList<ContentUnit>();
  }

  public ArrayList<Friend> getAllFriends()
  {
    return allFriends;
  }

  public ArrayList<ContentUnit> getAllContentUnits()
  {
    return allContentUnits;
  }
}
