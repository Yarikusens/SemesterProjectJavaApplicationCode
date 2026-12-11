package view;

import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Collection;
import model.CollectionModel;
import model.Friend;

import java.util.ArrayList;

public class FriendListViewModel
{
  private CollectionModel model;
  private ObservableList<FriendViewModel> list;

  public FriendListViewModel(CollectionModel model)
  {
    this.model= model;
    this.list = FXCollections.observableArrayList();
  }

  public ObservableList<FriendViewModel> getList()
    {
      return list;
    }

    public void update()
    {
        ArrayList<FriendViewModel> newItems = new ArrayList<>();
        for (Friend friend : model.getCollection().getAllFriends().getFriends())
        {
          newItems.add(new FriendViewModel(friend));
        }
        list.setAll(newItems);
    }
}
