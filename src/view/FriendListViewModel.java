package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.CollectionModel;
import model.ContentUnit;
import model.Friend;

import java.util.ArrayList;
import java.util.List;

public class FriendListViewModel
{
  private CollectionModel model;
  private ObservableList<FriendViewModel> displayedList;
  private List<Friend> listOfAll;

  public FriendListViewModel(CollectionModel model)
  {
    this.model= model;
    this.displayedList = FXCollections.observableArrayList();
    this.listOfAll = model.getCollection().getAllFriends().getFriends();
  }

  public ObservableList<FriendViewModel> getList()
    {
      return displayedList;
    }

  public void update()
  {
    ArrayList<FriendViewModel> newItems = new ArrayList<>();
      for (Friend friend : model.getCollection().getAllFriends().getFriends())
      {
        newItems.add(new FriendViewModel(friend));
      }
    displayedList.setAll(newItems);
  }

  public void searchAfter(String prompt)
  {
    ArrayList<FriendViewModel> newItems = new ArrayList<>();
    for (Friend friend : model.getCollection().getAllFriends().getFriends())
    {
      if (friend.getUsername().contains(prompt))
        newItems.add(new FriendViewModel(friend));
    }
    displayedList.setAll(newItems);
  }
}
