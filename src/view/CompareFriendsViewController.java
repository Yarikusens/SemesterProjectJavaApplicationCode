package view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import model.Friend;
import model.Record;

import java.io.IOException;

public class CompareFriendsViewController
{
  @FXML private Label name1Label;
  @FXML private Label name2Label;
  @FXML private VBox contentVBox1;
  @FXML private VBox contentVBox2;

  private Region root;
  private ViewHandler viewHandler;
  private CompareFriendsViewState state;

  public void init(ViewHandler viewHandler, Region root, CompareFriendsViewState state)
  {
    this.root = root;
    this.viewHandler = viewHandler;
    this.state = state;
    this.reset();
  }

  public void reset(){
    Friend friend1 = state.getFriend1();
    Friend friend2 = state.getFriend2();

    name1Label.setText(friend1.getUsername());
    name2Label.setText(friend2.getUsername());

    contentVBox1.getChildren().clear();
    contentVBox2.getChildren().clear();

    for (Record record1 : friend1.getRecords())
      for (Record record2 : friend2.getRecords())
      {
        if (record1.getContentUnit().equals(record2.getContentUnit()))
        {
          contentVBox1.getChildren().add(createRecordNode(record1));
          contentVBox2.getChildren().add(createRecordNode(record2));
        }
      }
  }

  public Region getRoot()
  {
    return root;
  }

  private Region createRecordNode(Record record) // done by ai for embedded view.
  {
    try
    {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/RecordComparedView.fxml"));
      Region recordRoot = loader.load();
      RecordComparedViewController controller = loader.getController();
      controller.init(recordRoot, record);
      return recordRoot;
    }
    catch (IOException e)
    {
      throw new IllegalStateException("Could not load RecordComparedView.fxml", e);
    }
  }

  public void backPressed(ActionEvent actionEvent)
  {
    viewHandler.openView("friendDetailsView");
  }
}
