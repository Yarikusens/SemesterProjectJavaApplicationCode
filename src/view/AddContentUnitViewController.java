package view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import model.*;

import java.util.ArrayList;
import java.util.List;

public class AddContentUnitViewController
{
  @FXML private Label headerLabel;
  @FXML private TextField titleField;
  @FXML private TextField authorField;
  @FXML private TextField productionDateField;
  @FXML private VBox genresGroup;
  @FXML private VBox categoryBox;
  @FXML private ToggleGroup categoryGroup;
  @FXML private RadioButton bookToggle;
  @FXML private RadioButton seriesToggle;
  @FXML private RadioButton filmToggle;
  @FXML private RadioButton musicalToggle;
  @FXML private TextField optionalField1;
  @FXML private Label optionalField1Label;
  @FXML private TextField optionalField2;
  @FXML private Label optionalField2Label;
  @FXML private Label errorLabel;

  private Region root;
  private ViewHandler viewHandler;
  private CollectionModel model;
  private ContentUnitViewState state;
  private String purpose;

  public void init(ViewHandler viewHandler, CollectionModel model, Region root, ContentUnitViewState state, String purpose)
  {
    this.root = root;
    this.viewHandler = viewHandler;
    this.model = model;
    this.state = state;
    this.purpose = purpose;
    this.addListenerForCategories();
    this.reset();
  }

  private void addListenerForCategories() // the first line is done by ai. If you selected a category, proper fields are shown and available to fill
  {
    categoryGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
      if (newToggle instanceof RadioButton rb)
      {
        String category = rb.getText();
        optionalField2Label.setVisible(false);
        optionalField2.setVisible(false);

        optionalField1.setText("");
        optionalField2.setText("");

        switch (category)
        {
          case "Book":
            optionalField1Label.setText("Number of pages: ");
            break;
          case "Series":
            optionalField1Label.setText("Number of seasons: ");
            break;
          case "Film":
            optionalField1Label.setText("Length: ");
            break;
          case "Musical":
            optionalField1Label.setText("Length: ");
            optionalField2Label.setText("Best song: ");
            optionalField2Label.setVisible(true);
            optionalField2.setVisible(true);
            break;
        }
      }
    });
  }

  public void reset()
  {
    headerLabel.setText("Add content");
    titleField.setText("");
    productionDateField.setText("");
    authorField.setText("");
    optionalField1.setText("");
    optionalField1Label.setText("Number of pages: ");
    optionalField2.setText("");
    optionalField2.setVisible(false);
    optionalField2Label.setVisible(false);
    errorLabel.setText("");

    categoryBox.setVisible(true);
    categoryGroup.selectToggle(null);
    bookToggle.setSelected(true);

    for (Node node : genresGroup.getChildren())
      if (node instanceof CheckBox checkBox)
        checkBox.setSelected(false);

    if (purpose.equals("edit"))
    {
      headerLabel.setText("Edit content");
      titleField.setText(state.getSelectedContentUnit().getTitle());
      authorField.setText(state.getSelectedContentUnit().getAuthor());
      productionDateField.setText(state.getSelectedContentUnit().getProductionDateToString());
      categoryBox.setVisible(false);
      List<Genre> unitGenres = state.getSelectedContentUnit().getGenres();
      for (Node node : genresGroup.getChildren())
        if (node instanceof CheckBox checkBox)
        {
          Genre genre = Genre.fromLabel(checkBox.getText());
          checkBox.setSelected(unitGenres != null && unitGenres.contains(genre));
        }
      switch (state.getSelectedContentUnit().getType())
      {
        case "Book":
          bookToggle.setSelected(true);
          optionalField1Label.setText("Number of pages: ");
          optionalField1.setText(((Book) state.getSelectedContentUnit()).getNumberOfPagesToString());
          break;
        case "Series":
          seriesToggle.setSelected(true);
          optionalField1Label.setText("Number of seasons: ");
          optionalField1.setText(((Series) state.getSelectedContentUnit()).getNumberOfSeasonsToString());
          break;
        case "Film":
          filmToggle.setSelected(true);
          optionalField1Label.setText("Length: ");
          optionalField1.setText(((Film) state.getSelectedContentUnit()).getLengthToString());
          break;
        case "Musical":
          musicalToggle.setSelected(true);
          optionalField1Label.setText("Length: ");
          optionalField1.setText(((Musical) state.getSelectedContentUnit()).getLengthToString());
          optionalField2Label.setText("Best song: ");
          optionalField2Label.setVisible(true);
          optionalField2.setText(((Musical) state.getSelectedContentUnit()).getBestSongTitle());
          optionalField2.setVisible(true);
          break;
      }
    }
  }

  public Region getRoot()
  {
    return root;
  }

  public void submitPressed(ActionEvent actionEvent)
  {
    try
    {
      String title = titleField.getText();
      String author = authorField.getText();
      Date productionDate = getSelectedProductionDate();
      ArrayList<Genre> genres = getSelectedGenres();
      ContentUnit contentUnit = null;

      String value = optionalField1.getText();
      switch (getSelectedCategory())
      {
        case "Book":
          int numberOfPages = value.isBlank() || value.equals("Unknown") ? 0 : Integer.parseInt(value);
          contentUnit = new Book(title, author, productionDate, genres, numberOfPages);
          break;
        case "Series":
          int numberOfSeasons = value.isBlank() || value.equals("Unknown") ? 0 : Integer.parseInt(value);
          contentUnit = new Series(title, author, productionDate, genres, numberOfSeasons);
          break;
        case "Film":
          Time length = getSelectedLength();
          contentUnit = new Film(title, author, productionDate, genres, length);
          break;
        case "Musical":
          Time length1 = getSelectedLength();
          String bestSongTitle = optionalField2.getText();
          contentUnit = new Musical(title, author, productionDate, genres, length1, bestSongTitle);
          break;
      }

      if (purpose.equals("add"))
      {
        model.registerContentUnit(contentUnit);
        viewHandler.openView("contentUnitListView");
      }
      else{
        model.editContentUnit(state.getSelectedContentUnit(), contentUnit);
        viewHandler.openView("contentUnitDetailsView");
      }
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
    if (purpose.equals("edit"))
      viewHandler.openView("contentUnitDetailsView");
    else
      viewHandler.openView("contentUnitListView");
  }

  private Date getSelectedProductionDate()
  {
    if (productionDateField.getText() == null || productionDateField.getText().isBlank() || productionDateField.getText().equals("Unknown")) {
      return null;
    }
    String[] numbers = productionDateField.getText().trim().split("\\.");
    if (numbers.length != 3)
      throw new IllegalArgumentException("Invalid production date value! ");
    return new Date(Integer.parseInt(numbers[0]), Integer.parseInt(numbers[1]), Integer.parseInt(numbers[2]));
  }

  private Time getSelectedLength()
  {
    if (optionalField1.getText() == null || optionalField1.getText().isBlank() || optionalField1.getText().equals("Unknown")) {
      return null;
    }
    try
    {
      String[] times = optionalField1.getText().trim().split(":");
      if (times.length == 3)
        return new Time(Integer.parseInt(times[0]), Integer.parseInt(times[1]), Integer.parseInt(times[2]));
      else if (times.length == 2)
        return new Time(Integer.parseInt(times[0]) * 3600 + Integer.parseInt(times[1]) * 60);
    }
    catch(IllegalArgumentException e)
    {
      throw new IllegalArgumentException(e.getMessage());
    }
    throw new IllegalArgumentException("Invalid length value! ");
  }

  private ArrayList<Genre> getSelectedGenres()
  {
    ArrayList<Genre> selectedGenres = new ArrayList<Genre>();
    for (Node node : genresGroup.getChildren())
      if (node instanceof CheckBox checkBox && checkBox.isSelected())
        selectedGenres.add(Genre.fromLabel(checkBox.getText()));
    return selectedGenres;
  }

  private String getSelectedCategory()
  {
    Toggle selected = categoryGroup.getSelectedToggle();
    if (selected instanceof RadioButton radioButton)
      return radioButton.getText();
    return null;
  }
}
