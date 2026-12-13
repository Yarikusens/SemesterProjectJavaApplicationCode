package view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import model.*;

import java.util.Optional;

public class ContentUnitDetailsViewController
{
  @FXML private Label titleLabel;
  @FXML private Label authorLabel;
  @FXML private Label averageRatingLabel;
  @FXML private Label genresLabel;
  @FXML private Label categoryLabel;
  @FXML private Label dateOfProductionLabel;
  @FXML private Label optionalFieldLabel1;
  @FXML private Label optionalFieldLabel2;
  @FXML private Label errorLabel;

  private Region root;
  private ViewHandler viewHandler;
  private CollectionModel model;
  private ContentUnitViewState contentUnitViewState;

  public void init(ViewHandler viewHandler, CollectionModel model, Region root, ContentUnitViewState contentUnitViewState)
  {
    this.viewHandler = viewHandler;
    this.model = model;
    this.root = root;
    this.contentUnitViewState = contentUnitViewState;
    this.reset();
  }

  public Region getRoot()
  {
    return root;
  }

  public void reset()
  {
    titleLabel.setText(contentUnitViewState.getSelectedContentUnit().getTitle());
    authorLabel.setText("Author: " + contentUnitViewState.getSelectedContentUnit().getAuthor());
    averageRatingLabel.setText("Average rating: " + contentUnitViewState.getSelectedContentUnit().getAverageRatingToString());
    genresLabel.setText("Genres: " + contentUnitViewState.getSelectedContentUnit().getGenresToString());
    categoryLabel.setText("Category: " + contentUnitViewState.getSelectedContentUnit().getType());
    dateOfProductionLabel.setText("Date of production: " + contentUnitViewState.getSelectedContentUnit().getProductionDateToString());
    switch (contentUnitViewState.getSelectedContentUnit().getType())
    {
      case "Book":
        optionalFieldLabel1.setText("Number of pages: " + ((Book)contentUnitViewState.getSelectedContentUnit()).getNumberOfPagesToString());
        optionalFieldLabel2.setVisible(false);
        break;
      case "Series":
        optionalFieldLabel1.setText("Number of seasons: " + ((Series)contentUnitViewState.getSelectedContentUnit()).getNumberOfSeasonsToString());
        optionalFieldLabel2.setVisible(false);
        break;
      case "Film":
        optionalFieldLabel1.setText("Length: " + ((Film)contentUnitViewState.getSelectedContentUnit()).getLengthToString());
        optionalFieldLabel2.setVisible(false);
        break;
      case "Musical":
        optionalFieldLabel2.setVisible(true);
        optionalFieldLabel1.setText("Length: " + ((Musical)contentUnitViewState.getSelectedContentUnit()).getLengthToString());
        optionalFieldLabel2.setText("Best song: " + ((Musical)contentUnitViewState.getSelectedContentUnit()).getBestSongTitle());
        break;
    }
    errorLabel.setText("");
  }

  public void backPressed(ActionEvent actionEvent)
  {
    viewHandler.openView("contentUnitListView");
  }

  public void removePressed(ActionEvent actionEvent) // alert was done by ai
  {
    ButtonType removeButton = new ButtonType("Remove", ButtonBar.ButtonData.OK_DONE);
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to remove \""
        + contentUnitViewState.getSelectedContentUnit().getTitle()
        + "\"? It will be permanently deleted.", removeButton, ButtonType.CANCEL);
    alert.setTitle("Confirm removal");
    alert.setHeaderText(null);
    alert.initOwner(root.getScene().getWindow());

    Optional<ButtonType> result = alert.showAndWait();

    if (result.isPresent() && result.get() == removeButton)
    {
      try
      {
        model.removeContentUnit(contentUnitViewState.getSelectedContentUnit());
        contentUnitViewState.setSelectedContentUnit(null);
        viewHandler.openView("contentUnitListView");
      }
      catch (Exception exception)
      {
        errorLabel.setText(exception.getMessage());
      }
    }
  }

  public void editPressed(ActionEvent actionEvent)
  {
    viewHandler.openView("addContentUnitView", "edit");
  }
}
