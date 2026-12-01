package model;

import java.util.ArrayList;

public abstract class ContentUnit {
  private String title;
  private String author;
  private Date productionDate;
  private ArrayList<Genre> genres;

  public ContentUnit(){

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

  public void setTitle(String title){
    if (title == null || title.isBlank())
      throw new IllegalArgumentException("Title cannot be null or blank! ");
    this.title = title;
  }

  public void setAuthor(String author){
    if (author == null || author.isBlank())
      throw new IllegalArgumentException("Author cannot be null or blank! ");
    this.author = author;
  }

  public void setGenres(ArrayList<Genre> gen){
    if (genres.isEmpty())
      throw new IllegalArgumentException("You have to add a genre! ");
    this.genres = new ArrayList<Genre>();

    for (int i = 0; i < gen.size(); i++){
      genres.add(gen.get(i));
    }
  }

  public void setProductionDate(Date productionDate){
    if (productionDate == null)
      throw new IllegalArgumentException("Date cannot be nothing! ");
    this.productionDate = productionDate;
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
    String string = "Title: " + title + "\nAuthor: " + author + "\nProduction Date" + "\nGenres: ";
    for (Genre genre : genres) {
      string = string + "\n - " + genre.getLabel();
    }
    return string;
  }

  public abstract String getType();

}
