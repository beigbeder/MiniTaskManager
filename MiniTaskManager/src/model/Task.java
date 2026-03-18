
package model;

import java.time.LocalDate;

public class Task {
    private int id;
    private String title;
    private String description;
    private boolean completed;
    private LocalDate creationDate;

    public Task(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = false;
        this.creationDate = LocalDate.now();
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public boolean isCompleted() { return completed; }
    public LocalDate getCreationDate() { return creationDate; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    public void markAsCompleted() { this.completed = true; }
    @Override
    public String toString() {
        return "Task [ID=" + id + ", Title=" + title + ", Description=" + description + ", Completed=" + completed + ", CreationDate=" + creationDate + "]";
    }
}
