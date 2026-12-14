package model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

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
    ratings = new ArrayList<Integer>();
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

  public String getProductionDateToString()
  {
    return productionDate == null ? "Unknown" : productionDate.toString();
  }

  public List<Genre> getGenres(){
    return List.copyOf(genres);
  }

  public String getGenresToString()
  {
    if (genres == null || genres.isEmpty())
      return "Unknown";
    StringBuilder result = new StringBuilder();
    result.append(genres.get(0).getLabel());
    for (int i = 1; i < genres.size(); i++) {
      result.append(", ").append(genres.get(i).getLabel());
    }
    return result.toString();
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
    return BigDecimal.valueOf((double)ratingSum / ratings.size()).setScale(1, RoundingMode.HALF_UP).doubleValue(); // rounds to two decimal places
  }

  public String getAverageRatingToString(){
    if (ratings == null || ratings.isEmpty())
      return "Not rated yet";
    return Double.toString(getAverageRating());
  }

  public void setTitle(String title){
    if (title == null || title.isBlank())
      throw new IllegalArgumentException("Title cannot be null or blank! ");
    this.title = title;
  }

  public void setAuthor(String author){
    this.author = author;
    if (author == null || author.isBlank())
      this.author = "Unknown";
  }

  public void setProductionDate(Date productionDate){
    this.productionDate = productionDate;
  }

  public void setGenres(ArrayList<Genre> genres){
    this.genres = new ArrayList<Genre>();
    if(!(genres == null) && !genres.isEmpty())
      this.genres = new ArrayList<Genre>(genres);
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

  public abstract void edit(ContentUnit newVersion);

  public abstract String getType();

  @Override
  public boolean equals(Object obj){
    if (obj instanceof ContentUnit other)
      return this.title.equals(other.title)
          && ((this.author == null && other.author == null) || this.author.equals(other.author))
          && ((this.productionDate == null && other.productionDate == null) || this.productionDate.equals(other.productionDate))
          &&  this.genres.equals(other.genres);
    return false;
  }

  @Override
  public String toString(){
    return ("Title: " + title + "\nAuthor: " + author + "\nProduction Date: " + getProductionDateToString() + "\nGenres: " + getGenresToString() + "\nAverage rating: " + getAverageRatingToString());
  }
}
