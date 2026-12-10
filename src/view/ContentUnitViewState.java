package view;

import model.*;

public class ContentUnitViewState
{
  private ContentUnit selectedContentUnit;

  public ContentUnitViewState()
  {
    this.selectedContentUnit = null;
  }

  public void setSelectedContentUnit(ContentUnit contentUnit)
  {
    this.selectedContentUnit = contentUnit;
  }

  public ContentUnit getSelectedContentUnit()
  {
    return selectedContentUnit;
  }
}
