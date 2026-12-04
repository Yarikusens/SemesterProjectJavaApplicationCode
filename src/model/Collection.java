package model;

import java.util.ArrayList;
public class Collection
{
  private FriendList allFriends;
  private ContentUnitList allContentUnits;

  public Collection()
  {
    this.allFriends = new FriendList();
    this.allContentUnits = new ContentUnitList();
  }

  public FriendList getAllFriends()
  {
    return allFriends;
  }

  public ContentUnitList getAllContentUnits()
  {
    return allContentUnits;
  }
}
