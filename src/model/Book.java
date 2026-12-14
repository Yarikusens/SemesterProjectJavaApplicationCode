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
    return numberOfPages == 0 ? "Unknown" : Integer.toString(numberOfPages);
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

  @Override
  public String getType()
  {
    return "Book";
  }

  @Override
  public void edit(ContentUnit newVersion)
  {
    if (newVersion == null)
      throw new IllegalArgumentException("NewVersion cannot be null!");
    if (!(newVersion instanceof Book))
      throw new IllegalArgumentException("NewVersion is of wrong category!");
    setTitle(newVersion.getTitle());
    setAuthor(newVersion.getAuthor());
    setProductionDate(newVersion.getProductionDate());
    setGenres(new ArrayList<>(newVersion.getGenres()));
    setNumberOfPages(((Book)newVersion).getNumberOfPages());
  }

  @Override
  public boolean equals(Object obj)
  {
    if (obj instanceof Book other)
      return super.equals(other) && this.numberOfPages == other.numberOfPages;
    return false;
  }
}
