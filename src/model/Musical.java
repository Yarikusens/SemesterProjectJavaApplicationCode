package model;

import java.util.ArrayList;

public class Musical extends ContentUnit
{
  private String bestSongTitle;
  private Time length;

  public Musical(String title, String author, Date productionDate, ArrayList<Genre> genres, Time length, String bestSongTitle)
  {
    super(title, author, productionDate, genres);
    setLength(length);
    setBestSongTitle(bestSongTitle);
  }

  public Musical(String title)
  {
    super(title);
  }

  public String getBestSongTitle()
  {
    return bestSongTitle;
  }

  public Time getLength()
  {
    return length;
  }

  public void setBestSongTitle(String bestSongTitle)
  {
    this.bestSongTitle = bestSongTitle;
    if(bestSongTitle == null || bestSongTitle.isBlank())
      this.bestSongTitle = "No best song title added";
  }

  public void setLength(Time length)
  {
    this.length = length;
  }

  public String toString()
  {
    return super.toString() + "\nType: " + getType() + "\nLength: " + length.toString() + "\nBest song title: " + bestSongTitle;
  }

  public String getType()
  {
    return "Musical";
  }
}
