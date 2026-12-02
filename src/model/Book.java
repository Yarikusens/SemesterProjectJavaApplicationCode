package model;

import java.util.ArrayList;

public class Book extends ContentUnit
{
  private int numberOfPages;

  public Book(String title, String author, Date productionDate, ArrayList<Genre> genres, int numberOfPages)
  {
    super(title, author, productionDate, genres);
    setNumberOfPages(numberOfPages);
  }

  public Book(String title)
  {
    super(title);
    setNumberOfPages(0);
  }

  public int getNumberOfPages()
  {
    return numberOfPages;
  }

  public String getNumberOfPagesToString()
  {
    return numberOfPages == 0 ? "No number of pages is added" : Integer.toString(numberOfPages);
  }

  public void setNumberOfPages(int numberOfPages)
  {
    if(numberOfPages < 0)
      throw new IllegalArgumentException("Number of pages cannot be negative!");
    this.numberOfPages = numberOfPages;
  }

  @Override
  public String toString()
  {
    return super.toString() + "\nType: " + getType() + "\nNumber of pages: " + getNumberOfPagesToString();
  }

  public String getType()
  {
    return "Book";
  }
}
