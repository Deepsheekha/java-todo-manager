
import java.util.ArrayList;

public class TaskList {
    private ArrayList<Task> tasks;
    private int nextId;

    public TaskList(){
        tasks = new ArrayList<>();
        nextId = 1;
    }

    public TaskList(ArrayList<Task> loaded){
        tasks = loaded;
        nextId = 1;
        for(Task t : tasks){
            if(t.getId()>=nextId){
                nextId = t.getId()+1;
            }
        }
    }

    public void add(String text){
        tasks.add(new Task(nextId, text));
        nextId++;
    }

    public boolean remove(int id){
        for(int i=0;i<tasks.size();i++){
            if(tasks.get(i).getId()== id){
                tasks.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Task> getAll(){
        return new ArrayList<>(tasks);
    }

    public boolean isEmpty(){
        return tasks.isEmpty();
    }
}
