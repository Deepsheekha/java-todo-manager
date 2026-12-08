
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.io.PrintWriter;
import java.io.FileWriter;

public class FileStorage {
    private String fileName(String user){
        return user + ".txt";
    }
    
    public ArrayList<Task> load(String user) throws FileNotFoundException, IOException{
        ArrayList<Task> tasks = new ArrayList<>();

        try(BufferedReader in = new BufferedReader(new FileReader(fileName(user)))){
            String line;
            while((line = in.readLine())!=null){
                String[] parts = line.split("\\|",3);
                if(parts.length == 3){
                    try{
                        int id = Integer.parseInt(parts[0]);
                        LocalDate date = LocalDate.parse(parts[1]);
                        tasks.add(new Task(id,date,parts[2]));
                    }catch(NumberFormatException | DateTimeParseException e){

                    }
                }
            }
        }
        return tasks;
    }

    public void save(String user, ArrayList<Task> tasks) throws IOException{
        try(PrintWriter out = new PrintWriter(new FileWriter(fileName(user)))){
            for(Task t : tasks){
                out.println(t.toFileLine());
            }
        }
    }
}
