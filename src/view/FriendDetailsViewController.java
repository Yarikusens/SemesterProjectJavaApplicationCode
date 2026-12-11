package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Region;
import model.Collection;
import model.CollectionModel;
import model.Record;

import java.util.Optional;

public class FriendDetailsViewController
{
  @FXML private Label usernameField;
  @FXML private TableView<ContentUnitViewModel> contentUnitsTable;
  @FXML private TableColumn<ContentUnitViewModel, String> titleColumn;
  @FXML private TableColumn<ContentUnitViewModel, String> categoryColumn;
  @FXML private TableColumn<ContentUnitViewModel, String> genresColumn;

  private Region root;
  private ViewHandler viewHandler;
  private CollectionModel model;
  private FriendViewState state;
  private ObservableList<ContentUnitViewModel> list;

  public void init(ViewHandler viewHandler, CollectionModel model, Region root,
      FriendViewState state)
  {
    this.viewHandler = viewHandler;
    this.model = model;
    this.root = root;
    this.state = state;
    this.list = FXCollections.observableArrayList();
    titleColumn.setCellValueFactory(cellData -> cellData.getValue().getTitle());
    categoryColumn.setCellValueFactory(
        cellData -> cellData.getValue().getCategory());
    genresColumn.setCellValueFactory(
        cellData -> cellData.getValue().getGenres());
    contentUnitsTable.setItems(list);
    this.reset();
  }

  public void reset()
  {
    usernameField.setText(state.getSelectedFriend().getUsername());
    list.clear();
    for (Record record : state.getSelectedFriend().getRecords())
    {
      list.add(new ContentUnitViewModel(record.getContentUnit()));
    }
  }

  public Region getRoot()
  {
    return root;
  }

  public void backPressed(ActionEvent actionEvent)
  {
    viewHandler.openView("friendListView");
  }

  public void removeFriend(ActionEvent actionEvent)
  {
    ButtonType removeButton = new ButtonType("Remove", ButtonBar.ButtonData.OK_DONE);
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to remove \""
        + state.getSelectedFriend().getUsername()
        + "\"? Their records will be permanently deleted.", removeButton, ButtonType.CANCEL);
    alert.setTitle("Confirm removal");
    alert.setHeaderText(null);
    alert.initOwner(root.getScene().getWindow());

    Optional<ButtonType> result = alert.showAndWait();

    if (result.isPresent() && result.get() == removeButton)
    {
      model.removeFriend(state.getSelectedFriend());
      state.setSelectedFriend(null);
      viewHandler.openView("friendListView");
    }
  }

  public void editFriendPressed(ActionEvent actionEvent)
  {
    viewHandler.openView("addFriendView", "edit");
  }
}
