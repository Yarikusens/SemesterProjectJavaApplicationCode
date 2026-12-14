package view;

import model.Friend;

public class CompareFriendsViewState
{
  private Friend friend1;
  private Friend friend2;

  public CompareFriendsViewState()
  {
    this.friend1 = null;
    this.friend2 = null;
  }

  public void setFriend1(Friend friend1)
  {
    this.friend1 = friend1;
  }

  public void setFriend2(Friend friend2)
  {
    this.friend2 = friend2;
  }

  public Friend getFriend1()
  {
    return friend1;
  }

  public Friend getFriend2()
  {
    return friend2;
  }
}
