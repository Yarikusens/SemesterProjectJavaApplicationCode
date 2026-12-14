package model;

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

  public void setAllFriends(FriendList friendList)
  {
    this.allFriends = friendList;
  }

  public void setAllContentUnits(ContentUnitList contentUnitList)
  {
    this.allContentUnits = contentUnitList;
    
    // To avoid copies of contentUnits given by saved records and contentUnitList
    for (Friend friend : allFriends.getFriends())
      for (Record record : friend.getRecords())
        for (ContentUnit contentUnit : allContentUnits.getContentUnits())
          if (record.getContentUnit().equals(contentUnit))
          {
            record.setContentUnit(contentUnit);
            break;
          }
  }
}
