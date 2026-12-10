package view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Region;
import model.CollectionModel;

public class ContentListViewController
{
  @FXML private TableView<ContentUnitViewModel> contentTable;
  @FXML private TableColumn<ContentUnitViewModel, String> titleColumn;
  @FXML private TableColumn<ContentUnitViewModel, String> categoryColumn;
  @FXML private TableColumn<ContentUnitViewModel, String> genresColumn;
  @FXML private TableColumn<ContentUnitViewModel, String> averageRatingColumn;
  @FXML private Label errorLabel;

  private Region root;
  private ViewHandler viewHandler;
  private ContentUnitListViewModel viewModel;
  private ContentUnitViewState state;

  public void init(ViewHandler viewHandler, CollectionModel model, Region root, ContentUnitViewState state)
  {
    this.viewHandler = viewHandler;
    this.root = root;
    this.viewModel = new ContentUnitListViewModel(model);
    this.state = state;
    titleColumn.setCellValueFactory(cellData -> cellData.getValue().getTitle());
    categoryColumn.setCellValueFactory(cellData -> cellData.getValue().getCategory());
    genresColumn.setCellValueFactory(cellData -> cellData.getValue().getGenres());
    averageRatingColumn.setCellValueFactory(cellData -> cellData.getValue().getAverageRating());
    contentTable.setItems(viewModel.getList());
    this.addListenerForRowItems();
    this.reset();
  }

  private void addListenerForRowItems() // done by ai. If you double click a content unit in the list, its detailsView is opened
  {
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

  public void reset()
  {
    errorLabel.setText("");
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
}
