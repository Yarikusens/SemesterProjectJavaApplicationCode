package view;

import model.Friend;

public class FriendViewState {
  private Friend selectedFriend;

  public FriendViewState() {
    this.selectedFriend = null;
  }

  public void setSelectedFriend(Friend friend) {
    this.selectedFriend = friend;
  }

  public Friend getSelectedFriend(){
    return selectedFriend;
  }
}
