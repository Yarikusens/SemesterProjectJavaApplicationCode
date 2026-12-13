package view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Region;
import model.CollectionModel;
import model.ContentUnit;
import model.Record;

public class ContentListViewController
{
  @FXML private TextField searchField;
  @FXML private TableView<ContentUnitViewModel> contentTable;
  @FXML private TableColumn<ContentUnitViewModel, String> titleColumn;
  @FXML private TableColumn<ContentUnitViewModel, String> categoryColumn;
  @FXML private TableColumn<ContentUnitViewModel, String> genresColumn;
  @FXML private TableColumn<ContentUnitViewModel, String> averageRatingColumn;

  private Region root;
  private ViewHandler viewHandler;
  private ContentUnitListViewModel viewModel;
  private ContentUnitViewState state;
  private RecordViewState recordViewState;
  private String purpose;

  public void init(ViewHandler viewHandler, CollectionModel model, Region root,
      ContentUnitViewState state, RecordViewState recordViewState)
  {
    this.viewHandler = viewHandler;
    this.root = root;
    this.viewModel = new ContentUnitListViewModel(model);
    this.state = state;
    this.recordViewState = recordViewState;
    this.purpose = "browse";

    titleColumn.setCellValueFactory(cellData -> cellData.getValue().getTitle());
    categoryColumn.setCellValueFactory(cellData -> cellData.getValue().getCategory());
    genresColumn.setCellValueFactory(cellData -> cellData.getValue().getGenres());
    averageRatingColumn.setCellValueFactory(cellData -> cellData.getValue().getAverageRating());
    contentTable.setItems(viewModel.getList());

    contentTable.setRowFactory(tableView -> {
      TableRow<ContentUnitViewModel> row = new TableRow<>();
      row.setOnMouseClicked(event -> {
        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2 && !row.isEmpty())
        {
          this.rowDoubleClicked(row.getItem().getContentUnit());
        }
      });
      return row;
    });

    reset();
  }

  public void setPurpose(String purpose)
  {
    this.purpose = purpose;
    reset();
  }

  private void rowDoubleClicked(ContentUnit contentUnit)
  {
    switch (purpose)
    {
      case "chooseContentUnitForRecordToAdd" ->
      {
        recordViewState.setSelectedContentUnit(contentUnit);
        viewHandler.openView("addRecordView", "contentUnitIsChosenToAdd");
      }
      case "chooseContentUnitForRecordToEdit" ->
      {
        recordViewState.setSelectedContentUnit(contentUnit);
        viewHandler.openView("addRecordView", "contentUnitIsChosenToEdit");
      }
      default ->
      {
        state.setSelectedContentUnit(contentUnit);
        viewHandler.openView("contentUnitDetailsView");
      }
    }
  }

  private void addListenerToOpenDetails() // done by ai. If you double click a content unit in the list, its detailsView is opened
  {
    removeListener();
    contentTable.setRowFactory(tableView -> {
      TableRow<ContentUnitViewModel> row = new TableRow<>();
      row.setOnMouseClicked(event -> {
        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2 && !row.isEmpty())
        {
          state.setSelectedContentUnit(row.getItem().getContentUnit());
          viewHandler.openView("contentUnitDetailsView");
        }
      });
      return row;
    });
  }

  private void addListenerToChooseForRecord() // done by ai. If you double click a content unit in the list, it is chosen for adding record
  {
    removeListener();
    contentTable.setRowFactory(tableView -> {
      TableRow<ContentUnitViewModel> row = new TableRow<>();
      row.setOnMouseClicked(event -> {
        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2 && !row.isEmpty())
        {
          recordViewState.setSelectedContentUnit(row.getItem().getContentUnit());
          if (purpose.equals("chooseContentUnitForRecordToAdd"))
            viewHandler.openView("addRecordView", "contentUnitIsChosenToAdd");
          else if (purpose.equals("chooseContentUnitForRecordToEdit"))
            viewHandler.openView("addRecordView", "contentUnitIsChosenToEdit");
        }
      });
      return row;
    });
  }

  private void removeListener()
  {
    contentTable.setRowFactory(null);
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
    viewHandler.openView("addContentUnitView", "add");
  }

  public void friendListPressed(MouseEvent mouseEvent)
  {
    viewHandler.openView("friendListView");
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
