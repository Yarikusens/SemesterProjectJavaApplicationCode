package model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;

public abstract class ContentUnit {
  private String title;
  private String author;
  private Date productionDate;
  private ArrayList<Genre> genres;
  private ArrayList<Integer> ratings;

  public ContentUnit(String title, String author, Date productionDate, ArrayList<Genre> genres){
    setTitle(title);
    setAuthor(author);
    setProductionDate(productionDate);
    setGenres(genres);
    ratings = new ArrayList<Integer>();
  }

  public ContentUnit(String title){
    setTitle(title);
    setAuthor(null);
    setProductionDate(null);
    setGenres(null);
  }

  public String getTitle(){
    return title;
  }

  public String getAuthor(){
    return author;
  }

  public Date getProductionDate(){
    return productionDate;
  }

  public ArrayList<Genre> getGenres(){
    return genres;
  }

  public double getAverageRating()
  {
    if (ratings.isEmpty())
      return 0;
    int ratingSum = 0;
    for (int rating : ratings)
    {
      ratingSum += rating;
    }
    return BigDecimal.valueOf((double)ratingSum / ratings.size()).setScale(2, RoundingMode.HALF_UP).doubleValue(); // rounds to two decimal places
  }

  public String getAverageRatingToString(){
    if (ratings == null || ratings.isEmpty())
      return "Not rated yet ";
    return Double.toString(getAverageRating());
  }

  public String getProductionDateToString()
  {
    return productionDate == null ? "No production date is added" : productionDate.toString();
  }

  public String getGenresToString()
  {
    if (genres == null || genres.isEmpty())
      return "No genres added";
    StringBuilder result = new StringBuilder();
    for (Genre genre : genres) {
      result.append("\n - ").append(genre.getLabel());
    }
    return result.toString();
  }

  public void setTitle(String title){
    if (title == null || title.isBlank())
      throw new IllegalArgumentException("Title cannot be null or blank! ");
    this.title = title;
  }

  public void setAuthor(String author){
    this.author = author;
    if (author == null || author.isBlank())
      this.author = "No author added";
  }

  public void setGenres(ArrayList<Genre> gen){
    this.genres = new ArrayList<Genre>();

    for (int i = 0; i < gen.size(); i++){
      genres.add(gen.get(i));
    }
  }

  public void setProductionDate(Date productionDate){
    this.productionDate = productionDate;
  }

  public void addRating(int rating)
  {
    if(rating < 1 || rating > 10)
      throw new IllegalArgumentException("Rating cannot be below 1 or above 10!");
    ratings.add(rating);
  }

  public void removeRating(int rating)
  {
    ratings.remove(Integer.valueOf(rating)); // removes one rating with the same value, but not a rating on position with its value
  }

  public void editContentUnit(ContentUnit newVersion){
    //I dont think this method should be here, but in content unit list?
  }

  @Override
  public boolean equals(Object obj){
    if (obj == null || obj.getClass() != getClass())
      return false;
    ContentUnit other = (ContentUnit) obj;
    return (title.equals(other.getTitle()) && author.equals(other.getAuthor()) && productionDate.equals(other.getProductionDate()) && genres.equals(other.getGenres()));
  }

  @Override
  public String toString(){
    return ("Title: " + title + "\nAuthor: " + author + "\nProduction Date: " + getProductionDateToString() + "\nGenres: " + getGenresToString() + "\nAverage rating: " + getAverageRating());
  }

  public abstract String getType();

}
