package view;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Region;
import model.Record;

public class RecordComparedViewController
{
  @FXML private Label titleLabel;
  @FXML private Label ratingLabel;
  @FXML private Label watchDateLabel;
  @FXML private TextArea reviewTextArea;

  private Region root;
  private Record displayedRecord;

  public void init(Region root, Record record)
  {
    this.root = root;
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
}
