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
  @FXML private TextArea reviewField;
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

    if (purpose.equals("edit"))
    {
      headerLabel.setText("Edit record");
      watchDateField.setText(state.getSelectedRecord().getWatchDateToString());
      ratingField.setText(state.getSelectedRecord().getRatingToString());
      reviewField.setText(state.getSelectedRecord().getReview());
      displayContent.setText(state.getSelectedRecord().getContentUnit().getTitle());
      errorLabel.setText("");

      state.setSelectedContentUnit(state.getSelectedRecord().getContentUnit());
    }
    else if (purpose.equals("contentUnitIsChosenToEdit"))
    {
      watchDateField.setText(state.getEnteredValuesToAdd()[0]);
      ratingField.setText(state.getEnteredValuesToAdd()[1]);
      reviewField.setText(state.getEnteredValuesToAdd()[2]);
      displayContent.setText(state.getSelectedContentUnit().getTitle());
      errorLabel.setText("");
    }
    else if (purpose.equals("contentUnitIsChosenToAdd"))
    {
      watchDateField.setText(state.getEnteredValuesToAdd()[0]);
      ratingField.setText(state.getEnteredValuesToAdd()[1]);
      reviewField.setText(state.getEnteredValuesToAdd()[2]);
      displayContent.setText(state.getSelectedContentUnit().getTitle());
      errorLabel.setText("");
    }
    else
      this.reset();
  }


  public void reset()
  {
    headerLabel.setText("Add content");
    watchDateField.setText("");
    reviewField.setText("");
    ratingField.setText("");
    errorLabel.setText("");
    displayContent.setText("");
    state.setSelectedContentUnit(null);
  }

  public Region getRoot()
  {
    return root;
  }

  public void submitPressed(ActionEvent actionEvent)
  {
    try
    {
      if (ratingField.getText().isBlank() || reviewField.getText().isBlank()
          || watchDateField.getText().isBlank() || state.getSelectedContentUnit() == null)
        throw new IllegalArgumentException("All the fields are mandatory!");
      String review = reviewField.getText();
      int rating = Integer.parseInt(ratingField.getText());
      Date watchDate = getSelectedWatchDate();

      if (purpose.equals("add") || purpose.equals("contentUnitIsChosenToAdd"))
        model.registerRecordToAFriend(new Record(review, rating, watchDate, state.getSelectedContentUnit()), state.getSelectedFriendName());
      else if (purpose.equals("edit") || purpose.equals("contentUnitIsChosenToEdit"))
        model.editRecordOnFriend(state.getSelectedRecord(), new Record(review, rating, watchDate, state.getSelectedContentUnit()), state.getSelectedFriendName());

      this.reset();

      viewHandler.openView("friendDetailsView");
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

  public void addContentPressed(ActionEvent actionEvent)
  {
    state.setEnteredValuesToAdd(new String[] {watchDateField.getText(), ratingField.getText(), reviewField.getText()});
    if (purpose.equals("add") || purpose.equals("contentUnitIsChosenToAdd"))
      viewHandler.openView("contentUnitListView", "chooseContentUnitForRecordToAdd");
    else if (purpose.equals("edit") || purpose.equals("contentUnitIsChosenToEdit"))
      viewHandler.openView("contentUnitListView", "chooseContentUnitForRecordToEdit");
  }

  public void setWatchDateTodayPressed(ActionEvent actionEvent)
  {
    watchDateField.setText(Date.now().toString());
  }
}
