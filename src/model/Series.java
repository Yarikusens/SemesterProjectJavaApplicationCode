package model;

import java.util.ArrayList;

public class Series extends ContentUnit
{
  private int numberOfSeasons;

  public Series(String title, String author, Date productionDate, ArrayList<Genre> genres, int numberOfSeasons)
  {
    super(title, author, productionDate, genres);
    setNumberOfSeasons(numberOfSeasons);
  }

  public Series(String title)
  {
    super(title);
    setNumberOfSeasons(0);
  }

  public int getNumberOfSeasons()
  {
    return numberOfSeasons;
  }

  public String getNumberOfSeasonsToString()
  {
    return numberOfSeasons == 0 ? "Unknown" : Integer.toString(numberOfSeasons);
  }

  public void setNumberOfSeasons(int numberOfSeasons)
  {
    if(numberOfSeasons < 0)
      throw new IllegalArgumentException("Number of seasons cannot be negative!");
    this.numberOfSeasons = numberOfSeasons;
  }

  @Override
  public String toString()
  {
    return super.toString() + "\nType: " + getType() + "\nNumber of seasons: " + getNumberOfSeasonsToString();
  }

  @Override
  public String getType()
  {
    return "Series";
  }

  @Override
  public void edit(ContentUnit newVersion)
  {
    if (newVersion == null)
      throw new IllegalArgumentException("NewVersion cannot be null!");
    if (!(newVersion instanceof Series))
      throw new IllegalArgumentException("NewVersion is of wrong category!");
    setTitle(newVersion.getTitle());
    setAuthor(newVersion.getAuthor());
    setProductionDate(newVersion.getProductionDate());
    setGenres(new ArrayList<>(newVersion.getGenres()));
    setNumberOfSeasons(((Series)newVersion).getNumberOfSeasons());
  }

  @Override
  public boolean equals(Object obj)
  {
    if (obj instanceof Series other)
      return super.equals(other) && this.numberOfSeasons == other.numberOfSeasons;
    return false;
  }
}
