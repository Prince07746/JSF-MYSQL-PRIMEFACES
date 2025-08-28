package todoapp.managedBeans;


import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import todoapp.dao.TaskDao;
import todoapp.entity.Task;

import java.io.Serializable;
import java.util.List;

@Named("todoBean")
@ViewScoped
public class TodoBean implements Serializable {

    private List<Task> tasks;
    private String newTask;


    @Inject
    private TaskDao taskDao;


    @PostConstruct
    public void init(){
        tasks = taskDao.findAll();
    }


    public void addNewTask(){
        if(newTask != null && !newTask.isEmpty()){
            taskDao.save(new Task(newTask));
            tasks = taskDao.findAll();
        }
    }

    public void updateTask(Task task){
       taskDao.update(task);
    }

    public void deleteTask(Task task){
        taskDao.delete(task);
        tasks = taskDao.findAll();
    }


    // --- Getters and Setters ---

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    public String getNewTask() {
        return newTask;
    }

    public void setNewTask(String newTask) {
        this.newTask = newTask;
    }


}
