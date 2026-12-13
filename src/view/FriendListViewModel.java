package view;

import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Collection;
import model.CollectionModel;
import model.ContentUnit;
import model.Friend;

import java.util.ArrayList;

public class FriendListViewModel
{
  private CollectionModel model;
  private ObservableList<FriendViewModel> displayedList;
  private ArrayList<Friend> listOfAll;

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
    displayedList.clear();
    for (Friend friend : listOfAll)
    {
      if (friend.getUsername().contains(prompt))
        displayedList.add(new FriendViewModel(friend));
    }
  }
}
