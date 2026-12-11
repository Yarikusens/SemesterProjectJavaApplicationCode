package view;

import model.Record;

public class RecordViewState {
  private Record selectedRecord;
  private String selectedFriendName;

  public RecordViewState() {
    this.selectedRecord = null;
    this.selectedFriendName = "";
  }

  public void setSelectedRecord(Record record) {
    this.selectedRecord = record;
  }

  public void setSelectedFriendName(String selectedFriend){
    this.selectedFriendName = selectedFriend;
  }

  public Record getSelectedRecord() {
    return selectedRecord;
  }

  public String getSelectedFriendName(){
    return selectedFriendName;
  }
}