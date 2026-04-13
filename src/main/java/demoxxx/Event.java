package demoxxx;

import java.time.LocalDateTime;
import java.time.LocalTime;

class Event {
    private String title;
    private String category;
    private String description;
    private LocalDateTime date;
    private String location;
    private int capacity;
    private String bookedBy;
    public Event(String title, String category, String description, LocalDateTime date, String location, int capacity) {
        this.title = title;
        this.category = category;
        this.description = description;
        this.date = date;
        this.location = location;
        this.capacity = capacity;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getTime() {
        return date.toLocalTime().toString();
    }

    public LocalTime getTimeAsLocalTime() {
        return date.toLocalTime();
    }

    public void setTime(String time) {
        this.date = LocalDateTime.of(date.toLocalDate(), LocalTime.parse(time));
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    public String getBookedBy() {
        return bookedBy;
    }

    public void setBookedBy(String bookedBy) {
        this.bookedBy = bookedBy;
    }

    public String getDetails() {
        return "Category: " + category + ", Date: " + date.toLocalDate() + ", Time: " + date.toLocalTime() + ", Location: " + location + ", Capacity: " + capacity;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
