package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Region;
import model.CollectionModel;
import model.Friend;

public class FriendListViewController
{
  @FXML private TableView<FriendViewModel> friendTable;
  @FXML private TableColumn<FriendViewModel, String> nameColumn;
  @FXML private TableColumn<FriendViewModel, Number> numberOfContentColumn;
  @FXML private TextField searchField;
  @FXML private Label errorLabel;

  private Region root;
  private ViewHandler viewHandler;
  private CollectionModel model;
  private FriendViewState state;
  private ObservableList<FriendViewModel> list;


  public void init(ViewHandler viewHandler, CollectionModel model, Region root, FriendViewState state )
  {
    this.viewHandler = viewHandler;
    this.model = model;
    this.root = root;
    this.state = state;
    this.list = FXCollections.observableArrayList();
    nameColumn.setCellValueFactory(cellData -> cellData.getValue().getName());
    numberOfContentColumn.setCellValueFactory(cellData -> cellData.getValue().getNumberOfContent());
    friendTable.setItems(list);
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
  errorLabel.setText("");
  list.clear();
  for (Friend friend : model.getCollection().getAllFriends().getFriends())
  {
    list.add(new FriendViewModel(friend));
  }
}

  public Region getRoot()
  {
    return root;
  }

  public void addPressed()
  {
    viewHandler.openView("addFriendView", "add");
  }
}
