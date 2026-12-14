package model;
import java.util.ArrayList;
import java.util.List;

public class ContentUnitList {
  private ArrayList<ContentUnit> contentUnits;

  public ContentUnitList(){
    contentUnits = new ArrayList<ContentUnit>();
  }

  public ContentUnit getContentUnit(int index)
  {
    if (index < 0)
      throw new IllegalArgumentException("Index cannot be negative!");
    if (index > contentUnits.size() - 1)
      throw new IllegalArgumentException("Index cannot be higher than the size of list!");
    return contentUnits.get(index);
  }

  public List<ContentUnit> getContentUnits()
  {
    return List.copyOf(contentUnits);
  }

  public int getSize()
  {
    return contentUnits.size();
  }

  public void addContentUnit(ContentUnit contentUnit){
    if (contentUnit == null)
      throw new IllegalArgumentException("The content unit cannot be null! ");
    for (ContentUnit unitInList : contentUnits)
      if (contentUnit.equals(unitInList))
        throw new IllegalArgumentException("The content unit is already in the list! ");
    contentUnits.add(contentUnit);
  }

  public void removeContentUnit(ContentUnit contentUnit){
    if (contentUnit == null)
      throw new IllegalArgumentException("The content unit cannot be null! ");
    contentUnits.remove(contentUnit);
  }

  public void editContentUnit(ContentUnit oldVersion, ContentUnit newVersion){
    if (oldVersion == null)
      throw new IllegalArgumentException("OldVersion cannot be null!");
    for (ContentUnit unitInList : contentUnits)
      if (unitInList.equals(newVersion))
        throw new IllegalArgumentException("The content unit is already in the list! ");

    for (ContentUnit unitOnStep : contentUnits)
      if (unitOnStep.equals(oldVersion))
      {
        unitOnStep.edit(newVersion);
        return;
      }
    throw new IllegalArgumentException("OldVersion has not been found!");
  }
}
