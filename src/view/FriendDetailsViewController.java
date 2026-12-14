package view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import model.CollectionModel;
import model.Friend;
import model.Record;

import java.awt.desktop.SystemEventListener;
import java.io.IOException;
import java.util.Optional;

public class FriendDetailsViewController {
  @FXML private Label headerLabel;
  @FXML private VBox contentVBox;

  private Region root;
  private ViewHandler viewHandler;
  private CollectionModel model;
  private FriendViewState friendState;
  private RecordViewState recordState;
  private CompareFriendsViewState compareFriendsViewState;

  public void init(ViewHandler viewHandler, CollectionModel model, Region root, FriendViewState friendState, RecordViewState recordState, CompareFriendsViewState compareFriendsViewState) {
    this.root = root;
    this.viewHandler = viewHandler;
    this.model = model;
    this.friendState = friendState;
    this.recordState = recordState;
    this.compareFriendsViewState = compareFriendsViewState;
    this.reset();
  }

  public void reset(){
    Friend friend = friendState.getSelectedFriend();
    recordState.setSelectedFriendName(friend.getUsername());
    headerLabel.setText(friend.getUsername());

    contentVBox.getChildren().setAll(friend.getRecords().stream().map(this::createRecordNode).toList());
  }

  private Region createRecordNode(Record record) // done by ai for embedded view.
  {
    try
    {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/RecordDetailsView.fxml"));
      Region recordRoot = loader.load();
      RecordViewController controller = loader.getController();
      controller.init(viewHandler, model, recordRoot, recordState, this, record);
      return recordRoot;
    }
    catch (IOException e)
    {
      throw new IllegalStateException("Could not load RecordDetailsView.fxml", e);
    }
  }

  public Region getRoot() {
    return root;
  }

  public void removeFriendPressed(){
    ButtonType removeButton = new ButtonType("Remove", ButtonBar.ButtonData.OK_DONE);
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to remove \""
        + friendState.getSelectedFriend().getUsername()
        + "\"? They will be permanently deleted.", removeButton, ButtonType.CANCEL);
    alert.setTitle("Confirm removal");
    alert.setHeaderText(null);
    alert.initOwner(root.getScene().getWindow());

    Optional<ButtonType> result = alert.showAndWait();

    if (result.isPresent() && result.get() == removeButton) {
      model.removeFriend(friendState.getSelectedFriend());
      friendState.setSelectedFriend(null);
      viewHandler.openView("friendListView", "browse");
    }
  }

  public void editUsernamePressed(){
    FriendViewState friendState = new FriendViewState();
    friendState.setSelectedFriend(friendState.getSelectedFriend());
    viewHandler.openView("addFriendView", "edit");
  }

  public void addRecordPressed(){
    recordState.setSelectedFriendName(friendState.getSelectedFriend().getUsername());
    recordState.setSelectedRecord(null);
    viewHandler.openView("addRecordView", "add");
  }

  public void backPressed(ActionEvent actionEvent) {
    viewHandler.openView("friendListView", "browse");
  }

  public void comparePressed(ActionEvent actionEvent)
  {
    compareFriendsViewState.setFriend1(friendState.getSelectedFriend());
    viewHandler.openView("friendListView", "chooseToCompareWith");
  }
}
