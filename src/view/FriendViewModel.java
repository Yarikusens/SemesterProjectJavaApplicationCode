package view;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import model.Friend;

public class FriendViewModel
{
  private Friend friend;
  private StringProperty name;
  private IntegerProperty numberOfContent;

  public FriendViewModel(Friend friend)
  {
    this.friend = friend;
    this.name = new SimpleStringProperty(friend.getUsername());
    this.numberOfContent = new SimpleIntegerProperty(friend.getRecords().size());
  }

  public StringProperty getName()
  {
    return name;
  }

  public IntegerProperty getNumberOfContent()
  {
    return numberOfContent;
  }

  public Friend getFriend()
  {
    return friend;
  }

  public void setFriend(Friend friend)
  {
    this.friend = friend;
  }
}
