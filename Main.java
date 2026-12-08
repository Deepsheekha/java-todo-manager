
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final FileStorage storage = new FileStorage();
    public static void main(String[] args){
        String name = askName();
        TaskList list = login(name);
        if(list == null){
            System.out.println("----End----");
            return;
        }
        runMenu(name, list);
    }

    private static String askName(){
        while(true){
            System.out.println("Enter your name : ");
            String name = scanner.nextLine().trim().toLowerCase();
            if(name.matches("[a-z0-9]+")){
                return name;
            }
            System.out.println("Invalid name. Try again. Lette and digits only.");
        }
    }

    private static TaskList login(String name){
        try{
            TaskList list = new TaskList(storage.load(name));
            System.out.println("Welcome back, " + name + "!");
            return list;
        }catch(FileNotFoundException e){
            System.out.print("No account found. Are you a new user? (y/n) : ");
            String answer = scanner.nextLine().trim().toLowerCase();
            if(answer.equals("y")){
                TaskList list = new TaskList();
                save(name, list);
                System.out.println("Account created. Welcome, " + name + "!");
                return list;
            }
            return null;
        }catch(IOException e){
            System.out.println("Could not read your file: "+ e.getMessage());
            return null;
        }

    }

    private static void runMenu(String name, TaskList list){
        boolean running = true;

        while(running){
            System.out.println("\n1. View tasks");
            System.out.println("2. Add task");
            System.out.println("3. Mark task done");
            System.out.println("4. Exit");
            System.out.println("Choice: ");
            String choice = scanner.nextLine().trim();

            switch(choice){
                case "1" : viewTasks(list); break;
                case "2" : addTask(name, list); break;
                case "3" : doneTask(name, list); break;
                case "4" : running = false; break;
                default : System.out.println("Enter a number from 1 to 4.");
            }
        }
        System.out.println("Goodbye, "+ name + "!");
    }

    private static void viewTasks(TaskList list){
        if(list.isEmpty()){
            System.out.println("No tasks yet.");
            return;
        }
        for(Task t : list.getAll()){
            System.out.println(t);
        }
    }

    private static void addTask(String name, TaskList list){
        System.out.println("Task (max " + Task.MAX_LENGTH + " characters): ");
        String text = scanner.nextLine().trim();

        if(text.isEmpty()){
            System.out.println("Task cannot be empty");
        }else if(text.length() > Task.MAX_LENGTH){
            System.out.println("Too long ("+text.length()+" characters).");
        }else{
            list.add(text);
            save(name, list);
            System.out.println("Added.");
        }
    }

    private static void doneTask(String name, TaskList list){
        if(list.isEmpty()){
            System.out.println("Nothing to mark done.");
            return;
        }
        viewTasks(list);
        System.out.println("Id of the finished task : ");
        try{
            int id = Integer.parseInt(scanner.nextLine().trim());
            if(list.remove(id)){
                save(name,list);
                System.out.println("Done and removed.");
            }else{
                System.out.println("No task with that id.");
            }
        }catch(NumberFormatException e){
            System.out.println("Please type a number");
        }
    }

    private static void save(String name, TaskList list){
        try{
            storage.save(name, list.getAll());
        }catch(IOException e){
            System.out.println("Could not save : " + e.getMessage());
        }
    }
}
