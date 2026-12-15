package view;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import model.CollectionModel;
import model.Friend;
  public class AddFriendViewController
  {
    @FXML private Label headerLabel;
    @FXML private TextField nameField;
    @FXML private Label errorLabel;

    private Region root;
    private ViewHandler viewHandler;
    private CollectionModel model;
    private FriendViewState state;
    private String purpose;

    public void init(ViewHandler viewHandler, CollectionModel model, Region root, FriendViewState state, String purpose)
    {
      this.viewHandler = viewHandler;
      this.model = model;
      this.root = root;
      this.state = state;
      this.purpose = purpose;
      this.reset();

      if (purpose.equals("edit"))
      {
        headerLabel.setText("Edit friend");
        nameField.setText(state.getSelectedFriend().getName());
      }
    }

    public void reset()
    {
      headerLabel.setText("Add friend");
      nameField.setText("");
      errorLabel.setText("");
    }

    public Region getRoot()
    {
      return root;
    }

    public void submitPressed(ActionEvent actionEvent)
    {
      try
      {
        Friend friend = new Friend(nameField.getText().trim());

        if (purpose.equals("add"))
          model.registerFriend(friend);
        else
        {
          Friend selected = state.getSelectedFriend();
          model.editFriend(selected, friend);
        }
        viewHandler.openView("friendListView");
      }
      catch (Exception e)
      {
        errorLabel.setText(e.getMessage());
      }
    }

    public void cancelPressed(ActionEvent actionEvent)
    {
      if (purpose.equals("edit"))
        viewHandler.openView("friendDetailsView");
      else
        viewHandler.openView("friendListView");
    }
}
