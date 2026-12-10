package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.CollectionModel;
import model.ContentUnit;

public class ContentUnitListViewModel
{
  CollectionModel model;

  private ObservableList<ContentUnitViewModel> list;

  public ContentUnitListViewModel(CollectionModel model)
  {
    this.model = model;
    this.list = FXCollections.observableArrayList();
    update();
  }

  public ObservableList<ContentUnitViewModel> getList()
  {
    return list;
  }

  public void update()
  {
    list.clear();
    for (ContentUnit grade : model.getCollection().getAllContentUnits().getContentUnits())
    {
      list.add(new ContentUnitViewModel(grade));
    }
  }
}
