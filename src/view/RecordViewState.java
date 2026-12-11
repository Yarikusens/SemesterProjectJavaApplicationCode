package view;

import model.Record;

public class RecordViewState
{
  private Record selectedRecord;

  public RecordViewState()
  {
    this.selectedRecord = null;
  }

  public void setSelectedRecord(Record record)
  {
    this.selectedRecord = record;
  }

  public Record getSelectedRecord()
  {
    return selectedRecord;
  }
}