package model;

public class Record

{
  private String review;
  private int rating;
  private Date watchDate;
  private ContentUnit contentUnit;

  public Record(String review, int rating, Date watchDate, ContentUnit contentUnit){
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
    if(review == null || review.isBlank())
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
    if (rating < 1 || rating > 10)
    {
      throw new IllegalArgumentException("Cant be lower than 0 or higher than 10");
    }
    this.rating = rating;
  }

  public Date getWatchDate()
  {
    return watchDate;
  }

  public String getWatchDateToString()
  {
    return watchDate == null ? "Unknown" : watchDate.toString();
  }

  public String getRatingToString()
  {
    return Integer.toString(rating);
  }

  public void setWatchDate(Date watchDate)
  {
    if(watchDate==null){
      throw new IllegalArgumentException("WatchDate cannot be null!");
    }
    this.watchDate = watchDate;
  }

  public ContentUnit getContentUnit()
  {
    return contentUnit;
  }

  public void setContentUnit(ContentUnit contentUnit)
  {
    if(contentUnit==null){
      throw new IllegalArgumentException("ContentUnit cannot be null!");
    }
    this.contentUnit = contentUnit;
  }

  public void edit(Record newVersion)
  {
    if (newVersion == null)
    {
      throw new IllegalArgumentException("newVersion cannot be null");
    }

    contentUnit.removeRating(rating);

    setReview(newVersion.getReview());
    setRating(newVersion.getRating());
    setWatchDate(newVersion.getWatchDate());
    setContentUnit(newVersion.getContentUnit());

    contentUnit.addRating(rating);
  }

  @Override
  public boolean equals(Object obj)
  {
    if (obj instanceof Record other)
      return this.review.equals(other.review) && this.rating == other.rating
          && this.watchDate.equals(other.watchDate)
          && this.contentUnit.equals(other.contentUnit);
    return false;
  }
}
