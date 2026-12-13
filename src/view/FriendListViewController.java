package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Region;
import model.CollectionModel;
import model.Friend;

public class FriendListViewController
{
  @FXML private TextField searchField;
  @FXML private TableView<FriendViewModel> friendTable;
  @FXML private TableColumn<FriendViewModel, String> nameColumn;
  @FXML private TableColumn<FriendViewModel, Number> numberOfContentColumn;
  private Region root;
  private ViewHandler viewHandler;
  private CollectionModel model;
  private FriendViewState state;
  private FriendListViewModel viewModel;

  public void init(ViewHandler viewHandler, CollectionModel model, Region root, FriendViewState state )
  {
    this.viewHandler = viewHandler;
    this.model = model;
    this.root = root;
    this.viewModel = new FriendListViewModel(model);
    this.state = state;
    nameColumn.setCellValueFactory(cellData -> cellData.getValue().getName());
    numberOfContentColumn.setCellValueFactory(cellData -> cellData.getValue().getNumberOfContent());
    friendTable.setItems(viewModel.getList());
    this.addListenerForRowItems();
    this.reset();
  }

  private void addListenerForRowItems()
  {
    friendTable.setRowFactory(tableView -> {
      TableRow<FriendViewModel> row = new TableRow<>();
      row.setOnMouseClicked(event -> {
        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2 && !row.isEmpty())
        {
          state.setSelectedFriend(row.getItem().getFriend());
          viewHandler.openView("friendDetailsView");
        }
      });
      return row;
    });
  }

public void reset()
{
  searchField.setText("");
  viewModel.update();
}

  public Region getRoot()
  {
    return root;
  }

  public void addPressed()
  {
    viewHandler.openView("addFriendView", "add");
  }

  public void contentListPressed(MouseEvent mouseEvent)
  {
    viewHandler.openView("contentUnitListView");
  }

  public void searchPressed(ActionEvent actionEvent)
  {
    String prompt = searchField.getText();
    if (!(prompt.isBlank()))
      viewModel.searchAfter(prompt);
    else
      viewModel.update();
  }
}
