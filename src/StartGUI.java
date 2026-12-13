import javafx.application.Application;
import javafx.stage.Stage;
import model.CollectionModel;
import model.CollectionModelManager;
import view.ViewHandler;

public class StartGUI extends Application
{
  private CollectionModel model;

  public void start(Stage primaryStage)
  {
    String fileNameFriends = "SemesterProjectJavaApplicationCode/resources/friends/friends.json";
    String fileNameContentUnits = "SemesterProjectJavaApplicationCode/resources/contentUnits/contentUnits.json";
    model = new CollectionModelManager(fileNameFriends, fileNameContentUnits);
    ViewHandler view = new ViewHandler(model);
    view.start(primaryStage);
  }

  public void stop()
  {
    model.saveData();
  }
}