package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.CollectionModel;
import model.ContentUnit;

import java.util.ArrayList;

public class ContentUnitListViewModel
{
  private CollectionModel model;

  private ObservableList<ContentUnitViewModel> displayedList;
  private ArrayList<ContentUnit> listOfAll;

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
    displayedList.clear();
    for (ContentUnit contentUnit : listOfAll)
    {
      displayedList.add(new ContentUnitViewModel(contentUnit));
    }
  }

  public void searchAfter(String prompt)
  {
    displayedList.clear();
    for (ContentUnit contentUnit : listOfAll)
    {
      if (contentUnit.getTitle().contains(prompt))
        displayedList.add(new ContentUnitViewModel(contentUnit));
    }
  }
}
