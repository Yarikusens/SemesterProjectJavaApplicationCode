package view;

import model.ContentUnit;
import model.Record;

public class RecordViewState {
  private Record selectedRecord;
  private String selectedFriendName;
  private ContentUnit selectedContentUnit;
  private String[] enteredValues;

  public RecordViewState() {
    this.selectedRecord = null;
    this.selectedFriendName = "";
    this.selectedContentUnit = null;
    this.enteredValues = null;
  }

  public void setSelectedRecord(Record record) {
    this.selectedRecord = record;
  }

  public void setSelectedFriendName(String selectedFriend){
    this.selectedFriendName = selectedFriend;
  }

  public void setSelectedContentUnit(ContentUnit contentUnit)
  {
    this.selectedContentUnit = contentUnit;
  }

  public void setEnteredValuesToAdd(String[] values)
  {
    this.enteredValues = values;
  }

  public Record getSelectedRecord() {
    return selectedRecord;
  }

  public String getSelectedFriendName(){
    return selectedFriendName;
  }

  public ContentUnit getSelectedContentUnit()
  {
    return selectedContentUnit;
  }

  public String[] getEnteredValues()
  {
    return enteredValues;
  }
}