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
import model.ContentUnit;
import model.Friend;

import java.util.Optional;

public class FriendListViewController
{
  @FXML private TextField searchField;
  @FXML private TableView<FriendViewModel> friendTable;
  @FXML private TableColumn<FriendViewModel, String> nameColumn;
  @FXML private TableColumn<FriendViewModel, Number> numberOfContentColumn;
  private Region root;
  private ViewHandler viewHandler;
  private FriendViewState state;
  private CompareFriendsViewState compareFriendsViewState;
  private FriendListViewModel viewModel;
  private String purpose;

  public void init(ViewHandler viewHandler, CollectionModel model, Region root, FriendViewState state, CompareFriendsViewState compareFriendsViewState)
  {
    this.viewHandler = viewHandler;
    this.root = root;
    this.viewModel = new FriendListViewModel(model);
    this.state = state;
    this.compareFriendsViewState = compareFriendsViewState;
    this.purpose = "browse";

    nameColumn.setCellValueFactory(cellData -> cellData.getValue().getName());
    numberOfContentColumn.setCellValueFactory(cellData -> cellData.getValue().getNumberOfContent());
    friendTable.setItems(viewModel.getList());

    friendTable.setRowFactory(tableView -> {
      TableRow<FriendViewModel> row = new TableRow<>();
      row.setOnMouseClicked(event -> {
        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2 && !row.isEmpty())
        {
          this.rowDoubleClicked(row.getItem().getFriend());
        }
      });
      return row;
    });

    this.reset();
  }

  public void setPurpose(String purpose)
  {
    this.purpose = purpose;
    reset();
  }

  private void rowDoubleClicked(Friend friend)
  {
    if (purpose.equals("browse"))
    {
      state.setSelectedFriend(friend);
      viewHandler.openView("friendDetailsView");
    }
    else if (purpose.equals("chooseToCompareWith"))
    {
      if (compareFriendsViewState.getFriend1() == friend)
      {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Alert");
        alert.setHeaderText ("You chose the same friend!");
        alert.showAndWait();
      }
      else
      {
        compareFriendsViewState.setFriend2(friend);
        viewHandler.openView("compareFriendsView");
      }
    }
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

  public void addPressed(ActionEvent actionEvent)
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
