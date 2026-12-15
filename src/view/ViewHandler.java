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
  private CompareFriendsViewState compareFriendsViewState;

  private AddContentUnitViewController addContentUnitViewController;
  private AddFriendViewController addFriendViewController;
  private AddRecordViewController addRecordViewController;
  private ContentListViewController contentListViewController;
  private ContentUnitDetailsViewController contentUnitDetailsController;
  private FriendListViewController friendListViewController;
  private FriendDetailsViewController friendDetailsViewController;
  private CompareFriendsViewController compareFriendsViewController;

  public ViewHandler(CollectionModel model){
    this.model = model;
    this.contentUnitState = new ContentUnitViewState();
    this.recordViewState = new RecordViewState();
    this.friendViewState = new FriendViewState();
    this.compareFriendsViewState = new CompareFriendsViewState();
    this.currentScene = new Scene(new Region());
  }

  public void start(Stage primaryStage){
    this.primaryStage = primaryStage;
    openView("friendListView", "browse");
  }

  public void openView(String id){
    Region root = null;
    String title = null;
        switch(id) {
          case "friendDetailsView":
            root = loadFriendDetailsView("/FriendDetailsView.fxml");
            title = "Friend details";
            break;
          case "contentUnitListView" :
            root = loadContentUnitListView("/ContentListView.fxml", "browse");
            title = "Content";
            break;
          case "friendListView":
            root = loadFriendListView("/FriendListView.fxml", "browse");
            title = "Friends";
            break;
          case "contentUnitDetailsView":
            root = loadContentUnitDetailsView("/ContentUnitDetailsView.fxml");
            title = "Content details";
            break;
          case "compareFriendsView":
            root = loadCompareFriendsView("/CompareFriendsView.fxml");
            title = "Compare friends";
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
        root =  loadAddFriendView("/AddFriendView.fxml", purpose);;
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
      case "contentUnitListView":
        root = loadContentUnitListView("/ContentListView.fxml", purpose);
        title = purpose.equals("browse") ? "Content" : "Choose content";
        break;
      case "friendListView":
        root = loadFriendListView("/FriendListView.fxml", purpose);
        title = purpose.equals("browse") ? "Friends" : "Choose friend";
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



  private Region loadFriendListView(String fxmlFile, String purpose)
  {
    try
    {
      FXMLLoader loader = new FXMLLoader();
      loader.setLocation(getClass().getResource(fxmlFile));
      Region root = loader.load();
      friendListViewController = loader.getController();
      friendListViewController.init(this, model, root, friendViewState, compareFriendsViewState);
    }
    catch (Exception e)
    {
      e.printStackTrace();
    }
    friendListViewController.setPurpose(purpose);
    return friendListViewController.getRoot();
  }

  private Region loadContentUnitListView(String fxmlFile, String purpose)
  {
    if (contentListViewController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        contentListViewController = loader.getController();
        contentListViewController.init(this, model, root, contentUnitState, recordViewState);
      }
      catch (Exception e)
      {
        e.printStackTrace();
      }
    }
    contentListViewController.setPurpose(purpose);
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

  private Region loadCompareFriendsView(String fxmlFile)
  {
    if (compareFriendsViewController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        compareFriendsViewController = loader.getController();
        compareFriendsViewController.init(this, root, compareFriendsViewState);
      }
      catch (Exception e)
      {
        e.printStackTrace();
      }
    }
    else
    {
      compareFriendsViewController.reset();
    }
    return compareFriendsViewController.getRoot();
  }

  private Region loadFriendDetailsView(String fxmlFile)
  {
    if (friendDetailsViewController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        friendDetailsViewController = loader.getController();
        friendDetailsViewController.init(this, model, root, friendViewState, recordViewState, compareFriendsViewState);
      }
      catch (Exception e)
      {
        e.printStackTrace();
      }
    }
    else
    {
      friendDetailsViewController.reset();
    }
    return friendDetailsViewController.getRoot();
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
      addRecordViewController.init(this, model, root, recordViewState, purpose);
    }
    catch (Exception e)
    {
      e.printStackTrace();
    }
    return addRecordViewController.getRoot();
  }

  private Region loadAddFriendView(String fxmlFile, String purpose)
  {
    try
    {
      FXMLLoader loader = new FXMLLoader();
      loader.setLocation(getClass().getResource(fxmlFile));
      Region root = loader.load();
      addFriendViewController = loader.getController();
      addFriendViewController.init(this, model, root, friendViewState, purpose);
    }
    catch (Exception e)
    {
      e.printStackTrace();
    }
    return addFriendViewController.getRoot();
  }
}
