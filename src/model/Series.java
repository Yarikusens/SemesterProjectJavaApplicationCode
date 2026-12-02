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
    return numberOfSeasons == 0 ? "No number of seasons is added" : Integer.toString(numberOfSeasons);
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

  public String getType()
  {
    return "Series";
  }
}
