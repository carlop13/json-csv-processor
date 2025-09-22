package org.example.processor;

import java.util.List;

public class Publication {
    /** The unique identifier for the publication. */
    private String publication_id;
    /** The title of the publication. */
    private String title;
    /** A list of authors who contributed to the publication. */
    private List<String> authors;
    /** The year the publication was released. */
    private int year;

    // --- Getters and Setters ---
    public String getPublication_id() { return publication_id; }
    public void setPublication_id(String publication_id) { this.publication_id = publication_id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<String> getAuthors() { return authors; }
    public void setAuthors(List<String> authors) { this.authors = authors; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    /**
     * Provides a simple string representation of the Publication object,
     * useful for logging and debugging.
     *
     * @return A string containing the publication's ID and title.
     */
    @Override
    public String toString() {
        return "Publication{" +
                "id='" + publication_id + '\'' +
                ", title='" + title + '\'' +
                '}';
    }

}
