package view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Region;
import model.CollectionModel;
import model.Record;

import java.util.Optional;

public class RecordViewController
{
  @FXML private Label titleLabel;
  @FXML private Label ratingLabel;
  @FXML private Label watchDateLabel;
  @FXML private TextArea reviewTextArea;

  private ViewHandler viewHandler;
  private Region root;
  private CollectionModel model;
  private RecordViewState recordViewState;
  private FriendDetailsViewController parentController;
  private Record displayedRecord;

  public void init(ViewHandler viewHandler, CollectionModel model, Region root, RecordViewState recordViewState, FriendDetailsViewController parentController, Record record)
  {
    this.viewHandler = viewHandler;
    this.model = model;
    this.root = root;
    this.recordViewState = recordViewState;
    this.parentController = parentController;
    this.displayedRecord = record;
    this.reset();
  }

  public Region getRoot()
  {
    return root;
  }

  public void reset()
  {
    titleLabel.setText(displayedRecord.getContentUnit().getTitle());
    ratingLabel.setText("Rating: " + displayedRecord.getRatingToString());
    watchDateLabel.setText("Watch date: " + displayedRecord.getWatchDateToString());
    reviewTextArea.setText(displayedRecord.getReview());
  }

  public void editRecordPressed(ActionEvent actionEvent)
  {
    recordViewState.setSelectedRecord(displayedRecord);
    viewHandler.openView("addRecordView", "edit");
  }

  public void removeRecordPressed(ActionEvent actionEvent)
  {
    ButtonType removeButton = new ButtonType("Remove", ButtonBar.ButtonData.OK_DONE);
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to remove "
        + "the record? They will be permanently deleted.", removeButton, ButtonType.CANCEL);
    alert.setTitle("Confirm removal");
    alert.setHeaderText(null);
    alert.initOwner(root.getScene().getWindow());

    Optional<ButtonType> result = alert.showAndWait();

    if (result.isPresent() && result.get() == removeButton)
    {
      model.removeRecordOnFriend(displayedRecord, recordViewState.getSelectedFriendName());
      recordViewState.setSelectedRecord(null);
      parentController.reset();
    }
  }
}
