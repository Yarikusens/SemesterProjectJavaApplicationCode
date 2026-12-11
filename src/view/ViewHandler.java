package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import model.CollectionModel;
import model.ContentUnit;

public class ViewHandler {
  private Scene currentScene;
  private Stage primaryStage;
  private CollectionModel model;
  private ContentUnitViewState contentUnitState;
  private FriendViewState friendViewState;
  private RecordViewState recordViewState;

  private AddContentUnitViewController addContentUnitViewController;
  private ContentListViewController contentListViewController;
  private ContentUnitDetailsController contentUnitDetailsController;
  private AddRecordViewController addRecordViewController;

  public ViewHandler(CollectionModel model){
    this.model = model;
    this.contentUnitState = new ContentUnitViewState();
    this.recordViewState = new RecordViewState();
    this.friendViewState = new FriendViewState();
    this.currentScene = new Scene(new Region());
  }

  public void start(Stage primaryStage){
    this.primaryStage = primaryStage;
    openView("contentUnitListView");
    //openView("friendListView");
  }

  public void openView(String id){
    Region root = null;
    String title = null;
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
            root = loadContentUnitListView("/ContentListView.fxml");
            title = "Content";
            break;
          case "contentUnitDetailsView":
            root = loadContentUnitDetailsView("/ContentUnitDetailsView.fxml");
            title = "Content Details";
            break;

          default:
            root = null;
            title = "";
    }

    currentScene.setRoot(root);
    primaryStage.setTitle(title);
    primaryStage.setScene(currentScene);
    primaryStage.setWidth(root.getPrefWidth());
    primaryStage.setHeight(root.getPrefHeight());
    primaryStage.show();
  }

  public void openView(String id, String purpose){
    Region root = null;
    String title;
    switch(id) {
      case "addFriendView":
      //  root =  addFriendView("/AddFriendView.fxml", purpose);;
        title = purpose.equals("add") ? "Add Friend" : "Edit Friend";
        break;
      case "addRecordView":
        root =  loadAddRecordView("/AddRecordView.fxml", purpose);
        title = purpose.equals("add") ? "Add Record" : "Edit Record";
        break;
      case "addContentUnitView":
        root = loadAddContentUnitView("/AddContentUnitView.fxml", purpose);
        title = purpose.equals("add") ? "Add Content" : "Edit Content";
        break;
      default:
        root = null;
        title = "";
    }

    currentScene.setRoot(root);
    primaryStage.setTitle(title);
    primaryStage.setScene(currentScene);
    primaryStage.setWidth(root.getPrefWidth());
    primaryStage.setHeight(root.getPrefHeight());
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

  private Region loadContentUnitListView(String fxmlFile)
  {
    if (contentListViewController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        contentListViewController = loader.getController();
        contentListViewController.init(this, model, root, contentUnitState);
      }
      catch (Exception e)
      {
        e.printStackTrace();
      }
    }
    else
    {
      contentListViewController.reset();
    }
    return contentListViewController.getRoot();
  }

  private Region loadContentUnitDetailsView(String fxmlFile)
  {
    if (contentUnitDetailsController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        contentUnitDetailsController = loader.getController();
        contentUnitDetailsController.init(this, model, root, contentUnitState);
      }
      catch (Exception e)
      {
        e.printStackTrace();
      }
    }
    else
    {
      contentUnitDetailsController.reset();
    }
    return contentUnitDetailsController.getRoot();
  }

  private Region loadAddContentUnitView(String fxmlFile, String purpose)
  {
    try
    {
      FXMLLoader loader = new FXMLLoader();
      loader.setLocation(getClass().getResource(fxmlFile));
      Region root = loader.load();
      addContentUnitViewController = loader.getController();
      addContentUnitViewController.init(this, model, root, contentUnitState, purpose);
    }
    catch (Exception e)
    {
      e.printStackTrace();
    }
    return addContentUnitViewController.getRoot();
  }

  private Region loadAddRecordView(String fxmlFile, String purpose)
  {
    try
    {
      FXMLLoader loader = new FXMLLoader();
      loader.setLocation(getClass().getResource(fxmlFile));
      Region root = loader.load();
      addRecordViewController = loader.getController();
      addContentUnitViewController.init(this, model, root, contentUnitState, purpose);
    }
    catch (Exception e)
    {
      e.printStackTrace();
    }
    return addContentUnitViewController.getRoot();
  }
}
