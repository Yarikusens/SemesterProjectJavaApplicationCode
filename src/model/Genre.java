package model;

public enum Genre {
  COMEDY("Comedy"),
  SCI_FI("Sci-fi"),
  FANTASY("Fantasy"),
  ROMANCE("Romance"),
  ADVENTURE("Adventure"),
  HORROR("Horror"),
  THRILLER("Thriller"),
  DRAMA("Drama"),
  CRIME("Crime"),
  ACTION("Action"),
  DOCUMENTARY("Documentary"),
  EDUCATIONAL("Educational"),
  SELF_HELP("Self-help"),
  NON_FICTION("Non-fiction"),
  OTHER("Other");

  private final String label;

  Genre(String label) {
    this.label = label;
  }

  public String getLabel() {
    return label;
  }
}
