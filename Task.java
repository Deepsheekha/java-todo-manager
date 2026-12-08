
import java.time.LocalDate;

public class Task {
    public static final int MAX_LENGTH = 50;

    private int id;
    private LocalDate date;
    private String text;

    public Task(int id, String text){
        this(id, LocalDate.now(), text); //calls the other constructor
    }
    
    public Task(int id, LocalDate date, String text){
        this.id = id;
        this.date = date;
        this.text = text;
    }

    public int getId() { return id; }
    public LocalDate getDate(){ return date; }
    public String getText(){ return text; }

    @Override
    public String toString(){ //converts to string
        return id + " | " + date + " | " + text;
    }

    public String toFileLine(){ //converts to a file saveable line
        return id + " | " + date + " | " + text;
    }
}
