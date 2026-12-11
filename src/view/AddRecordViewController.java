package view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Region;
import javafx.scene.text.Text;
import model.*;
import model.Record;

import java.util.ArrayList;

public class AddRecordViewController
{
  @FXML private TextField watchDateField;
  @FXML private Label headerLabel;
  @FXML private TextField ratingField;
  @FXML private TextField reviewField;
  @FXML private Text displayContent;
  @FXML private Label errorLabel;

  private Region root;
  private ViewHandler viewHandler;
  private CollectionModel model;
  private RecordViewState state;
  private String purpose;

  public void init(ViewHandler viewHandler, CollectionModel model, Region root, RecordViewState state, String purpose)
  {
    this.root = root;
    this.viewHandler = viewHandler;
    this.model = model;
    this.state = state;
    this.purpose = purpose;
    this.reset();

    if (purpose.equals("edit"))
    {
      headerLabel.setText("Edit record");
      watchDateField.setText(state.getSelectedRecord().getWatchDateToString());
      reviewField.setText(state.getSelectedRecord().getReview());
      ratingField.setText(state.getSelectedRecord().getRatingToString());

    }
  }


  public void reset()
  {
    headerLabel.setText("Add content");
    watchDateField.setText("");
    reviewField.setText("");
    ratingField.setText("");
    errorLabel.setText("");
    displayContent.setText("");
  }

  public Region getRoot()
  {
    return root;
  }

  public void submitPressed(ActionEvent actionEvent)
  {
    try
    {
      String review = reviewField.getText();
      int rating = Integer.parseInt(ratingField.getText());
      Date watchDate = getSelectedWatchDate();
      ContentUnit contentUnit = null;

      if (purpose.equals("add"))
        model.registerRecordToAFriend(new Record(review, rating, watchDate, state.getSelectedRecord().getContentUnit()), state.getSelectedFriendName());
      else
        model.editRecordOnFriend(state.getSelectedRecord(), new Record(review, rating, watchDate, state.getSelectedRecord().getContentUnit()), state.getSelectedFriendName());
      viewHandler.openView("FriendsDetailsView");
    }
    catch (NumberFormatException e)
    {
      errorLabel.setText("Invalid number input! ");
    }
    catch (Exception e)
    {
      errorLabel.setText(e.getMessage());
    }
  }

  public void cancelPressed(ActionEvent actionEvent)
  {
    viewHandler.openView("friendDetailsView");
  }

  private Date getSelectedWatchDate()
  {
    if (watchDateField.getText() == null || watchDateField.getText().isBlank()) {
      return null;
    }
    String[] numbers = watchDateField.getText().trim().split("\\.");
    if (numbers.length != 3)
      throw new IllegalArgumentException("Invalid watch date value! ");
    return new Date(Integer.parseInt(numbers[0]), Integer.parseInt(numbers[1]), Integer.parseInt(numbers[2]));
  }

}
