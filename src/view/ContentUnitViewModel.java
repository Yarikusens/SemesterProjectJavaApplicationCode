package view;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import model.*;

public class ContentUnitViewModel
{
  private ContentUnit contentUnit;
  private StringProperty title;
  private StringProperty category;
  private StringProperty genres;
  private StringProperty averageRating;

  public ContentUnitViewModel(ContentUnit contentUnit)
  {
    this.contentUnit = contentUnit;
    this.title = new SimpleStringProperty(contentUnit.getTitle());
    this.category = new SimpleStringProperty(contentUnit.getType());
    this.genres = new SimpleStringProperty(contentUnit.getGenresToString());
    this.averageRating = new SimpleStringProperty(contentUnit.getAverageRatingToString());
  }

  public StringProperty getTitle()
  {
    return title;
  }

  public StringProperty getCategory()
  {
    return category;
  }

  public StringProperty getGenres()
  {
    return genres;
  }

  public StringProperty getAverageRating()
  {
    return averageRating;
  }

  public ContentUnit getContentUnit()
  {
    return contentUnit;
  }
}
