package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import model.CollectionModel;

public class ViewHandler {
  private Scene currentScene;
  private Stage primaryStage;
  private CollectionModel model;
  private ContentUnitViewState contentUnitState;
  private FriendViewState friendViewState;
  private RecordViewState recordViewState;

  public ViewHandler(CollectionModel model){
    this.model = model;
    this.contentUnitState = new ContentUnitViewState();
    this.recordViewState = new RecordViewState();
    this.friendViewState = new FriendViewState();
  }

  public void start(Stage primaryStage){
    this.primaryStage = primaryStage;
    openView("friendListView");
  }

  public void openView(String id){
    Region root;
    String title;
        switch(id) {
          case "friendListView":
            root = loadFriendListView("/FriendListView.fxml");
            title = "Friends";
            break;
          case "friendDetailsView":
        //    root = friendDetailsView("/FriendDetailsView.fxml");
            title = "Friend Details";
            break;
          case "comparefriendView":
      //      root = comparefriendView("/ComparefriendView.fxml");
            title = "Compare Friends";
            break;
          case "contentUnitListView" :
      //      root = contentUnitListView("/ContentUnitListView.fxml");
            title = "Content";
            break;
          case "contentUnitDetailsView":
   //         root = contentUnitDetailsView("/ContentUnitDetailsView.fxml");
            title = "Content Details";
            break;

          default:
            root = null;
            title = "";
    }

//    currentScene.setRoot(root);
    primaryStage.setTitle(title);
    primaryStage.setScene(currentScene);
//    primaryStage.setWidth(root.getPrefWidth());
 //   primaryStage.setHeight(root.getPrefHeight());
    primaryStage.show();
  }

  public void openView(String id, String purpose){
    Region root;
    String title;
    switch(id) {
      case "addFriendView":
      //  root =  addFriendView("/AddFriendView.fxml", purpose);;
        title = purpose.equals("add") ? "Add Friend" : "Edit Friend";
        break;
      case "addRecordView":
    //    root =  addRecordView("/AddRecordView.fxml", purpose);
        title = purpose.equals("add") ? "Add Record" : "Edit Record";
        break;
      case "addContentUnitView":
  //      root =  addContentUnitView("/AddContentUnitView.fxml", purpose);
        title = purpose.equals("add") ? "Add Content" : "Edit Content";
        break;
      default:
        root = null;
        title = "";
    }

//    currentScene.setRoot(root);
    primaryStage.setTitle(title);
    primaryStage.setScene(currentScene);
 //   primaryStage.setWidth(root.getPrefWidth());
  //  primaryStage.setHeight(root.getPrefHeight());
    primaryStage.show();
  }


  private Region loadFriendListView(String fxmlFile) {
    Region root = null;
    try {
      FXMLLoader loader = new FXMLLoader();
      loader.setLocation(getClass().getResource(fxmlFile));
      root = loader.load();
    }
    catch (Exception e) {
      e.printStackTrace();
    }
    return root;
  }

}
