package view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import model.CollectionModel;

import java.util.Optional;

public class FriendDetailsViewController {
  @FXML private Label headerLabel;
  @FXML private VBox contentVBox;

  private Region root;
  private ViewHandler viewHandler;
  private CollectionModel model;
  private FriendViewState state;
  private String purpose;

  public void init(ViewHandler viewHandler, CollectionModel model, Region root, FriendViewState state, String purpose) {
    this.root = root;
    this.viewHandler = viewHandler;
    this.model = model;
    this.state = state;
    this.purpose = purpose;
    this.reset();
  }

  public void reset(){
    headerLabel.setText(state.getSelectedFriend().getUsername());

    for (int i = 0; i < state.getSelectedFriend().getRecords().size(); i++){
      VBox box = new VBox(10);
      HBox hbox = new HBox(5);

      final int index = i;
      Button remove = new Button("Remove");
      remove.setOnAction(e -> removeRecordPressed(index));
      Button edit = new Button("Edit");
      edit.setOnAction(e -> editRecordPressed(index));
      hbox.setAlignment(Pos.CENTER_RIGHT);
      hbox.getChildren().addAll(edit, remove);

      box.getChildren().addAll(
          new Label(state.getSelectedFriend().getRecord(i).getContentUnit().getTitle()),
          new Text("Rating: " + state.getSelectedFriend().getRecord(i).getRating()),
          new Text("Watch date: " + state.getSelectedFriend().getRecord(i).getWatchDateToString()),
          new Text("Review: " + state.getSelectedFriend().getRecord(i).getReview()),
          hbox
      );
      contentVBox.getChildren().add(box);
    }
  }

  public Region getRoot() {
    return root;
  }

  public void removeFriendPressed(){
    ButtonType removeButton = new ButtonType("Remove", ButtonBar.ButtonData.OK_DONE);
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to remove \""
        + state.getSelectedFriend().getUsername()
        + "\"? They will be permanently deleted.", removeButton, ButtonType.CANCEL);
    alert.setTitle("Confirm removal");
    alert.setHeaderText(null);
    alert.initOwner(root.getScene().getWindow());

    Optional<ButtonType> result = alert.showAndWait();

    if (result.isPresent() && result.get() == removeButton) {
      model.removeFriend(state.getSelectedFriend());
      state.setSelectedFriend(null);
      viewHandler.openView("friendListView");
    }
  }

  public void editUsernamePressed(){
    purpose = "edit";
    FriendViewState friendState = new FriendViewState();
    friendState.setSelectedFriend(state.getSelectedFriend());
    viewHandler.openView("addFriendView");
  }

  public void removeRecordPressed(int index){
    state.getSelectedFriend().getRecords().remove(index);
    reset();
  }

  public void editRecordPressed(int index){
    RecordViewState recordState = new RecordViewState();
    purpose = "edit";
    recordState.setSelectedFriendName(state.getSelectedFriend().getUsername());
    recordState.setSelectedRecord(state.getSelectedFriend().getRecord(index));
    viewHandler.openView("addRecordView");
  }

  public void addRecordPressed(){
    purpose = "add";
    RecordViewState recordstate = new RecordViewState();
    recordstate.setSelectedFriendName(state.getSelectedFriend().getUsername());
    viewHandler.openView("addRecordView");
  }

  public void backPressed(ActionEvent actionEvent) {
    viewHandler.openView("friendListView");
  }

}
