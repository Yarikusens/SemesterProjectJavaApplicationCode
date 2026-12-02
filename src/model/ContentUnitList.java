package model;
import java.util.ArrayList;

public class ContentUnitList {
  private ArrayList<ContentUnit> contentUnits;

  public ContentUnitList(){
    contentUnits = new ArrayList<ContentUnit>();
  }

  public ArrayList<ContentUnit> getContentUnits() {
    return contentUnits;
  }

  public void addContentUnit(ContentUnit contentUnit){
    if (contentUnit == null)
      throw new IllegalArgumentException("The content unit cannot be null! ");
    contentUnits.add(contentUnit);
  }

  public void removeContentUnit(ContentUnit contentUnit){
    contentUnits.remove(contentUnit);
  }
}
