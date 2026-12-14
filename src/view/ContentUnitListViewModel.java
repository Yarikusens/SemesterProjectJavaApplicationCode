package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.CollectionModel;
import model.ContentUnit;
import model.Friend;

import java.util.ArrayList;
import java.util.List;

public class ContentUnitListViewModel
{
  private CollectionModel model;

  private ObservableList<ContentUnitViewModel> displayedList;
  private List<ContentUnit> listOfAll;

  public ContentUnitListViewModel(CollectionModel model)
  {
    this.model = model;
    this.displayedList = FXCollections.observableArrayList();
    this.listOfAll = model.getCollection().getAllContentUnits().getContentUnits();
    update();
  }

  public ObservableList<ContentUnitViewModel> getList()
  {
    return displayedList;
  }

  public void update()
  {
    ArrayList<ContentUnitViewModel> newItems = new ArrayList<>();
    for (ContentUnit contentUnit : model.getCollection().getAllContentUnits().getContentUnits())
    {
      newItems.add(new ContentUnitViewModel(contentUnit));
    }
    displayedList.setAll(newItems);
  }

  public void searchAfter(String prompt)
  {
    ArrayList<ContentUnitViewModel> newItems = new ArrayList<>();
    for (ContentUnit contentUnit : model.getCollection().getAllContentUnits().getContentUnits())
    {
      if (contentUnit.getTitle().contains(prompt))
        newItems.add(new ContentUnitViewModel(contentUnit));
    }
    displayedList.setAll(newItems);
  }
}
