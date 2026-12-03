import model.ContentUnit;
import model.Date;

public class Record extends Date
{
  private String review;
  private int rating;
  private Date watchDate;
  private ContentUnit contentUnit;


  public Record(int day, int month ,int year, String review, int rating, Date watchDate ,ContentUnit contentUnit){
    super( day, month, year);
    setReview(review);
    setRating(rating);
    setWatchDate(watchDate);
    setContentUnit(contentUnit);
  }

  public String getReview()
  {
    return review;
  }

  public void setReview(String review)
  {
    if(review==null||review.isBlank())
    {
      throw new IllegalArgumentException("review cannot be null or blank");
    }
    this.review = review;
  }

  public int getRating()
  {
    return rating;
  }

  public void setRating(int rating)
  {
    if (rating<0 || rating >10)
    {
      throw new IllegalArgumentException("Cant be lower than 0 or higher than 10");
    }
    this.rating = rating;
  }

  public Date getWatchDate()
  {
    return watchDate;
  }

  public void setWatchDate(Date watchDate)
  {
    this.watchDate = watchDate;
  }

  public ContentUnit getContentUnit()
  {
    return contentUnit;
  }

  public void setContentUnit(ContentUnit contentUnit)
  {
    this.contentUnit = contentUnit;
  }

  public void editRecord(Record newVersion)
  {
    if (newVersion == null)
    {
      throw new IllegalArgumentException("newVersion cannot be null");
    }

    setReview(newVersion.getReview());
    setRating(newVersion.getRating());
    setWatchDate(newVersion.getWatchDate());
    setContentUnit(newVersion.getContentUnit());
  }

}
