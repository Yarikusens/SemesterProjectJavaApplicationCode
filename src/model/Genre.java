package model;

public enum Genre {
  COMEDY("Comedy"),
  SCI_FI("Sci-fi"),
  FANTASY("Fantasy"),
  ROMANCE("Romance"),
  ADVENTURE("Adventure"),
  SITCOM("Sitcom"),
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

  private final String LABEL;

  Genre(String label) {
    this.LABEL = label;
  }

  public String getLabel() {
    return LABEL;
  }
}
