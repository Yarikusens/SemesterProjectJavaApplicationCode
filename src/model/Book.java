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
    numberOfPages = -1;
  }

  public int getNumberOfPages()
  {
    return numberOfPages;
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
    return super.toString() + "\nType: " + getType() + "\nNumber of pages: " + (numberOfPages == 0 ? "is not added" : numberOfPages);
  }

  public String getType()
  {
    return "Book";
  }
}
